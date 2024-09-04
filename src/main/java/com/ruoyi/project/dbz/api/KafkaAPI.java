package com.ruoyi.project.dbz.api;

import kafka.common.OffsetAndMetadata;
import kafka.coordinator.group.*;
import org.apache.kafka.clients.admin.*;
import org.apache.kafka.clients.consumer.*;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.clients.producer.RecordMetadata;
import org.apache.kafka.common.KafkaFuture;
import org.apache.kafka.common.PartitionInfo;
import org.apache.kafka.common.TopicPartition;
import org.apache.kafka.common.TopicPartitionInfo;
import org.apache.kafka.common.config.ConfigResource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.ByteBuffer;
import java.time.Duration;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.Pattern;

public class KafkaAPI {

  private static final Logger log = LoggerFactory.getLogger(KafkaAPI.class);

  private final Properties properties = new Properties();
  private final String bootstrapServers;
  private static final String CONNECT_OFFSETS_TOPIC = "connect-offsets";
  private static final String CONSUMER_OFFSETS_TOPIC = "__consumer_offsets";
  private static final Integer MAX_POLL = 100;
  private String message;
  private String code;

  public String getMessage() {
    return message;
  }

  public void setMessage(String message) {
    this.message = message;
  }

  public String getCode() {
    return code;
  }

