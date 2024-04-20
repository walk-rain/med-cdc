package com.ruoyi.project.dbz.service.impl;

import com.ruoyi.project.dbz.api.ConsumerOffset;
import com.ruoyi.project.dbz.api.KafkaAPI;
import com.ruoyi.project.dbz.api.KafkaTopicRecord;
import com.ruoyi.project.dbz.domain.*;
import com.ruoyi.project.dbz.mapper.DbzClusterMapper;
import com.ruoyi.project.dbz.service.IDbzConfigService;
import com.ruoyi.project.dbz.service.IDbzConnectOffsetsService;
import com.ruoyi.project.dbz.service.IDbzConnectorsService;
import com.ruoyi.project.dbz.service.KafkaConnectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DbzConfigServiceImpl implements IDbzConfigService {

  @Autowired
  private IDbzConnectorsService dbzConnectorsService;

  @Autowired
  private DbzClusterMapper dbzClusterMapper;

  @Autowired
  private IDbzConnectOffsetsService dbzConnectOffsetsService;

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
    if (connectorStatus == null) {
      return null;
    }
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
  public DbzResponse restartWorker(Long connectorId, int taskId) {
    DbzConnectors connector = dbzConnectorsService.selectDbzConnectorsById(connectorId);
    if (connector == null) return null;
    Long clusterId = connector.getClusterId();
    DbzCluster dbzCluster = dbzClusterMapper.selectDbzClusterById(clusterId);
    if (dbzCluster == null) return null;
    String resourceUrl = "http://" + dbzCluster.getConnectServers() + "/connectors";
    return KafkaConnectService.restartWorker(resourceUrl, connector.getName(), taskId);
  }

  @Override
  public DbzResponse start(Long connectorId) {
    DbzConnectors connector = dbzConnectorsService.selectDbzConnectorsById(connectorId);
    if (connector == null) return null;
    Long clusterId = connector.getClusterId();
    DbzCluster dbzCluster = dbzClusterMapper.selectDbzClusterById(clusterId);
    if (dbzCluster == null) return null;
    String resourceUrl = "http://" + dbzCluster.getConnectServers() + "/connectors";
    return KafkaConnectService.start(resourceUrl, connector.getName());
  }

  @Override
  public DbzResponse stop(Long connectorId) {
    DbzConnectors connector = dbzConnectorsService.selectDbzConnectorsById(connectorId);
    if (connector == null) return null;
    Long clusterId = connector.getClusterId();
    DbzCluster dbzCluster = dbzClusterMapper.selectDbzClusterById(clusterId);
    if (dbzCluster == null) return null;
    String resourceUrl = "http://" + dbzCluster.getConnectServers() + "/connectors";
    return KafkaConnectService.stop(resourceUrl, connector.getName());
  }

  @Override
  public DbzResponse restart(Long connectorId) {
    DbzConnectors connector = dbzConnectorsService.selectDbzConnectorsById(connectorId);
    if (connector == null) return null;
    Long clusterId = connector.getClusterId();
    DbzCluster dbzCluster = dbzClusterMapper.selectDbzClusterById(clusterId);
    if (dbzCluster == null) return null;
    String resourceUrl = "http://" + dbzCluster.getConnectServers() + "/connectors";
    return KafkaConnectService.restart(resourceUrl, connector.getName());
  }

  @Override
  public DbzResponse delete(Long connectorId) {
    DbzConnectors connector = dbzConnectorsService.selectDbzConnectorsById(connectorId);
    if (connector == null) return null;
    Long clusterId = connector.getClusterId();
    DbzCluster dbzCluster = dbzClusterMapper.selectDbzClusterById(clusterId);
    if (dbzCluster == null) return null;
    String resourceUrl = "http://" + dbzCluster.getConnectServers() + "/connectors";
    return KafkaConnectService.delete(resourceUrl, connector.getName());
  }

  @Override
  public DbzResponse updateConfig(Long connectorId, String configJson) {
    DbzConnectors connector = dbzConnectorsService.selectDbzConnectorsById(connectorId);
    if (connector == null) return null;
    Long clusterId = connector.getClusterId();
    DbzCluster dbzCluster = dbzClusterMapper.selectDbzClusterById(clusterId);
    if (dbzCluster == null) return null;
    String resourceUrl = "http://" + dbzCluster.getConnectServers() + "/connectors";
    return KafkaConnectService.updateConfig(resourceUrl, connector.getName(), configJson);
  }

  @Override
  public DbzResponse createConfig(Long clusterId, String configJson) {
    DbzCluster dbzCluster = dbzClusterMapper.selectDbzClusterById(clusterId);
    if (dbzCluster == null) return null;
    String resourceUrl = "http://" + dbzCluster.getConnectServers() + "/connectors";
    return KafkaConnectService.createConfig(resourceUrl, configJson);
  }

  @Override
  public String getLastConnectOffset(Long clusterId, String key) {
    DbzCluster dbzCluster = dbzClusterMapper.selectDbzClusterById(clusterId);
    if (dbzCluster == null) return null;
    KafkaAPI api = new KafkaAPI(dbzCluster.getBootstrapServers());
//    KafkaTopicRecord record = api.getLastConnectOffsetByKey(key);
    api.processConnectOffsets(record -> {
      DbzConnectOffsets offset = new DbzConnectOffsets();
      offset.setTopic(record.topic());
      offset.setKey(record.key());
      offset.setValue(record.value());
      offset.setPartition(record.partition());
      offset.setOffset(record.offset());
      offset.setTimestamp(record.timestamp());
      System.out.println("获取到了数据：" + offset);
      dbzConnectOffsetsService.upsertDbzConnectOffsetsByKey(offset);
    }, 100);

    DbzConnectOffsets dbzConnectOffsets = dbzConnectOffsetsService.selectDbzConnectOffsetsByKey(clusterId, key);
    String result = "";
    if (dbzConnectOffsets != null) {
      result = "partition=" + dbzConnectOffsets.getPartition() + " offset=" + dbzConnectOffsets.getOffset() +
          " key=" + dbzConnectOffsets.getKey() + " value=" + dbzConnectOffsets.getValue() +
          " timestamp=" + dbzConnectOffsets.getTimestamp();
    }
    return result;
  }

  @Override
  public List<KafkaTopicRecord> getLastTopicRecords(Long clusterId, String regex) {
    DbzCluster dbzCluster = dbzClusterMapper.selectDbzClusterById(clusterId);
    if (dbzCluster == null) return null;
    KafkaAPI api = new KafkaAPI(dbzCluster.getBootstrapServers());
    return api.readLatestMessagesByRegex(regex);
  }

  @Override
  public List<ConsumerOffset> getConsumerOffsets(Long clusterId, String connectorName) {
    DbzCluster dbzCluster = dbzClusterMapper.selectDbzClusterById(clusterId);
    if (dbzCluster == null) return null;
    KafkaAPI api = new KafkaAPI(dbzCluster.getBootstrapServers());
    return new ArrayList<>(api.receiveConsumerOffsets(connectorName).values());
  }
}
