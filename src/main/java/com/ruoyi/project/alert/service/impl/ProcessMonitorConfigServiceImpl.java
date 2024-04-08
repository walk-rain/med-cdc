package com.ruoyi.project.alert.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.project.dbz.service.IDbzConnectorsService;
import com.ruoyi.project.ogg.service.IOggSyncProcessService;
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

  @Autowired
  private IOggSyncProcessService oggSyncProcessService;

  @Autowired
  private IDbzConnectorsService dbzConnectorsService;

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
    oggSyncProcessService.modifyProcess();
    dbzConnectorsService.getConnectors();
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
    ProcessMonitorConfig config = null;
    if ("ogg".equalsIgnoreCase(processMonitorConfig.getSyncType())) {
      config = processMonitorConfigMapper.selectProcessMonitorConfigByOgg(processMonitorConfig.getOggSyncProcessId());
    } else if ("debezium".equalsIgnoreCase(processMonitorConfig.getSyncType())) {
      config = processMonitorConfigMapper.selectProcessMonitorConfigByDebezium(processMonitorConfig.getDbzConnectorId());
    }
    if ((config != null) && (config.getId() != null)) {
      processMonitorConfig.setId(config.getId());
      return updateProcessMonitorConfig(processMonitorConfig);
    } else {
      processMonitorConfig.setCreateTime(DateUtils.getNowDate());
      return processMonitorConfigMapper.insertProcessMonitorConfig(processMonitorConfig);
    }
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

  @Override
  public int deleteProcessMonitorConfigByOgg(Integer[] ids) {
    return processMonitorConfigMapper.deleteProcessMonitorConfigByOgg(ids);
  }

  @Override
  public int deleteProcessMonitorConfigByDebezium(Long[] ids) {
    return processMonitorConfigMapper.deleteProcessMonitorConfigByDebezium(ids);
  }
}

