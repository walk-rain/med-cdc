package com.ruoyi.project.dbz.api;

public class ConsumerOffset {
  private String group;
  private String topic;
  private int partition;
  private long start;
  private long end;
  private long offset;
  private long lag;
  private long lastCommit;

  public String getGroup() {
    return group;
  }

  public void setGroup(String group) {
    this.group = group;
  }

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

  public long getOffset() {
    return offset;
  }

  public void setOffset(long offset) {
    this.offset = offset;
  }

  public long getLag() {
    return lag;
  }

  public void setLag(long lag) {
    this.lag = lag;
  }

  public long getLastCommit() {
    return lastCommit;
  }

  public void setLastCommit(long lastCommit) {
    this.lastCommit = lastCommit;
  }

  @Override
  public String toString() {
    return "ConsumerOffset{" +
        "topic='" + topic + '\'' +
        ", partition=" + partition +
        ", start=" + start +
        ", end=" + end +
        ", offset=" + offset +
        ", lag=" + lag +
        ", lastCommit=" + lastCommit +
        '}';
  }
}
