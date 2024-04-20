package com.ruoyi.project.dbz.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.framework.aspectj.lang.annotation.Excel;
import com.ruoyi.framework.web.domain.BaseEntity;

/**
 * 消费者偏移量信息缓存对象 dbz_consumer_offsets
 *
 * @author ruoyi
 * @date 2024-04-16
 */
public class DbzConsumerOffsets extends BaseEntity
{
  private static final long serialVersionUID = 1L;

  /** 自增主键 */
  private Long id;

  private Long clusterId;

  /** 消费者组 */
  @Excel(name = "消费者组")
  private String consumerGroup;

  /** topic名称 */
  @Excel(name = "topic名称")
  private String topic;

  /** 分区 */
  @Excel(name = "分区")
  private Integer partition;

  /** 开始的偏移量 */
  @Excel(name = "开始的偏移量")
  private Long start;

  /** 结束的偏移量 */
  @Excel(name = "结束的偏移量")
  private Long end;

  /** 消费的偏移量 */
  @Excel(name = "消费的偏移量")
  private Long offset;

  /** 消费延迟 */
  @Excel(name = "消费延迟")
  private Long lag;

  /** 上次提交的时间 */
  @Excel(name = "上次提交的时间")
  private Long lastCommit;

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
  public void setOffset(Long offset)
  {
    this.offset = offset;
  }

  public Long getOffset()
  {
    return offset;
  }
  public void setLag(Long lag)
  {
    this.lag = lag;
  }

  public Long getLag()
  {
    return lag;
  }
  public void setLastCommit(Long lastCommit)
  {
    this.lastCommit = lastCommit;
  }

  public Long getLastCommit()
  {
    return lastCommit;
  }

  public String getConsumerGroup() {
    return consumerGroup;
  }

  public void setConsumerGroup(String consumerGroup) {
    this.consumerGroup = consumerGroup;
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
        .append("partition", getPartition())
        .append("start", getStart())
        .append("end", getEnd())
        .append("offset", getOffset())
        .append("lag", getLag())
        .append("lastCommit", getLastCommit())
        .append("createBy", getCreateBy())
        .append("createTime", getCreateTime())
        .append("updateBy", getUpdateBy())
        .append("updateTime", getUpdateTime())
        .toString();
  }
}
