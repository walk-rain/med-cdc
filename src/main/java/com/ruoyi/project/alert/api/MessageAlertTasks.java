package com.ruoyi.project.alert.api;

import com.ruoyi.project.alert.api.sender.MessageSenderBJFC;
import com.ruoyi.project.alert.api.sender.MessageSenderWFRM;
import com.ruoyi.project.alert.domain.ProcessMonitorConfig;
import com.ruoyi.project.alert.service.IProcessMonitorConfigService;
import com.ruoyi.project.dbz.api.KafkaConnectAPI;
import com.ruoyi.project.dbz.service.IDbzConnectorsService;
import com.ruoyi.project.ogg.service.IOggSyncProcessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.*;

@Component("MessageAlertTasks")
public class MessageAlertTasks {

  @Autowired
  private IOggSyncProcessService oggSyncProcessService;

  @Autowired
  private IDbzConnectorsService dbzConnectorsService;

  @Autowired
  private IProcessMonitorConfigService processMonitorConfigService;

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

  public void send(String phoneNumbers) {
    oggSyncProcessService.modifyProcess();
    dbzConnectorsService.getConnectors();
    ProcessMonitorConfig monitorConfig = new ProcessMonitorConfig();
    monitorConfig.setMonitorSwitch("on");
    List<ProcessMonitorConfig> processMonitorConfigs = processMonitorConfigService.selectProcessMonitorConfigList(monitorConfig);

    List<String> abnormalMsgs = new ArrayList<>();
    List<String> latencyMsgs = new ArrayList<>();

    for (ProcessMonitorConfig config : processMonitorConfigs) {
      String bizName = (config.getBizDesc() != null) ? config.getBizDesc() : config.getProcessName();

      // 1. 状态监控
      if (!"RUNNING".equalsIgnoreCase(config.getState())) {
        if ("on".equalsIgnoreCase(config.getStatusMonitorSwitch())) {
          abnormalMsgs.add(bizName + "(状态:" + config.getState() + ")");
        }
      }
      // 2. 延迟监控
      else if ("on".equalsIgnoreCase(config.getLatencyMonitorSwitch()) && config.getAuditTime() != null) {
        long diffSeconds = (System.currentTimeMillis() - config.getAuditTime().getTime()) / 1000;
        long threshold = config.getLatencyThreshold() != null ? config.getLatencyThreshold() : 3600; // 默认1小时

        if (diffSeconds > threshold) {
          latencyMsgs.add(bizName + "(" + formatDuration(diffSeconds) + ")");
        }
      }
    }

    // 3. 组装最终短信内容
    StringBuilder msg = new StringBuilder();
    if (!abnormalMsgs.isEmpty() || !latencyMsgs.isEmpty()) {
      msg.append("【数据采集告警】");

      if (!abnormalMsgs.isEmpty()) {
        msg.append("异常:").append(String.join(",", abnormalMsgs));
      }

      if (!latencyMsgs.isEmpty()) {
        if (!abnormalMsgs.isEmpty()) msg.append("；");
        msg.append("延迟:").append(String.join(",", latencyMsgs));
      }

      msg.append("，请及时查看。");
    }
    System.out.println(msg);

    if (msg.length() > 0) {
      String finalMsg = msg.toString();
      int maxLength = 70;
      if (finalMsg.length() > maxLength) {
        finalMsg = finalMsg.substring(0, maxLength) + "...";
      }
//      ISendMessage sender = new MessageSenderBJFC();
      ISendMessage sender = new MessageSenderWFRM();
      boolean result = sender.sendSMS(Arrays.asList(phoneNumbers.split(",")), finalMsg);
    }
  }

  private String formatDuration(long seconds) {
    if (seconds < 60) return seconds + "s";
    long minutes = seconds / 60;
    if (minutes < 60) return minutes + "m";
    long hours = minutes / 60;
    if (hours < 24) return hours + "h" + (minutes % 60) + "m";
    long days = hours / 24;
    return days + "d" + (hours % 24) + "h";
  }
}