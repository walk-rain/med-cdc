package com.ruoyi.project.dbz.api;

import org.apache.kafka.clients.admin.AdminClient;
import org.apache.kafka.clients.admin.ListTopicsOptions;
import org.apache.kafka.clients.admin.ListTopicsResult;
import org.apache.kafka.clients.admin.TopicListing;
import org.apache.kafka.clients.consumer.*;
import org.apache.kafka.common.KafkaFuture;
import org.apache.kafka.common.PartitionInfo;
import org.apache.kafka.common.TopicPartition;

import java.time.Duration;
import java.util.*;
import java.util.concurrent.ExecutionException;
import java.util.regex.Pattern;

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

  public List<String> retrieveTopics() {
    List<String> topics = new ArrayList<>();
    try (AdminClient adminClient = AdminClient.create(properties)) {
      ListTopicsOptions options = new ListTopicsOptions();
      options.listInternal(true);

      ListTopicsResult topicsResult = adminClient.listTopics(options);

      KafkaFuture<Map<String, TopicListing>> future = topicsResult.namesToListings();
      Map<String, TopicListing> topicListings = future.get();

      System.out.println("Kafka 中的所有 topic 列表：");
      for (String topic : topicListings.keySet()) {
        topics.add(topic);
        System.out.println(topic);
      }
    } catch (InterruptedException | ExecutionException e) {
      e.printStackTrace();
    }
    return topics;
  }

  public void getLastTopicRecord() {

  }

  public Map<TopicPartition, ConsumerRecord<String, String>> readLatestMessages(String topic) {
    try (KafkaConsumer<String, String> consumer = new KafkaConsumer<>(properties)) {
      List<PartitionInfo> partitionInfos = consumer.partitionsFor(topic);

      // 从每个分区中按最新偏移量读取消息
      Map<TopicPartition, ConsumerRecord<String, String>> latestMessages = new HashMap<>();

      for (PartitionInfo partitionInfo : partitionInfos) {
        TopicPartition topicPartition = new TopicPartition(topic, partitionInfo.partition());
        consumer.assign(Collections.singletonList(topicPartition));
        consumer.seekToEnd(Collections.singleton(topicPartition));
        long latestOffset = consumer.position(topicPartition);
        if (latestOffset > 0) {
          consumer.seek(topicPartition, latestOffset - 1);

          ConsumerRecords<String, String> records = consumer.poll(Duration.ofMillis(100));
          if (!records.isEmpty()) {
            latestMessages.put(topicPartition, records.iterator().next());
          }
        }
      }

      return latestMessages;
    }
  }

  public ConsumerRecord<String, String> readLatestMessage(String topic) {
    List<ConsumerRecord<String, String>> allRecords = new ArrayList<>(readLatestMessages(topic).values());

    // 对所有记录按偏移量进行排序
    allRecords.sort(Comparator.comparingLong(ConsumerRecord::timestamp));

    // 返回最后一条记录
    return allRecords.isEmpty() ? null : allRecords.get(allRecords.size() - 1);
  }

  public List<String> filterTopicsByRegex(List<String> topicList, String regex) {
    List<String> filteredTopics = new ArrayList<>();
    try {
      Pattern pattern = Pattern.compile(regex);
      for (String topic : topicList) {
        if (pattern.matcher(topic).matches()) {
          filteredTopics.add(topic);
        }
      }
    } catch (Exception ignored) {
      // 忽略异常
    }
    return filteredTopics;
  }

  public List<KafkaTopicRecord> readLatestMessagesByRegex(String regex) {
    List<String> topics = filterTopicsByRegex(retrieveTopics(), regex);
    List<KafkaTopicRecord> records = new ArrayList<>();
    for (String topic : topics) {
      records.add(transformRecord(readLatestMessage(topic)));
    }
    return records;
  }

  public KafkaTopicRecord transformRecord(ConsumerRecord<String, String> record) {
    if (record != null) {
      KafkaTopicRecord topicRecord = new KafkaTopicRecord();
      topicRecord.setTopic(record.topic());
      topicRecord.setKey(record.key());
      topicRecord.setValue(record.value());
      topicRecord.setPartition(record.partition());
      topicRecord.setOffset(record.offset());
      topicRecord.setTimestamp(record.timestamp());
      return topicRecord;
    } else {
      return null;
    }
  }

  public List<KafkaTopicRecord> transformRecords(List<ConsumerRecord<String, String>> records) {
    List<KafkaTopicRecord> topicRecords = new ArrayList<>();
    for (ConsumerRecord<String, String> record : records) {
      topicRecords.add(transformRecord(record));
    }
    return topicRecords;
  }

  public static void main(String[] args) {
    KafkaAPI api = new KafkaAPI("192.168.230.128:9092");
//    KafkaTopicRecord record = api.getLastConnectOffsetByKey("[\"source_mysql_test1\",{\"server\":\"fullfillment\"}]");
//    System.out.println(record);
    List<KafkaTopicRecord> topicRecords = api.readLatestMessagesByRegex("fullfillment.test.*");
    System.out.println(topicRecords);
    int i = 0;
  }
}
