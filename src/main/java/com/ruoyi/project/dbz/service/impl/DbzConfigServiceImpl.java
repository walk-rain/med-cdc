package com.ruoyi.project.dbz.service.impl;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.project.dbz.api.ConsumerOffset;
import com.ruoyi.project.dbz.api.KafkaAPI;
import com.ruoyi.project.dbz.api.KafkaConnectAPI;
import com.ruoyi.project.dbz.api.KafkaTopicRecord;
import com.ruoyi.project.dbz.common.TimeUtil;
import com.ruoyi.project.dbz.domain.*;
import com.ruoyi.project.dbz.service.*;
import org.apache.kafka.common.TopicPartition;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@Service
public class DbzConfigServiceImpl implements IDbzConfigService {

  private static final Logger log = LoggerFactory.getLogger(DbzConfigServiceImpl.class);

  @Autowired
  private IDbzConnectorsService dbzConnectorsService;

  @Autowired
  private IDbzClusterService dbzClusterService;

  @Autowired
  private IDbzConnectOffsetsService dbzConnectOffsetsService;

  @Autowired
  private IDbzConsumerOffsetsService dbzConsumerOffsetsService;

  @Autowired
  IDbzTopicPartitionsService dbzTopicPartitionsService;

  @Override
  public DbzConfig getInfo(Long connectorId) {
    DbzConnectors connector = getConnectorById(connectorId);
    return connector != null ? KafkaConnectService.getConnectorInfo(getResourceUrl(connector), connector.getName()) : null;
  }

  @Override
  public DbzStatusBO getStatus(Long connectorId) {
    DbzConnectors connector = getConnectorById(connectorId);
    Status connectorStatus = connector != null ? KafkaConnectService.getConnectorStatus(getResourceUrl(connector), connector.getName()) : null;
    return connectorStatus != null ? mapStatus(connectorStatus) : null;
  }

