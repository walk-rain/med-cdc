package com.ruoyi.project.dbz.service;

import com.ruoyi.project.dbz.api.ConsumerOffset;
import com.ruoyi.project.dbz.api.KafkaTopicRecord;
import com.ruoyi.project.dbz.domain.DbzConfig;
import com.ruoyi.project.dbz.domain.DbzResponse;
import com.ruoyi.project.dbz.domain.DbzStatusBO;
import com.ruoyi.project.dbz.domain.SinkOffset;

import java.util.List;

public interface IDbzConfigService {

  public DbzConfig getInfo(Long connectorId);

  public DbzStatusBO getStatus(Long connectorId);

  public DbzResponse restartWorker(Long connectorId, int taskId);

  public DbzResponse start(Long connectorId);

  public DbzResponse stop(Long connectorId);

  public DbzResponse restart(Long connectorId);

  public DbzResponse delete(Long connectorId);

  public DbzResponse updateConfig(Long connectorId, String configJson);

  public DbzResponse createConfig(Long clusterId, String configJson);

  public String getLastConnectOffset(Long clusterId, String key);

  public List<KafkaTopicRecord> getLastTopicRecords(Long clusterId, String regex);

  public List<ConsumerOffset> getConsumerOffsets(Long clusterId, String connectorName, String topic);

  public boolean resetConsumerOffsets(Long clusterId, String groupId, String topic);

  public List<SinkOffset> getSinkOffsets(Long clusterId, String connector);

  public boolean alterSinkOffsets(Long clusterId, String connector, List<SinkOffset> offsets);

  public boolean resetSourceOffset(Long clusterId, String key);

  public void updateConnectOffset(Long clusterId);

  public void updateConsumerOffsets(Long clusterId);
}
