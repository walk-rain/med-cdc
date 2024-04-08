package com.ruoyi.project.alert.mapper;

import java.util.List;
import com.ruoyi.project.alert.domain.ProcessMonitorConfig;

/**
 * 进程监控配置Mapper接口
 *
 * @author ruoyi
 * @date 2024-04-03
 */
public interface ProcessMonitorConfigMapper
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
   * 删除进程监控配置
   *
   * @param id 进程监控配置主键
   * @return 结果
   */
  public int deleteProcessMonitorConfigById(Long id);

  /**
   * 批量删除进程监控配置
   *
   * @param ids 需要删除的数据主键集合
   * @return 结果
   */
  public int deleteProcessMonitorConfigByIds(Long[] ids);

  public ProcessMonitorConfig selectProcessMonitorConfigByOgg(Integer id);

  public ProcessMonitorConfig selectProcessMonitorConfigByDebezium(Long id);

  public int deleteProcessMonitorConfigByOgg(Integer[] id);

  public int deleteProcessMonitorConfigByDebezium(Long[] id);
}

