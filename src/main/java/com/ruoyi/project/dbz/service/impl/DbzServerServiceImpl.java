package com.ruoyi.project.dbz.service.impl;

import java.util.ArrayList;
import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.project.dbz.api.CpuUsageInfo;
import com.ruoyi.project.dbz.api.FileSystemInfo;
import com.ruoyi.project.dbz.api.MemoryUsageInfo;
import com.ruoyi.project.dbz.api.RemoteServerManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.project.dbz.mapper.DbzServerMapper;
import com.ruoyi.project.dbz.domain.DbzServer;
import com.ruoyi.project.dbz.service.IDbzServerService;

/**
 * 服务器信息Service业务层处理
 *
 * @author ruoyi
 * @date 2024-09-24
 */
@Service
public class DbzServerServiceImpl implements IDbzServerService
{
  @Autowired
  private DbzServerMapper dbzServerMapper;

  /**
   * 查询服务器信息
   *
   * @param id 服务器信息主键
   * @return 服务器信息
   */
  @Override
  public DbzServer selectDbzServerById(Long id)
  {
    return dbzServerMapper.selectDbzServerById(id);
  }

  /**
   * 查询服务器信息列表
   *
   * @param dbzServer 服务器信息
   * @return 服务器信息
   */
  @Override
  public List<DbzServer> selectDbzServerList(DbzServer dbzServer)
  {
    return dbzServerMapper.selectDbzServerList(dbzServer);
  }

  /**
   * 新增服务器信息
   *
   * @param dbzServer 服务器信息
   * @return 结果
   */
  @Override
  public int insertDbzServer(DbzServer dbzServer)
  {
    dbzServer.setCreateTime(DateUtils.getNowDate());
    return dbzServerMapper.insertDbzServer(dbzServer);
  }

  /**
   * 修改服务器信息
   *
   * @param dbzServer 服务器信息
   * @return 结果
   */
  @Override
  public int updateDbzServer(DbzServer dbzServer)
  {
    dbzServer.setUpdateTime(DateUtils.getNowDate());
    return dbzServerMapper.updateDbzServer(dbzServer);
  }

  /**
   * 批量删除服务器信息
   *
   * @param ids 需要删除的服务器信息主键
   * @return 结果
   */
  @Override
  public int deleteDbzServerByIds(Long[] ids)
  {
    return dbzServerMapper.deleteDbzServerByIds(ids);
  }

  /**
   * 删除服务器信息信息
   *
   * @param id 服务器信息主键
   * @return 结果
   */
  @Override
  public int deleteDbzServerById(Long id)
  {
    return dbzServerMapper.deleteDbzServerById(id);
  }

  @Override
  public List<FileSystemInfo> getFileSystemInfos(Long id) {
    DbzServer dbzServer = selectDbzServerById(id);
    List<FileSystemInfo> result = new ArrayList<>();
    if ((dbzServer != null) && ("linux".equalsIgnoreCase(dbzServer.getType()))) {
      RemoteServerManager serverManager = new RemoteServerManager(dbzServer);
      try {
        result = serverManager.getFileSystemInfo();
      } catch (Exception e) {
        e.printStackTrace();
      }
    }
    return result;
  }

  @Override
  public CpuUsageInfo getCpuUsageInfo(Long id) {
    DbzServer dbzServer = selectDbzServerById(id);
    if ((dbzServer != null) && ("linux".equalsIgnoreCase(dbzServer.getType()))) {
      RemoteServerManager serverManager = new RemoteServerManager(dbzServer);
      try {
        return serverManager.getCpuUsage();
      } catch (Exception e) {
        e.printStackTrace();
      }
    }
    return null;
  }

  @Override
  public MemoryUsageInfo getMemoryUsageInfo(Long id) {
    DbzServer dbzServer = selectDbzServerById(id);
    if ((dbzServer != null) && ("linux".equalsIgnoreCase(dbzServer.getType()))) {
      RemoteServerManager serverManager = new RemoteServerManager(dbzServer);
      try {
        return serverManager.getMemoryUsage();
      } catch (Exception e) {
        e.printStackTrace();
      }
    }
    return null;
  }
}

