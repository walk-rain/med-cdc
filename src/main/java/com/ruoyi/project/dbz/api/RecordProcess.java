package com.ruoyi.project.dbz.api;

import org.apache.kafka.clients.consumer.ConsumerRecord;

public interface RecordProcess {
  public void process(ConsumerRecord<String, String> record);
}