package com.ruoyi.project.dbz.service.impl;

import com.ruoyi.project.dbz.domain.*;
import com.ruoyi.project.dbz.mapper.DbzPluginMapper;
import com.ruoyi.project.dbz.mapper.DbzPluginConfigMapper;
import com.ruoyi.project.dbz.mapper.McDatabaseMapper;
import com.ruoyi.project.dbz.service.IDbzCreateService;
import com.ruoyi.project.dbz.v1.DatabaseDialect;
import com.ruoyi.project.dbz.v1.MsSqlDatabaseDialect;
import com.ruoyi.project.dbz.v1.MySqlDatabaseDialect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Service
public class DbzCreateServiceImpl implements IDbzCreateService {
    protected final Logger logger = LoggerFactory.getLogger(this.getClass());
    @Autowired
    private McDatabaseMapper mcDatabaseMapper;
    @Autowired
    private DbzPluginConfigMapper dbzPropertyMapper;
    @Autowired
    private DbzPluginMapper dbzPluginMapper;
    @Override
    public List<DbTables> listAllTables(Long dbId) {
        McDatabase mcDatabase = mcDatabaseMapper.selectMcDatabaseById(dbId);
        List<DbTables> list = new ArrayList<>();
        try {
            Class.forName(mcDatabase.getJdbcDriver());
            int d = 0, t = 100;
            try(Connection conn = DriverManager.getConnection(mcDatabase.getJdbcUrl(),
                    mcDatabase.getUsername(), mcDatabase.getPassword())) {
                DatabaseDialect dialect = null;
                if ("MySQL".equalsIgnoreCase(mcDatabase.getDbType())) {
                    dialect = new MySqlDatabaseDialect();
                } else if ("SQLServer".equalsIgnoreCase(mcDatabase.getDbType())) {
                    dialect = new MsSqlDatabaseDialect();
                }
                if (dialect != null) {
                    List<String> databaseList = dialect.getDatabaseList(conn);
                    for (String database : databaseList) {
                        DbTables dbTables = new DbTables(d++, database);
                        List<String> tableList = dialect.getTableList(conn, database);
                        for (String table : tableList) {
                            dbTables.addTable(new DbTables(t++, table));
                        }
                        list.add(dbTables);
                    }
                }
            } catch (SQLException e) {
                logger.error("Error Message: ", e);
            }
        } catch (ClassNotFoundException e) {
            logger.error("Error Message: ", e);
        }
        return list;
    }

    @Override
    public DbzCreateResponse listProperties(DbzCreateRequest request) {
        DbzCreateResponse response = new DbzCreateResponse();
        if (request.getPluginId() != null) {
            List<DbzPluginConfig> properties = dbzPropertyMapper.selectDbzPluginConfigByPid(request.getPluginId());
            for (DbzPluginConfig prop : properties) {
                if (prop.isRequired()) {
                    response.addProperty(prop.getName(), prop.getDefaultValue());
                    response.setRequired(prop.getName(), true);
                } else {
                    response.addOthers(prop.getName(), prop.getDefaultValue());
                }
            }
        }
        String name = request.getName();
        if (!name.isEmpty()) {
            response.addProperty("name", name);
        }
        Long datasourceId = request.getDatasourceId();
        McDatabase mcDatabase = mcDatabaseMapper.selectMcDatabaseById(datasourceId);
        DbzPlugin dbzPlugin = dbzPluginMapper.selectDbzPluginById(request.getPluginId());
        String type = "";
        if (dbzPlugin != null) {
            type = dbzPlugin.getType();
            response.addProperty("connector.class", dbzPlugin.getClassName());
        }
        if (mcDatabase != null) {
            if ("source".equalsIgnoreCase(type)) {
                response.addProperty("database.hostname", mcDatabase.getIpAddr());
                response.addProperty("database.port", mcDatabase.getDbPort());
                response.addProperty("database.user", mcDatabase.getUsername());
                response.addProperty("database.password", mcDatabase.getPassword());
                response.addProperty("database.include.list", String.join(",", request.getDatabases()));
                response.addProperty("table.include.list", String.join(",", request.getTables()));
            } else if ("sink".equalsIgnoreCase(type)) {
                response.addProperty("connection.url",mcDatabase.getJdbcDriver());
            }

        }
        List<String> databases = request.getDatabases();
        return response;
    }
}
