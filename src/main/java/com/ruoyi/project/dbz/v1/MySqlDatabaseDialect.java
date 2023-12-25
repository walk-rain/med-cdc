package com.ruoyi.project.dbz.v1;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MySqlDatabaseDialect extends GeneralDatabaseDialect {
    protected final Logger logger = LoggerFactory.getLogger(this.getClass());
    @Override
    public List<String> getDatabaseList(Connection conn) {
        List<String> list = new ArrayList<>();
        if (conn != null) {
            String sql = "show databases";
            try(PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    list.add(rs.getString(1));
                }
            } catch (SQLException e) {
                logger.error("Error message", e);
            }
        }
        return list;
    }

    @Override
    public List<String> getTableList(Connection conn, String database) {
        List<String> list = new ArrayList<>();
        if ((conn != null) && (!database.isEmpty())) {
            ResultSet rs = null;
            Statement stmt = null;
            try {
                stmt = conn.createStatement();
                stmt.execute("use `" + database + "`");
                rs = stmt.executeQuery("show tables");
                while (rs.next()) {
                    list.add(rs.getString(1));
                }
            } catch (SQLException e) {
                logger.error("Error message", e);
            } finally {
                if (rs != null) {
                    try {
                        rs.close();
                    } catch (SQLException e) {
                        logger.error("Error message", e);
                    }
                }
                if (stmt!= null) {
                    try {
                        stmt.close();
                    } catch (SQLException e) {
                        logger.error("Error message", e);
                    }
                }
            }
        }
        return list;
    }

    @Override
    public Version getVersion(Connection conn) {
        return null;
    }

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try(Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/test?useUnicode=true&characterEncoding=gbk",
                    "root", "123456")) {
                MySqlDatabaseDialect dialect = new MySqlDatabaseDialect();
                System.out.println(dialect.getTableList(conn, "ry-vue"));
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}