package com.ruoyi.project.dbz.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.project.dbz.api.KafkaAPI;
import com.ruoyi.project.dbz.api.KafkaTopicPartition;
import com.ruoyi.project.dbz.api.RecordProcess;
import com.ruoyi.project.dbz.domain.DbzCluster;
import com.ruoyi.project.dbz.domain.DbzVariable;
import com.ruoyi.project.dbz.service.IDbzClusterService;
import com.ruoyi.project.dbz.service.IDbzVariableService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.project.dbz.mapper.DbzTopicPartitionsMapper;
import com.ruoyi.project.dbz.domain.DbzTopicPartitions;
import com.ruoyi.project.dbz.service.IDbzTopicPartitionsService;

/**
 * 主题分区信息Service业务层处理
 *
 * @author ruoyi
 * @date 2024-04-16
 */
@Service
public class DbzTopicPartitionsServiceImpl implements IDbzTopicPartitionsService
{
  @Autowired
  private DbzTopicPartitionsMapper dbzTopicPartitionsMapper;

  @Autowired
  private IDbzClusterService dbzClusterService;

  @Autowired
  private IDbzVariableService dbzVariableService;

  /**
   * 查询主题分区信息
   *
   * @param id 主题分区信息主键
   * @return 主题分区信息
   */
  @Override
  public DbzTopicPartitions selectDbzTopicPartitionsById(Long id)
  {
    return dbzTopicPartitionsMapper.selectDbzTopicPartitionsById(id);
  }

  /**
   * 查询主题分区信息列表
   *
   * @param dbzTopicPartitions 主题分区信息
   * @return 主题分区信息
   */
  @Override
  public List<DbzTopicPartitions> selectDbzTopicPartitionsList(DbzTopicPartitions dbzTopicPartitions)
  {
    return dbzTopicPartitionsMapper.selectDbzTopicPartitionsList(dbzTopicPartitions);
  }

  /**
   * 新增主题分区信息
   *
   * @param dbzTopicPartitions 主题分区信息
   * @return 结果
   */
  @Override
  public int insertDbzTopicPartitions(DbzTopicPartitions dbzTopicPartitions)
  {
    dbzTopicPartitions.setCreateTime(DateUtils.getNowDate());
    return dbzTopicPartitionsMapper.insertDbzTopicPartitions(dbzTopicPartitions);
  }

  /**
   * 修改主题分区信息
   *
   * @param dbzTopicPartitions 主题分区信息
   * @return 结果
   */
  @Override
  public int updateDbzTopicPartitions(DbzTopicPartitions dbzTopicPartitions)
  {
    dbzTopicPartitions.setUpdateTime(DateUtils.getNowDate());
    return dbzTopicPartitionsMapper.updateDbzTopicPartitions(dbzTopicPartitions);
  }

  @Override
  public int upsertDbzTopicPartitions(DbzTopicPartitions dbzTopicPartitions) {
    if ((!dbzTopicPartitions.getTopicName().isEmpty()) && (dbzTopicPartitions.getPartition() >= 0)) {
      DbzTopicPartitions param = new DbzTopicPartitions();
      param.setClusterId(dbzTopicPartitions.getClusterId());
      param.setTopicName(dbzTopicPartitions.getTopicName());
      param.setPartition(dbzTopicPartitions.getPartition());
      List<DbzTopicPartitions> partitions = selectDbzTopicPartitionsList(param);
      if (!partitions.isEmpty()) {
        dbzTopicPartitions.setId(partitions.get(0).getId());
        return updateDbzTopicPartitions(dbzTopicPartitions);
      }
    }
    return insertDbzTopicPartitions(dbzTopicPartitions);
  }

  /**
   * 批量删除主题分区信息
   *
   * @param ids 需要删除的主题分区信息主键
   * @return 结果
   */
  @Override
  public int deleteDbzTopicPartitionsByIds(Long[] ids)
  {
    return dbzTopicPartitionsMapper.deleteDbzTopicPartitionsByIds(ids);
  }

  /**
   * 删除主题分区信息信息
   *
   * @param id 主题分区信息主键
   * @return 结果
   */
  @Override
  public int deleteDbzTopicPartitionsById(Long id)
  {
    return dbzTopicPartitionsMapper.deleteDbzTopicPartitionsById(id);
  }

  @Override
  public void getAllTopicPartitions(Long clusterId) {
    DbzVariable dbzVariable = new DbzVariable();
    dbzVariable.setClusterId(clusterId);
    dbzVariable.setVariableName("topic_partitions_cache");
    dbzVariableService.updateVariableValue(dbzVariable, "no");
    DbzCluster dbzCluster = dbzClusterService.selectDbzClusterById(clusterId);
    KafkaAPI api = new KafkaAPI(dbzCluster.getBootstrapServers());
    api.processTopicPartitions(record -> {
      DbzTopicPartitions partition = new DbzTopicPartitions();
      partition.setClusterId(clusterId);
      partition.setTopicName(record.getTopic());
      partition.setPartition(record.getPartition());
      partition.setStart(record.getStart());
      partition.setEnd(record.getEnd());
      partition.setLastTimestamp(record.getLastTimestamp());
      upsertDbzTopicPartitions(partition);
    });
    dbzVariableService.updateVariableValue(dbzVariable, "yes");
  }

  @Override
  public void getTopicPartitions(Long clusterId, String topic) {
    DbzVariable dbzVariable = new DbzVariable();
    dbzVariable.setClusterId(clusterId);
    dbzVariable.setVariableName("topic_partitions_cache");
    dbzVariableService.updateVariableValue(dbzVariable, "no");
    DbzCluster dbzCluster = dbzClusterService.selectDbzClusterById(clusterId);
    KafkaAPI api = new KafkaAPI(dbzCluster.getBootstrapServers());
    api.processTopicPartitions(topic, record -> {
      DbzTopicPartitions partition = new DbzTopicPartitions();
      partition.setClusterId(clusterId);
      partition.setTopicName(record.getTopic());
      partition.setPartition(record.getPartition());
      partition.setStart(record.getStart());
      partition.setEnd(record.getEnd());
      partition.setLastTimestamp(record.getLastTimestamp());
      upsertDbzTopicPartitions(partition);
    });
    dbzVariableService.updateVariableValue(dbzVariable, "yes");
  }

  @Override
  public void truncateDbzTopicPartitions() {
    dbzTopicPartitionsMapper.truncateDbzTopicPartitions();
    DbzVariable dbzVariable = new DbzVariable();
    dbzVariable.setVariableName("topic_partitions_cache");
    dbzVariableService.updateVariableValue(dbzVariable, "no");
  }
}

