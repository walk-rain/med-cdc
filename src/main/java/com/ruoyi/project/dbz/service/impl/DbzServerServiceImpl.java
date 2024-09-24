package com.ruoyi.project.dbz.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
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
}

