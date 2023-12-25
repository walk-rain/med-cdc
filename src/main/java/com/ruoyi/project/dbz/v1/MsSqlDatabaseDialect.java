package com.ruoyi.project.dbz.v1;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MsSqlDatabaseDialect extends GeneralDatabaseDialect {
    protected final Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public List<String> getDatabaseList(Connection conn) {
        List<String> list = new ArrayList<>();
        if (conn != null) {
            String sql = "SELECT name FROM sys.databases WHERE database_id > 4";
            try (PreparedStatement stmt = conn.prepareStatement(sql);
                 ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    list.add(rs.getString(1));
                }
            } catch (SQLException e) {
                logger.error("Error retrieving database list", e);
            }
        }
        return list;
    }

    @Override
    public List<String> getTableList(Connection conn, String database) {
        List<String> list = new ArrayList<>();
        if (conn != null && !database.isEmpty()) {
            String sql = "SELECT table_name FROM " + database + ".information_schema.tables WHERE table_type = 'BASE TABLE'";
            try (PreparedStatement stmt = conn.prepareStatement(sql);
                 ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    list.add(rs.getString(1));
                }
            } catch (SQLException e) {
                logger.error("Error retrieving table list for database: " + database, e);
            }
        }
        return list;
    }

    @Override
    public Version getVersion(Connection conn) {
        return null;
    }
}
