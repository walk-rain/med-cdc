package com.ruoyi.project.dbz.mapper;

import java.util.List;
import com.ruoyi.project.dbz.domain.DbzConsumerOffsets;

/**
 * 消费者偏移量信息缓存Mapper接口
 *
 * @author ruoyi
 * @date 2024-04-16
 */
public interface DbzConsumerOffsetsMapper
{
  /**
   * 查询消费者偏移量信息缓存
   *
   * @param id 消费者偏移量信息缓存主键
   * @return 消费者偏移量信息缓存
   */
  public DbzConsumerOffsets selectDbzConsumerOffsetsById(Long id);

  /**
   * 查询消费者偏移量信息缓存列表
   *
   * @param dbzConsumerOffsets 消费者偏移量信息缓存
   * @return 消费者偏移量信息缓存集合
   */
  public List<DbzConsumerOffsets> selectDbzConsumerOffsetsList(DbzConsumerOffsets dbzConsumerOffsets);

  /**
   * 新增消费者偏移量信息缓存
   *
   * @param dbzConsumerOffsets 消费者偏移量信息缓存
   * @return 结果
   */
  public int insertDbzConsumerOffsets(DbzConsumerOffsets dbzConsumerOffsets);

  /**
   * 修改消费者偏移量信息缓存
   *
   * @param dbzConsumerOffsets 消费者偏移量信息缓存
   * @return 结果
   */
  public int updateDbzConsumerOffsets(DbzConsumerOffsets dbzConsumerOffsets);

  /**
   * 删除消费者偏移量信息缓存
   *
   * @param id 消费者偏移量信息缓存主键
   * @return 结果
   */
  public int deleteDbzConsumerOffsetsById(Long id);

  /**
   * 批量删除消费者偏移量信息缓存
   *
   * @param ids 需要删除的数据主键集合
   * @return 结果
   */
  public int deleteDbzConsumerOffsetsByIds(Long[] ids);

  public void truncateDbzConsumerOffsets();
}

