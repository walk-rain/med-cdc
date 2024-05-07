package com.ruoyi.project.dbz.api;

import kafka.common.OffsetAndMetadata;
import kafka.coordinator.group.*;
import org.apache.kafka.clients.admin.*;
import org.apache.kafka.clients.consumer.*;
import org.apache.kafka.common.KafkaFuture;
import org.apache.kafka.common.PartitionInfo;
import org.apache.kafka.common.TopicPartition;
import org.apache.kafka.common.TopicPartitionInfo;

import java.nio.ByteBuffer;
import java.time.Duration;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.Pattern;

public class KafkaAPI {

  private final Properties properties = new Properties();
  private final String bootstrapServers;
  private static final String CONNECT_OFFSETS_TOPIC = "connect-offsets";
  private static final String CONSUMER_OFFSETS_TOPIC = "__consumer_offsets";
  private static final Integer MAX_POLL = 100;

  public KafkaAPI(String bootstrapServers) {
    this.bootstrapServers = bootstrapServers;
    properties.put("bootstrap.servers", bootstrapServers);
    properties.put("group.id", "test-consumer-group");
    properties.put("enable.auto.commit", "true");
    properties.put("auto.commit.interval.ms", "1000");
    properties.put("key.deserializer", "org.apache.kafka.common.serialization.StringDeserializer");
    properties.put("value.deserializer", "org.apache.kafka.common.serialization.StringDeserializer");
    properties.put(ConsumerConfig.MAX_POLL_RECORDS_CONFIG, MAX_POLL);
  }

  public void processAllConnectOffsets(RecordProcess<ConsumerRecord<String, String>> process, int batchSize) {
    try (KafkaConsumer<String, String> consumer = getConnectOffsetsConsumer()) {
      List<PartitionInfo> partitionInfos = consumer.partitionsFor(CONNECT_OFFSETS_TOPIC);
      ExecutorService executorService = Executors.newFixedThreadPool(partitionInfos.size());

      for (PartitionInfo partitionInfo : partitionInfos) {
        executorService.submit(() -> {
          try (KafkaConsumer<String, String> threadConsumer = getConnectOffsetsConsumer()) {
            TopicPartition topicPartition = new TopicPartition(CONNECT_OFFSETS_TOPIC, partitionInfo.partition());
            threadConsumer.assign(Collections.singletonList(topicPartition));
            threadConsumer.seekToBeginning(Collections.singletonList(topicPartition));
            processPartition(threadConsumer, process, batchSize);
          } catch (Exception e) {
            // 错误处理
            e.printStackTrace();
          }
        });
      }

      executorService.shutdown();
      try {
        executorService.awaitTermination(Long.MAX_VALUE, TimeUnit.NANOSECONDS);
      } catch (InterruptedException e) {
        e.printStackTrace();
      }
    } catch (Exception e) {
      // 错误处理
      e.printStackTrace();
    }
  }

  private KafkaConsumer<String, String> getConnectOffsetsConsumer() {
    Properties prop = new Properties();
    prop.put("bootstrap.servers", bootstrapServers);
    prop.put("group.id", "connect-offsets-consumer-group");
    prop.put("enable.auto.commit", "true");
    prop.put("auto.commit.interval.ms", "1000");
    prop.put("key.deserializer", "org.apache.kafka.common.serialization.StringDeserializer");
    prop.put("value.deserializer", "org.apache.kafka.common.serialization.StringDeserializer");
    return new KafkaConsumer<>(prop);
  }

  public void processConnectOffsets(RecordProcess<ConsumerRecord<String, String>> process, int batchSize) {
    try (KafkaConsumer<String, String> consumer = getConnectOffsetsConsumer()) {
      List<PartitionInfo> partitionInfos = consumer.partitionsFor(CONNECT_OFFSETS_TOPIC);
      ExecutorService executorService = Executors.newFixedThreadPool(partitionInfos.size());

      for (PartitionInfo partitionInfo : partitionInfos) {
        executorService.submit(() -> {
          try (KafkaConsumer<String, String> threadConsumer = getConnectOffsetsConsumer()) {
            processPartition(threadConsumer, process, batchSize, partitionInfo.partition());
          } catch (Exception e) {
            // 错误处理
            e.printStackTrace();
          }
        });
      }

      executorService.shutdown();
    } catch (Exception e) {
      // 错误处理
      e.printStackTrace();
    }
  }

