package com.ruoyi.project.dbz.service.impl;

import com.ruoyi.project.dbz.domain.DbzConfig;
import com.ruoyi.project.dbz.domain.DbzStatusBO;
import com.ruoyi.project.dbz.domain.Status;
import com.ruoyi.project.dbz.domain.Task;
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

  @Override
  public DbzStatusBO getStatus(String name) {
    Status connectorStatus = kafkaConnectService.getConnectorStatus(name);
    DbzStatusBO dbzStatus = new DbzStatusBO();
    int totalNum = 0;
    int runningNum = 0;
    int failedNum = 0;
    int pausedNum = 0;
    for (Task task : connectorStatus.getTasks()) {
      totalNum = totalNum + 1;
      if ("RUNNING".equalsIgnoreCase(task.getState())) {
        runningNum = runningNum + 1;
      } else if ("FAILED".equalsIgnoreCase(task.getState())) {
        failedNum = failedNum + 1;
      } else if ("PAUSED".equalsIgnoreCase(task.getState())) {
        pausedNum = pausedNum + 1;
      }
    }
    dbzStatus.setTasks(connectorStatus.getTasks());
    dbzStatus.setTotalNum(totalNum);
    dbzStatus.setRunningNum(runningNum);
    dbzStatus.setFailedNum(failedNum);
    dbzStatus.setPausedNum(pausedNum);
    return dbzStatus;
  }
}
