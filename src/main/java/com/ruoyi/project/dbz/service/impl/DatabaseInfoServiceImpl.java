package com.ruoyi.project.dbz.service.impl;

import com.ruoyi.project.dbz.domain.McDatabase;
import com.ruoyi.project.dbz.mapper.McDatabaseMapper;
import com.ruoyi.project.dbz.service.IDatabaseInfoService;
import com.ruoyi.project.dbz.v1.*;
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
        ConnectionManager manager = ConnectionManager.getInstance();
        Connection connection = manager.getConnection(mcDatabase.getJdbcUrl(), mcDatabase.getUsername(), mcDatabase.getPassword());
        DatabaseDialect dialect = null;
        if (mcDatabase.getDbType().equalsIgnoreCase("oracle")) {
            dialect = new OracleDatabaseDialect();
        } else if (mcDatabase.getDbType().equalsIgnoreCase("sqlserver")) {
            dialect = new MsSqlDatabaseDialect();
        } else if (mcDatabase.getDbType().equalsIgnoreCase("mysql")) {
            dialect = new MySqlDatabaseDialect();
        }
        Version version = dialect.getVersion(connection);
        manager.closeConnection(connection);
        return version;
    }
}