  private void processPartition(KafkaConsumer<String, String> consumer,
                                RecordProcess<ConsumerRecord<String, String>> process,
                                int batchSize) {
    try {
      Map<String, ConsumerRecord<String, String>> recordMap = new HashMap<>();
      while (true) {
        ConsumerRecords<String, String> records = consumer.poll(Duration.ofMillis(1000));
        if (records.isEmpty()) {
          break;
        }
        for (ConsumerRecord<String, String> record : records) {
          recordMap.put(record.key(), record);
          if (recordMap.size() >= batchSize) {
            recordMap.values().forEach(process::process);
            recordMap.clear();
          }
        }
      }

      if (!recordMap.isEmpty()) {
        recordMap.values().forEach(process::process);
        recordMap.clear();
      }
    } catch (Exception e) {
      // 错误处理
      e.printStackTrace();
    }
  }

  private void processPartition(KafkaConsumer<String, String> consumer,
                                RecordProcess<ConsumerRecord<String, String>> process,
                                int batchSize, int partition) {
    try {
      TopicPartition topicPartition = new TopicPartition(CONNECT_OFFSETS_TOPIC, partition);
      consumer.assign(Collections.singletonList(topicPartition));

      Map<String, ConsumerRecord<String, String>> recordMap = new HashMap<>();
      while (true) {
        ConsumerRecords<String, String> records = consumer.poll(Duration.ofMillis(1000));
        if (records.isEmpty()) {
          break;
        }
        for (ConsumerRecord<String, String> record : records) {
          recordMap.put(record.key(), record);
          if (recordMap.size() >= batchSize) {
            recordMap.values().forEach(process::process);
            recordMap.clear();
          }
        }
      }

      if (!recordMap.isEmpty()) {
        recordMap.values().forEach(process::process);
        recordMap.clear();
      }
    } catch (Exception e) {
      // 错误处理
      e.printStackTrace();
    }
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

  public Map<TopicPartition, ConsumerRecord<String, String>> readLatestMessages(String topic) {
    try (KafkaConsumer<String, String> consumer = new KafkaConsumer<>(properties)) {
      List<PartitionInfo> partitionInfos = consumer.partitionsFor(topic);
      ExecutorService executorService = Executors.newFixedThreadPool(partitionInfos.size());
      Map<TopicPartition, ConsumerRecord<String, String>> latestMessages = new ConcurrentHashMap<>();

      for (PartitionInfo partitionInfo : partitionInfos) {
        executorService.submit(() -> {
          try (KafkaConsumer<String, String> threadConsumer = new KafkaConsumer<>(properties)) {
            TopicPartition topicPartition = new TopicPartition(topic, partitionInfo.partition());
            threadConsumer.assign(Collections.singletonList(topicPartition));
            threadConsumer.seekToEnd(Collections.singleton(topicPartition));
            long latestOffset = threadConsumer.position(topicPartition);
            if (latestOffset > 0) {
              threadConsumer.seek(topicPartition, latestOffset - 1);
              ConsumerRecords<String, String> records = threadConsumer.poll(Duration.ofMillis(1000));
              if (!records.isEmpty()) {
                latestMessages.put(topicPartition, records.iterator().next());
              }
            }
          }
        });
      }

      executorService.shutdown();
      executorService.awaitTermination(Long.MAX_VALUE, TimeUnit.MILLISECONDS);
      return latestMessages;
    } catch (Exception e) {
      // 错误处理
      e.printStackTrace();
      return Collections.emptyMap();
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

  public void processAllConsumerOffsets(RecordProcess<ConsumerOffset> process, int batchSize) {
    try (KafkaConsumer<byte[], byte[]> consumer = getConsumerOffsetsConsumer()) {
      List<PartitionInfo> partitionInfos = consumer.partitionsFor(CONSUMER_OFFSETS_TOPIC);
      ExecutorService executorService = Executors.newFixedThreadPool(partitionInfos.size());

      for (PartitionInfo partitionInfo : partitionInfos) {
        executorService.submit(() -> {
          try (KafkaConsumer<byte[], byte[]> threadConsumer = getConsumerOffsetsConsumer()) {
            TopicPartition topicPartition = new TopicPartition(CONSUMER_OFFSETS_TOPIC, partitionInfo.partition());
            threadConsumer.assign(Collections.singletonList(topicPartition));
            threadConsumer.seekToBeginning(Collections.singletonList(topicPartition));
            processConsumerPartition(threadConsumer, process, batchSize);
          } catch (Exception e) {
            // 错误处理
            e.printStackTrace();
          }
        });
      }

      executorService.shutdown();
      try {
        executorService.awaitTermination(Long.MAX_VALUE, TimeUnit.NANOSECONDS);
      } catch (InterruptedException e) {
        e.printStackTrace();
      }
    } catch (Exception e) {
      // 错误处理
      e.printStackTrace();
    }
  }

  public void processConsumerOffsets(RecordProcess<ConsumerOffset> process, int batchSize) {
    try (KafkaConsumer<byte[], byte[]> consumer = getConsumerOffsetsConsumer()) {
      List<PartitionInfo> partitionInfos = consumer.partitionsFor(CONSUMER_OFFSETS_TOPIC);
      ExecutorService executorService = Executors.newFixedThreadPool(partitionInfos.size());

      for (PartitionInfo partitionInfo : partitionInfos) {
        executorService.submit(() -> {
          try (KafkaConsumer<byte[], byte[]> threadConsumer = getConsumerOffsetsConsumer()) {
            TopicPartition topicPartition = new TopicPartition(CONSUMER_OFFSETS_TOPIC, partitionInfo.partition());
            threadConsumer.assign(Collections.singletonList(topicPartition));
            processConsumerPartition(threadConsumer, process, batchSize);
          } catch (Exception e) {
            // 错误处理
            e.printStackTrace();
          }
        });
      }

      executorService.shutdown();
      try {
        executorService.awaitTermination(Long.MAX_VALUE, TimeUnit.NANOSECONDS);
      } catch (InterruptedException e) {
        e.printStackTrace();
      }
    } catch (Exception e) {
      // 错误处理
      e.printStackTrace();
    }
  }

  public void processConsumerPartition(KafkaConsumer<byte[], byte[]> consumer,
                                       RecordProcess<ConsumerOffset> process, int batchSize) {
    try {
      Map<String, ConsumerOffset> recordMap = new HashMap<>();
      while (true) {
        ConsumerRecords<byte[], byte[]> records = consumer.poll(Duration.ofMillis(1000));
        if (records.isEmpty()) {
          break;
        }
        for (ConsumerRecord<byte[], byte[]> record : records) {
          BaseKey key = GroupMetadataManager.readMessageKey(ByteBuffer.wrap(record.key()));
          if (key instanceof OffsetKey) {
            String keyString = key.toString();
            String[] parts = keyString.substring(1, keyString.length() - 1).split(",");
            String group = parts[0].trim();
            String topic = parts[1].trim();
            int partition = Integer.parseInt(parts[2].trim());
            if (record.value() != null) {
              OffsetAndMetadata offsetAndMetadata = GroupMetadataManager.readOffsetMessageValue(ByteBuffer.wrap(record.value()));
              long offset = offsetAndMetadata.offset();
              long commitTimestamp = offsetAndMetadata.commitTimestamp();
              ConsumerOffset consumerOffset = new ConsumerOffset();
              consumerOffset.setGroup(group);
              consumerOffset.setTopic(topic);
              consumerOffset.setPartition(partition);
              consumerOffset.setOffset(offset);
              consumerOffset.setLastCommit(commitTimestamp);
              recordMap.put(keyString, consumerOffset);

              if (recordMap.size() >= batchSize) {
                recordMap.values().forEach(process::process);
                recordMap.clear();
              }
            }
          }
        }
      }

      if (!recordMap.isEmpty()) {
        recordMap.values().forEach(process::process);
        recordMap.clear();
      }
    } catch (Exception e) {
      // 错误处理
      e.printStackTrace();
    }
  }

  private KafkaConsumer<byte[], byte[]> getConsumerOffsetsConsumer() {
    Properties prop = new Properties();
    prop.put("bootstrap.servers", bootstrapServers);
    prop.put("group.id", "consumer-offsets-consumer-group");
    prop.put("enable.auto.commit", "true");
    prop.put("auto.commit.interval.ms", "1000");
    prop.put("key.deserializer", "org.apache.kafka.common.serialization.ByteArrayDeserializer");
    prop.put("value.deserializer", "org.apache.kafka.common.serialization.ByteArrayDeserializer");
    return new KafkaConsumer<>(prop);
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
    ConsumerRecords<byte[], byte[]> records = consumer.poll(Duration.ofMillis(100));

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

  /**
   * 获取kafka集群中所有topic的分区信息，并用特定的处理器来处理这些信息。
   * @param process
   */
  public void processTopicPartitions(RecordProcess<KafkaTopicPartition> process) {
    // 配置 Kafka Admin Client
    Properties adminProperties = new Properties();
    adminProperties.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);

    try (AdminClient adminClient = AdminClient.create(adminProperties)) {
      // 获取所有 topic 的列表
      Set<String> topics = adminClient.listTopics().names().get();

      // 创建线程池
      ExecutorService executor = Executors.newCachedThreadPool();

      for (final String topic : topics) {
        // 提交任务到线程池
        executor.submit(() -> {
          try (KafkaConsumer<String, String> consumer = getTopicConsumer()) {
            // 获取 topic 的描述信息
            DescribeTopicsResult topicsResult = adminClient.describeTopics(Collections.singletonList(topic));
            TopicDescription topicDescription = topicsResult.values().get(topic).get();
            for (TopicPartitionInfo partitionInfo : topicDescription.partitions()) {
              TopicPartition topicPartition = new TopicPartition(topic, partitionInfo.partition());
              // 订阅单个分区
              consumer.assign(Collections.singleton(topicPartition));

//              // 获取指定时间戳的偏移量
//              long timestampToSearch = System.currentTimeMillis();
//              Map<TopicPartition, OffsetAndTimestamp> timestampOffsets = consumer.offsetsForTimes(Collections.singletonMap(topicPartition, timestampToSearch));

              // 获取最早和最新的偏移量
              consumer.seekToBeginning(Collections.singleton(topicPartition));
              long startOffset = consumer.position(topicPartition);

              consumer.seekToEnd(Collections.singleton(topicPartition));
              long endOffset = consumer.position(topicPartition);

              KafkaTopicPartition item = new KafkaTopicPartition();
              item.setTopic(topicPartition.topic());
              item.setPartition(topicPartition.partition());
              item.setStart(startOffset);
              item.setEnd(endOffset);

              if (endOffset > 0) {
                consumer.seek(topicPartition, endOffset - 1);
                ConsumerRecords<String, String> records = consumer.poll(Duration.ofMillis(1000));
                if (!records.isEmpty()) {
                  item.setLastTimestamp(records.iterator().next().timestamp());
                }
              }
//              if (timestampOffsets.containsKey(topicPartition)) {
//                item.setLastTimestamp(timestampToSearch);
//              }
              process.process(item);
              // 输出结果
              System.out.println("Topic: " + topicPartition.topic() + ", Partition: " + topicPartition.partition() +
                  ", Start Offset: " + startOffset +
                  ", End Offset: " + endOffset +
                  ", Timestamp: " + item.getLastTimestamp());
            }
          } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
          }
        });
      }

      // 关闭线程池
      executor.shutdown();
      try {
        executor.awaitTermination(Long.MAX_VALUE, TimeUnit.NANOSECONDS);
      } catch (InterruptedException e) {
        e.printStackTrace();
      }

    } catch (InterruptedException | ExecutionException e) {
      e.printStackTrace();
    }
  }

  public void processTopicPartitions(String topic, RecordProcess<KafkaTopicPartition> process) {
    // 配置 Kafka Admin Client
    Properties adminProperties = new Properties();
    adminProperties.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);

    try (AdminClient adminClient = AdminClient.create(adminProperties);
         KafkaConsumer<String, String> consumer = getTopicConsumer()) {
      // 获取 topic 的描述信息
      DescribeTopicsResult topicsResult = adminClient.describeTopics(Collections.singletonList(topic));
      TopicDescription topicDescription = topicsResult.values().get(topic).get();

      // 创建线程池
      ExecutorService executor = Executors.newCachedThreadPool();

      for (TopicPartitionInfo partitionInfo : topicDescription.partitions()) {
        // 提交任务到线程池
        executor.submit(() -> {
          TopicPartition topicPartition = new TopicPartition(topic, partitionInfo.partition());
          // 订阅单个分区
          consumer.assign(Collections.singleton(topicPartition));

          // 获取最早和最新的偏移量
          consumer.seekToBeginning(Collections.singleton(topicPartition));
          long startOffset = consumer.position(topicPartition);

          consumer.seekToEnd(Collections.singleton(topicPartition));
          long endOffset = consumer.position(topicPartition);

          KafkaTopicPartition item = new KafkaTopicPartition();
          item.setTopic(topicPartition.topic());
          item.setPartition(topicPartition.partition());
          item.setStart(startOffset);
          item.setEnd(endOffset);

          if (endOffset > 0) {
            consumer.seek(topicPartition, endOffset - 1);
            ConsumerRecords<String, String> records = consumer.poll(Duration.ofMillis(1000));
            if (!records.isEmpty()) {
              item.setLastTimestamp(records.iterator().next().timestamp());
            }
          }
          process.process(item);
          // 输出结果
          System.out.println("Topic: " + topicPartition.topic() + ", Partition: " + topicPartition.partition() +
              ", Start Offset: " + startOffset +
              ", End Offset: " + endOffset +
              ", Timestamp: " + item.getLastTimestamp());
        });
      }

      // 关闭线程池
      executor.shutdown();
      try {
        executor.awaitTermination(Long.MAX_VALUE, TimeUnit.NANOSECONDS);
      } catch (InterruptedException e) {
        e.printStackTrace();
      }

    } catch (ExecutionException | InterruptedException e) {
      e.printStackTrace();
    }
  }


  private KafkaConsumer<String, String> getTopicConsumer() {
    Properties prop = new Properties();
    prop.put("bootstrap.servers", bootstrapServers);
    prop.put("group.id", "topic-offset-retriever-group");
    prop.put("enable.auto.commit", "true");
    prop.put("auto.commit.interval.ms", "1000");
    prop.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest");
    prop.put("key.deserializer", "org.apache.kafka.common.serialization.StringDeserializer");
    prop.put("value.deserializer", "org.apache.kafka.common.serialization.StringDeserializer");
    return new KafkaConsumer<>(prop);
  }

  public boolean resetConsumerGroupOffset(String groupId, String topic) {
    Properties adminProps = new Properties();
    adminProps.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);

    boolean result = false;
    try (AdminClient adminClient = AdminClient.create(adminProps)) {

      // Describe the consumer group to ensure it exists
      DescribeConsumerGroupsResult describeResult = adminClient.describeConsumerGroups(Collections.singleton(groupId), new DescribeConsumerGroupsOptions());
      KafkaFuture<Map<String, ConsumerGroupDescription>> groupDescription = describeResult.all();
      ConsumerGroupDescription description = groupDescription.get().get(groupId);

      // If the consumer group exists, reset the offsets
      if (description != null) {
        Map<TopicPartition, org.apache.kafka.clients.consumer.OffsetAndMetadata> resetOffsets = new HashMap<>();
        try (KafkaConsumer<String, String> consumer = new KafkaConsumer<>(properties)) {
          List<PartitionInfo> partitionInfoList = consumer.partitionsFor(topic);
          for (PartitionInfo partitionInfo : partitionInfoList) {
            resetOffsets.put(new TopicPartition(topic, partitionInfo.partition()), new org.apache.kafka.clients.consumer.OffsetAndMetadata(0L));
          }
        } catch (Exception ignored) {}
        if (!resetOffsets.isEmpty()) {
          AlterConsumerGroupOffsetsOptions options = new AlterConsumerGroupOffsetsOptions();
          AlterConsumerGroupOffsetsResult resetResult = adminClient.alterConsumerGroupOffsets(groupId, resetOffsets, options);
          KafkaFuture<Void> resetFuture = resetResult.all();
          resetFuture.get();
          System.out.println("Offsets for consumer group " + groupId + " have been reset successfully for topic " + topic);
        }
        result = true;
      } else {
        System.out.println("Consumer group " + groupId + " does not exist.");
      }
    } catch (ExecutionException | InterruptedException e) {
      e.printStackTrace();
    }
    return result;
  }

  public static void main(String[] args) {
//    KafkaAPI api = new KafkaAPI("192.168.230.128:9092");
//    api.resetConsumerGroupOffset("connect-sink_mysql_test2", "test2.data");
//    KafkaTopicRecord record = api.getLastConnectOffsetByKey("[\"source_mysql_test1\",{\"server\":\"fullfillment\"}]");
//    System.out.println(record);
//    api.getConsumerGroupDescription("connect-sink_mysql_test2");
//    api.getPartitionsForTopic("test.data2");
//    String groupID = "connect-cluster";
//    System.out.println(Math.abs(groupID.hashCode()) % 25);
//    HashMap<String, ConsumerOffset> offsets = api.receiveConsumerOffsets("sink_mysql_test2");
//    System.out.println(offsets);
//    // Kafka 集群的地址
//    String bootstrapServers = "192.168.230.128:9092";
//    // 配置 Kafka Admin Client
//    Properties adminProperties = new Properties();
//    adminProperties.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
  }
}
