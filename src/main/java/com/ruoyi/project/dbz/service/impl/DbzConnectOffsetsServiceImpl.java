package com.ruoyi.project.dbz.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.project.dbz.api.KafkaAPI;
import com.ruoyi.project.dbz.api.RecordProcess;
import com.ruoyi.project.dbz.domain.DbzCluster;
import com.ruoyi.project.dbz.domain.DbzVariable;
import com.ruoyi.project.dbz.mapper.DbzClusterMapper;
import com.ruoyi.project.dbz.service.IDbzVariableService;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.project.dbz.mapper.DbzConnectOffsetsMapper;
import com.ruoyi.project.dbz.domain.DbzConnectOffsets;
import com.ruoyi.project.dbz.service.IDbzConnectOffsetsService;

/**
 * connect偏移量信息缓存Service业务层处理
 *
 * @author ruoyi
 * @date 2024-04-15
 */
@Service
public class DbzConnectOffsetsServiceImpl implements IDbzConnectOffsetsService
{
  @Autowired
  private DbzConnectOffsetsMapper dbzConnectOffsetsMapper;

  @Autowired
  private DbzClusterMapper dbzClusterMapper;

  @Autowired
  private IDbzVariableService dbzVariableService;

  /**
   * 查询connect偏移量信息缓存
   *
   * @param id connect偏移量信息缓存主键
   * @return connect偏移量信息缓存
   */
  @Override
  public DbzConnectOffsets selectDbzConnectOffsetsById(Long id)
  {
    return dbzConnectOffsetsMapper.selectDbzConnectOffsetsById(id);
  }

  /**
   * 查询connect偏移量信息缓存列表
   *
   * @param dbzConnectOffsets connect偏移量信息缓存
   * @return connect偏移量信息缓存
   */
  @Override
  public List<DbzConnectOffsets> selectDbzConnectOffsetsList(DbzConnectOffsets dbzConnectOffsets)
  {
    return dbzConnectOffsetsMapper.selectDbzConnectOffsetsList(dbzConnectOffsets);
  }

  @Override
  public DbzConnectOffsets selectDbzConnectOffsetsByKey(Long clusterId, String key) {
    return dbzConnectOffsetsMapper.selectDbzConnectOffsetsByKey(clusterId, key);
  }

  /**
   * 新增connect偏移量信息缓存
   *
   * @param dbzConnectOffsets connect偏移量信息缓存
   * @return 结果
   */
  @Override
  public int insertDbzConnectOffsets(DbzConnectOffsets dbzConnectOffsets)
  {
    dbzConnectOffsets.setCreateTime(DateUtils.getNowDate());
    dbzConnectOffsets.setUpdateTime(dbzConnectOffsets.getCreateTime());
    return dbzConnectOffsetsMapper.insertDbzConnectOffsets(dbzConnectOffsets);
  }

  /**
   * 修改connect偏移量信息缓存
   *
   * @param dbzConnectOffsets connect偏移量信息缓存
   * @return 结果
   */
  @Override
  public int updateDbzConnectOffsets(DbzConnectOffsets dbzConnectOffsets)
  {
    dbzConnectOffsets.setUpdateTime(DateUtils.getNowDate());
    return dbzConnectOffsetsMapper.updateDbzConnectOffsets(dbzConnectOffsets);
  }

  @Override
  public int upsertDbzConnectOffsetsByKey(DbzConnectOffsets dbzConnectOffsets)
  {
    DbzConnectOffsets query = selectDbzConnectOffsetsByKey(dbzConnectOffsets.getClusterId(), dbzConnectOffsets.getKey());
    if (query!=null && query.getId()!=null) {
      dbzConnectOffsets.setId(query.getId());
      updateDbzConnectOffsets(dbzConnectOffsets);
    } else {
      insertDbzConnectOffsets(dbzConnectOffsets);
    }
    return dbzConnectOffsetsMapper.updateDbzConnectOffsets(dbzConnectOffsets);
  }

  /**
   * 批量删除connect偏移量信息缓存
   *
   * @param ids 需要删除的connect偏移量信息缓存主键
   * @return 结果
   */
  @Override
  public int deleteDbzConnectOffsetsByIds(Long[] ids)
  {
    return dbzConnectOffsetsMapper.deleteDbzConnectOffsetsByIds(ids);
  }

  /**
   * 删除connect偏移量信息缓存信息
   *
   * @param id connect偏移量信息缓存主键
   * @return 结果
   */
  @Override
  public int deleteDbzConnectOffsetsById(Long id)
  {
    return dbzConnectOffsetsMapper.deleteDbzConnectOffsetsById(id);
  }

  @Override
  public void getAllConnectOffsets(Long clusterId) {
    DbzVariable dbzVariable = new DbzVariable();
    dbzVariable.setClusterId(clusterId);
    dbzVariable.setVariableName("connect_offsets_cache");
    dbzVariableService.updateVariableValue(dbzVariable, "no");
    DbzCluster dbzCluster = dbzClusterMapper.selectDbzClusterById(clusterId);
    KafkaAPI api = new KafkaAPI(dbzCluster.getBootstrapServers());
    api.processAllConnectOffsets(record -> {
      DbzConnectOffsets offset = new DbzConnectOffsets();
      offset.setClusterId(clusterId);
      offset.setTopic(record.topic());
      offset.setKey(record.key());
      offset.setValue(record.value());
      offset.setPartition(record.partition());
      offset.setOffset(record.offset());
      offset.setTimestamp(record.timestamp());
      System.out.println("获取到了数据：" + offset);
      upsertDbzConnectOffsetsByKey(offset);
    }, 100);
    dbzVariableService.updateVariableValue(dbzVariable, "yes");
  }

  @Override
  public void truncateDbzConnectOffsets() {
    dbzConnectOffsetsMapper.truncateDbzConnectOffsets();
    DbzVariable dbzVariable = new DbzVariable();
    dbzVariable.setVariableName("connect_offsets_cache");
    dbzVariableService.updateVariableValue(dbzVariable, "no");
  }
}

