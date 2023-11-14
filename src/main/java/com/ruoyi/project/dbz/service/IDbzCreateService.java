package com.ruoyi.project.dbz.service;

import com.ruoyi.project.dbz.domain.DbTables;
import com.ruoyi.project.dbz.domain.DbzCreateRequest;
import com.ruoyi.project.dbz.domain.DbzCreateResponse;

import java.util.List;

public interface IDbzCreateService {
    public List<DbTables> listAllTables(Long DbId);
    public DbzCreateResponse listProperties(DbzCreateRequest request);
}
