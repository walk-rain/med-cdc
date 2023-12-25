package com.ruoyi.project.dbz.v1;

import java.sql.Connection;
import java.util.List;

public interface DatabaseDialect {
    List<String> getDatabaseList(Connection conn);
    List<String> getTableList(Connection conn, String database);
    Version getVersion(Connection conn);
}