package com.ruoyi.project.dbz.domain;

public class SinkOffset {
  private int partition;
  private String topic;
  private long offset;

  public int getPartition() {
    return partition;
  }

  public void setPartition(int partition) {
    this.partition = partition;
  }

  public String getTopic() {
    return topic;
  }

  public void setTopic(String topic) {
    this.topic = topic;
  }

  public long getOffset() {
    return offset;
  }

  public void setOffset(long offset) {
    this.offset = offset;
  }

  @Override
  public String toString() {
    return "SinkOffsets{" +
        "partition=" + partition +
        ", topic='" + topic + '\'' +
        ", offset=" + offset +
        '}';
  }
}
