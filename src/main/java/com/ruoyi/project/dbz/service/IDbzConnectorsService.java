package com.ruoyi.project.dbz.service;

import java.util.List;

import com.ruoyi.project.dbz.domain.ConnectorParam;
import com.ruoyi.project.dbz.domain.DbzConnectors;
import com.ruoyi.project.dbz.domain.DbzConnectorsCount;

/**
 * 同步进程Service接口
 *
 * @author ruoyi
 * @date 2023-08-03
 */
public interface IDbzConnectorsService
{
  /**
   * 查询同步进程
   *
   * @param id 同步进程主键
   * @return 同步进程
   */
  public DbzConnectors selectDbzConnectorsById(Long id);

  public DbzConnectors selectDbzConnectorsByName(String name);

  /**
   * 查询同步进程列表
   *
   * @param dbzConnectors 同步进程
   * @return 同步进程集合
   */
  public List<DbzConnectors> selectDbzConnectorsList(DbzConnectors dbzConnectors);

  /**
   * 新增同步进程
   *
   * @param dbzConnectors 同步进程
   * @return 结果
   */
  public int insertDbzConnectors(DbzConnectors dbzConnectors);

  public int insertOrUpdateDbzConnectors(DbzConnectors dbzConnectors);

  /**
   * 修改同步进程
   *
   * @param dbzConnectors 同步进程
   * @return 结果
   */
  public int updateDbzConnectors(DbzConnectors dbzConnectors);

  /**
   * 批量删除同步进程
   *
   * @param ids 需要删除的同步进程主键集合
   * @return 结果
   */
  public int deleteDbzConnectorsByIds(Long[] ids);

  public int delMarkDbzConnectorsByIds(Long[] ids);

  /**
   * 删除同步进程信息
   *
   * @param id 同步进程主键
   * @return 结果
   */
  public int deleteDbzConnectorsById(Long id);

  public int deleteDbzConnectorsByName(String name);

  public int deleteDbzConnectorsNameExcept(String[] names);

  public int delMarkDbzConnectorsNameExcept(String[] names);

  public void getConnectors(Long clusterId);

  public void getConnectors(Long clusterId, String queryConnectorName);

  public void getConnectors(DbzConnectors dbzConnectors);

  public void getConnectors();

  public DbzConnectorsCount getStateCountByClusterId(Long clusterId);

  public Long[] selectDbzConnectorIdsByName(ConnectorParam connectorParam);

  public List<DbzConnectors> selectDbzConnectorsByState(ConnectorParam connectorParam);

  public boolean refreshDelay(Long clusterId);
}

