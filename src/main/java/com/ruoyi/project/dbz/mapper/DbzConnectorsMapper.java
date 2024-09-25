package com.ruoyi.project.dbz.mapper;

import java.util.List;
import java.util.Map;

import com.ruoyi.project.dbz.domain.ConnectorParam;
import com.ruoyi.project.dbz.domain.DbzConnectors;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 同步进程Mapper接口
 *
 * @author ruoyi
 * @date 2023-08-03
 */
public interface DbzConnectorsMapper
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
   * 删除同步进程
   *
   * @param id 同步进程主键
   * @return 结果
   */
  public int deleteDbzConnectorsById(Long id);

  public int deleteDbzConnectorsByName(String name);

  public int deleteDbzConnectorsNameExcept(String[] names);

  /**
   * 批量删除同步进程
   *
   * @param ids 需要删除的数据主键集合
   * @return 结果
   */
  public int deleteDbzConnectorsByIds(Long[] ids);

  public int delMarkDbzConnectorsById(Long id);

  public int delMarkDbzConnectorsByName(String name);

  public int delMarkDbzConnectorsNameExcept(String[] names);

  public int delMarkDbzConnectorsByIds(Long[] ids);

  @Select("SELECT state, COUNT(*) as count FROM dbz_connectors WHERE cluster_id = #{clusterId} and deleted != true GROUP BY state")
  List<Map<String, Object>> getStateCountByClusterId(@Param("clusterId") Long clusterId);

  public Long[] selectDbzConnectorIdsByName(ConnectorParam connectorParam);

  public List<DbzConnectors> selectDbzConnectorsByState(ConnectorParam connectorParam);
}
