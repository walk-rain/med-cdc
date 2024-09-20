package com.ruoyi.project.dbz.service.impl;

import java.util.*;
import java.util.concurrent.CompletableFuture;

import com.alibaba.fastjson2.JSONArray;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.project.alert.mapper.ProcessMonitorConfigMapper;
import com.ruoyi.project.dbz.common.StringFilter;
import com.ruoyi.project.dbz.domain.*;
import com.ruoyi.project.dbz.mapper.DbzClusterMapper;
import com.ruoyi.project.dbz.service.IDbzConfigService;
import com.ruoyi.project.dbz.service.IDbzTopicOffsetsHistoryService;
import com.ruoyi.project.dbz.service.KafkaConnectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.ruoyi.project.dbz.mapper.DbzConnectorsMapper;
import com.ruoyi.project.dbz.service.IDbzConnectorsService;
import org.springframework.web.client.RestTemplate;
import scala.Int;

/**
 * 同步进程Service业务层处理
 *
 * @author ruoyi
 * @date 2023-08-03
 */
@Service
public class DbzConnectorsServiceImpl implements IDbzConnectorsService
{
  @Autowired
  private DbzConnectorsMapper dbzConnectorsMapper;

  @Autowired
  private DbzClusterMapper dbzClusterMapper;

  @Autowired
  private ProcessMonitorConfigMapper processMonitorConfigMapper;

  @Autowired
  private IDbzConfigService dbzConfigService;

  @Autowired
  IDbzTopicOffsetsHistoryService dbzTopicOffsetsHistoryService;

  /**
   * 查询同步进程
   *
   * @param id 同步进程主键
   * @return 同步进程
   */
  @Override
  public DbzConnectors selectDbzConnectorsById(Long id)
  {
    return dbzConnectorsMapper.selectDbzConnectorsById(id);
  }

  @Override
  public DbzConnectors selectDbzConnectorsByName(String name) {
    return dbzConnectorsMapper.selectDbzConnectorsByName(name);
  }

  /**
   * 查询同步进程列表
   *
   * @param dbzConnectors 同步进程
   * @return 同步进程
   */
  @Override
  public List<DbzConnectors> selectDbzConnectorsList(DbzConnectors dbzConnectors)
  {
    return dbzConnectorsMapper.selectDbzConnectorsList(dbzConnectors);
  }

  /**
   * 新增同步进程
   *
   * @param dbzConnectors 同步进程
   * @return 结果
   */
  @Override
  public int insertDbzConnectors(DbzConnectors dbzConnectors)
  {
    dbzConnectors.setCreateTime(DateUtils.getNowDate());
    return dbzConnectorsMapper.insertDbzConnectors(dbzConnectors);
  }

  @Override
  public int insertOrUpdateDbzConnectors(DbzConnectors dbzConnectors)
  {
    dbzConnectors.setCreateTime(DateUtils.getNowDate());
    return dbzConnectorsMapper.insertOrUpdateDbzConnectors(dbzConnectors);
  }

  /**
   * 修改同步进程
   *
   * @param dbzConnectors 同步进程
   * @return 结果
   */
  @Override
  public int updateDbzConnectors(DbzConnectors dbzConnectors)
  {
    dbzConnectors.setUpdateTime(DateUtils.getNowDate());
    return dbzConnectorsMapper.updateDbzConnectors(dbzConnectors);
  }

  /**
   * 批量删除同步进程
   *
   * @param ids 需要删除的同步进程主键
   * @return 结果
   */
  @Override
  public int deleteDbzConnectorsByIds(Long[] ids)
  {
    return dbzConnectorsMapper.deleteDbzConnectorsByIds(ids);
  }

  @Override
  public int delMarkDbzConnectorsByIds(Long[] ids)
  {
    return dbzConnectorsMapper.delMarkDbzConnectorsByIds(ids);
  }

  /**
   * 删除同步进程信息
   *
   * @param id 同步进程主键
   * @return 结果
   */
  @Override
  public int deleteDbzConnectorsById(Long id)
  {
    return dbzConnectorsMapper.deleteDbzConnectorsById(id);
  }

  @Override
  public int deleteDbzConnectorsByName(String name) {
    return dbzConnectorsMapper.deleteDbzConnectorsByName(name);
  }

  @Override
  public int deleteDbzConnectorsNameExcept(String[] names) {
    return dbzConnectorsMapper.deleteDbzConnectorsNameExcept(names);
  }

  @Override
  public int delMarkDbzConnectorsNameExcept(String[] names) {
    return dbzConnectorsMapper.delMarkDbzConnectorsNameExcept(names);
  }

