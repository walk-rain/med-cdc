package com.ruoyi.project.dbz.v1;

import java.sql.Connection;

public interface ConnectionProvider {
    Connection getConnection();
}
