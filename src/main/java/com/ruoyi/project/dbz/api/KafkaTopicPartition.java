package com.ruoyi.project.dbz.api;

public class KafkaTopicPartition {
  private String topic;
  private int partition;
  private long start;
  private long end;

  private long lastTimestamp;

  public String getTopic() {
    return topic;
  }

  public void setTopic(String topic) {
    this.topic = topic;
  }

  public int getPartition() {
    return partition;
  }

  public void setPartition(int partition) {
    this.partition = partition;
  }

  public long getStart() {
    return start;
  }

  public void setStart(long start) {
    this.start = start;
  }

  public long getEnd() {
    return end;
  }

  public void setEnd(long end) {
    this.end = end;
  }

  public long getLastTimestamp() {
    return lastTimestamp;
  }

  public void setLastTimestamp(long lastTimestamp) {
    this.lastTimestamp = lastTimestamp;
  }

  @Override
  public String toString() {
    return "KafkaTopicPartition{" +
        "topic='" + topic + '\'' +
        ", partition=" + partition +
        ", start=" + start +
        ", end=" + end +
        '}';
  }
}
