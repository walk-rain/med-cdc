package com.ruoyi.project.dbz.mapper;

import java.util.Date;
import java.util.List;
import com.ruoyi.project.dbz.domain.DbzConsumerOffsetsHistory;
import com.ruoyi.project.dbz.domain.DbzConsumerOffsetsIncrement;
import com.ruoyi.project.dbz.domain.OffsetsParam;

/**
 * 消费者偏移量历史记录Mapper接口
 *
 * @author ruoyi
 * @date 2024-05-28
 */
public interface DbzConsumerOffsetsHistoryMapper
{
  /**
   * 查询消费者偏移量历史记录
   *
   * @param id 消费者偏移量历史记录主键
   * @return 消费者偏移量历史记录
   */
  public DbzConsumerOffsetsHistory selectDbzConsumerOffsetsHistoryById(Long id);

  /**
   * 查询消费者偏移量历史记录列表
   *
   * @param dbzConsumerOffsetsHistory 消费者偏移量历史记录
   * @return 消费者偏移量历史记录集合
   */
  public List<DbzConsumerOffsetsHistory> selectDbzConsumerOffsetsHistoryList(DbzConsumerOffsetsHistory dbzConsumerOffsetsHistory);

  /**
   * 新增消费者偏移量历史记录
   *
   * @param dbzConsumerOffsetsHistory 消费者偏移量历史记录
   * @return 结果
   */
  public int insertDbzConsumerOffsetsHistory(DbzConsumerOffsetsHistory dbzConsumerOffsetsHistory);

  /**
   * 修改消费者偏移量历史记录
   *
   * @param dbzConsumerOffsetsHistory 消费者偏移量历史记录
   * @return 结果
   */
  public int updateDbzConsumerOffsetsHistory(DbzConsumerOffsetsHistory dbzConsumerOffsetsHistory);

  /**
   * 删除消费者偏移量历史记录
   *
   * @param id 消费者偏移量历史记录主键
   * @return 结果
   */
  public int deleteDbzConsumerOffsetsHistoryById(Long id);

  /**
   * 批量删除消费者偏移量历史记录
   *
   * @param ids 需要删除的数据主键集合
   * @return 结果
   */
  public int deleteDbzConsumerOffsetsHistoryByIds(Long[] ids);

  public List<DbzConsumerOffsetsIncrement> selectDbzConsumerOffsetsIncrement(OffsetsParam param);

  public int deleteDbzConsumerOffsetsHistoryOld(Date timestamp);
}

