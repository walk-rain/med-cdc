package com.ruoyi.project.dbz.service;

import java.util.List;
import com.ruoyi.project.dbz.domain.DbzSchemaChange;

/**
 * 结构跟踪Service接口
 *
 * @author ruoyi
 * @date 2024-05-31
 */
public interface IDbzSchemaChangeService
{
  /**
   * 查询结构跟踪
   *
   * @param id 结构跟踪主键
   * @return 结构跟踪
   */
  public DbzSchemaChange selectDbzSchemaChangeById(Long id);

  /**
   * 查询结构跟踪列表
   *
   * @param dbzSchemaChange 结构跟踪
   * @return 结构跟踪集合
   */
  public List<DbzSchemaChange> selectDbzSchemaChangeList(DbzSchemaChange dbzSchemaChange);

  /**
   * 新增结构跟踪
   *
   * @param dbzSchemaChange 结构跟踪
   * @return 结果
   */
  public int insertDbzSchemaChange(DbzSchemaChange dbzSchemaChange);

  /**
   * 修改结构跟踪
   *
   * @param dbzSchemaChange 结构跟踪
   * @return 结果
   */
  public int updateDbzSchemaChange(DbzSchemaChange dbzSchemaChange);

  /**
   * 批量删除结构跟踪
   *
   * @param ids 需要删除的结构跟踪主键集合
   * @return 结果
   */
  public int deleteDbzSchemaChangeByIds(Long[] ids);

  /**
   * 删除结构跟踪信息
   *
   * @param id 结构跟踪主键
   * @return 结果
   */
  public int deleteDbzSchemaChangeById(Long id);

  public DbzSchemaChange selectDbzSchemaChangeByUniqueCols(DbzSchemaChange dbzSchemaChange);

  public void getSchemaChangesFromClusterAndSave(Long clusterId, boolean isFromBeginning);

  public void truncateDbzSchemaChange();

  public void truncateDbzSchemaChangeCascade();

}

