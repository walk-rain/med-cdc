package com.ruoyi.project.ogg.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.framework.aspectj.lang.annotation.Excel;
import com.ruoyi.framework.web.domain.BaseEntity;

/**
 * ogg同步进程对象 ogg_sync_process
 *
 * @author ruoyi
 * @date 2024-03-30
 */
public class OggSyncProcess extends BaseEntity
{
  private static final long serialVersionUID = 1L;

  /** 主键 */
  private Long id;

  /** 进程名称 */
  @Excel(name = "进程名称")
  private String processName;

  /** 业务名称 */
  @Excel(name = "业务名称")
  private String bizDesc;

  /** 进程类型 */
  @Excel(name = "进程类型")
  private String processType;

  /** 进程状态 */
  @Excel(name = "进程状态")
  private String processStatus;

  /** 审计时间 */
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  @Excel(name = "审计时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
  private Date auditTime;

  /** 上次同步时间 */
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  @Excel(name = "上次同步时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
  private Date lastSyncTime;

  /** 部署信息id */
  @Excel(name = "部署信息id")
  private Long oggSyncInfoId;

  public void setId(Long id)
  {
    this.id = id;
  }

  public Long getId()
  {
    return id;
  }
  public void setProcessName(String processName)
  {
    this.processName = processName;
  }

  public String getProcessName()
  {
    return processName;
  }
  public void setProcessType(String processType)
  {
    this.processType = processType;
  }

  public String getBizDesc() {
    return bizDesc;
  }

  public void setBizDesc(String bizDesc) {
    this.bizDesc = bizDesc;
  }

  public String getProcessType()
  {
    return processType;
  }
  public void setProcessStatus(String processStatus)
  {
    this.processStatus = processStatus;
  }

  public String getProcessStatus()
  {
    return processStatus;
  }
  public void setAuditTime(Date auditTime)
  {
    this.auditTime = auditTime;
  }

  public Date getAuditTime()
  {
    return auditTime;
  }
  public void setLastSyncTime(Date lastSyncTime)
  {
    this.lastSyncTime = lastSyncTime;
  }

  public Date getLastSyncTime()
  {
    return lastSyncTime;
  }
  public void setOggSyncInfoId(Long oggSyncInfoId)
  {
    this.oggSyncInfoId = oggSyncInfoId;
  }

  public Long getOggSyncInfoId()
  {
    return oggSyncInfoId;
  }

  @Override
  public String toString() {
    return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
        .append("id", getId())
        .append("processName", getProcessName())
        .append("bizDesc", getBizDesc())
        .append("processType", getProcessType())
        .append("processStatus", getProcessStatus())
        .append("auditTime", getAuditTime())
        .append("lastSyncTime", getLastSyncTime())
        .append("oggSyncInfoId", getOggSyncInfoId())
        .append("createBy", getCreateBy())
        .append("createTime", getCreateTime())
        .append("updateBy", getUpdateBy())
        .append("updateTime", getUpdateTime())
        .toString();
  }
}