  @Override
  public void getConnectors(Long clusterId) {
    getConnectors(clusterId, null);
  }

  @Override
  public void getConnectors(Long clusterId, String queryConnectorName) {
    DbzCluster dbzCluster = dbzClusterMapper.selectDbzClusterById(clusterId);
    KafkaConnectService service = new KafkaConnectService();
    List<String> names = service.lisConnectors(dbzCluster);
    List<String> filteredNames = new ArrayList<>();
    if (queryConnectorName == null || queryConnectorName.isEmpty()) {
      filteredNames.addAll(names);
    } else {
      filteredNames.addAll(StringFilter.filterListIgnoreCase(names, queryConnectorName));
    }
    List<Status> allConnectorStatus = service.getAllConnectorStatus(dbzCluster, filteredNames);
    for (Status status : allConnectorStatus) {
      DbzConnectors dbzConnectors = new DbzConnectors();
      dbzConnectors.setClusterId(clusterId);
      dbzConnectors.setName(status.getConnector().getName());
      dbzConnectors.setState(status.getState());
      dbzConnectors.setType(status.getConnector().getType());
      dbzConnectors.setTaskNum(status.getTasks().size());
//      insertOrUpdateDbzConnectors(dbzConnectors);
      DbzConnectors dbc = selectDbzConnectorsByName(dbzConnectors.getName());
      if (dbc == null) {
        insertDbzConnectors(dbzConnectors);
      } else {
        dbzConnectors.setId(dbc.getId());
        updateDbzConnectors(dbzConnectors);
      }
      //names.add(dbzConnectors.getName());
    }
    if (!names.isEmpty()) {
//      ConnectorParam connectorParam = new ConnectorParam();
//      connectorParam.setClusterId(clusterId);
//      connectorParam.setConnectorNames(names.toArray(new String[0]));
//      Long[] connectorIds = selectDbzConnectorIdsByName(connectorParam);
//      if (connectorIds.length > 0) {
//        processMonitorConfigMapper.deleteProcessMonitorConfigByDebezium(connectorIds);
//      }
      //deleteDbzConnectorsNameExcept(names.toArray(new String[0]));
      delMarkDbzConnectorsNameExcept(names.toArray(new String[0]));
    }
  }

  @Override
  public void getConnectors(DbzConnectors dbzConnectors) {
    getConnectors(dbzConnectors.getClusterId());
  }

  @Override
  public void getConnectors() {
    List<DbzCluster> dbzClusters = dbzClusterMapper.selectDbzClusterList(null);
    for (DbzCluster cluster : dbzClusters) {
      getConnectors(cluster.getId());
    }
  }

  @Override
  public DbzConnectorsCount getStateCountByClusterId(Long clusterId) {
    List<Map<String, Object>> stateCounts = dbzConnectorsMapper.getStateCountByClusterId(clusterId);
    HashMap<String, Integer> countsMap = new HashMap<>();
    int totalCount = 0;
    for (Map<String, Object> stateCount : stateCounts) {
      String state = "";
      int count = 0;
      for (String key : stateCount.keySet()) {
        if ("state".equalsIgnoreCase(key)) {
          state = String.valueOf(stateCount.get(key));
        } else if ("count".equalsIgnoreCase(key)) {
          count = Integer.parseInt(String.valueOf(stateCount.get(key)));
        }
      }
      countsMap.put(state, count);
      totalCount += count;
    }
    DbzConnectorsCount connectorsCount = new DbzConnectorsCount();
    connectorsCount.setTotal(totalCount);
    connectorsCount.setStateCounts(stateCounts);
    return connectorsCount;
  }

  @Override
  public Long[] selectDbzConnectorIdsByName(ConnectorParam connectorParam) {
    return dbzConnectorsMapper.selectDbzConnectorIdsByName(connectorParam);
  }

  @Override
  public List<DbzConnectors> selectDbzConnectorsByState(ConnectorParam connectorParam) {
    return dbzConnectorsMapper.selectDbzConnectorsByState(connectorParam);
  }

  @Override
  public boolean refreshDelay(Long clusterId) {
    // 创建 CompletableFuture 对象来并行执行两个任务
    CompletableFuture<Void> connectTask = CompletableFuture.runAsync(() -> {
      //dbzConfigService.updateConnectOffset(clusterId);
      dbzTopicOffsetsHistoryService.receiveTopicOffsetsFromCluster(clusterId);
    });

    CompletableFuture<Void> consumerTask = CompletableFuture.runAsync(() -> {
      dbzConfigService.updateConsumerOffsets(clusterId);
    });

    // 等待两个任务完成
    CompletableFuture.allOf(connectTask, consumerTask).join();
    return true;
  }
}
