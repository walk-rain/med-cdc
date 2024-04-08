package com.ruoyi.project.dbz.api;

import org.apache.kafka.clients.consumer.*;
import org.apache.kafka.common.PartitionInfo;
import org.apache.kafka.common.TopicPartition;

import java.time.Duration;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Properties;

public class KafkaAPI {

  private final Properties properties = new Properties();
  private static final String CONNECT_OFFSETS_TOPIC = "connect-offsets";
  private static final Integer MAX_POLL = 100;

  public KafkaAPI(String bootstrapServers) {
    properties.put("bootstrap.servers", bootstrapServers);
    properties.put("group.id", "test-consumer-group");
    properties.put("enable.auto.commit", "true");
    properties.put("auto.commit.interval.ms", "1000");
    properties.put("key.deserializer", "org.apache.kafka.common.serialization.StringDeserializer");
    properties.put("value.deserializer", "org.apache.kafka.common.serialization.StringDeserializer");
    properties.put(ConsumerConfig.MAX_POLL_RECORDS_CONFIG, MAX_POLL);
  }

  public String getLastConnectOffsetStrByKey(String keyToConsume) {
    return getLastConnectOffsetByKey(keyToConsume).toString();
  }

  public KafkaTopicRecord getLastConnectOffsetByKey(String keyToConsume) {
    KafkaTopicRecord topicRecord = new KafkaTopicRecord();
    KafkaConsumer<String, String> consumer = new KafkaConsumer<>(properties);

    // Get partition information for the topic
    List<PartitionInfo> partitionInfos = consumer.partitionsFor(CONNECT_OFFSETS_TOPIC);

    boolean isFind = false;

    // Consume from each partition
    for (PartitionInfo partitionInfo : partitionInfos) {
      TopicPartition topicPartition = new TopicPartition(CONNECT_OFFSETS_TOPIC, partitionInfo.partition());
      consumer.assign(Collections.singletonList(topicPartition));
      consumer.seekToEnd(Collections.singleton(topicPartition));
      long latestOffset = consumer.position(topicPartition);

      while (latestOffset > 0) {
        consumer.seek(topicPartition, latestOffset - 1);

        ConsumerRecords<String, String> records = consumer.poll(Duration.ofMillis(100));
        for (ConsumerRecord<String, String> record : records) {
          if (record.key().equals(keyToConsume)) {
            System.out.printf("Consumed key=%s, value=%s, partition=%d, offset=%d, timestamp=%d%n",
                record.key(), record.value(), record.partition(), record.offset(), record.timestamp());
            topicRecord.setKey(record.key());
            topicRecord.setValue(record.value());
            topicRecord.setPartition(record.partition());
            topicRecord.setOffset(record.offset());
            topicRecord.setTimestamp(record.timestamp());
            isFind = true;
          }
        }

        if (isFind) { break; }
        latestOffset -= MAX_POLL;
      }
    }

    consumer.close();

    return topicRecord;
  }

  public static void main(String[] args) {
    KafkaAPI api = new KafkaAPI("192.168.230.128:9092");
    KafkaTopicRecord record = api.getLastConnectOffsetByKey("[\"source_mysql_test1\",{\"server\":\"fullfillment\"}]");
    System.out.println(record);
  }
}
