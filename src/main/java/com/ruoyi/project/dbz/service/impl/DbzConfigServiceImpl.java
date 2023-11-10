package com.ruoyi.project.dbz.service.impl;

import com.ruoyi.project.dbz.domain.*;
import com.ruoyi.project.dbz.mapper.DbzClusterMapper;
import com.ruoyi.project.dbz.service.IDbzConfigService;
import com.ruoyi.project.dbz.service.IDbzConnectorsService;
import com.ruoyi.project.dbz.service.KafkaConnectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DbzConfigServiceImpl implements IDbzConfigService {

  @Autowired
  private IDbzConnectorsService dbzConnectorsService;

  @Autowired
  private DbzClusterMapper dbzClusterMapper;
  @Override
  public DbzConfig getInfo(Long connectorId) {
    DbzConnectors connector = dbzConnectorsService.selectDbzConnectorsById(connectorId);
    Long clusterId = connector.getClusterId();
    DbzCluster dbzCluster = dbzClusterMapper.selectDbzClusterById(clusterId);
    String resourceUrl = "http://" + dbzCluster.getConnectServers() + "/connectors";
    return KafkaConnectService.getConnectorInfo(resourceUrl, connector.getName());
  }

  @Override
  public DbzStatusBO getStatus(Long connectorId) {
    DbzConnectors connector = dbzConnectorsService.selectDbzConnectorsById(connectorId);
    Long clusterId = connector.getClusterId();
    DbzCluster dbzCluster = dbzClusterMapper.selectDbzClusterById(clusterId);
    String resourceUrl = "http://" + dbzCluster.getConnectServers() + "/connectors";
    Status connectorStatus = KafkaConnectService.getConnectorStatus(resourceUrl, connector.getName());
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
    dbzStatus.setConnector(connectorStatus.getConnector());
    dbzStatus.setTasks(connectorStatus.getTasks());
    dbzStatus.setTotalNum(totalNum);
    dbzStatus.setRunningNum(runningNum);
    dbzStatus.setFailedNum(failedNum);
    dbzStatus.setPausedNum(pausedNum);
    return dbzStatus;
  }

  @Override
  public DbzResponse restartTask(Long connectorId, int taskId) {
    DbzConnectors connector = dbzConnectorsService.selectDbzConnectorsById(connectorId);
    if (connector == null) return null;
    Long clusterId = connector.getClusterId();
    DbzCluster dbzCluster = dbzClusterMapper.selectDbzClusterById(clusterId);
    if (dbzCluster == null) return null;
    String resourceUrl = "http://" + dbzCluster.getConnectServers() + "/connectors";
    return KafkaConnectService.restartTask(resourceUrl, connector.getName(), taskId);
  }
}
