package com.ruoyi.project.dbz.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.framework.aspectj.lang.annotation.Excel;
import com.ruoyi.framework.web.domain.BaseEntity;

import java.util.Date;

/**
 * 主题偏移量历史记录对象 dbz_topic_offsets_history
 *
 * @author ruoyi
 * @date 2024-05-24
 */
public class DbzTopicOffsetsHistory extends BaseEntity
{
  private static final long serialVersionUID = 1L;

  /** 主键 */
  private Long id;

  /** 集群id */
  @Excel(name = "集群id")
  private Long clusterId;

  /** 主题名称 */
  @Excel(name = "主题名称")
  private String topicName;

  /** 偏移量 */
  @Excel(name = "偏移量")
  private Long offset;

  @Excel(name = "记录时间")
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
  public void setTopicName(String topicName)
  {
    this.topicName = topicName;
  }

  public String getTopicName()
  {
    return topicName;
  }
  public void setOffset(Long offset)
  {
    this.offset = offset;
  }

  public Long getOffset()
  {
    return offset;
  }

  public Date getTimestamp() {
    return timestamp;
  }

  public void setTimestamp(Date timestamp) {
    this.timestamp = timestamp;
  }

  @Override
  public String toString() {
    return "DbzTopicOffsetsHistory{" +
        "id=" + id +
        ", clusterId=" + clusterId +
        ", topicName='" + topicName + '\'' +
        ", offset=" + offset +
        ", timestamp=" + timestamp +
        '}';
  }
}
