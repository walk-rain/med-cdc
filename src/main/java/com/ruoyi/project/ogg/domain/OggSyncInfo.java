package com.ruoyi.project.ogg.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.framework.aspectj.lang.annotation.Excel;
import com.ruoyi.framework.web.domain.BaseEntity;

/**
 * ogg部署信息对象 ogg_sync_info
 *
 * @author ruoyi
 * @date 2024-03-29
 */
public class OggSyncInfo extends BaseEntity
{
  private static final long serialVersionUID = 1L;

  /** 主键 */
  private Long id;

  /** 类型 */
  @Excel(name = "类型")
  private String syncType;

  /** 操作系统类型 */
  @Excel(name = "操作系统类型")
  private String serverType;

  /** 系统id */
  @Excel(name = "系统id")
  private Long systemId;

  /** 服务器ip */
  @Excel(name = "服务器ip")
  private String serverIp;

  /** ogg的manager端口 */
  @Excel(name = "ogg的manager端口")
  private Long oggManagerPort;

  /** ogg的安装目录 */
  @Excel(name = "ogg的安装目录")
  private String oggInstallDir;

  /** 数据库id */
  @Excel(name = "数据库id")
  private Long databaseId;

  /** 检查点表名 */
  @Excel(name = "检查点表名")
  private String checkpointTableName;

  /** 系统名称 */
  @Excel(name = "系统名称")
  private String systemName;

  /** 部署信息 */
  @Excel(name = "部署信息")
  private String syncInfo;

  public void setId(Long id)
  {
    this.id = id;
  }

  public Long getId()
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
  public void setServerType(String serverType)
  {
    this.serverType = serverType;
  }

  public String getServerType()
  {
    return serverType;
  }
  public void setSystemId(Long systemId)
  {
    this.systemId = systemId;
  }

  public Long getSystemId()
  {
    return systemId;
  }
  public void setServerIp(String serverIp)
  {
    this.serverIp = serverIp;
  }

  public String getServerIp()
  {
    return serverIp;
  }
  public void setOggManagerPort(Long oggManagerPort)
  {
    this.oggManagerPort = oggManagerPort;
  }

  public Long getOggManagerPort()
  {
    return oggManagerPort;
  }
  public void setOggInstallDir(String oggInstallDir)
  {
    this.oggInstallDir = oggInstallDir;
  }

  public String getOggInstallDir()
  {
    return oggInstallDir;
  }
  public void setDatabaseId(Long databaseId)
  {
    this.databaseId = databaseId;
  }

  public Long getDatabaseId()
  {
    return databaseId;
  }

  public String getSystemName() {
    return systemName;
  }

  public void setSystemName(String systemName) {
    this.systemName = systemName;
  }

  public String getSyncInfo() {
    return syncInfo;
  }

  public void setSyncInfo(String syncInfo) {
    this.syncInfo = syncInfo;
  }

  public String getCheckpointTableName() {
    return checkpointTableName;
  }

  public void setCheckpointTableName(String checkpointTableName) {
    this.checkpointTableName = checkpointTableName;
  }

  @Override
  public String toString() {
    return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
        .append("id", getId())
        .append("syncType", getSyncType())
        .append("serverType", getServerType())
        .append("systemId", getSystemId())
        .append("serverIp", getServerIp())
        .append("oggManagerPort", getOggManagerPort())
        .append("oggInstallDir", getOggInstallDir())
        .append("databaseId", getDatabaseId())
        .append("systemName", getSystemName())
        .append("syncInfo", getSyncInfo())
        .append("createTime", getCreateTime())
        .append("updateBy", getUpdateBy())
        .append("updateTime", getUpdateTime())
        .toString();
  }
}

