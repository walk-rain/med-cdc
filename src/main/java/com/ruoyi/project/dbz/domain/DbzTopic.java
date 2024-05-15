package com.ruoyi.project.dbz.domain;

public class DbzTopic {
  private Long clusterId;
  private String topicName;
  private Integer partitionNum;
  private Long topicSize;
  private Long lastTimestamp;

  public Long getClusterId() {
    return clusterId;
  }

  public void setClusterId(Long clusterId) {
    this.clusterId = clusterId;
  }

  public String getTopicName() {
    return topicName;
  }

  public void setTopicName(String topicName) {
    this.topicName = topicName;
  }

  public Integer getPartitionNum() {
    return partitionNum;
  }

  public void setPartitionNum(Integer partitionNum) {
    this.partitionNum = partitionNum;
  }

  public Long getTopicSize() {
    return topicSize;
  }

  public void setTopicSize(Long topicSize) {
    this.topicSize = topicSize;
  }

  public Long getLastTimestamp() {
    return lastTimestamp;
  }

  public void setLastTimestamp(Long lastTimestamp) {
    this.lastTimestamp = lastTimestamp;
  }

  @Override
  public String toString() {
    return "DbzTopic{" +
        "clusterId=" + clusterId +
        ", topicName='" + topicName + '\'' +
        ", partitionNum=" + partitionNum +
        ", topicSize=" + topicSize +
        ", lastTimestamp=" + lastTimestamp +
        '}';
  }
}
