package com.ruoyi.project.dbz.service;

import java.util.List;
import com.ruoyi.project.dbz.domain.DbzSchemaChangeColumn;

/**
 * 结构跟踪字段信息Service接口
 *
 * @author ruoyi
 * @date 2024-06-06
 */
public interface IDbzSchemaChangeColumnService
{
  /**
   * 查询结构跟踪字段信息
   *
   * @param id 结构跟踪字段信息主键
   * @return 结构跟踪字段信息
   */
  public DbzSchemaChangeColumn selectDbzSchemaChangeColumnById(Long id);

  /**
   * 查询结构跟踪字段信息列表
   *
   * @param dbzSchemaChangeColumn 结构跟踪字段信息
   * @return 结构跟踪字段信息集合
   */
  public List<DbzSchemaChangeColumn> selectDbzSchemaChangeColumnList(DbzSchemaChangeColumn dbzSchemaChangeColumn);

  /**
   * 新增结构跟踪字段信息
   *
   * @param dbzSchemaChangeColumn 结构跟踪字段信息
   * @return 结果
   */
  public int insertDbzSchemaChangeColumn(DbzSchemaChangeColumn dbzSchemaChangeColumn);

  /**
   * 修改结构跟踪字段信息
   *
   * @param dbzSchemaChangeColumn 结构跟踪字段信息
   * @return 结果
   */
  public int updateDbzSchemaChangeColumn(DbzSchemaChangeColumn dbzSchemaChangeColumn);

  /**
   * 批量删除结构跟踪字段信息
   *
   * @param ids 需要删除的结构跟踪字段信息主键集合
   * @return 结果
   */
  public int deleteDbzSchemaChangeColumnByIds(Long[] ids);

  /**
   * 删除结构跟踪字段信息信息
   *
   * @param id 结构跟踪字段信息主键
   * @return 结果
   */
  public int deleteDbzSchemaChangeColumnById(Long id);

  public void truncateDbzSchemaChangeColumn();
}
