package com.ruoyi.project.dbz.domain;

public class TopicQuery {
  private Long clusterId;
  private String topicName;
  private Integer partition;
  private Long start;
  private Long end;
  // 查询类型, Newest:最新, Oldest:最旧
  private String retrieveType;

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

  public Integer getPartition() {
    return partition;
  }

  public void setPartition(Integer partition) {
    this.partition = partition;
  }

  public Long getStart() {
    return start;
  }

  public void setStart(Long start) {
    this.start = start;
  }

  public Long getEnd() {
    return end;
  }

  public void setEnd(Long end) {
    this.end = end;
  }

  public String getRetrieveType() {
    return retrieveType;
  }

  public void setRetrieveType(String retrieveType) {
    this.retrieveType = retrieveType;
  }

  @Override
  public String toString() {
    return "topicQuery{" +
        "clusterId=" + clusterId +
        ", topicName='" + topicName + '\'' +
        ", partition=" + partition +
        ", start=" + start +
        ", end=" + end +
        ", retrieveType='" + retrieveType + '\'' +
        '}';
  }
}
