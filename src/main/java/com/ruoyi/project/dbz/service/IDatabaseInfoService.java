package com.ruoyi.project.dbz.service;

import com.ruoyi.project.dbz.v1.Version;
import com.ruoyi.project.dbz.v1.oracle.LogConfig;

import java.sql.SQLException;

public interface IDatabaseInfoService {
    public Version getVersion(Long dbId) throws SQLException;

    public LogConfig getOracleLogConfig(Long dbId) throws SQLException;
}