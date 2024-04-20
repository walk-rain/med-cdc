package com.ruoyi.project.dbz.service;

import java.util.List;
import com.ruoyi.project.dbz.domain.DbzConnectOffsets;

/**
 * connect偏移量信息缓存Service接口
 *
 * @author ruoyi
 * @date 2024-04-15
 */
public interface IDbzConnectOffsetsService
{
  /**
   * 查询connect偏移量信息缓存
   *
   * @param id connect偏移量信息缓存主键
   * @return connect偏移量信息缓存
   */
  public DbzConnectOffsets selectDbzConnectOffsetsById(Long id);

  /**
   * 查询connect偏移量信息缓存列表
   *
   * @param dbzConnectOffsets connect偏移量信息缓存
   * @return connect偏移量信息缓存集合
   */
  public List<DbzConnectOffsets> selectDbzConnectOffsetsList(DbzConnectOffsets dbzConnectOffsets);

  public DbzConnectOffsets selectDbzConnectOffsetsByKey(Long clusterId, String key);

  /**
   * 新增connect偏移量信息缓存
   *
   * @param dbzConnectOffsets connect偏移量信息缓存
   * @return 结果
   */
  public int insertDbzConnectOffsets(DbzConnectOffsets dbzConnectOffsets);

  /**
   * 修改connect偏移量信息缓存
   *
   * @param dbzConnectOffsets connect偏移量信息缓存
   * @return 结果
   */
  public int updateDbzConnectOffsets(DbzConnectOffsets dbzConnectOffsets);

  public int upsertDbzConnectOffsetsByKey(DbzConnectOffsets dbzConnectOffsets);

  /**
   * 批量删除connect偏移量信息缓存
   *
   * @param ids 需要删除的connect偏移量信息缓存主键集合
   * @return 结果
   */
  public int deleteDbzConnectOffsetsByIds(Long[] ids);

  /**
   * 删除connect偏移量信息缓存信息
   *
   * @param id connect偏移量信息缓存主键
   * @return 结果
   */
  public int deleteDbzConnectOffsetsById(Long id);

  public void getAllConnectOffsets(Long clusterId);

  public void truncateDbzConnectOffsets();
}

