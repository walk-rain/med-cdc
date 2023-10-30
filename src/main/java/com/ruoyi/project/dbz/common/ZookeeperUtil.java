package com.ruoyi.project.dbz.common;

import org.I0Itec.zkclient.ZkClient;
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
    ZooKeeper zookeeper = null;
    try {
      ZKClientConfig config = new ZKClientConfig();
      config.setProperty("zookeeper.recovery.retry","3");
      config.setProperty("zookeeper.request.timeout", "2000");
      zookeeper = new ZooKeeper(connectStr, SESSION_TIME_OUT, event -> {
        if (event.getState() == Watcher.Event.KeeperState.SyncConnected) {
          System.out.println("Watch received event");
          countDownLatch.countDown();
        }
      }, config);
//      System.out.println("zookeeper.recovery.retry: " + zookeeper.getClientConfig().getInt("zookeeper.recovery.retry", 100));
    } catch (IOException e) {
      e.printStackTrace();
    }

    boolean result = false;
    try {
      countDownLatch.await();
      result = true;
    } catch (InterruptedException e) {
      e.printStackTrace();
    }
    if (zookeeper != null) {
      try {
        zookeeper.close();
      } catch (InterruptedException e) {
        throw new RuntimeException(e);
      }
    }
    return result;
  }

  public static boolean test() {
    boolean result = false;
    try {
      ZkClient zkClient = new ZkClient("192.168.230.128:2181", 10000);
      System.out.println("连接成功");
      result = true;
      zkClient.close();
    } catch (Exception e) {
//      e.printStackTrace();
    }
    return result;
  }

  public static void main(String[] args) {
//    boolean result = testConnection("192.168.230.128:2181");
    boolean result = test();
    System.out.println("连接结果： " + result);
  }
}
