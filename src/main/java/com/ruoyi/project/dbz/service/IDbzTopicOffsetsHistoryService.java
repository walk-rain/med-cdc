package com.ruoyi.project.dbz.service;

import java.util.Date;
import java.util.List;
import com.ruoyi.project.dbz.domain.DbzTopicOffsetsHistory;
import com.ruoyi.project.dbz.domain.DbzTopicOffsetsIncrement;
import com.ruoyi.project.dbz.domain.OffsetsParam;

/**
 * 主题偏移量历史记录Service接口
 *
 * @author ruoyi
 * @date 2024-05-24
 */
public interface IDbzTopicOffsetsHistoryService
{
  /**
   * 查询主题偏移量历史记录
   *
   * @param id 主题偏移量历史记录主键
   * @return 主题偏移量历史记录
   */
  public DbzTopicOffsetsHistory selectDbzTopicOffsetsHistoryById(Long id);

  /**
   * 查询主题偏移量历史记录列表
   *
   * @param dbzTopicOffsetsHistory 主题偏移量历史记录
   * @return 主题偏移量历史记录集合
   */
  public List<DbzTopicOffsetsHistory> selectDbzTopicOffsetsHistoryList(DbzTopicOffsetsHistory dbzTopicOffsetsHistory);

  /**
   * 新增主题偏移量历史记录
   *
   * @param dbzTopicOffsetsHistory 主题偏移量历史记录
   * @return 结果
   */
  public int insertDbzTopicOffsetsHistory(DbzTopicOffsetsHistory dbzTopicOffsetsHistory);

  /**
   * 修改主题偏移量历史记录
   *
   * @param dbzTopicOffsetsHistory 主题偏移量历史记录
   * @return 结果
   */
  public int updateDbzTopicOffsetsHistory(DbzTopicOffsetsHistory dbzTopicOffsetsHistory);

  /**
   * 批量删除主题偏移量历史记录
   *
   * @param ids 需要删除的主题偏移量历史记录主键集合
   * @return 结果
   */
  public int deleteDbzTopicOffsetsHistoryByIds(Long[] ids);

  /**
   * 删除主题偏移量历史记录信息
   *
   * @param id 主题偏移量历史记录主键
   * @return 结果
   */
  public int deleteDbzTopicOffsetsHistoryById(Long id);

  public void receiveTopicOffsetsFromCluster(Long clusterId);

  public List<DbzTopicOffsetsIncrement> selectDbzTopicOffsetsIncrement(OffsetsParam param);

  public int deleteDbzTopicOffsetsHistoryOld(Date timestamp);
}
