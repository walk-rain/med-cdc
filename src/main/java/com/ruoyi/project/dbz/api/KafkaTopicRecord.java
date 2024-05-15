package com.ruoyi.project.dbz.api;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class KafkaTopicRecord {
  private String topic;
  private String key;
  private String value;
  private Integer partition;
  private Long offset;
  private Long timestamp;

  public String getTopic() {
    return topic;
  }

  public void setTopic(String topic) {
    this.topic = topic;
  }

  public String getKey() {
    return key;
  }

  public void setKey(String key) {
    this.key = key;
  }

  public String getValue() {
    return value;
  }

  public void setValue(String value) {
    this.value = value;
  }

  public Integer getPartition() {
    return partition;
  }

  public void setPartition(Integer partition) {
    this.partition = partition;
  }

  public Long getOffset() {
    return offset;
  }

  public void setOffset(Long offset) {
    this.offset = offset;
  }

  public Long getTimestamp() {
    return timestamp;
  }

  public void setTimestamp(Long timestamp) {
    this.timestamp = timestamp;
  }

  @Override
  public String toString() {
    return "key='" + key + '\'' +
        ", value='" + value + '\'' +
        ", partition=" + partition +
        ", offset=" + offset +
        ", timestamp='" + formatTimestamp(timestamp) + '\'' +
        '}';
  }

  private String formatTimestamp(long timestamp) {
    // 将时间戳转换为 Instant 对象
    Instant instant = Instant.ofEpochMilli(timestamp);

    // 使用 LocalDateTime 根据时间戳创建日期时间对象
    LocalDateTime dateTime = LocalDateTime.ofInstant(instant, ZoneOffset.UTC);

    // 定义日期时间的格式
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");

    // 格式化日期时间
    return dateTime.format(formatter);
  }
}
