package com.ruoyi.project.dbz.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.framework.aspectj.lang.annotation.Excel;
import com.ruoyi.framework.web.domain.BaseEntity;

/**
 * 变量信息对象 dbz_variable
 *
 * @author ruoyi
 * @date 2024-04-15
 */
public class DbzVariable extends BaseEntity
{
  private static final long serialVersionUID = 1L;

  /** 自增主键 */
  private Long id;

  /** 变量名 */
  @Excel(name = "变量名")
  private String variableName;

  /** 变量类型(“可用状态”，“运行状态”) */
  @Excel(name = "变量类型(“可用状态”，“运行状态”)")
  private String variableType;

  /** 变量值 */
  @Excel(name = "变量值")
  private String variableValue;

  /** 说明 */
  @Excel(name = "说明")
  private String description;

  /** 集群id */
  private Long clusterId;

  public void setId(Long id)
  {
    this.id = id;
  }

  public Long getId()
  {
    return id;
  }
  public void setVariableName(String variableName)
  {
    this.variableName = variableName;
  }

  public String getVariableName()
  {
    return variableName;
  }
  public void setVariableType(String variableType)
  {
    this.variableType = variableType;
  }

  public String getVariableType()
  {
    return variableType;
  }
  public void setVariableValue(String variableValue)
  {
    this.variableValue = variableValue;
  }

  public String getVariableValue()
  {
    return variableValue;
  }
  public void setDescription(String description)
  {
    this.description = description;
  }

  public String getDescription()
  {
    return description;
  }

  public Long getClusterId() {
    return clusterId;
  }

  public void setClusterId(Long clusterId) {
    this.clusterId = clusterId;
  }

  @Override
  public String toString() {
    return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
        .append("id", getId())
        .append("variableName", getVariableName())
        .append("variableType", getVariableType())
        .append("variableValue", getVariableValue())
        .append("description", getDescription())
        .append("createBy", getCreateBy())
        .append("createTime", getCreateTime())
        .append("updateBy", getUpdateBy())
        .append("updateTime", getUpdateTime())
        .toString();
  }
}

