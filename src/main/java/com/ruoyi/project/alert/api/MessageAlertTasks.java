package com.ruoyi.project.alert.api;

import com.ruoyi.project.alert.domain.ProcessMonitorConfig;
import com.ruoyi.project.alert.service.IProcessMonitorConfigService;
import com.ruoyi.project.dbz.api.KafkaConnectAPI;
import com.ruoyi.project.dbz.service.IDbzConnectorsService;
import com.ruoyi.project.ogg.service.IOggSyncProcessService;
import com.ruoyi.soap.SMSWebService;
import com.ruoyi.soap.SMSWebServiceSoap;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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
    StringBuilder msg = new StringBuilder();
    oggSyncProcessService.modifyProcess();
    dbzConnectorsService.getConnectors();
    ProcessMonitorConfig monitorConfig = new ProcessMonitorConfig();
    monitorConfig.setMonitorSwitch("on");
    List<ProcessMonitorConfig> processMonitorConfigs = processMonitorConfigService.selectProcessMonitorConfigList(monitorConfig);

    Set<String> abnormalProcessNames = new HashSet<>();
    Set<String> highLatencyProcessNames = new HashSet<>();
    for (ProcessMonitorConfig config : processMonitorConfigs) {
      if (!"RUNNING".equalsIgnoreCase(config.getState())) {
        if ("on".equalsIgnoreCase(config.getStatusMonitorSwitch())) {
          System.out.println(config.getProcessName() + " 状态异常");
          abnormalProcessNames.add(config.getProcessName());
        }
      } else {
        if ("on".equalsIgnoreCase(config.getLatencyMonitorSwitch())) {
          if (config.getLatencyThreshold() != null) {
            if ((new Date().getTime() - config.getAuditTime().getTime()) / 1000 > config.getLatencyThreshold()) {
              System.out.println(config.getProcessName() + " 延迟过高");
              highLatencyProcessNames.add(config.getProcessName());
            }
          }
        }
      }
    }
    if (!abnormalProcessNames.isEmpty()) {
      msg.append("进程 ").append(abnormalProcessNames).append(" 状态异常");
    }
    if (!highLatencyProcessNames.isEmpty()) {
      if (msg.length() > 0) { msg.append("；"); }
      msg.append("进程 ").append(highLatencyProcessNames).append(" 延迟过高。");
    }
    if (msg.length() > 0) { msg.append("。"); }
    System.out.println(msg);

    if (!abnormalProcessNames.isEmpty() || !highLatencyProcessNames.isEmpty()) {
      SMSWebService smsWebService = new SMSWebService();
      SMSWebServiceSoap smsWebServiceSoap = smsWebService.getSMSWebServiceSoap();

      for (String number : phoneNumbers.split(",")) {
        if (number.length() == 11) {
          System.out.println("send to phone: " + number);
          String contentXML = "<Request><SMSType>HIS</SMSType><Phone>" + number + "</Phone><Content>" + msg + "</Content></Request>";
          System.out.println("request: " + contentXML);
          String response = smsWebServiceSoap.smsService("SMS001", contentXML);
          System.out.println("response: " + response);
        }
      }
    }
  }
}