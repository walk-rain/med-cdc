package com.ruoyi.project.dbz.websocket;

import com.jcraft.jsch.ChannelExec;
import com.jcraft.jsch.JSch;
import com.ruoyi.framework.websocket.SemaphoreUtils;
import com.ruoyi.framework.websocket.WebSocketUsers;
import com.ruoyi.project.dbz.domain.DbzServer;
import com.ruoyi.project.dbz.service.IDbzServerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.stereotype.Component;

import javax.websocket.*;
import javax.websocket.server.ServerEndpoint;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;
import java.util.Properties;
import java.util.concurrent.Semaphore;

@Component
@ServerEndpoint("/websocket/logfile")
public class LogFileServer {
  private static IDbzServerService dbzServerService;

  @Autowired
  public void setIDbzServerService(IDbzServerService dbzServerService) {
    LogFileServer.dbzServerService = dbzServerService;
  }

  private static final Logger LOGGER = LoggerFactory.getLogger(LogFileServer.class);

  public static int socketMaxOnlineCount = 10;

  private static Semaphore socketSemaphore = new Semaphore(socketMaxOnlineCount);

  private boolean stopSignal = false;

  private com.jcraft.jsch.Session jSession;
  private ChannelExec channelExec;

  private Thread logReaderThread;

  @OnOpen
  public void onOpen(Session session) throws Exception
  {
    boolean semaphoreFlag = false;
    // 尝试获取信号量
    semaphoreFlag = SemaphoreUtils.tryAcquire(socketSemaphore);
    if (!semaphoreFlag)
    {
      // 未获取到信号量
      LOGGER.error("\n 当前日志文件打开超过限制数- {}", socketMaxOnlineCount);
      WebSocketUsers.sendMessageToUserByText(session, "当前日志文件打开超过限制数：" + socketMaxOnlineCount);
      session.close();
    }
    else
    {
      LOGGER.info("\n 建立连接 - {}", session);
    }
  }

  @OnClose
  public void onClose(Session session)
  {
    LOGGER.info("\n 关闭连接 - {}", session);
    SemaphoreUtils.release(socketSemaphore);
  }

  @OnError
  public void onError(Session session, Throwable exception) throws Exception
  {
    if (session.isOpen())
    {
      // 关闭连接
      session.close();
    }
    String sessionId = session.getId();
    LOGGER.info("\n 连接异常 - {}", sessionId);
    LOGGER.info("\n 异常信息 - {}", exception);
    // 获取到信号量则需释放
    SemaphoreUtils.release(socketSemaphore);
  }

  @OnMessage
  public void onMessage(String message, Session session) throws IOException {
    String [] params = message.trim().split(",");
    if (params.length >= 1) {
      String type = params[0];
      if (type.equals("start")) {
        if (params.length >= 3) {
          String connectorName = params[1];
          String id = params[2];
          String ipaddr = params[3].split(":")[0];
          String grepStr = connectorName + "|task-" + id;
          DbzServer server = new DbzServer();
          server.setIpaddr(ipaddr);
          System.out.println(dbzServerService);
          List<DbzServer> dbzServers = dbzServerService.selectDbzServerList(server);
          if (dbzServers != null && !dbzServers.isEmpty()) {
            sendMessage(session, dbzServers.get(0),grepStr);
          } else {
            session.getBasicRemote().sendText("找不到服务器\"" + ipaddr + "\"的配置信息");
          }
        }
      } else if (type.equals("stop")) {
        stopSignal = true;
        if (channelExec != null) {
          channelExec.disconnect();
        }
        if (jSession != null) {
          jSession.disconnect();
        }
      }
    }
  }
  private void sendMessage(Session session, DbzServer server, String grepStr) throws IOException {
    String user = server.getUser();
    String host = server.getIpaddr();
    int port = Math.toIntExact(server.getPort());
    String password = server.getPassword();
    String command = "tail -f -n 100 /opt/modules/confluent-7.5.0/logs/connect.log | grep '" + grepStr + "'";
    //command = "sh -c \"tail -f -n 200 /opt/modules/confluent-7.5.0/logs/connect.log | grep 'task-0'\"";

    try {
      JSch jsch = new JSch();
      jSession = jsch.getSession(user, host, port);
      jSession.setPassword(password);

      // 设置 SSH 连接属性
      Properties config = new Properties();
      config.put("StrictHostKeyChecking", "no");
      jSession.setConfig(config);

      jSession.connect();

      // 执行命令
      channelExec = (ChannelExec) jSession.openChannel("exec");
      channelExec.setCommand(command);
      channelExec.connect();

      logReaderThread = getThread(session);

    } catch (Exception e) {
      e.printStackTrace();
      session.getBasicRemote().sendText("连接服务器失败");
    }
  }

  private Thread getThread(Session session) throws IOException {
    BufferedReader reader = new BufferedReader(new InputStreamReader(channelExec.getInputStream(), "UTF-8"));

    Thread logReaderThread = new Thread(() -> {
      try {
        String line;
        while ((line = reader.readLine()) != null) {
          session.getBasicRemote().sendText(line);
          if (stopSignal) break;
        }
      } catch (Exception e) {
        e.printStackTrace();
      } finally {
        try {
          reader.close();  // 关闭 BufferedReader
          channelExec.disconnect();  // 确保通道已断开
          jSession.disconnect();     // 断开 SSH 会话
        } catch (Exception ex) {
          ex.printStackTrace();
        }
      }
    });

    logReaderThread.start();
    return logReaderThread;
  }
}