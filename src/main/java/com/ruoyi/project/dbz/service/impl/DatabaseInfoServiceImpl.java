package com.ruoyi.project.dbz.service.impl;

import com.ruoyi.project.dbz.domain.McDatabase;
import com.ruoyi.project.dbz.mapper.McDatabaseMapper;
import com.ruoyi.project.dbz.service.IDatabaseInfoService;
import com.ruoyi.project.dbz.v1.*;
import com.ruoyi.project.dbz.v1.oracle.DbaFile;
import com.ruoyi.project.dbz.v1.oracle.LogConfig;
import com.ruoyi.project.dbz.v1.oracle.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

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

    @Override
    public List<User> getOracleUserList(Long dbId, int pageNum, int pageSize) throws SQLException {
        McDatabase mcDatabase = mcDatabaseMapper.selectMcDatabaseById(dbId);
        Connection connection = getConnection(mcDatabase);
        if (!mcDatabase.getDbType().equalsIgnoreCase("oracle")) return null;
        OracleDatabaseDialect dialect = (OracleDatabaseDialect) getDialect(mcDatabase.getDbType());
        List<User> userList = dialect.getUserList(connection, pageNum, pageSize);
        closeConnection(connection);
        return userList;
    }

    @Override
    public int getOracleUserCount(Long dbId) throws SQLException {
        McDatabase mcDatabase = mcDatabaseMapper.selectMcDatabaseById(dbId);
        Connection connection = getConnection(mcDatabase);
        if (!mcDatabase.getDbType().equalsIgnoreCase("oracle")) return 0;
        OracleDatabaseDialect dialect = (OracleDatabaseDialect) getDialect(mcDatabase.getDbType());
        int count = dialect.getUserCount(connection);
        closeConnection(connection);
        return count;
    }

    @Override
    public List<DbaFile> getOracleDbaFileList(Long dbId, int pageNum, int pageSize) throws SQLException {
        McDatabase mcDatabase = mcDatabaseMapper.selectMcDatabaseById(dbId);
        Connection connection = getConnection(mcDatabase);
        if (!mcDatabase.getDbType().equalsIgnoreCase("oracle")) return null;
        OracleDatabaseDialect dialect = (OracleDatabaseDialect) getDialect(mcDatabase.getDbType());
        List<DbaFile> dbaFiles = dialect.getDbaFileList(connection, pageNum, pageSize);
        closeConnection(connection);
        return dbaFiles;
    }

    @Override
    public int getOracleDbaFileCount(Long dbId) throws SQLException {
        McDatabase mcDatabase = mcDatabaseMapper.selectMcDatabaseById(dbId);
        Connection connection = getConnection(mcDatabase);
        if (!mcDatabase.getDbType().equalsIgnoreCase("oracle")) return 0;
        OracleDatabaseDialect dialect = (OracleDatabaseDialect) getDialect(mcDatabase.getDbType());
        int count = dialect.getDbaFileCount(connection);
        closeConnection(connection);
        return count;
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