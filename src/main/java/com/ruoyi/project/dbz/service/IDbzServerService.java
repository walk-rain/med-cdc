package com.ruoyi.project.dbz.service;

import java.util.List;

import com.ruoyi.project.dbz.api.CpuUsageInfo;
import com.ruoyi.project.dbz.api.FileSystemInfo;
import com.ruoyi.project.dbz.api.MemoryUsageInfo;
import com.ruoyi.project.dbz.domain.DbzServer;

/**
 * 服务器信息Service接口
 *
 * @author ruoyi
 * @date 2024-09-24
 */
public interface IDbzServerService
{
  /**
   * 查询服务器信息
   *
   * @param id 服务器信息主键
   * @return 服务器信息
   */
  public DbzServer selectDbzServerById(Long id);

  /**
   * 查询服务器信息列表
   *
   * @param dbzServer 服务器信息
   * @return 服务器信息集合
   */
  public List<DbzServer> selectDbzServerList(DbzServer dbzServer);

  /**
   * 新增服务器信息
   *
   * @param dbzServer 服务器信息
   * @return 结果
   */
  public int insertDbzServer(DbzServer dbzServer);

  /**
   * 修改服务器信息
   *
   * @param dbzServer 服务器信息
   * @return 结果
   */
  public int updateDbzServer(DbzServer dbzServer);

  /**
   * 批量删除服务器信息
   *
   * @param ids 需要删除的服务器信息主键集合
   * @return 结果
   */
  public int deleteDbzServerByIds(Long[] ids);

  /**
   * 删除服务器信息信息
   *
   * @param id 服务器信息主键
   * @return 结果
   */
  public int deleteDbzServerById(Long id);

  public List<FileSystemInfo> getFileSystemInfos(Long id);

  public CpuUsageInfo getCpuUsageInfo(Long id);

  public MemoryUsageInfo getMemoryUsageInfo(Long id);
}

