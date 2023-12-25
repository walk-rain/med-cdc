package com.ruoyi.project.dbz.service;

import com.ruoyi.project.dbz.v1.Version;

import java.sql.SQLException;

public interface IDatabaseInfoService {
    public Version getVersion(Long dbId) throws SQLException;
}