package com.ruoyi.project.dbz.service.impl;

import com.ruoyi.project.dbz.domain.DbzConfig;
import com.ruoyi.project.dbz.service.IDbzConfigService;
import com.ruoyi.project.dbz.service.KafkaConnectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DbzConfigServiceImpl implements IDbzConfigService {

  @Autowired
  KafkaConnectService kafkaConnectService;

  @Override
  public DbzConfig getInfo(String name) {
    return kafkaConnectService.getConnectorInfo(name);
  }
}
