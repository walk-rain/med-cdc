package com.ruoyi.project.alert.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.project.alert.mapper.ProcessMonitorConfigMapper;
import com.ruoyi.project.alert.domain.ProcessMonitorConfig;
import com.ruoyi.project.alert.service.IProcessMonitorConfigService;

/**
 * 进程监控配置Service业务层处理
 *
 * @author ruoyi
 * @date 2024-04-03
 */
@Service
public class ProcessMonitorConfigServiceImpl implements IProcessMonitorConfigService
{
  @Autowired
  private ProcessMonitorConfigMapper processMonitorConfigMapper;

  /**
   * 查询进程监控配置
   *
   * @param id 进程监控配置主键
   * @return 进程监控配置
   */
  @Override
  public ProcessMonitorConfig selectProcessMonitorConfigById(Long id)
  {
    return processMonitorConfigMapper.selectProcessMonitorConfigById(id);
  }

  /**
   * 查询进程监控配置列表
   *
   * @param processMonitorConfig 进程监控配置
   * @return 进程监控配置
   */
  @Override
  public List<ProcessMonitorConfig> selectProcessMonitorConfigList(ProcessMonitorConfig processMonitorConfig)
  {
    return processMonitorConfigMapper.selectProcessMonitorConfigList(processMonitorConfig);
  }

  /**
   * 新增进程监控配置
   *
   * @param processMonitorConfig 进程监控配置
   * @return 结果
   */
  @Override
  public int insertProcessMonitorConfig(ProcessMonitorConfig processMonitorConfig)
  {
    processMonitorConfig.setCreateTime(DateUtils.getNowDate());
    return processMonitorConfigMapper.insertProcessMonitorConfig(processMonitorConfig);
  }

  /**
   * 修改进程监控配置
   *
   * @param processMonitorConfig 进程监控配置
   * @return 结果
   */
  @Override
  public int updateProcessMonitorConfig(ProcessMonitorConfig processMonitorConfig)
  {
    processMonitorConfig.setUpdateTime(DateUtils.getNowDate());
    return processMonitorConfigMapper.updateProcessMonitorConfig(processMonitorConfig);
  }

  /**
   * 批量删除进程监控配置
   *
   * @param ids 需要删除的进程监控配置主键
   * @return 结果
   */
  @Override
  public int deleteProcessMonitorConfigByIds(Long[] ids)
  {
    return processMonitorConfigMapper.deleteProcessMonitorConfigByIds(ids);
  }

  /**
   * 删除进程监控配置信息
   *
   * @param id 进程监控配置主键
   * @return 结果
   */
  @Override
  public int deleteProcessMonitorConfigById(Long id)
  {
    return processMonitorConfigMapper.deleteProcessMonitorConfigById(id);
  }

  @Override
  public int updateAlertStatus(ProcessMonitorConfig processMonitorConfig) {
    return processMonitorConfigMapper.updateProcessMonitorConfig(processMonitorConfig);
  }
}

