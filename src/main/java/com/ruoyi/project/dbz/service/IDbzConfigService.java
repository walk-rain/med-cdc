package com.ruoyi.project.dbz.service;

import com.ruoyi.project.dbz.domain.DbzConfig;
import com.ruoyi.project.dbz.domain.DbzStatusBO;

public interface IDbzConfigService {

  public DbzConfig getInfo(String name);

  public DbzStatusBO getStatus(String name);
}