  public void setCode(String code) {
    this.code = code;
  }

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
    long startTime = System.currentTimeMillis();
    log.info("Starting processConsumerOffsets");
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
        executorService.awaitTermination(100, TimeUnit.NANOSECONDS);
      } catch (InterruptedException e) {
        e.printStackTrace();
      }
    } catch (Exception e) {
      // 错误处理
      e.printStackTrace();
    }
    long endTime = System.currentTimeMillis();
    log.info("Finished processConsumerOffsets, execution time: {} ms", (endTime - startTime));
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

  /**
   * 接收指定连接器名称的消费者偏移量信息，并更新这些偏移量与对应的分区起始和结束位置。
   *
   * @param connectorName 连接器名称，用于检索消费者的偏移量和分区信息。
   * @return 一个包含更新后的消费者偏移量信息的HashMap，键为分区名称，值为ConsumerOffset对象。
   */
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
   * @param process 一个实现了RecordProcess接口的处理器，用于处理每个分区的信息。
   *                其中，RecordProcess<KafkaTopicPartition>定义了处理单个分区信息的方法。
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
          //Thread.currentThread().setContextClassLoader(null);
          try (KafkaConsumer<String, String> consumer = getTopicConsumer()) {
            // 获取 topic 的描述信息
            DescribeTopicsResult topicsResult = adminClient.describeTopics(Collections.singletonList(topic));
            TopicDescription topicDescription = topicsResult.values().get(topic).get();
            for (TopicPartitionInfo partitionInfo : topicDescription.partitions()) {
              TopicPartition topicPartition = new TopicPartition(topic, partitionInfo.partition());
              // 订阅单个分区
              consumer.assign(Collections.singleton(topicPartition));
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

  /**
   * 处理指定主题的分区信息，并对每个分区执行指定的操作。
   *
   * @param topic 需要处理的Kafka主题名称。
   * @param process 对每个分区进行操作的回调接口。该接口的实现应包含对分区具体操作的定义。
   */
  public void processTopicPartitions(String topic, RecordProcess<KafkaTopicPartition> process) {
    long startTime = System.currentTimeMillis();
    log.info("Starting processTopicPartitions for topic: {}", topic);
    // 配置 Kafka Admin Client
    Properties adminProperties = new Properties();
    adminProperties.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);

    try (AdminClient adminClient = AdminClient.create(adminProperties)) {
      // 获取 topic 的描述信息
      DescribeTopicsResult topicsResult = adminClient.describeTopics(Collections.singletonList(topic));
      TopicDescription topicDescription = topicsResult.values().get(topic).get();

      ExecutorService executor = Executors.newFixedThreadPool(topicDescription.partitions().size());
      List<Future<?>> futures = new ArrayList<>();

      for (TopicPartitionInfo partitionInfo : topicDescription.partitions()) {
        futures.add(executor.submit(() -> {
          log.info("Processing partition: {}", partitionInfo.partition());
          try (KafkaConsumer<String, String> consumer = getTopicConsumer()) {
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
            log.info("Processed partition: {}, startOffset: {}, endOffset: {}, lastTimestamp: {}",
                topicPartition.partition(), startOffset, endOffset, item.getLastTimestamp());
          } catch (Exception ex) {
            log.error("Error processing partition: {}", partitionInfo.partition(), ex);
          }
        }));
      }

      for (Future<?> future : futures) {
        future.get(); // 等待所有任务完成
      }

      executor.shutdown();
    } catch (InterruptedException | ExecutionException ex) {
      log.error("Error in processTopicPartitions", ex);
    }

    long endTime = System.currentTimeMillis();
    log.info("Finished processTopicPartitions for topic: {}, execution time: {} ms", topic, (endTime - startTime));
  }

  /**
   * 创建并返回一个配置好的KafkaConsumer实例，用于订阅Kafka主题。
   *
   * @return KafkaConsumer<String, String> 已配置好的Kafka消费者，用于消费String类型的键和值。
   */
  private KafkaConsumer<String, String> getTopicConsumer() {
    Properties prop = new Properties();
    prop.put("bootstrap.servers", bootstrapServers);
    prop.put("group.id", "topic-offset-retriever-group");
    prop.put("enable.auto.commit", "true");
    prop.put("auto.commit.interval.ms", "1000");
    prop.put("key.deserializer", "org.apache.kafka.common.serialization.StringDeserializer");
    prop.put("value.deserializer", "org.apache.kafka.common.serialization.StringDeserializer");
    return new KafkaConsumer<>(prop);
  }

  /**
   * 重置指定消费组对于指定主题的消费偏移量。
   *
   * @param groupId 消费组ID，需要重置偏移量的消费组的标识符。
   * @param topic 需要重置偏移量的主题名称。
   * @return 如果成功重置偏移量，则返回true；如果消费组不存在或发生异常，则返回false。
   */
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

  /**
   * 修改指定消费者组的偏移量。
   *
   * @param groupId 消费者组ID，需要修改偏移量的消费者组的标识。
   * @param newOffsets 一个映射，包含需要修改偏移量的主题分区及其新的偏移量。
   * @return 如果偏移量修改成功，则返回true；如果消费者组不存在或其他错误发生，则返回false。
   */
  public boolean modifyConsumerGroupOffset(String groupId, Map<TopicPartition, Long> newOffsets) {
    Properties adminProps = new Properties();
    adminProps.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);

    boolean result = false;
    try (AdminClient adminClient = AdminClient.create(adminProps)) {

      // Describe the consumer group to ensure it exists
      DescribeConsumerGroupsResult describeResult = adminClient.describeConsumerGroups(Collections.singleton(groupId), new DescribeConsumerGroupsOptions());
      KafkaFuture<Map<String, ConsumerGroupDescription>> groupDescription = describeResult.all();
      ConsumerGroupDescription description = groupDescription.get().get(groupId);

      // If the consumer group exists, modify the offsets
      if (description != null) {
        Map<TopicPartition, org.apache.kafka.clients.consumer.OffsetAndMetadata> newOffsetsMap = new HashMap<>();
        for (Map.Entry<TopicPartition, Long> entry : newOffsets.entrySet()) {
          newOffsetsMap.put(entry.getKey(), new org.apache.kafka.clients.consumer.OffsetAndMetadata(entry.getValue()));
        }

        AlterConsumerGroupOffsetsOptions options = new AlterConsumerGroupOffsetsOptions();
        AlterConsumerGroupOffsetsResult modifyResult = adminClient.alterConsumerGroupOffsets(groupId, newOffsetsMap, options);
        KafkaFuture<Void> modifyFuture = modifyResult.all();
        modifyFuture.get();
        System.out.println("Offsets for consumer group " + groupId + " have been modified successfully");
        result = true;
      } else {
        System.out.println("Consumer group " + groupId + " does not exist.");
      }
    } catch (ExecutionException | InterruptedException e) {
      e.printStackTrace();
    }
    return result;
  }

  /**
   * 获取一个配置好的KafkaProducer实例，用于发送字符串类型的消息。
   *
   * @return KafkaProducer<String, String> 返回一个配置了bootstrap服务器和序列化器的KafkaProducer实例。
   */
  private KafkaProducer<String, String> getTopicProducer() {
    Properties props = new Properties();
    props.put("bootstrap.servers", bootstrapServers);
    props.put("key.serializer", "org.apache.kafka.common.serialization.StringSerializer");
    props.put("value.serializer", "org.apache.kafka.common.serialization.StringSerializer");
    return new KafkaProducer<>(props);
  }

  public boolean resetSourceOffset(String key) {
    return produceMessage(CONNECT_OFFSETS_TOPIC, key, null);
  }

  /**
   * 向指定的主题发送消息。
   *
   * @param topic 需要发送消息的主题名称。
   * @param key 消息的键，用于分区消息。
   * @param value 消息的内容。
   * @return 如果消息成功发送，则返回true；如果发送失败，则返回false。
   */
  public boolean produceMessage(String topic, String key, String value) {
    try (KafkaProducer<String, String> producer = getTopicProducer()) {
      ProducerRecord<String, String> record = new ProducerRecord<>(topic, key, value);

      // 发送消息并等待发送结果
      RecordMetadata metadata = producer.send(record).get();

      // 如果发送结果不为 null，则表示发送成功
      if (metadata != null) {
        System.out.println("Message sent successfully to partition " + metadata.partition()
            + " at offset " + metadata.offset());
        return true;
      } else {
        System.err.println("Failed to send message: unknown error");
        return false;
      }
    } catch (Exception e) {
      e.printStackTrace();
      return false;
    }
  }

  public List<KafkaTopicRecord> getTopicRecords(String topicName, Integer partition, Long start, Long end, String retrieveType) {
    try (KafkaConsumer<String, String> consumer = new KafkaConsumer<>(properties)) {
      List<PartitionInfo> partitionInfos = consumer.partitionsFor(topicName);
      ExecutorService executorService = Executors.newFixedThreadPool(partitionInfos.size());
      List<KafkaTopicRecord> topicRecords = new ArrayList<>();

      int maxRecordsPerPartition = Math.max(20 / partitionInfos.size(), 1);

      for (PartitionInfo partitionInfo : partitionInfos) {
        if (partition == null || partition == partitionInfo.partition()) {
          executorService.submit(() -> {
            try (KafkaConsumer<String, String> threadConsumer = new KafkaConsumer<>(properties)) {
              TopicPartition topicPartition = new TopicPartition(topicName, partitionInfo.partition());
              threadConsumer.assign(Collections.singletonList(topicPartition));

              long minOffset = threadConsumer.beginningOffsets(Collections.singleton(topicPartition)).get(topicPartition);
              long maxOffset = threadConsumer.endOffsets(Collections.singleton(topicPartition)).get(topicPartition);

              long startOffset = start != null ? start : minOffset;;
              long endOffset = end != null ? Math.min(end, maxOffset) : maxOffset;

              long fromOffset = Math.max(startOffset, minOffset);;
              if ("newest".equalsIgnoreCase(retrieveType)) {
                fromOffset = Math.max(endOffset - maxRecordsPerPartition, fromOffset);
              }

              threadConsumer.seek(topicPartition, fromOffset);
              ConsumerRecords<String, String> records = threadConsumer.poll(Duration.ofMillis(1000));

              int count = 0;
              for (ConsumerRecord<String, String> record : records) {
                if ((count > maxRecordsPerPartition) || (record.offset() > endOffset)) {
                  break;
                }
                KafkaTopicRecord topicRecord = new KafkaTopicRecord();
                topicRecord.setTopic(topicName);
                topicRecord.setKey(record.key());
                topicRecord.setValue(record.value());
                topicRecord.setPartition(record.partition());
                topicRecord.setOffset(record.offset());
                topicRecord.setTimestamp(record.timestamp());
                topicRecords.add(topicRecord);
                count++;
              }
            }
          });
        }
      }

      executorService.shutdown();
      executorService.awaitTermination(Long.MAX_VALUE, TimeUnit.MILLISECONDS);
      return topicRecords;
    } catch (Exception e) {
      e.printStackTrace();
      return Collections.emptyList();
    }
  }

  public Map<String, String> getTopicConfigurations(String topicName) {
    Properties adminProps = new Properties();
    adminProps.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
    try (AdminClient adminClient = AdminClient.create(adminProps)) {
      ConfigResource topicConfigResource = new ConfigResource(ConfigResource.Type.TOPIC, topicName);
      DescribeConfigsResult describeConfigsResult = adminClient.describeConfigs(Collections.singletonList(topicConfigResource));
      Config config = describeConfigsResult.all().get().get(topicConfigResource);

      Map<String, String> topicConfigurations = new HashMap<>();
      for (ConfigEntry configEntry : config.entries()) {
        topicConfigurations.put(configEntry.name(), configEntry.value());
      }
      return topicConfigurations;
    } catch (InterruptedException | ExecutionException e) {
      e.printStackTrace();
      return Collections.emptyMap();
    }
  }

  public boolean updateTopicConfigurations(String topicName, Map<String, String> configMap) {
    // 设置 Kafka 集群的地址
    Properties adminProps = new Properties();
    adminProps.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);

    // 创建 AdminClient
    try (AdminClient adminClient = AdminClient.create(adminProps)) {
      // 创建要增量更新的配置项列表
      List<AlterConfigOp> configOps = new ArrayList<>();
      for (Map.Entry<String, String> entry : configMap.entrySet()) {
        configOps.add(new AlterConfigOp(new ConfigEntry(entry.getKey(), entry.getValue()), AlterConfigOp.OpType.SET));
      }

      // 创建 ConfigResource 对象，指定主题和配置类型
      ConfigResource configResource = new ConfigResource(ConfigResource.Type.TOPIC, topicName);

      // 创建 Map，用于存储主题及其配置
      Map<ConfigResource, Collection<AlterConfigOp>> configs = new HashMap<>();
      configs.put(configResource, configOps);

      // 使用 AdminClient 来增量更新主题配置
      adminClient.incrementalAlterConfigs(configs).all().get();
      System.out.println("Topic configuration updated successfully.");
      return true;
    } catch (InterruptedException | ExecutionException e) {
      e.printStackTrace();
      return false;
    }
  }

  public boolean createTopic(String topicName, int partitions, short replicationFactor) {
    // 设置 Kafka 集群的地址
    Properties props = new Properties();
    props.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);

    // 创建 AdminClient
    try (AdminClient adminClient = AdminClient.create(props)) {

      // 创建 NewTopic 对象
      NewTopic newTopic = new NewTopic(topicName, partitions, replicationFactor);

      // 使用 AdminClient 来创建主题
      adminClient.createTopics(Collections.singletonList(newTopic)).all().get();
      System.out.println("Topic " + topicName + " created successfully.");
      return true;
    } catch (InterruptedException | ExecutionException e) {
      e.printStackTrace();
      return false;
    }
  }

  public boolean deleteTopic(String topicName) {
    // 设置 Kafka 集群的地址
    Properties props = new Properties();
    props.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);

    try (AdminClient adminClient = AdminClient.create(props)) {

      if (!adminClient.listTopics().names().get().contains(topicName)) {
        this.message = "主题不存在";
        return true;
      }
      // 删除主题
      DeleteTopicsResult deleteTopicsResult = adminClient.deleteTopics(Collections.singleton(topicName));

      // 等待删除操作完成
      KafkaFuture<Void> future = deleteTopicsResult.all();
      future.get(); // 阻塞直到操作完成

      // 检查是否删除成功
      // 主题不存在了，删除成功，否则删除失败
      if (!adminClient.listTopics().names().get().contains(topicName)) {
        this.message = "删除成功";
        return true;
      } else {
        this.message = "删除失败";
        return false;
      }
    } catch (InterruptedException | ExecutionException e) {
      e.printStackTrace();
      return false;
    }
  }

  public void processAllSchemaChange(List<String> topics, RecordProcess<ConsumerRecord<String, String>> process, boolean isFromBeginning) {
    // 配置 Kafka Admin Client
    Properties adminProperties = new Properties();
    adminProperties.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);

    try (AdminClient adminClient = AdminClient.create(adminProperties)) {
      // 创建线程池
      ExecutorService executor = Executors.newCachedThreadPool();

      for (final String topic : topics) {
        // 提交任务到线程池
        executor.submit(() -> {
          try (KafkaConsumer<String, String> consumer = getSchemaChangeConsumer()) {
            // 获取 topic 的描述信息
            DescribeTopicsResult topicsResult = adminClient.describeTopics(Collections.singletonList(topic));
            TopicDescription topicDescription = topicsResult.values().get(topic).get();
            for (TopicPartitionInfo partitionInfo : topicDescription.partitions()) {
              TopicPartition topicPartition = new TopicPartition(topic, partitionInfo.partition());
              // 订阅单个分区
              consumer.assign(Collections.singleton(topicPartition));
              if (isFromBeginning) {
                consumer.seekToBeginning(Collections.singleton(topicPartition));
              }

              while (true) {
                ConsumerRecords<String, String> records = consumer.poll(Duration.ofMillis(1000));
                if (records.isEmpty()) {
                  break;
                }
                for (ConsumerRecord<String, String> record : records) {
                  try {
                    process.process(record);
                  } catch (Exception e) {
                    // 捕获并打印异常信息
                    e.printStackTrace();
                  }
                }
              }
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
    }
  }

  private KafkaConsumer<String, String> getSchemaChangeConsumer() {
    Properties prop = new Properties();
    prop.put("bootstrap.servers", bootstrapServers);
    prop.put("group.id", "schema-change-retriever-group");
    prop.put("enable.auto.commit", "true");
    prop.put("auto.commit.interval.ms", "1000");
    prop.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest");
    prop.put("key.deserializer", "org.apache.kafka.common.serialization.StringDeserializer");
    prop.put("value.deserializer", "org.apache.kafka.common.serialization.StringDeserializer");
    return new KafkaConsumer<>(prop);
  }

  public static void main(String[] args) {
    KafkaAPI api = new KafkaAPI("192.168.230.128:9092");
//    Map<String, String> map = new HashMap<>();
//    map.put("delete.retention.ms", "86400020");
//    System.out.println(api.updateTopicConfigurations("test2.data",map));
//    List<String> topics = new ArrayList<>();
//    topics.add("d01-test");
//    api.processAllSchemaChange(topics, record -> {
//      System.out.println(record);
//    });
//    Map<String, String> topicConfigurations = api.getTopicConfigurations("test2.data");
//    System.out.println(topicConfigurations);
//    List<KafkaTopicRecord> newest = api.getTopicRecords("test2.data", null, null, 9l, "newest");
//    for (KafkaTopicRecord record : newest) {
//      System.out.println(record);
//    }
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
