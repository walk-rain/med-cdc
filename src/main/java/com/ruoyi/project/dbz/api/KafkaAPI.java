package com.ruoyi.project.dbz.api;

import kafka.common.OffsetAndMetadata;
import kafka.coordinator.group.*;
import org.apache.kafka.clients.admin.*;
import org.apache.kafka.clients.consumer.*;
import org.apache.kafka.common.KafkaFuture;
import org.apache.kafka.common.PartitionInfo;
import org.apache.kafka.common.TopicPartition;

import java.nio.ByteBuffer;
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
//      records.add(transformRecord(readLatestMessage(topic)));
      records.addAll(transformRecords(new ArrayList<>(readLatestMessages(topic).values())));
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

  public HashMap<String, KafkaTopicPartition> getConsumerPartitions(String connectorName) {
    String groupId = "connect-" + connectorName;
    HashMap<String, KafkaTopicPartition> partitionMap = new HashMap<>();
    try (AdminClient adminClient = AdminClient.create(properties);
         KafkaConsumer<String, String> consumer = new KafkaConsumer<>(properties)) {

      // Describe consumer groups
      DescribeConsumerGroupsResult describeConsumerGroupsResult = adminClient.describeConsumerGroups(Collections.singletonList(groupId));
      Map<String, ConsumerGroupDescription> consumerGroups = describeConsumerGroupsResult.all().get();
      for (Map.Entry<String, ConsumerGroupDescription> entry : consumerGroups.entrySet()) {
        if (!groupId.equalsIgnoreCase(entry.getKey())) {
          continue;
        }
        ConsumerGroupDescription groupDescription = entry.getValue();
        System.out.println("Consumer Group: " + groupId);
        System.out.println("State: " + groupDescription.state());

        // Get member assignments
        for (MemberDescription member : groupDescription.members()) {
          System.out.println("  Member: " + member.consumerId() + ", Client ID: " + member.clientId());

          // Get partition assignments for each member
          Set<TopicPartition> partitions = new HashSet<>(member.assignment().topicPartitions());
          for (TopicPartition partition : partitions) {

            String topic = partition.topic();
            int partitionNum = partition.partition();

            // Get beginning offset
            consumer.assign(Collections.singletonList(partition));
            consumer.seekToBeginning(Collections.singletonList(partition));
            long startOffset = consumer.position(partition);

            // Get end offset
            consumer.assign(Collections.singletonList(partition));
            consumer.seekToEnd(Collections.singletonList(partition));
            long endOffset = consumer.position(partition);

            KafkaTopicPartition topicPartition = new KafkaTopicPartition();
            topicPartition.setTopic(topic);
            topicPartition.setPartition(partitionNum);
            topicPartition.setStart(startOffset);
            topicPartition.setEnd(endOffset);

            partitionMap.put(topic + "@" + partitionNum, topicPartition);
          }
        }
      }
    } catch (InterruptedException | ExecutionException e) {
      e.printStackTrace();
    }
    return partitionMap;
  }

  public void getPartitionsForTopic(String topic) {
    try (KafkaConsumer<String, String> consumer = new KafkaConsumer<>(properties)) {

      Collection<PartitionInfo> partitionInfos = consumer.partitionsFor(topic);
      System.out.println("Get the partition info as below:");
      List<TopicPartition> tp = new ArrayList<TopicPartition>();
      partitionInfos.forEach(str -> {
        System.out.println("Partition Info:");
        System.out.println(str);

        tp.add(new TopicPartition(topic, str.partition()));
        consumer.assign(tp);
        consumer.seekToEnd(tp);

        System.out.println("Partition " + str.partition() + " 's latest offset is '" + consumer.position(new TopicPartition(topic, str.partition())));
      });
    }
  }

  public HashMap<String, ConsumerOffset> getConsumerOffsets(String connectorName) {
    properties.put("key.deserializer",
        "org.apache.kafka.common.serialization.ByteArrayDeserializer");
    properties.put("value.deserializer",
        "org.apache.kafka.common.serialization.ByteArrayDeserializer");
    KafkaConsumer<byte[], byte[]> consumer = new KafkaConsumer<>(properties);
    String groupId = "connect-" + connectorName;
    TopicPartition topicPartition = new TopicPartition("__consumer_offsets", Math.abs(groupId.hashCode()) % 25);
    consumer.assign(Collections.singletonList(topicPartition));
//    consumer.seekToBeginning(Collections.singleton(topicPartition));
    consumer.seek(topicPartition, 1);
    ConsumerRecords<byte[], byte[]> records = consumer.poll(Duration.ofMillis(10000));

    HashMap<String, ConsumerOffset> offsets = new HashMap<>();
    for (ConsumerRecord<byte[], byte[]> record : records) {
//                这里直接将record的全部信息写到System.out打印流中
//                GroupMetadataManager.OffsetsMessageFormatter formatter = new GroupMetadataManager.OffsetsMessageFormatter();
//                formatter.writeTo(record, System.out);

      //对record的key进行解析，注意这里的key有两种OffsetKey和GroupMetaDataKey
      //GroupMetaDataKey中只有消费者组ID信息，OffsetKey中还包含了消费的topic信息
      BaseKey key = GroupMetadataManager.readMessageKey(ByteBuffer.wrap(record.key()));
      if (key instanceof OffsetKey) {
        GroupTopicPartition groupTopicPartition = (GroupTopicPartition) key.key();
//        String topic = partition.topicPartition().topic();
        String group = groupTopicPartition.group();
        if (group.equals(groupId)) {
//        System.out.println("group : " + group + "  topic : " + topic);
//        System.out.println(key.toString());

//        System.out.println(offsetAndMetadata.toString());

          String keyString = key.toString();
          String[] parts = keyString.substring(1, keyString.length() - 1).split(",");
          String topic = parts[1].trim();
          int partition = Integer.parseInt(parts[2].trim());
          OffsetAndMetadata offsetAndMetadata = GroupMetadataManager.readOffsetMessageValue(ByteBuffer.wrap(record.value()));
          long offset = offsetAndMetadata.offset();
          long commitTimestamp = offsetAndMetadata.commitTimestamp();

          ConsumerOffset consumerOffset = new ConsumerOffset();
          consumerOffset.setTopic(topic);
          consumerOffset.setPartition(partition);
          consumerOffset.setOffset(offset);
          consumerOffset.setLastCommit(commitTimestamp);
          offsets.put(topic + "@" + partition, consumerOffset);
//          System.out.println(consumerOffset);
        }
      }
//      else if (key instanceof GroupMetadataKey) {
////        System.out.println("groupMetadataKey:------------ " + key.key());
//      }

    }
    consumer.close();

    return offsets;
  }

  public HashMap<String, ConsumerOffset> receiveConsumerOffsets(String connectorName) {
    HashMap<String, ConsumerOffset> consumerOffsets = getConsumerOffsets(connectorName);
    HashMap<String, KafkaTopicPartition> consumerPartitions = getConsumerPartitions(connectorName);
    System.out.println(consumerPartitions);
    for (String key : consumerOffsets.keySet()) {
      ConsumerOffset offset = consumerOffsets.get(key);
      KafkaTopicPartition partition = consumerPartitions.get(key);
      if (partition!=null) {
        offset.setStart(partition.getStart());
        offset.setEnd(partition.getEnd());
        offset.setLag(partition.getEnd() - offset.getOffset());
      }
    }
    return consumerOffsets;
  }


  public static void main(String[] args) {
    KafkaAPI api = new KafkaAPI("192.168.230.128:9092");
//    KafkaTopicRecord record = api.getLastConnectOffsetByKey("[\"source_mysql_test1\",{\"server\":\"fullfillment\"}]");
//    System.out.println(record);
//    api.getConsumerGroupDescription("connect-sink_mysql_test2");
//    api.getPartitionsForTopic("test.data2");
//    String groupID = "connect-cluster";
//    System.out.println(Math.abs(groupID.hashCode()) % 25);
    HashMap<String, ConsumerOffset> offsets = api.receiveConsumerOffsets("sink_mysql_test2");
    System.out.println(offsets);
    int i = 0;

  }
}
