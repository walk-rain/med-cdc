package com.ruoyi.project.dbz.domain;

public class TopicCreate {
  private long clusterId;
  private String topicName;
  private int partitions;
  private short replicationFactor;

  public long getClusterId() {
    return clusterId;
  }

  public void setClusterId(long clusterId) {
    this.clusterId = clusterId;
  }

  public String getTopicName() {
    return topicName;
  }

  public void setTopicName(String topicName) {
    this.topicName = topicName;
  }

  public int getPartitions() {
    return partitions;
  }

  public void setPartitions(int partitions) {
    this.partitions = partitions;
  }

  public short getReplicationFactor() {
    return replicationFactor;
  }

  public void setReplicationFactor(short replicationFactor) {
    this.replicationFactor = replicationFactor;
  }

  @Override
  public String toString() {
    return "TopicCreate{" +
        "clusterId=" + clusterId +
        ", topicName='" + topicName + '\'' +
        ", partitions=" + partitions +
        ", replicationFactor=" + replicationFactor +
        '}';
  }
}
