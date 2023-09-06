package com.ruoyi.project.dbz.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.project.dbz.mapper.DbzConnectorsMapper;
import com.ruoyi.project.dbz.domain.DbzConnectors;
import com.ruoyi.project.dbz.service.IDbzConnectorsService;

/**
 * 同步进程Service业务层处理
 *
 * @author ruoyi
 * @date 2023-08-03
 */
@Service
public class DbzConnectorsServiceImpl implements IDbzConnectorsService
{
  @Autowired
  private DbzConnectorsMapper dbzConnectorsMapper;

  /**
   * 查询同步进程
   *
   * @param id 同步进程主键
   * @return 同步进程
   */
  @Override
  public DbzConnectors selectDbzConnectorsById(Long id)
  {
    return dbzConnectorsMapper.selectDbzConnectorsById(id);
  }

  /**
   * 查询同步进程列表
   *
   * @param dbzConnectors 同步进程
   * @return 同步进程
   */
  @Override
  public List<DbzConnectors> selectDbzConnectorsList(DbzConnectors dbzConnectors)
  {
    return dbzConnectorsMapper.selectDbzConnectorsList(dbzConnectors);
  }

  /**
   * 新增同步进程
   *
   * @param dbzConnectors 同步进程
   * @return 结果
   */
  @Override
  public int insertDbzConnectors(DbzConnectors dbzConnectors)
  {
    dbzConnectors.setCreateTime(DateUtils.getNowDate());
    return dbzConnectorsMapper.insertDbzConnectors(dbzConnectors);
  }

  @Override
  public int insertOrUpdateDbzConnectors(DbzConnectors dbzConnectors)
  {
    dbzConnectors.setCreateTime(DateUtils.getNowDate());
    dbzConnectors.setClusterId(17l);
    return dbzConnectorsMapper.insertOrUpdateDbzConnectors(dbzConnectors);
  }

  /**
   * 修改同步进程
   *
   * @param dbzConnectors 同步进程
   * @return 结果
   */
  @Override
  public int updateDbzConnectors(DbzConnectors dbzConnectors)
  {
    dbzConnectors.setUpdateTime(DateUtils.getNowDate());
    return dbzConnectorsMapper.updateDbzConnectors(dbzConnectors);
  }

  /**
   * 批量删除同步进程
   *
   * @param ids 需要删除的同步进程主键
   * @return 结果
   */
  @Override
  public int deleteDbzConnectorsByIds(Long[] ids)
  {
    return dbzConnectorsMapper.deleteDbzConnectorsByIds(ids);
  }

  /**
   * 删除同步进程信息
   *
   * @param id 同步进程主键
   * @return 结果
   */
  @Override
  public int deleteDbzConnectorsById(Long id)
  {
    return dbzConnectorsMapper.deleteDbzConnectorsById(id);
  }
}
