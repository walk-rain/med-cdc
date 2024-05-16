package com.ruoyi.project.dbz.service;

import java.util.List;
import java.util.Map;

import com.ruoyi.project.dbz.api.KafkaTopicRecord;
import com.ruoyi.project.dbz.domain.DbzTopic;
import com.ruoyi.project.dbz.domain.DbzTopicPartitions;
import com.ruoyi.project.dbz.domain.TopicCreate;
import com.ruoyi.project.dbz.domain.TopicQuery;

/**
 * 主题分区信息Service接口
 *
 * @author ruoyi
 * @date 2024-04-16
 */
public interface IDbzTopicPartitionsService
{
  /**
   * 查询主题分区信息
   *
   * @param id 主题分区信息主键
   * @return 主题分区信息
   */
  public DbzTopicPartitions selectDbzTopicPartitionsById(Long id);

  /**
   * 查询主题分区信息列表
   *
   * @param dbzTopicPartitions 主题分区信息
   * @return 主题分区信息集合
   */
  public List<DbzTopicPartitions> selectDbzTopicPartitionsList(DbzTopicPartitions dbzTopicPartitions);

  /**
   * 新增主题分区信息
   *
   * @param dbzTopicPartitions 主题分区信息
   * @return 结果
   */
  public int insertDbzTopicPartitions(DbzTopicPartitions dbzTopicPartitions);

  /**
   * 修改主题分区信息
   *
   * @param dbzTopicPartitions 主题分区信息
   * @return 结果
   */
  public int updateDbzTopicPartitions(DbzTopicPartitions dbzTopicPartitions);

  public int upsertDbzTopicPartitions(DbzTopicPartitions dbzTopicPartitions);

  /**
   * 批量删除主题分区信息
   *
   * @param ids 需要删除的主题分区信息主键集合
   * @return 结果
   */
  public int deleteDbzTopicPartitionsByIds(Long[] ids);

  /**
   * 删除主题分区信息信息
   *
   * @param id 主题分区信息主键
   * @return 结果
   */
  public int deleteDbzTopicPartitionsById(Long id);

  public void getAllTopicPartitions(Long clusterId);

  public void getTopicPartitions(Long clusterId, String topic);

  public void truncateDbzTopicPartitions();

  public List<DbzTopic> selectDbzTopicList(DbzTopic dbzTopic);

  public List<KafkaTopicRecord> getTopicRecords(TopicQuery query);

  public List<String> getTopics(Long clusterId);

  public Map<String,String> getTopicConfigs(Long clusterId, String topicName);

  public boolean updateTopicConfigs(Long clusterId, String topicName, Map<String, String> configMap);

  public boolean createTopic(TopicCreate topicCreate);

  public boolean deleteTopic(Long clusterId, String topicName);

  public int deleteCacheTopic(DbzTopic dbzTopic);
}
