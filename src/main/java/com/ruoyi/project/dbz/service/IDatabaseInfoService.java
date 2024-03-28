package com.ruoyi.project.dbz.service;

import com.ruoyi.project.dbz.v1.Version;
import com.ruoyi.project.dbz.v1.oracle.DbaFile;
import com.ruoyi.project.dbz.v1.oracle.LogConfig;
import com.ruoyi.project.dbz.v1.oracle.User;

import java.sql.SQLException;
import java.util.List;

public interface IDatabaseInfoService {
    public Version getVersion(Long dbId) throws SQLException;

    public LogConfig getOracleLogConfig(Long dbId) throws SQLException;

    public List<User> getOracleUserList(Long dbId, int pageNum, int pageSize) throws SQLException;

    public int getOracleUserCount(Long dbId) throws SQLException ;

    public List<DbaFile> getOracleDbaFileList(Long dbId, int pageNum, int pageSize) throws SQLException;

    public int getOracleDbaFileCount(Long dbId) throws SQLException ;
}