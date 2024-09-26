package com.ruoyi.project.dbz.api;

import com.jcraft.jsch.ChannelExec;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.JSchException;
import com.jcraft.jsch.Session;
import com.ruoyi.project.dbz.domain.DbzServer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class RemoteServerManager {

  private static final Logger log = LoggerFactory.getLogger(RemoteServerManager.class);
  private DbzServer server;

  Session session;

  public RemoteServerManager(DbzServer server) {
    this.server = server;
  }

  // 连接到远程服务器
  public boolean connect() throws JSchException {
    if ((session == null) || (!session.isConnected())) {
      JSch jsch = new JSch();
      session = jsch.getSession(server.getUser(), server.getIpaddr(), server.getPort().intValue());
      session.setPassword(server.getPassword());
      // 设置 SSH 连接属性
      Properties config = new Properties();
      config.put("StrictHostKeyChecking", "no");
      session.setConfig(config);
      session.connect();
    }
    return session.isConnected();
  }

  // 断开连接
  public void disconnect() {
    if (session != null && session.isConnected()) {
      session.disconnect();
    }
  }

  // 测试连接
  public boolean testConnection() {
    boolean result = false;
    try {
      result = connect();
      disconnect();
    } catch (JSchException e) {
      log.error("testConnection error", e);
    }
    return result;
  }

  public boolean isConnected() {
    return session != null && session.isConnected();
  }

  // 执行远程命令
  private String executeCommand(String command) throws Exception {
    if (connect()) {
      ChannelExec channelExec = (ChannelExec) session.openChannel("exec");
      channelExec.setCommand(command);
      channelExec.setErrStream(System.err);

      BufferedReader reader = new BufferedReader(new InputStreamReader(channelExec.getInputStream()));
      channelExec.connect();

      StringBuilder outputBuffer = new StringBuilder();
      String line;
      while ((line = reader.readLine()) != null) {
        outputBuffer.append(line).append("\n");
      }

      channelExec.disconnect();
      return outputBuffer.toString();
    } else {
      throw new Exception("SSH session not connected.");
    }
  }

  // 获取 df -Th 结果并解析
  public List<FileSystemInfo> getFileSystemInfo() throws Exception {
    String command = "df -Th | grep -v -E 'devtmpfs|tmpfs|overlay'";
    String result = executeCommand(command);

    List<FileSystemInfo> fileSystemInfoList = new ArrayList<>();
    String[] lines = result.split("\n");

    // 跳过第一行的列名，从第二行开始解析
    for (int i = 1; i < lines.length; i++) {
      String[] columns = lines[i].split("\\s+");
      if (columns.length >= 7) {
        FileSystemInfo fsInfo = new FileSystemInfo(
            columns[0], // Filesystem
            columns[1], // Type
            columns[2], // Size
            columns[3], // Used
            columns[4], // Avail
            columns[5], // Use%
            columns[6]  // Mounted on
        );
        fileSystemInfoList.add(fsInfo);
      }
    }
    return fileSystemInfoList;
  }

  // 获取并解析 CPU 使用情况
  public CpuUsageInfo getCpuUsage() throws Exception {
    String command = "top -bn1 | grep 'Cpu(s)'";
    String result = executeCommand(command);

    // 示例: %Cpu(s):  0.0 us,  8.6 sy,  0.0 ni, 91.4 id,  0.0 wa,  0.0 hi,  0.0 si,  0.0 st
    String[] parts = result.split(",");
    CpuUsageInfo cpuInfo = new CpuUsageInfo();

    for (String part : parts) {
      if (part.contains("us")) {
        cpuInfo.setUserUsage(parsePercentage(part));
      } else if (part.contains("sy")) {
        cpuInfo.setSystemUsage(parsePercentage(part));
      } else if (part.contains("id")) {
        cpuInfo.setIdle(parsePercentage(part));
      } else if (part.contains("wa")) {
        cpuInfo.setWait(parsePercentage(part));
      }
    }
    return cpuInfo;
  }

  private double parsePercentage(String str) {
    return Double.parseDouble(str.replaceAll("[^0-9.]", "").trim());
  }

  // 获取并解析内存使用情况
  public MemoryUsageInfo getMemoryUsage() throws Exception {
    String command = "free -m";
    String result = executeCommand(command);

    // 示例输出:
    //              total        used        free      shared  buff/cache   available
    // Mem:           3770         516        2847          71         406        2965
    // Swap:          2048           0        2048
    String[] lines = result.split("\n");
    String[] memData = lines[1].split("\\s+");
    String[] swapData = lines[2].split("\\s+");

    MemoryUsageInfo memoryInfo = new MemoryUsageInfo();
    memoryInfo.setTotalMemory(Long.parseLong(memData[1]));
    memoryInfo.setUsedMemory(Long.parseLong(memData[2]));
    memoryInfo.setFreeMemory(Long.parseLong(memData[3]));
    memoryInfo.setSharedMemory(Long.parseLong(memData[4]));
    memoryInfo.setBufferCache(Long.parseLong(memData[5]));
    memoryInfo.setAvailableMemory(Long.parseLong(memData[6]));

    memoryInfo.setTotalSwap(Long.parseLong(swapData[1]));
    memoryInfo.setUsedSwap(Long.parseLong(swapData[2]));
    memoryInfo.setFreeSwap(Long.parseLong(swapData[3]));

    return memoryInfo;
  }


  public static void main(String[] args) {
    DbzServer server = new DbzServer();
    server.setIpaddr("192.168.230.128");
    server.setPort(22L);
    server.setUser("root");
    server.setPassword("123456");

    RemoteServerManager remoteServerManager = new RemoteServerManager(server);

    try {
      if (remoteServerManager.testConnection()) {
        // 获取文件系统信息
        List<FileSystemInfo> fsInfoList = remoteServerManager.getFileSystemInfo();
        fsInfoList.forEach(System.out::println);

        // 获取 CPU 使用情况
        CpuUsageInfo cpuUsage = remoteServerManager.getCpuUsage();
        System.out.println("CPU 使用情况:\n" + cpuUsage);

        // 获取内存使用情况
        MemoryUsageInfo memoryUsage = remoteServerManager.getMemoryUsage();
        System.out.println("内存使用情况:\n" + memoryUsage);
      } else {
        System.out.println("连接失败");
      }
    } catch (Exception e) {
      e.printStackTrace();
    } finally {
      remoteServerManager.disconnect();
    }
  }
}