package com.ruoyi.project.alert.service;

import java.util.List;
import com.ruoyi.project.alert.domain.ProcessMonitorConfig;
import com.ruoyi.project.system.domain.SysUser;

/**
 * 进程监控配置Service接口
 *
 * @author ruoyi
 * @date 2024-04-03
 */
public interface IProcessMonitorConfigService
{
  /**
   * 查询进程监控配置
   *
   * @param id 进程监控配置主键
   * @return 进程监控配置
   */
  public ProcessMonitorConfig selectProcessMonitorConfigById(Long id);

  /**
   * 查询进程监控配置列表
   *
   * @param processMonitorConfig 进程监控配置
   * @return 进程监控配置集合
   */
  public List<ProcessMonitorConfig> selectProcessMonitorConfigList(ProcessMonitorConfig processMonitorConfig);

  /**
   * 新增进程监控配置
   *
   * @param processMonitorConfig 进程监控配置
   * @return 结果
   */
  public int insertProcessMonitorConfig(ProcessMonitorConfig processMonitorConfig);

  /**
   * 修改进程监控配置
   *
   * @param processMonitorConfig 进程监控配置
   * @return 结果
   */
  public int updateProcessMonitorConfig(ProcessMonitorConfig processMonitorConfig);

  /**
   * 批量删除进程监控配置
   *
   * @param ids 需要删除的进程监控配置主键集合
   * @return 结果
   */
  public int deleteProcessMonitorConfigByIds(Long[] ids);

  /**
   * 删除进程监控配置信息
   *
   * @param id 进程监控配置主键
   * @return 结果
   */
  public int deleteProcessMonitorConfigById(Long id);

  public int updateAlertStatus(ProcessMonitorConfig processMonitorConfig);

  public int deleteProcessMonitorConfigByOgg(Integer[] ids);

  public int deleteProcessMonitorConfigByDebezium(Long[] ids);
}

