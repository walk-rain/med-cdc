package com.ruoyi.project.dbz.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.project.dbz.mapper.DbzSchemaChangeColumnMapper;
import com.ruoyi.project.dbz.domain.DbzSchemaChangeColumn;
import com.ruoyi.project.dbz.service.IDbzSchemaChangeColumnService;

/**
 * 结构跟踪字段信息Service业务层处理
 *
 * @author ruoyi
 * @date 2024-06-06
 */
@Service
public class DbzSchemaChangeColumnServiceImpl implements IDbzSchemaChangeColumnService
{
  @Autowired
  private DbzSchemaChangeColumnMapper dbzSchemaChangeColumnMapper;

  /**
   * 查询结构跟踪字段信息
   *
   * @param id 结构跟踪字段信息主键
   * @return 结构跟踪字段信息
   */
  @Override
  public DbzSchemaChangeColumn selectDbzSchemaChangeColumnById(Long id)
  {
    return dbzSchemaChangeColumnMapper.selectDbzSchemaChangeColumnById(id);
  }

  /**
   * 查询结构跟踪字段信息列表
   *
   * @param dbzSchemaChangeColumn 结构跟踪字段信息
   * @return 结构跟踪字段信息
   */
  @Override
  public List<DbzSchemaChangeColumn> selectDbzSchemaChangeColumnList(DbzSchemaChangeColumn dbzSchemaChangeColumn)
  {
    return dbzSchemaChangeColumnMapper.selectDbzSchemaChangeColumnList(dbzSchemaChangeColumn);
  }

  /**
   * 新增结构跟踪字段信息
   *
   * @param dbzSchemaChangeColumn 结构跟踪字段信息
   * @return 结果
   */
  @Override
  public int insertDbzSchemaChangeColumn(DbzSchemaChangeColumn dbzSchemaChangeColumn)
  {
    dbzSchemaChangeColumn.setCreateTime(DateUtils.getNowDate());
    return dbzSchemaChangeColumnMapper.insertDbzSchemaChangeColumn(dbzSchemaChangeColumn);
  }

  /**
   * 修改结构跟踪字段信息
   *
   * @param dbzSchemaChangeColumn 结构跟踪字段信息
   * @return 结果
   */
  @Override
  public int updateDbzSchemaChangeColumn(DbzSchemaChangeColumn dbzSchemaChangeColumn)
  {
    dbzSchemaChangeColumn.setUpdateTime(DateUtils.getNowDate());
    return dbzSchemaChangeColumnMapper.updateDbzSchemaChangeColumn(dbzSchemaChangeColumn);
  }

  /**
   * 批量删除结构跟踪字段信息
   *
   * @param ids 需要删除的结构跟踪字段信息主键
   * @return 结果
   */
  @Override
  public int deleteDbzSchemaChangeColumnByIds(Long[] ids)
  {
    return dbzSchemaChangeColumnMapper.deleteDbzSchemaChangeColumnByIds(ids);
  }

  /**
   * 删除结构跟踪字段信息信息
   *
   * @param id 结构跟踪字段信息主键
   * @return 结果
   */
  @Override
  public int deleteDbzSchemaChangeColumnById(Long id)
  {
    return dbzSchemaChangeColumnMapper.deleteDbzSchemaChangeColumnById(id);
  }

  @Override
  public void truncateDbzSchemaChangeColumn() {
    dbzSchemaChangeColumnMapper.truncateDbzSchemaChangeColumn();
  }
}
