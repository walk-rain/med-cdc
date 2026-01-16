package com.ruoyi.project.alert.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.framework.aspectj.lang.annotation.Excel;
import com.ruoyi.framework.web.domain.BaseEntity;

import java.util.Date;

/**
 * 进程监控配置对象 process_monitor_config
 *
 * @author ruoyi
 * @date 2024-04-03
 */
public class ProcessMonitorConfig extends BaseEntity
{
  private static final long serialVersionUID = 1L;

  /** 主键 */
  private Integer id;

  /** 同步类型 */
  @Excel(name = "同步类型")
  private String syncType;

  /** ogg同步进程id */
  @Excel(name = "ogg同步进程id")
  private Integer oggSyncProcessId;

  /** debezium同步id */
  @Excel(name = "debezium同步id")
  private Long dbzConnectorId;

  /** 监控总开关 */
  @Excel(name = "监控总开关")
  private String monitorSwitch;

  /** 状态监控开关 */
  @Excel(name = "状态监控开关")
  private String statusMonitorSwitch;

  /** 延迟监控开关 */
  @Excel(name = "延迟监控开关")
  private String latencyMonitorSwitch;

  /** 延迟阈值 */
  @Excel(name = "延迟阈值")
  private Long latencyThreshold;

  private String deployment;

  private String processName;

  private String bizDesc;

  private String state;

  private Date auditTime;

  public void setId(Integer id)
  {
    this.id = id;
  }

  public Integer getId()
  {
    return id;
  }
  public void setSyncType(String syncType)
  {
    this.syncType = syncType;
  }

  public String getSyncType()
  {
    return syncType;
  }
  public void setOggSyncProcessId(Integer oggSyncProcessId)
  {
    this.oggSyncProcessId = oggSyncProcessId;
  }

  public Integer getOggSyncProcessId()
  {
    return oggSyncProcessId;
  }
  public void setDbzConnectorId(Long dbzConnectorId)
  {
    this.dbzConnectorId = dbzConnectorId;
  }

  public Long getDbzConnectorId()
  {
    return dbzConnectorId;
  }
  public void setMonitorSwitch(String monitorSwitch)
  {
    this.monitorSwitch = monitorSwitch;
  }

  public String getMonitorSwitch()
  {
    return monitorSwitch;
  }
  public void setStatusMonitorSwitch(String statusMonitorSwitch)
  {
    this.statusMonitorSwitch = statusMonitorSwitch;
  }

  public String getStatusMonitorSwitch()
  {
    return statusMonitorSwitch;
  }
  public void setLatencyMonitorSwitch(String latencyMonitorSwitch)
  {
    this.latencyMonitorSwitch = latencyMonitorSwitch;
  }

  public String getLatencyMonitorSwitch()
  {
    return latencyMonitorSwitch;
  }
  public void setLatencyThreshold(Long latencyThreshold)
  {
    this.latencyThreshold = latencyThreshold;
  }

  public Long getLatencyThreshold()
  {
    return latencyThreshold;
  }

  public String getDeployment() {
    return deployment;
  }

  public void setDeployment(String deployment) {
    this.deployment = deployment;
  }

  public String getProcessName() {
    return processName;
  }

  public void setProcessName(String processName) {
    this.processName = processName;
  }

  public String getState() {
    return state;
  }

  public void setState(String state) {
    this.state = state;
  }

  public Date getAuditTime() {
    return auditTime;
  }

  public void setAuditTime(Date auditTime) {
    this.auditTime = auditTime;
  }

  public String getBizDesc() {
    return bizDesc;
  }

  public void setBizDesc(String bizDesc) {
    this.bizDesc = bizDesc;
  }

  @Override
  public String toString() {
    return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
        .append("id", getId())
        .append("syncType", getSyncType())
        .append("oggSyncProcessId", getOggSyncProcessId())
        .append("dbzConnectorId", getDbzConnectorId())
        .append("monitorSwitch", getMonitorSwitch())
        .append("statusMonitorSwitch", getStatusMonitorSwitch())
        .append("latencyMonitorSwitch", getLatencyMonitorSwitch())
        .append("latencyThreshold", getLatencyThreshold())
        .append("createBy", getCreateBy())
        .append("createTime", getCreateTime())
        .append("updateBy", getUpdateBy())
        .append("updateTime", getUpdateTime())
        .toString();
  }
}

