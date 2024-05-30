package com.ruoyi.project.dbz.service.impl;

import java.util.Date;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.project.dbz.api.KafkaAPI;
import com.ruoyi.project.dbz.domain.DbzCluster;
import com.ruoyi.project.dbz.domain.DbzTopicOffsetsIncrement;
import com.ruoyi.project.dbz.domain.OffsetsParam;
import com.ruoyi.project.dbz.service.IDbzClusterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.project.dbz.mapper.DbzTopicOffsetsHistoryMapper;
import com.ruoyi.project.dbz.domain.DbzTopicOffsetsHistory;
import com.ruoyi.project.dbz.service.IDbzTopicOffsetsHistoryService;

/**
 * 主题偏移量历史记录Service业务层处理
 *
 * @author ruoyi
 * @date 2024-05-24
 */
@Service
public class DbzTopicOffsetsHistoryServiceImpl implements IDbzTopicOffsetsHistoryService
{
  @Autowired
  private DbzTopicOffsetsHistoryMapper dbzTopicOffsetsHistoryMapper;

  @Autowired
  private IDbzClusterService dbzClusterService;

  /**
   * 查询主题偏移量历史记录
   *
   * @param id 主题偏移量历史记录主键
   * @return 主题偏移量历史记录
   */
  @Override
  public DbzTopicOffsetsHistory selectDbzTopicOffsetsHistoryById(Long id)
  {
    return dbzTopicOffsetsHistoryMapper.selectDbzTopicOffsetsHistoryById(id);
  }

  /**
   * 查询主题偏移量历史记录列表
   *
   * @param dbzTopicOffsetsHistory 主题偏移量历史记录
   * @return 主题偏移量历史记录
   */
  @Override
  public List<DbzTopicOffsetsHistory> selectDbzTopicOffsetsHistoryList(DbzTopicOffsetsHistory dbzTopicOffsetsHistory)
  {
    return dbzTopicOffsetsHistoryMapper.selectDbzTopicOffsetsHistoryList(dbzTopicOffsetsHistory);
  }

  /**
   * 新增主题偏移量历史记录
   *
   * @param dbzTopicOffsetsHistory 主题偏移量历史记录
   * @return 结果
   */
  @Override
  public int insertDbzTopicOffsetsHistory(DbzTopicOffsetsHistory dbzTopicOffsetsHistory)
  {
    dbzTopicOffsetsHistory.setCreateTime(DateUtils.getNowDate());
    return dbzTopicOffsetsHistoryMapper.insertDbzTopicOffsetsHistory(dbzTopicOffsetsHistory);
  }

  /**
   * 修改主题偏移量历史记录
   *
   * @param dbzTopicOffsetsHistory 主题偏移量历史记录
   * @return 结果
   */
  @Override
  public int updateDbzTopicOffsetsHistory(DbzTopicOffsetsHistory dbzTopicOffsetsHistory)
  {
    dbzTopicOffsetsHistory.setUpdateTime(DateUtils.getNowDate());
    return dbzTopicOffsetsHistoryMapper.updateDbzTopicOffsetsHistory(dbzTopicOffsetsHistory);
  }

  /**
   * 批量删除主题偏移量历史记录
   *
   * @param ids 需要删除的主题偏移量历史记录主键
   * @return 结果
   */
  @Override
  public int deleteDbzTopicOffsetsHistoryByIds(Long[] ids)
  {
    return dbzTopicOffsetsHistoryMapper.deleteDbzTopicOffsetsHistoryByIds(ids);
  }

  /**
   * 删除主题偏移量历史记录信息
   *
   * @param id 主题偏移量历史记录主键
   * @return 结果
   */
  @Override
  public int deleteDbzTopicOffsetsHistoryById(Long id)
  {
    return dbzTopicOffsetsHistoryMapper.deleteDbzTopicOffsetsHistoryById(id);
  }

  public void receiveTopicOffsetsFromCluster(Long clusterId) {
    DbzCluster dbzCluster = dbzClusterService.selectDbzClusterById(clusterId);
    KafkaAPI api = new KafkaAPI(dbzCluster.getBootstrapServers());
    List<String> topics = api.retrieveTopics();

    // 创建一个固定大小的线程池
    ExecutorService executorService = Executors.newFixedThreadPool(topics.size());
    Date nowDate = DateUtils.getNowDate();
    for (String topic : topics) {
      executorService.submit(() -> {
        final long[] maxOffset = {0L};
        api.processTopicPartitions(topic, (item) -> {
          if (item.getEnd() > maxOffset[0]) {
            maxOffset[0] += item.getEnd();
          }
        });
        DbzTopicOffsetsHistory offset = new DbzTopicOffsetsHistory();
        offset.setClusterId(clusterId);
        offset.setTopicName(topic);
        offset.setOffset(maxOffset[0]);
        offset.setTimestamp(nowDate);
        offset.setCreateTime(DateUtils.getNowDate());
        dbzTopicOffsetsHistoryMapper.insertDbzTopicOffsetsHistory(offset);
      });
    }

    // 关闭线程池并等待所有任务完成
    executorService.shutdown();
    try {
      if (!executorService.awaitTermination(60, TimeUnit.MINUTES)) {
        executorService.shutdownNow();
      }
    } catch (InterruptedException e) {
      executorService.shutdownNow();
      Thread.currentThread().interrupt();
    }
  }

  @Override
  public List<DbzTopicOffsetsIncrement> selectDbzTopicOffsetsIncrement(OffsetsParam param) {
    return dbzTopicOffsetsHistoryMapper.selectDbzTopicOffsetsIncrement(param);
  }

  @Override
  public int deleteDbzTopicOffsetsHistoryOld(Date timestamp) {
    return dbzTopicOffsetsHistoryMapper.deleteDbzTopicOffsetsHistoryOld(timestamp);
  }
}
