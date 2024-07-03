package com.ruoyi.project.dbz.api.meta;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GenericTableStructureExtractor implements TableStructureExtract {

  private final Connection connection;

  public GenericTableStructureExtractor(Connection connection) {
    this.connection = connection;
  }
  @Override
  public List<Table> getTableList(String catalog, String schemaPattern, String tableNamePattern, String[] types) {
    List<Table> tableList = new ArrayList<>();
    try {
      DatabaseMetaData metaData = connection.getMetaData();

      ResultSet tables = metaData.getTables(catalog, schemaPattern, tableNamePattern, types);
      while (tables.next()) {
        Table table = new Table();
        table.setCatalog(tables.getString("TABLE_CAT"));
        table.setSchema(tables.getString("TABLE_SCHEM"));
        table.setName(tables.getString("TABLE_NAME"));
        table.setType(tables.getString("TABLE_TYPE"));
        table.setRemarks(tables.getString("REMARKS"));
        tableList.add(table);
      }
    } catch (SQLException e) {
      throw new RuntimeException(e);
    }
    return tableList;
  }

  @Override
  public List<Column> getColumnList(String catalog, String schemaPattern, String tableName) {
    if (tableName == null || tableName.isEmpty()) {
      return null;
    }
    List<Column> columnList = new ArrayList<>();
    try {
      DatabaseMetaData metaData = connection.getMetaData();
      ResultSet columns = metaData.getColumns(catalog, schemaPattern, tableName, null);

      while (columns.next()) {
        Column column = new Column();
        column.setColumnName(columns.getString("COLUMN_NAME"));
        column.setDataType(columns.getString("TYPE_NAME"));
        column.setColumnSize(columns.getInt("COLUMN_SIZE"));
        column.setDecimalDigits(columns.getInt("DECIMAL_DIGITS"));
        column.setNumPrecRadix(columns.getInt("NUM_PREC_RADIX"));
        column.setNullable(columns.getInt("NULLABLE"));
        column.setRemarks(columns.getString("REMARKS"));
        column.setColumnDef(columns.getString("COLUMN_DEF"));
        column.setCharOctetLength(columns.getInt("CHAR_OCTET_LENGTH"));
        column.setOrdinalPosition(columns.getInt("ORDINAL_POSITION"));
        column.setIsNullable(columns.getString("IS_NULLABLE"));
        column.setIsAutoincrement(columns.getString("IS_AUTOINCREMENT"));
        column.setIsGeneratedColumn(columns.getString("IS_GENERATEDCOLUMN"));

        columnList.add(column);
      }
    } catch (SQLException e) {
      throw new RuntimeException(e);
    }
    return columnList;
  }

  public static void main(String[] args) throws SQLException {
    Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/test", "root", "123456");
    GenericTableStructureExtractor extractor = new GenericTableStructureExtractor(connection);
    List<Table> tables = extractor.getTableList("test", null, null, new String[]{"TABLE"});
    System.out.println(tables);
    List<Column> columns = extractor.getColumnList("ry-vue", null, "dbz_connectors");
    System.out.println(columns);
  }
}
