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
  @Excel(name = "所属系统Id")
  private Long systemId;

  /** 运行状态 */
  @Excel(name = "运行状态")
  private String state;

  /** 同步类型 */
  @Excel(name = "同步类型")
  private String type;

  @Excel(name = "connector key")
  private String key;

  @Excel(name = "connector配置")
  private String config;

  @Excel(name = "主题名称")
  private String topic;

  private Long timestamp;

  private Integer taskNum;

  private String schemaHistoryTopic;

  private String schemaChangeTopic;

  private Boolean deleted;

  public Integer getTaskNum() {
    return taskNum;
  }

  public void setTaskNum(Integer taskNum) {
    this.taskNum = taskNum;
  }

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

  public Long getSystemId() {
    return systemId;
  }

  public void setSystemId(Long systemId) {
    this.systemId = systemId;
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

  public String getKey() {
    return key;
  }

  public void setKey(String key) {
    this.key = key;
  }

  public String getConfig() {
    return config;
  }

  public void setConfig(String config) {
    this.config = config;
  }

  public String getTopic() {
    return topic;
  }

  public void setTopic(String topic) {
    this.topic = topic;
  }

  public Long getTimestamp() {
    return timestamp;
  }

  public void setTimestamp(Long timestamp) {
    this.timestamp = timestamp;
  }

  public String getSchemaHistoryTopic() {
    return schemaHistoryTopic;
  }

  public void setSchemaHistoryTopic(String schemaHistoryTopic) {
    this.schemaHistoryTopic = schemaHistoryTopic;
  }

  public String getSchemaChangeTopic() {
    return schemaChangeTopic;
  }

  public void setSchemaChangeTopic(String schemaChangeTopic) {
    this.schemaChangeTopic = schemaChangeTopic;
  }

  public Boolean getDeleted() {
    return deleted;
  }

  public void setDeleted(Boolean deleted) {
    this.deleted = deleted;
  }

  @Override
  public String toString() {
    return "DbzConnectors{" +
        "id=" + id +
        ", clusterId=" + clusterId +
        ", name='" + name + '\'' +
        ", systemId=" + systemId +
        ", state='" + state + '\'' +
        ", type='" + type + '\'' +
        ", key='" + key + '\'' +
        ", config='" + config + '\'' +
        ", topic='" + topic + '\'' +
        ", timestamp=" + timestamp +
        ", taskNum=" + taskNum +
        ", schemaHistoryTopic='" + schemaHistoryTopic + '\'' +
        ", schemaChangeTopic='" + schemaChangeTopic + '\'' +
        ", deleted=" + deleted +
        '}';
  }
}
