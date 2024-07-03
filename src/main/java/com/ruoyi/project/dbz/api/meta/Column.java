package com.ruoyi.project.dbz.api.meta;

public class Column {
  // 列名称
  private String columnName;
  // 数据源依赖的类型名称，例如“VARCHAR”
  private String dataType;
  // 列的大小
  private int columnSize;
  // 小数部分的位数
  private int decimalDigits;
  // 基数（通常为10或2）
  private int numPrecRadix;
  // 是否允许使用 NULL
  private int nullable;
  // 描述列的注释（可能为空）
  private String remarks;
  // 默认值（可能为空）
  private String columnDef;
  // 对于字符类型，最大字节数
  private int charOctetLength;
  // 表中列的索引（从1开始）
  private int ordinalPosition;
  // 是否允许 NULL（“YES”或“NO”）
  private String isNullable;
  // 是否自动递增（“YES”或“NO”）
  private String isAutoincrement;
  // 是否是生成列（“YES”或“NO”）
  private String isGeneratedColumn;

  public String getColumnName() {
    return columnName;
  }

  public void setColumnName(String columnName) {
    this.columnName = columnName;
  }

  public String getDataType() {
    return dataType;
  }

  public void setDataType(String dataType) {
    this.dataType = dataType;
  }

  public int getColumnSize() {
    return columnSize;
  }

  public void setColumnSize(int columnSize) {
    this.columnSize = columnSize;
  }

  public int getDecimalDigits() {
    return decimalDigits;
  }

  public void setDecimalDigits(int decimalDigits) {
    this.decimalDigits = decimalDigits;
  }

  public int getNumPrecRadix() {
    return numPrecRadix;
  }

  public void setNumPrecRadix(int numPrecRadix) {
    this.numPrecRadix = numPrecRadix;
  }

  public int getNullable() {
    return nullable;
  }

  public void setNullable(int nullable) {
    this.nullable = nullable;
  }

  public String getRemarks() {
    return remarks;
  }

  public void setRemarks(String remarks) {
    this.remarks = remarks;
  }

  public String getColumnDef() {
    return columnDef;
  }

  public void setColumnDef(String columnDef) {
    this.columnDef = columnDef;
  }

  public int getCharOctetLength() {
    return charOctetLength;
  }

  public void setCharOctetLength(int charOctetLength) {
    this.charOctetLength = charOctetLength;
  }

  public int getOrdinalPosition() {
    return ordinalPosition;
  }

  public void setOrdinalPosition(int ordinalPosition) {
    this.ordinalPosition = ordinalPosition;
  }

  public String getIsNullable() {
    return isNullable;
  }

  public void setIsNullable(String isNullable) {
    this.isNullable = isNullable;
  }

  public String getIsAutoincrement() {
    return isAutoincrement;
  }

  public void setIsAutoincrement(String isAutoincrement) {
    this.isAutoincrement = isAutoincrement;
  }

  public String getIsGeneratedColumn() {
    return isGeneratedColumn;
  }

  public void setIsGeneratedColumn(String isGeneratedColumn) {
    this.isGeneratedColumn = isGeneratedColumn;
  }

  @Override
  public String toString() {
    return "Column{" +
        "columnName='" + columnName + '\'' +
        ", dataType='" + dataType + '\'' +
        ", columnSize=" + columnSize +
        ", decimalDigits=" + decimalDigits +
        ", numPrecRadix=" + numPrecRadix +
        ", nullable=" + nullable +
        ", remarks='" + remarks + '\'' +
        ", columnDef='" + columnDef + '\'' +
        ", charOctetLength=" + charOctetLength +
        ", ordinalPosition=" + ordinalPosition +
        ", isNullable='" + isNullable + '\'' +
        ", isAutoincrement='" + isAutoincrement + '\'' +
        ", isGeneratedColumn='" + isGeneratedColumn + '\'' +
        '}';
  }
}
