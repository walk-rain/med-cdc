package com.ruoyi.project.dbz.api;

import com.ruoyi.project.dbz.domain.DbzCluster;
import com.ruoyi.project.dbz.service.IDbzClusterService;
import com.ruoyi.project.dbz.service.IDbzConsumerOffsetsHistoryService;
import com.ruoyi.project.dbz.service.IDbzTopicOffsetsHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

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
}