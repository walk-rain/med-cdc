package com.ruoyi.project.dbz.controller;

import com.ruoyi.project.dbz.api.KafkaConnectAPI;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component("MessageAlterTasks")
public class MessageAlterTasks {
  public void ogg() {

  }

  public void debezium() {
    StringBuilder alterMsg = new StringBuilder();
    KafkaConnectAPI api = new KafkaConnectAPI("192.168.230.128:8083");
    List<String> connectors = api.listConnectors();
//    List<String> errors = new ArrayList<>();
    for (String item : connectors) {
      if (!KafkaConnectAPI.isStatusHealthy(api.getConnectorStatus(item))) {
        alterMsg.append("同步任务 ").append(item).append(" 异常");
      }
    }
    if (alterMsg.length() > 0) {
      System.out.println("触发报警");
      System.out.println(alterMsg);
    }
  }

  public static void main(String[] args) {
    MessageAlterTasks tasks = new MessageAlterTasks();
    tasks.debezium();
  }
}