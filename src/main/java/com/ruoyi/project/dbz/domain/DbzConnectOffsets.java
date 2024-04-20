package com.ruoyi.project.dbz.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.framework.aspectj.lang.annotation.Excel;
import com.ruoyi.framework.web.domain.BaseEntity;

/**
 * connect偏移量信息缓存对象 dbz_connect_offsets
 *
 * @author ruoyi
 * @date 2024-04-15
 */
public class DbzConnectOffsets extends BaseEntity
{
  private static final long serialVersionUID = 1L;

  /** 自增主键 */
  private Long id;

  /** 集群id */
  private Long clusterId;

  /** topic名称 */
  @Excel(name = "topic名称")
  private String topic;

  /** key */
  @Excel(name = "key")
  private String key;

  /** value */
  @Excel(name = "value")
  private String value;

  /** 分区 */
  @Excel(name = "分区")
  private Integer partition;

  /** 偏移量 */
  @Excel(name = "偏移量")
  private Long offset;

  /** 时间戳 */
  @Excel(name = "时间戳")
  private Long timestamp;

  public void setId(Long id)
  {
    this.id = id;
  }

  public Long getId()
  {
    return id;
  }
  public void setTopic(String topic)
  {
    this.topic = topic;
  }

  public String getTopic()
  {
    return topic;
  }
  public void setKey(String key)
  {
    this.key = key;
  }

  public String getKey()
  {
    return key;
  }
  public void setValue(String value)
  {
    this.value = value;
  }

  public String getValue()
  {
    return value;
  }
  public void setPartition(Integer partition)
  {
    this.partition = partition;
  }

  public Integer getPartition()
  {
    return partition;
  }
  public void setOffset(Long offset)
  {
    this.offset = offset;
  }

  public Long getOffset()
  {
    return offset;
  }
  public void setTimestamp(Long timestamp)
  {
    this.timestamp = timestamp;
  }

  public Long getTimestamp()
  {
    return timestamp;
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
        .append("topic", getTopic())
        .append("key", getKey())
        .append("value", getValue())
        .append("partition", getPartition())
        .append("offset", getOffset())
        .append("timestamp", getTimestamp())
        .append("createBy", getCreateBy())
        .append("createTime", getCreateTime())
        .append("updateBy", getUpdateBy())
        .append("updateTime", getUpdateTime())
        .toString();
  }
}

