package com.ruoyi.project.dbz.v1;

import java.sql.Connection;
import java.util.List;

public class GeneralDatabaseDialect implements DatabaseDialect, ConnectionProvider{
    @Override
    public Connection getConnection() {
        return null;
    }

    @Override
    public List<String> getDatabaseList(Connection conn) {
        return null;
    }

    @Override
    public List<String> getTableList(Connection conn, String database) {
        return null;
    }

    @Override
    public Version getVersion(Connection conn) {
        return null;
    }
}