  private DbzStatusBO mapStatus(Status connectorStatus) {
    DbzStatusBO dbzStatus = new DbzStatusBO();
    int totalNum = connectorStatus.getTasks().size();
    int runningNum = 0;
    int failedNum = 0;
    int pausedNum = 0;
    for (Task task : connectorStatus.getTasks()) {
      switch (task.getState().toUpperCase()) {
        case "RUNNING":
          runningNum++;
          break;
        case "FAILED":
          failedNum++;
          break;
        case "PAUSED":
          pausedNum++;
          break;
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
    DbzConnectors connector = getConnectorById(connectorId);
    return connector != null ? KafkaConnectService.restartWorker(getResourceUrl(connector), connector.getName(), taskId) : null;
  }

  @Override
  public DbzResponse start(Long connectorId) {
    DbzConnectors connector = getConnectorById(connectorId);
    return connector != null ? KafkaConnectService.start(getResourceUrl(connector), connector.getName()) : null;
  }

  @Override
  public DbzResponse stop(Long connectorId) {
    DbzConnectors connector = getConnectorById(connectorId);
    return connector != null ? KafkaConnectService.stop(getResourceUrl(connector), connector.getName()) : null;
  }

  @Override
  public DbzResponse restart(Long connectorId) {
    DbzConnectors connector = getConnectorById(connectorId);
    return connector != null ? KafkaConnectService.restart(getResourceUrl(connector), connector.getName()) : null;
  }

  @Override
  public DbzResponse delete(Long connectorId) {
    DbzConnectors connector = getConnectorById(connectorId);
    return connector != null ? KafkaConnectService.delete(getResourceUrl(connector), connector.getName()) : null;
  }

  @Override
  public DbzResponse updateConfig(Long connectorId, String configJson) {
    DbzConnectors connector = getConnectorById(connectorId);
    return connector != null ? KafkaConnectService.updateConfig(getResourceUrl(connector), connector.getName(), configJson) : null;
  }

  @Override
  public DbzResponse createConfig(Long clusterId, String configJson) {
    DbzCluster cluster = getClusterById(clusterId);
    return cluster != null ? KafkaConnectService.createConfig(getResourceUrl(cluster), configJson) : null;
  }


  @Override
  public String getLastConnectOffset(Long clusterId, String key) {
    DbzCluster cluster = getClusterById(clusterId);
    if (cluster == null) {
      return null;
    }

    updateConnectOffset(cluster);

    // 从数据库中查询
    DbzConnectOffsets dbzConnectOffsets = dbzConnectOffsetsService.selectDbzConnectOffsetsByKey(clusterId, key);

    // 构造结果
    String result = "";
    if (dbzConnectOffsets != null) {
      result = "partition=" + dbzConnectOffsets.getPartition() + " offset=" + dbzConnectOffsets.getOffset() +
          " key=" + dbzConnectOffsets.getKey() + " value=" + dbzConnectOffsets.getValue() +
          " timestamp=" + dbzConnectOffsets.getTimestamp() +
          "(" + TimeUtil.convertTimestampToDateTime(dbzConnectOffsets.getTimestamp()) + ")";
    }
    return result;
  }

  public void updateConnectOffset(Long clusterId) {
    DbzCluster cluster = getClusterById(clusterId);
    if (cluster != null) {
      updateConnectOffset(cluster);
    }
  }

  public void updateConnectOffset(DbzCluster cluster) {
    // 获取最新的偏移量并保存到数据库
    KafkaAPI api = new KafkaAPI(cluster.getBootstrapServers());
    api.processConnectOffsets(record -> {
      DbzConnectOffsets offset = new DbzConnectOffsets();
      offset.setClusterId(cluster.getId());
      offset.setTopic(record.topic());
      offset.setKey(record.key());
      offset.setValue(record.value());
      offset.setPartition(record.partition());
      offset.setOffset(record.offset());
      offset.setTimestamp(record.timestamp());
      dbzConnectOffsetsService.upsertDbzConnectOffsetsByKey(offset);
    }, 100);
  }

  @Override
  public List<KafkaTopicRecord> getLastTopicRecords(Long clusterId, String regex) {
    DbzCluster cluster = getClusterById(clusterId);
    return cluster != null ? new KafkaAPI(cluster.getBootstrapServers()).readLatestMessagesByRegex(regex) : null;
  }

  @Override
  public List<ConsumerOffset> getConsumerOffsets(Long clusterId, String connectorName, String topic) {
    long startTime = System.currentTimeMillis();
    log.info("Starting getConsumerOffsets for topic: {}", topic);
    DbzCluster dbzCluster = getClusterById(clusterId);
    if (dbzCluster == null) {
      return null;
    }

    // 创建 CompletableFuture 对象来并行执行两个任务
    CompletableFuture<Void> offsetsTask = CompletableFuture.runAsync(() -> {
      updateConsumerOffsets(dbzCluster);
    });

    CompletableFuture<Void> topicPartitionsTask = CompletableFuture.runAsync(() -> {
      dbzTopicPartitionsService.getTopicPartitions(clusterId, topic);
    });

    // 等待两个任务完成
    CompletableFuture.allOf(offsetsTask, topicPartitionsTask).join();

    // 从数据库查询结果
    DbzConsumerOffsets offsetsParam = new DbzConsumerOffsets();
    offsetsParam.setClusterId(clusterId);
    offsetsParam.setConsumerGroup("connect-" + connectorName);
    List<DbzConsumerOffsets> dbzConsumerOffsets = dbzConsumerOffsetsService.selectDbzConsumerOffsetsList(offsetsParam);
    long endTime = System.currentTimeMillis();
    log.info("Finished getConsumerOffsets for topic: {}, execution time: {} ms", topic, (endTime - startTime));
    // 映射对象并返回
    return mapConsumerOffsets(dbzConsumerOffsets);
  }

  public void updateConsumerOffsets(Long clusterId) {
    DbzCluster cluster = getClusterById(clusterId);
    if (cluster != null) {
      updateConsumerOffsets(cluster);
    }
  }

  public void updateConsumerOffsets(DbzCluster cluster) {
    KafkaAPI api = new KafkaAPI(cluster.getBootstrapServers());
    api.processConsumerOffsets(record -> {
      DbzConsumerOffsets offset = new DbzConsumerOffsets();
      offset.setClusterId(cluster.getId());
      offset.setConsumerGroup(record.getGroup());
      offset.setTopic(record.getTopic());
      offset.setPartition(record.getPartition());
      offset.setStart(record.getStart());
      offset.setEnd(record.getEnd());
      offset.setOffset(record.getOffset());
      offset.setLag(record.getLag());
      offset.setLastCommit(record.getLastCommit());
      dbzConsumerOffsetsService.upsertDbzConsumerOffsets(offset);
    }, 100);
  }

  @Override
  public boolean resetConsumerOffsets(Long clusterId, String groupId, String topic) {
    DbzCluster cluster = getClusterById(clusterId);
    return cluster != null && !groupId.isEmpty() && !topic.isEmpty()
        && new KafkaAPI(cluster.getBootstrapServers()).resetConsumerGroupOffset(groupId, topic);
  }

  @Override
  public List<SinkOffset> getSinkOffsets(Long clusterId, String connector) {
    List<SinkOffset> sinkOffsets = new ArrayList<>();
    DbzCluster cluster = getClusterById(clusterId);
    KafkaConnectAPI api = new KafkaConnectAPI(cluster.getConnectServers());
    String result = api.getOffsets(connector);
    try {
      JSONObject jsonObject = JSONObject.parseObject(result);
      JSONArray array = (JSONArray) jsonObject.get("offsets");
      for (Object obj : array) {
        JSONObject item = (JSONObject) obj;
        JSONObject partitionJ = (JSONObject) item.get("partition");
        JSONObject offsetJ = (JSONObject) item.get("offset");

        SinkOffset offset = new SinkOffset();
        offset.setPartition(partitionJ.getInteger("kafka_partition"));
        offset.setTopic(partitionJ.getString("kafka_topic"));
        offset.setOffset(offsetJ.getLong("kafka_offset"));
        sinkOffsets.add(offset);
      }
    } catch (Exception ignored) {}
    return sinkOffsets;
  }

  @Override
  public boolean alterSinkOffsets(Long clusterId, String connector, List<SinkOffset> offsets) {
    Map<TopicPartition, Long> partitions = new HashMap<>();
    for (SinkOffset offset : offsets) {
      TopicPartition partition = new TopicPartition(offset.getTopic(), offset.getPartition());
      partitions.put(partition, offset.getOffset());
    }
    DbzCluster cluster = getClusterById(clusterId);
    return cluster != null && !partitions.isEmpty()
        && new KafkaAPI(cluster.getBootstrapServers()).modifyConsumerGroupOffset("connect-" + connector, partitions);
  }

  @Override
  public boolean resetSourceOffset(Long clusterId, String key) {
    DbzCluster cluster = getClusterById(clusterId);
    return cluster != null && !key.isEmpty()
        && new KafkaAPI(cluster.getBootstrapServers()).resetSourceOffset(key);
  }

  private List<ConsumerOffset> mapConsumerOffsets(List<DbzConsumerOffsets> dbzConsumerOffsets) {
    List<ConsumerOffset> result = new ArrayList<>();
    for (DbzConsumerOffsets item : dbzConsumerOffsets) {
      ConsumerOffset temp = new ConsumerOffset();
      temp.setGroup(item.getConsumerGroup());
      temp.setTopic(item.getTopic());
      temp.setPartition(item.getPartition());
      temp.setStart(item.getStart());
      temp.setEnd(item.getEnd());
      temp.setOffset(item.getOffset());
      temp.setLag(item.getLag());
      temp.setLastCommit(item.getLastCommit());
      result.add(temp);
    }
    return result;
  }

  private DbzConnectors getConnectorById(Long connectorId) {
    return dbzConnectorsService.selectDbzConnectorsById(connectorId);
  }

  private DbzCluster getClusterById(Long clusterId) {
    return dbzClusterService.selectDbzClusterById(clusterId);
  }

  private String getResourceUrl(DbzConnectors connector) {
    if (connector == null) return null;
    DbzCluster dbzCluster = dbzClusterService.selectDbzClusterById(connector.getClusterId());
    return dbzCluster != null ? "http://" + dbzCluster.getConnectServers() + "/connectors" : null;
  }

  private String getResourceUrl(DbzCluster cluster) {
    return cluster != null ? "http://" + cluster.getConnectServers() + "/connectors" : null;
  }
}
