package com.ruoyi.project.dbz.api;

import java.sql.*;

public class MySQLTableStructure {

  private static final String JDBC_URL = "jdbc:mysql://localhost:3306/test";
  private static final String JDBC_USER = "root";
  private static final String JDBC_PASSWORD = "123456";

  public static void main(String[] args) {
    String tableName = "checkpoint";
    getTableStructure(tableName);

    try {
      String createTableStatement = getCreateTableStatement(tableName);
      System.out.println(createTableStatement);
    } catch (SQLException e) {
      e.printStackTrace();
    }

    try {
      Connection connection = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD);
      extractTableStructure(connection, tableName);
    } catch (SQLException e) {
      e.printStackTrace();
    }

  }

  public static void getTableStructure(String tableName) {
    Connection connection = null;
    PreparedStatement preparedStatement = null;
    ResultSet resultSet = null;

    try {
      // 连接到MySQL数据库
      connection = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD);

      // 查询表结构
      String query = "SELECT COLUMN_NAME, DATA_TYPE, IS_NULLABLE, COLUMN_KEY, COLUMN_DEFAULT, EXTRA " +
          "FROM information_schema.COLUMNS " +
          "WHERE TABLE_SCHEMA = ? AND TABLE_NAME = ?";

      preparedStatement = connection.prepareStatement(query);
      preparedStatement.setString(1, "test"); // 数据库名称
      preparedStatement.setString(2, tableName); // 表名称

      resultSet = preparedStatement.executeQuery();

      // 打印表结构信息
      System.out.println("Table: " + tableName);
      System.out.println("--------------------------------------------------");
      System.out.println("COLUMN_NAME | DATA_TYPE | IS_NULLABLE | COLUMN_KEY | COLUMN_DEFAULT | EXTRA");
      System.out.println("--------------------------------------------------");

      while (resultSet.next()) {
        String columnName = resultSet.getString("COLUMN_NAME");
        String dataType = resultSet.getString("DATA_TYPE");
        String isNullable = resultSet.getString("IS_NULLABLE");
        String columnKey = resultSet.getString("COLUMN_KEY");
        String columnDefault = resultSet.getString("COLUMN_DEFAULT");
        String extra = resultSet.getString("EXTRA");

        System.out.println(columnName + " | " + dataType + " | " + isNullable + " | " + columnKey + " | " + columnDefault + " | " + extra);
      }
    } catch (SQLException e) {
      e.printStackTrace();
    } finally {
      try {
        if (resultSet != null) resultSet.close();
        if (preparedStatement != null) preparedStatement.close();
        if (connection != null) connection.close();
      } catch (SQLException e) {
        e.printStackTrace();
      }
    }
  }

  public static String getCreateTableStatement(String tableName) throws SQLException {
    Connection connection = null;
    Statement statement = null;
    ResultSet resultSet = null;

    try {
      // 连接到MySQL数据库
      connection = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD);

      // 查询建表语句
      String query = "SHOW CREATE TABLE " + tableName;
      statement = connection.createStatement();
      resultSet = statement.executeQuery(query);

      // 提取建表语句
      if (resultSet.next()) {
        return resultSet.getString("Create Table");
      } else {
        throw new SQLException("Table " + tableName + " does not exist.");
      }
    } finally {
      // 关闭资源
      if (resultSet != null) resultSet.close();
      if (statement != null) statement.close();
      if (connection != null) connection.close();
    }
  }

  public static void extractTableStructure(Connection connection, String tableName) throws SQLException {
    DatabaseMetaData metaData = connection.getMetaData();

    // 获取列信息
    ResultSet columns = metaData.getColumns(null, null, tableName, null);
    while (columns.next()) {
      String columnName = columns.getString("COLUMN_NAME");
      String dataType = columns.getString("TYPE_NAME");
      int columnSize = columns.getInt("COLUMN_SIZE");
      boolean isNullable = columns.getInt("NULLABLE") == DatabaseMetaData.columnNullable;
      String remarks = columns.getString("REMARKS");

      System.out.printf("Column: %s, Data Type: %s, Size: %d, Nullable: %b%n",
          columnName, dataType, columnSize, isNullable);
    }

    // 获取主键信息
    ResultSet primaryKeys = metaData.getPrimaryKeys(null, null, tableName);
    while (primaryKeys.next()) {
      String pkColumnName = primaryKeys.getString("COLUMN_NAME");
      System.out.printf("Primary Key: %s%n", pkColumnName);
    }
  }
}

