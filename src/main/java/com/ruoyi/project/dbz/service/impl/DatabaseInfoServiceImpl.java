package com.ruoyi.project.dbz.service.impl;

import com.ruoyi.project.dbz.domain.McDatabase;
import com.ruoyi.project.dbz.mapper.McDatabaseMapper;
import com.ruoyi.project.dbz.service.IDatabaseInfoService;
import com.ruoyi.project.dbz.v1.*;
import com.ruoyi.project.dbz.v1.oracle.LogConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Connection;
import java.sql.SQLException;

@Service
public class DatabaseInfoServiceImpl implements IDatabaseInfoService {
    @Autowired
    private McDatabaseMapper mcDatabaseMapper;

    @Override
    public Version getVersion(Long dbId) throws SQLException {
        McDatabase mcDatabase = mcDatabaseMapper.selectMcDatabaseById(dbId);
        Connection connection = getConnection(mcDatabase);
        DatabaseDialect dialect = getDialect(mcDatabase.getDbType());
        Version version = dialect.getVersion(connection);
        closeConnection(connection);
        return version;
    }

    @Override
    public LogConfig getOracleLogConfig(Long dbId) throws SQLException {
        McDatabase mcDatabase = mcDatabaseMapper.selectMcDatabaseById(dbId);
        Connection connection = getConnection(mcDatabase);
        if (!mcDatabase.getDbType().equalsIgnoreCase("oracle")) return null;
        OracleDatabaseDialect dialect = (OracleDatabaseDialect) getDialect(mcDatabase.getDbType());
        LogConfig logConfig = dialect.getLogConfig(connection);
        closeConnection(connection);
        return logConfig;
    }

    public String getDatabaseConfig(Long dbId) {
        return "";
    }

    private DatabaseDialect getDialect(String dbType) {
        DatabaseDialect dialect = null;
        if (dbType.equalsIgnoreCase("oracle")) {
            dialect = new OracleDatabaseDialect();
        } else if (dbType.equalsIgnoreCase("sqlserver")) {
            dialect = new MsSqlDatabaseDialect();
        } else if (dbType.equalsIgnoreCase("mysql")) {
            dialect = new MySqlDatabaseDialect();
        }
        return dialect;
    }

    private Connection getConnection(McDatabase mcDatabase) throws SQLException {
        ConnectionManager manager = ConnectionManager.getInstance();
        return manager.getConnection(mcDatabase.getJdbcUrl(), mcDatabase.getUsername(), mcDatabase.getPassword());
    }

    private void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}