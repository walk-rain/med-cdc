package com.ruoyi.project.dbz.common;

import org.apache.zookeeper.WatchedEvent;
import org.apache.zookeeper.Watcher;
import org.apache.zookeeper.ZooKeeper;
import org.apache.zookeeper.client.ZKClientConfig;

import java.io.IOException;
import java.util.concurrent.CountDownLatch;

public class ZookeeperUtil {
  private static final int SESSION_TIME_OUT = 2000;
  public static boolean testConnection(String connectStr) {
    CountDownLatch countDownLatch = new CountDownLatch(1);
    try {
//      ZKClientConfig config = new ZKClientConfig();
//      config.setProperty("zookeeper.recovery.retry","3");
//      config.setProperty("zookeeper.request.timeout", "2000");
      ZooKeeper zookeeper = new ZooKeeper(connectStr, SESSION_TIME_OUT, event -> {
        if (event.getState() == Watcher.Event.KeeperState.SyncConnected) {
          System.out.println("Watch received event");
          countDownLatch.countDown();
        }
      });
//      System.out.println("zookeeper.recovery.retry: " + zookeeper.getClientConfig().getInt("zookeeper.recovery.retry", 100));
    } catch (IOException e) {
      e.printStackTrace();
    }
    try {
      countDownLatch.await();
      return true;
    } catch (InterruptedException e) {
      e.printStackTrace();
    }
    return false;
  }

  public static void main(String[] args) {
    boolean result = testConnection("192.168.58.150:2181");
    System.out.println("连接结果： " + result);
  }
}
