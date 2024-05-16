package com.ruoyi.project.dbz.mapper;

import java.util.List;

import com.ruoyi.project.dbz.api.KafkaTopicRecord;
import com.ruoyi.project.dbz.domain.DbzTopic;
import com.ruoyi.project.dbz.domain.DbzTopicPartitions;
import com.ruoyi.project.dbz.domain.TopicQuery;

/**
 * 主题分区信息Mapper接口
 *
 * @author ruoyi
 * @date 2024-04-16
 */
public interface DbzTopicPartitionsMapper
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

  /**
   * 删除主题分区信息
   *
   * @param id 主题分区信息主键
   * @return 结果
   */
  public int deleteDbzTopicPartitionsById(Long id);

  /**
   * 批量删除主题分区信息
   *
   * @param ids 需要删除的数据主键集合
   * @return 结果
   */
  public int deleteDbzTopicPartitionsByIds(Long[] ids);

  public void truncateDbzTopicPartitions();

  public List<DbzTopic> selectDbzTopicList(DbzTopic dbzTopic);

  public int deleteDbzTopic(DbzTopic dbzTopic);
}

