package com.ruoyi.project.dbz.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.framework.aspectj.lang.annotation.Excel;
import com.ruoyi.framework.web.domain.BaseEntity;

/**
 * 同步进程对象 dbz_connectors
 *
 * @author ruoyi
 * @date 2023-08-03
 */
public class DbzConnectors extends BaseEntity
{
  private static final long serialVersionUID = 1L;

  /** id */
  private Long id;

  /** 集群id */
  private Long clusterId;

  /** 名称 */
  @Excel(name = "名称")
  private String name;

  /** 所属系统名称 */
  @Excel(name = "所属系统名称")
  private String systemName;

  /** 运行状态 */
  @Excel(name = "运行状态")
  private String state;

  /** 同步类型 */
  @Excel(name = "同步类型")
  private String type;

  public void setId(Long id)
  {
    this.id = id;
  }

  public Long getId()
  {
    return id;
  }

  public Long getClusterId() {
    return clusterId;
  }

  public void setClusterId(Long clusterId) {
    this.clusterId = clusterId;
  }

  public void setName(String name)
  {
    this.name = name;
  }

  public String getName()
  {
    return name;
  }
  public void setSystemName(String systemName)
  {
    this.systemName = systemName;
  }

  public String getSystemName()
  {
    return systemName;
  }
  public void setState(String state)
  {
    this.state = state;
  }

  public String getState()
  {
    return state;
  }
  public void setType(String type)
  {
    this.type = type;
  }

  public String getType()
  {
    return type;
  }

  @Override
  public String toString() {
    return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("clusterId", getClusterId())
            .append("name", getName())
            .append("systemName", getSystemName())
            .append("state", getState())
            .append("type", getType())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
  }
}
