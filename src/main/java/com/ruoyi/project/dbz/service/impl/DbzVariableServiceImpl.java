package com.ruoyi.project.dbz.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.project.dbz.mapper.DbzVariableMapper;
import com.ruoyi.project.dbz.domain.DbzVariable;
import com.ruoyi.project.dbz.service.IDbzVariableService;

/**
 * 变量信息Service业务层处理
 *
 * @author ruoyi
 * @date 2024-04-15
 */
@Service
public class DbzVariableServiceImpl implements IDbzVariableService
{
  @Autowired
  private DbzVariableMapper dbzVariableMapper;

  /**
   * 查询变量信息
   *
   * @param id 变量信息主键
   * @return 变量信息
   */
  @Override
  public DbzVariable selectDbzVariableById(Long id)
  {
    return dbzVariableMapper.selectDbzVariableById(id);
  }

  /**
   * 查询变量信息列表
   *
   * @param dbzVariable 变量信息
   * @return 变量信息
   */
  @Override
  public List<DbzVariable> selectDbzVariableList(DbzVariable dbzVariable)
  {
    return dbzVariableMapper.selectDbzVariableList(dbzVariable);
  }

  /**
   * 新增变量信息
   *
   * @param dbzVariable 变量信息
   * @return 结果
   */
  @Override
  public int insertDbzVariable(DbzVariable dbzVariable)
  {
    dbzVariable.setCreateTime(DateUtils.getNowDate());
    return dbzVariableMapper.insertDbzVariable(dbzVariable);
  }

  /**
   * 修改变量信息
   *
   * @param dbzVariable 变量信息
   * @return 结果
   */
  @Override
  public int updateDbzVariable(DbzVariable dbzVariable)
  {
    dbzVariable.setUpdateTime(DateUtils.getNowDate());
    return dbzVariableMapper.updateDbzVariable(dbzVariable);
  }

  /**
   * 批量删除变量信息
   *
   * @param ids 需要删除的变量信息主键
   * @return 结果
   */
  @Override
  public int deleteDbzVariableByIds(Long[] ids)
  {
    return dbzVariableMapper.deleteDbzVariableByIds(ids);
  }

  /**
   * 删除变量信息信息
   *
   * @param id 变量信息主键
   * @return 结果
   */
  @Override
  public int deleteDbzVariableById(Long id)
  {
    return dbzVariableMapper.deleteDbzVariableById(id);
  }

  @Override
  public int updateVariableValue(DbzVariable dbzVariable, String value) {
    int count = 0;
    for (DbzVariable item : selectDbzVariableList(dbzVariable)) {
      item.setVariableValue(value);
      updateDbzVariable(item);
      count ++;
    }
    return count;
  }

  @Override
  public DbzVariable selectDbzVariableByClusterAndName(Long clusterId, String variableName) {
    return dbzVariableMapper.selectDbzVariableByClusterAndName(clusterId, variableName);
  }
}
