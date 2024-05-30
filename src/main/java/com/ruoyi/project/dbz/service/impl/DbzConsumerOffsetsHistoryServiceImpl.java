package com.ruoyi.project.dbz.service.impl;

import java.util.Date;
import java.util.List;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.project.dbz.api.KafkaConnectAPI;
import com.ruoyi.project.dbz.domain.*;
import com.ruoyi.project.dbz.service.IDbzClusterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.project.dbz.mapper.DbzConsumerOffsetsHistoryMapper;
import com.ruoyi.project.dbz.service.IDbzConsumerOffsetsHistoryService;

/**
 * 消费者偏移量历史记录Service业务层处理
 *
 * @author ruoyi
 * @date 2024-05-28
 */
@Service
public class DbzConsumerOffsetsHistoryServiceImpl implements IDbzConsumerOffsetsHistoryService
{
  @Autowired
  private DbzConsumerOffsetsHistoryMapper dbzConsumerOffsetsHistoryMapper;

  @Autowired
  private IDbzClusterService dbzClusterService;

  /**
   * 查询消费者偏移量历史记录
   *
   * @param id 消费者偏移量历史记录主键
   * @return 消费者偏移量历史记录
   */
  @Override
  public DbzConsumerOffsetsHistory selectDbzConsumerOffsetsHistoryById(Long id)
  {
    return dbzConsumerOffsetsHistoryMapper.selectDbzConsumerOffsetsHistoryById(id);
  }

  /**
   * 查询消费者偏移量历史记录列表
   *
   * @param dbzConsumerOffsetsHistory 消费者偏移量历史记录
   * @return 消费者偏移量历史记录
   */
  @Override
  public List<DbzConsumerOffsetsHistory> selectDbzConsumerOffsetsHistoryList(DbzConsumerOffsetsHistory dbzConsumerOffsetsHistory)
  {
    return dbzConsumerOffsetsHistoryMapper.selectDbzConsumerOffsetsHistoryList(dbzConsumerOffsetsHistory);
  }

  /**
   * 新增消费者偏移量历史记录
   *
   * @param dbzConsumerOffsetsHistory 消费者偏移量历史记录
   * @return 结果
   */
  @Override
  public int insertDbzConsumerOffsetsHistory(DbzConsumerOffsetsHistory dbzConsumerOffsetsHistory)
  {
    dbzConsumerOffsetsHistory.setCreateTime(DateUtils.getNowDate());
    return dbzConsumerOffsetsHistoryMapper.insertDbzConsumerOffsetsHistory(dbzConsumerOffsetsHistory);
  }

  /**
   * 修改消费者偏移量历史记录
   *
   * @param dbzConsumerOffsetsHistory 消费者偏移量历史记录
   * @return 结果
   */
  @Override
  public int updateDbzConsumerOffsetsHistory(DbzConsumerOffsetsHistory dbzConsumerOffsetsHistory)
  {
    dbzConsumerOffsetsHistory.setUpdateTime(DateUtils.getNowDate());
    return dbzConsumerOffsetsHistoryMapper.updateDbzConsumerOffsetsHistory(dbzConsumerOffsetsHistory);
  }

  /**
   * 批量删除消费者偏移量历史记录
   *
   * @param ids 需要删除的消费者偏移量历史记录主键
   * @return 结果
   */
  @Override
  public int deleteDbzConsumerOffsetsHistoryByIds(Long[] ids)
  {
    return dbzConsumerOffsetsHistoryMapper.deleteDbzConsumerOffsetsHistoryByIds(ids);
  }

  /**
   * 删除消费者偏移量历史记录信息
   *
   * @param id 消费者偏移量历史记录主键
   * @return 结果
   */
  @Override
  public int deleteDbzConsumerOffsetsHistoryById(Long id)
  {
    return dbzConsumerOffsetsHistoryMapper.deleteDbzConsumerOffsetsHistoryById(id);
  }

  @Override
  public void receiveConsumerOffsetsFromCluster(Long clusterId) {
    DbzCluster cluster = getClusterById(clusterId);
    KafkaConnectAPI api = new KafkaConnectAPI(cluster.getConnectServers());
    List<String> connectors = api.listConnectors();
    Date nowDate = DateUtils.getNowDate();
    boolean skip;
    for (String connector : connectors) {
      skip = false;
      String result = api.getOffsets(connector);
      long offset = 0;
      try {
        JSONObject jsonObject = JSONObject.parseObject(result);
        JSONArray array = (JSONArray) jsonObject.get("offsets");
        for (Object obj : array) {
          JSONObject item = (JSONObject) obj;
          JSONObject offsetJ = (JSONObject) item.get("offset");
          if (offsetJ.getLong("kafka_offset") == null) {
            skip = true;
            continue;
          }
          offset += offsetJ.getLong("kafka_offset");
        }
        if (skip) continue;
      } catch (Exception ignored) {}
      DbzConsumerOffsetsHistory history =   new DbzConsumerOffsetsHistory();
      history.setClusterId(clusterId);
      history.setConsumerGroup("connect-" + connector);
      history.setTimestamp(nowDate);
      history.setOffset(offset);
      insertDbzConsumerOffsetsHistory(history);
    }
  }

  @Override
  public List<DbzConsumerOffsetsIncrement> selectDbzConsumerOffsetsIncrement(OffsetsParam param) {
    return dbzConsumerOffsetsHistoryMapper.selectDbzConsumerOffsetsIncrement(param);
  }

  @Override
  public int deleteDbzConsumerOffsetsHistoryOld(Date timestamp) {
    return dbzConsumerOffsetsHistoryMapper.deleteDbzConsumerOffsetsHistoryOld(timestamp);
  }

  private DbzCluster getClusterById(Long clusterId) {
    return dbzClusterService.selectDbzClusterById(clusterId);
  }
}

