package com.ruoyi.project.dbz.domain;

import java.util.Date;

public class DbzConsumerOffsetsIncrement {
  private String consumerGroup;
  private Long offset;
  private Long offsetIncrement;
  private Date timestamp;

  public String getConsumerGroup() {
    return consumerGroup;
  }

  public void setConsumerGroup(String consumerGroup) {
    this.consumerGroup = consumerGroup;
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

  @Override
  public String toString() {
    return "DbzConsumerOffsetsIncrement{" +
        "consumerGroup='" + consumerGroup + '\'' +
        ", offset=" + offset +
        ", offsetIncrement=" + offsetIncrement +
        ", timestamp=" + timestamp +
        '}';
  }
}
