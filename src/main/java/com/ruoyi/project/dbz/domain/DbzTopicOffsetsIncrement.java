package com.ruoyi.project.dbz.domain;

import java.util.Date;

public class DbzTopicOffsetsIncrement {
  private String topicName;
  private Long offset;
  private Long offsetIncrement;
  private Date timestamp;

  public String getTopicName() {
    return topicName;
  }

  public void setTopicName(String topicName) {
    this.topicName = topicName;
  }

  public Long getOffset() {
    return offset;
  }

  public void setOffset(Long offset) {
    this.offset = offset;
  }

  public Long getOffsetIncrement() {
    return offsetIncrement;
  }

  public void setOffsetIncrement(Long offsetIncrement) {
    this.offsetIncrement = offsetIncrement;
  }

  public Date getTimestamp() {
    return timestamp;
  }

  public void setTimestamp(Date timestamp) {
    this.timestamp = timestamp;
  }
}
