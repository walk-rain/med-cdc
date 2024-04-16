package com.ruoyi.project.dbz.api;

import org.apache.kafka.clients.consumer.ConsumerRecord;

public interface RecordProcess<T> {
  public void process(T record);
}