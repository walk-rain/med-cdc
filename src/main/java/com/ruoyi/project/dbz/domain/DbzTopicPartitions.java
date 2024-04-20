package com.ruoyi.project.dbz.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.framework.aspectj.lang.annotation.Excel;
import com.ruoyi.framework.web.domain.BaseEntity;

/**
 * 主题分区信息对象 dbz_topic_partitions
 *
 * @author ruoyi
 * @date 2024-04-16
 */
public class DbzTopicPartitions extends BaseEntity
{
  private static final long serialVersionUID = 1L;

  /** 自增主键 */
  private Long id;

  /** 集群id */
  private Long clusterId;

  /** 主题名 */
  @Excel(name = "主题名")
  private String topicName;

  /** 分区 */
  @Excel(name = "分区")
  private Integer partition;

  /** 开始偏移量 */
  @Excel(name = "开始偏移量")
  private Long start;

  /** 结束偏移量 */
  @Excel(name = "结束偏移量")
  private Long end;

  /** 最新时间戳 */
  @Excel(name = "最新时间戳")
  private Long lastTimestamp;

  public void setId(Long id)
  {
    this.id = id;
  }

  public Long getId()
  {
    return id;
  }
  public void setTopicName(String topicName)
  {
    this.topicName = topicName;
  }

  public String getTopicName()
  {
    return topicName;
  }
  public void setPartition(Integer partition)
  {
    this.partition = partition;
  }

  public Integer getPartition()
  {
    return partition;
  }
  public void setStart(Long start)
  {
    this.start = start;
  }

  public Long getStart()
  {
    return start;
  }
  public void setEnd(Long end)
  {
    this.end = end;
  }

  public Long getEnd()
  {
    return end;
  }
  public void setLastTimestamp(Long lastTimestamp)
  {
    this.lastTimestamp = lastTimestamp;
  }

  public Long getLastTimestamp()
  {
    return lastTimestamp;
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
        .append("topicName", getTopicName())
        .append("partition", getPartition())
        .append("start", getStart())
        .append("end", getEnd())
        .append("lastTimestamp", getLastTimestamp())
        .append("createBy", getCreateBy())
        .append("createTime", getCreateTime())
        .append("updateBy", getUpdateBy())
        .append("updateTime", getUpdateTime())
        .toString();
  }
}
