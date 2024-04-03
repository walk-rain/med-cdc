package com.ruoyi.project.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionManager {

  public static Connection getConnection(DatabaseConfig config) {
    try {
      Class.forName(config.getDriverClassName());
      return DriverManager.getConnection(config.getJdbcUrl(), config.getUsername(), config.getPassword());
    } catch (ClassNotFoundException | SQLException e) {
//      throw new RuntimeException("Error creating database connection", e);
      e.printStackTrace();
      return null;
    }
  }

  public static Connection getConnection(DatabaseConfig config, int timeoutInSeconds ) {
    try {
      Class.forName(config.getDriverClassName());
      DriverManager.setLoginTimeout(timeoutInSeconds);
      return DriverManager.getConnection(config.getJdbcUrl(), config.getUsername(), config.getPassword());
    } catch (ClassNotFoundException | SQLException e) {
//      throw new RuntimeException("Error creating database connection", e);
      e.printStackTrace();
      return null;
    }
  }

  public static void releaseConnection(Connection connection) {
    if (connection != null) {
      try {
        connection.close();
      } catch (SQLException e) {
        e.printStackTrace();
      }
    }
  }
}
