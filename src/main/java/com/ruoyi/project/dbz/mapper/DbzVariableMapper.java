package com.ruoyi.project.dbz.mapper;

import java.util.List;
import com.ruoyi.project.dbz.domain.DbzVariable;

/**
 * 变量信息Mapper接口
 *
 * @author ruoyi
 * @date 2024-04-15
 */
public interface DbzVariableMapper
{
  /**
   * 查询变量信息
   *
   * @param id 变量信息主键
   * @return 变量信息
   */
  public DbzVariable selectDbzVariableById(Long id);

  /**
   * 查询变量信息列表
   *
   * @param dbzVariable 变量信息
   * @return 变量信息集合
   */
  public List<DbzVariable> selectDbzVariableList(DbzVariable dbzVariable);

  /**
   * 新增变量信息
   *
   * @param dbzVariable 变量信息
   * @return 结果
   */
  public int insertDbzVariable(DbzVariable dbzVariable);

  /**
   * 修改变量信息
   *
   * @param dbzVariable 变量信息
   * @return 结果
   */
  public int updateDbzVariable(DbzVariable dbzVariable);

  /**
   * 删除变量信息
   *
   * @param id 变量信息主键
   * @return 结果
   */
  public int deleteDbzVariableById(Long id);

  /**
   * 批量删除变量信息
   *
   * @param ids 需要删除的数据主键集合
   * @return 结果
   */
  public int deleteDbzVariableByIds(Long[] ids);

  public DbzVariable selectDbzVariableByClusterAndName(Long clusterId, String variableName);
}

