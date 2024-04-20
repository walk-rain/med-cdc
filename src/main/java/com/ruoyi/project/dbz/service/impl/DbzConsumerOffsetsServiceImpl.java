package com.ruoyi.project.dbz.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.project.dbz.api.ConsumerOffset;
import com.ruoyi.project.dbz.api.KafkaAPI;
import com.ruoyi.project.dbz.api.RecordProcess;
import com.ruoyi.project.dbz.domain.DbzCluster;
import com.ruoyi.project.dbz.domain.DbzConnectOffsets;
import com.ruoyi.project.dbz.domain.DbzVariable;
import com.ruoyi.project.dbz.service.IDbzClusterService;
import com.ruoyi.project.dbz.service.IDbzTopicPartitionsService;
import com.ruoyi.project.dbz.service.IDbzVariableService;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.project.dbz.mapper.DbzConsumerOffsetsMapper;
import com.ruoyi.project.dbz.domain.DbzConsumerOffsets;
import com.ruoyi.project.dbz.service.IDbzConsumerOffsetsService;

/**
 * 消费者偏移量信息缓存Service业务层处理
 *
 * @author ruoyi
 * @date 2024-04-16
 */
@Service
public class DbzConsumerOffsetsServiceImpl implements IDbzConsumerOffsetsService
{
  @Autowired
  private DbzConsumerOffsetsMapper dbzConsumerOffsetsMapper;

  @Autowired
  private IDbzClusterService dbzClusterService;

  @Autowired
  IDbzTopicPartitionsService dbzTopicPartitionsService;

  @Autowired
  private IDbzVariableService dbzVariableService;

  /**
   * 查询消费者偏移量信息缓存
   *
   * @param id 消费者偏移量信息缓存主键
   * @return 消费者偏移量信息缓存
   */
  @Override
  public DbzConsumerOffsets selectDbzConsumerOffsetsById(Long id)
  {
    return dbzConsumerOffsetsMapper.selectDbzConsumerOffsetsById(id);
  }

  /**
   * 查询消费者偏移量信息缓存列表
   *
   * @param dbzConsumerOffsets 消费者偏移量信息缓存
   * @return 消费者偏移量信息缓存
   */
  @Override
  public List<DbzConsumerOffsets> selectDbzConsumerOffsetsList(DbzConsumerOffsets dbzConsumerOffsets)
  {
    return dbzConsumerOffsetsMapper.selectDbzConsumerOffsetsList(dbzConsumerOffsets);
  }

  /**
   * 新增消费者偏移量信息缓存
   *
   * @param dbzConsumerOffsets 消费者偏移量信息缓存
   * @return 结果
   */
  @Override
  public int insertDbzConsumerOffsets(DbzConsumerOffsets dbzConsumerOffsets)
  {
    dbzConsumerOffsets.setCreateTime(DateUtils.getNowDate());
    return dbzConsumerOffsetsMapper.insertDbzConsumerOffsets(dbzConsumerOffsets);
  }

  /**
   * 修改消费者偏移量信息缓存
   *
   * @param dbzConsumerOffsets 消费者偏移量信息缓存
   * @return 结果
   */
  @Override
  public int updateDbzConsumerOffsets(DbzConsumerOffsets dbzConsumerOffsets)
  {
    dbzConsumerOffsets.setUpdateTime(DateUtils.getNowDate());
    return dbzConsumerOffsetsMapper.updateDbzConsumerOffsets(dbzConsumerOffsets);
  }

  @Override
  public int upsertDbzConsumerOffsets(DbzConsumerOffsets dbzConsumerOffsets) {
    if (!dbzConsumerOffsets.getConsumerGroup().isEmpty() && !dbzConsumerOffsets.getTopic().isEmpty()
        && dbzConsumerOffsets.getPartition() >= 0) {
      DbzConsumerOffsets param = new DbzConsumerOffsets();
      param.setClusterId(dbzConsumerOffsets.getClusterId());
      param.setConsumerGroup(dbzConsumerOffsets.getConsumerGroup());
      param.setTopic(dbzConsumerOffsets.getTopic());
      param.setPartition(dbzConsumerOffsets.getPartition());
      List<DbzConsumerOffsets> offsets = selectDbzConsumerOffsetsList(param);
      if (!offsets.isEmpty()) {
        dbzConsumerOffsets.setId(offsets.get(0).getId());
        return updateDbzConsumerOffsets(dbzConsumerOffsets);
      }
    }
    return insertDbzConsumerOffsets(dbzConsumerOffsets);
  }

  /**
   * 批量删除消费者偏移量信息缓存
   *
   * @param ids 需要删除的消费者偏移量信息缓存主键
   * @return 结果
   */
  @Override
  public int deleteDbzConsumerOffsetsByIds(Long[] ids)
  {
    return dbzConsumerOffsetsMapper.deleteDbzConsumerOffsetsByIds(ids);
  }

  /**
   * 删除消费者偏移量信息缓存信息
   *
   * @param id 消费者偏移量信息缓存主键
   * @return 结果
   */
  @Override
  public int deleteDbzConsumerOffsetsById(Long id)
  {
    return dbzConsumerOffsetsMapper.deleteDbzConsumerOffsetsById(id);
  }

  @Override
  public void getAllConsumerOffsets(Long clusterId) {
    DbzVariable dbzVariable = new DbzVariable();
    dbzVariable.setClusterId(clusterId);
    dbzVariable.setVariableName("consumer_offsets_cache");
    dbzVariableService.updateVariableValue(dbzVariable, "no");
    DbzCluster dbzCluster = dbzClusterService.selectDbzClusterById(clusterId);
    KafkaAPI api = new KafkaAPI(dbzCluster.getBootstrapServers());
    api.processAllConsumerOffsets(record -> {
      DbzConsumerOffsets offset = new DbzConsumerOffsets();
      offset.setClusterId(clusterId);
      offset.setConsumerGroup(record.getGroup());
      offset.setTopic(record.getTopic());
      offset.setPartition(record.getPartition());
      offset.setStart(record.getStart());
      offset.setEnd(record.getEnd());
      offset.setOffset(record.getOffset());
      offset.setLag(record.getLag());
      offset.setLastCommit(record.getLastCommit());
      System.out.println("获取到了数据：" + offset);
      upsertDbzConsumerOffsets(offset);
    }, 100);
    dbzVariableService.updateVariableValue(dbzVariable, "yes");
    dbzTopicPartitionsService.getAllTopicPartitions(clusterId);
  }

  @Override
  public void truncateDbzConsumerOffsets() {
    dbzConsumerOffsetsMapper.truncateDbzConsumerOffsets();
    DbzVariable dbzVariable = new DbzVariable();
    dbzVariable.setVariableName("consumer_offsets_cache");
    dbzVariableService.updateVariableValue(dbzVariable, "no");
  }
}
