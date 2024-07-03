package com.ruoyi.project.dbz.api.meta;

import java.util.List;

/**
 * 表结构提取器
 * https://chatgpt.com/c/b925156b-afa9-46f8-bc0a-2a4aa1457ca9
 * https://chatgpt.com/c/6b8c5fc3-1098-48bb-9b55-3b52d2ea327a
 * https://chatgpt.com/c/2eb16a44-2d67-4fd0-ad5c-d45a45bc7311
 */
public interface TableStructureExtract {
  List<Table> getTableList(String catalog, String schemaPattern, String tableNamePattern, String[] types);

  List<Column> getColumnList(String catalog, String schemaPattern, String tableName);
}