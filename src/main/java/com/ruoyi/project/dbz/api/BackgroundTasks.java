package com.ruoyi.project.dbz.api;

import com.ruoyi.project.dbz.domain.DbzCluster;
import com.ruoyi.project.dbz.service.IDbzClusterService;
import com.ruoyi.project.dbz.service.IDbzConsumerOffsetsHistoryService;
import com.ruoyi.project.dbz.service.IDbzTopicOffsetsHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import scala.Int;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.List;

@Component("BackgroundTasks")
public class BackgroundTasks {

  @Autowired
  IDbzTopicOffsetsHistoryService dbzTopicOffsetsHistoryService;

  @Autowired
  IDbzConsumerOffsetsHistoryService dbzConsumerOffsetsHistoryService;

  @Autowired
  IDbzClusterService dbzClusterService;

  public void receiveTopicOffsets(Long clusterId) {
    dbzTopicOffsetsHistoryService.receiveTopicOffsetsFromCluster(clusterId);
  }

  public void receiveTopicOffsets(Integer clusterId) {
    long clusterIdLong = clusterId.longValue();
    receiveTopicOffsets(clusterIdLong);
  }

  public void receiveTopicOffsets(String clusterId) {
    long clusterIdLong = Long.parseLong(clusterId);
    receiveTopicOffsets(clusterIdLong);
  }

  public void receiveTopicOffsets() {
    List<DbzCluster> dbzClusters = dbzClusterService.selectDbzClusterList(null);
    for (DbzCluster dbzCluster : dbzClusters) {
      receiveTopicOffsets(dbzCluster.getId());
    }
  }

  public void receiveConsumerOffsets(Long clusterId) {
    dbzConsumerOffsetsHistoryService.receiveConsumerOffsetsFromCluster(clusterId);
  }

  public void receiveConsumerOffsets(Integer clusterId) {
    long clusterIdLong = clusterId.longValue();
    receiveConsumerOffsets(clusterIdLong);
  }

  public void receiveConsumerOffsets(String clusterId) {
    long clusterIdLong = Long.parseLong(clusterId);
    receiveConsumerOffsets(clusterIdLong);
  }

  public void receiveConsumerOffsets() {
    List<DbzCluster> dbzClusters = dbzClusterService.selectDbzClusterList(null);
    for (DbzCluster dbzCluster : dbzClusters) {
      receiveConsumerOffsets(dbzCluster.getId());
    }
  }

  public void deleteOldOffsets(Integer days) {
    deleteOldTopicOffsets(days);
    deleteOldConsumerOffsets(days);
  }

  public void deleteOldOffsets(String days) {
    int daysInt = Integer.parseInt(days);
    deleteOldTopicOffsets(daysInt);
    deleteOldConsumerOffsets(daysInt);
  }

  public void deleteOldOffsets() {
    int days = 21;
    deleteOldTopicOffsets(days);
    deleteOldConsumerOffsets(days);
  }

  public void deleteOldTopicOffsets(Integer days) {
    dbzTopicOffsetsHistoryService.deleteDbzTopicOffsetsHistoryOld(getCutOffDate(days));
  }

  public void deleteOldConsumerOffsets(Integer days) {
    dbzConsumerOffsetsHistoryService.deleteDbzConsumerOffsetsHistoryOld(getCutOffDate(days));
  }

  public Date getCutOffDate(Integer days) {
    // 获取当前的日期时间
    LocalDateTime now = LocalDateTime.now();
    // 计算当前时间减去指定天数的时间点
    LocalDateTime cutoffDateTime = now.minusDays(days);
    // 将 LocalDateTime 转换为 Date
    return Date.from(cutoffDateTime.atZone(ZoneId.systemDefault()).toInstant());
  }
}