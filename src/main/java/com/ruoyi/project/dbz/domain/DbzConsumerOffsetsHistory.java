package com.ruoyi.project.dbz.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.framework.aspectj.lang.annotation.Excel;
import com.ruoyi.framework.web.domain.BaseEntity;

/**
 * 消费者偏移量历史记录对象 dbz_consumer_offsets_history
 *
 * @author ruoyi
 * @date 2024-05-28
 */
public class DbzConsumerOffsetsHistory extends BaseEntity
{
  private static final long serialVersionUID = 1L;

  /** 主键 */
  private Long id;

  /** 集群id */
  @Excel(name = "集群id")
  private Long clusterId;

  /** 消费者组 */
  @Excel(name = "消费者组")
  private String consumerGroup;

  /** 偏移量 */
  @Excel(name = "偏移量")
  private Long offset;

  /** 时间戳 */
  @JsonFormat(pattern = "yyyy-MM-dd")
  @Excel(name = "时间戳", width = 30, dateFormat = "yyyy-MM-dd")
  private Date timestamp;

  public void setId(Long id)
  {
    this.id = id;
  }

  public Long getId()
  {
    return id;
  }
  public void setClusterId(Long clusterId)
  {
    this.clusterId = clusterId;
  }

  public Long getClusterId()
  {
    return clusterId;
  }
  public void setConsumerGroup(String consumerGroup)
  {
    this.consumerGroup = consumerGroup;
  }

  public String getConsumerGroup()
  {
    return consumerGroup;
  }
  public void setOffset(Long offset)
  {
    this.offset = offset;
  }

  public Long getOffset()
  {
    return offset;
  }
  public void setTimestamp(Date timestamp)
  {
    this.timestamp = timestamp;
  }

  public Date getTimestamp()
  {
    return timestamp;
  }

  @Override
  public String toString() {
    return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
        .append("id", getId())
        .append("clusterId", getClusterId())
        .append("consumerGroup", getConsumerGroup())
        .append("offset", getOffset())
        .append("timestamp", getTimestamp())
        .append("createBy", getCreateBy())
        .append("createTime", getCreateTime())
        .append("updateBy", getUpdateBy())
        .append("updateTime", getUpdateTime())
        .toString();
  }
}

