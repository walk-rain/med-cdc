package com.ruoyi.project.dbz.api;

import com.jcraft.jsch.ChannelExec;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Properties;

public class RemoteLogTailer {
  public static void main(String[] args) {
    // netstat -tnp | grep sshd
    String user = "root";
    String host = "192.168.230.128";
    int port = 22;
    String password = "123456";
    String command = "tail -f -n 100 /opt/modules/confluent-7.5.0/logs/connect.log.2024-07-30-15";
//    String command = "df -h";

    try {
      JSch jsch = new JSch();
      Session session = jsch.getSession(user, host, port);
      session.setPassword(password);

      // 设置 SSH 连接属性
      Properties config = new Properties();
      config.put("StrictHostKeyChecking", "no");
      session.setConfig(config);

      session.connect();

      // 执行命令
      ChannelExec channelExec = (ChannelExec) session.openChannel("exec");
      channelExec.setCommand(command);

//      channelExec.setPty(true);
      channelExec.connect();

      InputStream in = channelExec.getInputStream();
      BufferedReader reader = new BufferedReader(new InputStreamReader(in, "UTF-8"));


//      String line;
//      while ((line = reader.readLine()) != null) {
//        System.out.println(line);  // 输出日志中的每一行
//      }

      Thread logReaderThread = new Thread(() -> {
        try {
          String line;
          while ((line = reader.readLine()) != null) {
            System.out.println(line);  // 输出日志中的每一行
          }
        } catch (Exception e) {
          e.printStackTrace();
        }
      });
      logReaderThread.start();

      logReaderThread.join();

      channelExec.disconnect();
      session.disconnect();
    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}