package com.ruoyi.project.dbz.service.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.project.dbz.api.KafkaAPI;
import com.ruoyi.project.dbz.domain.DbzCluster;
import com.ruoyi.project.dbz.domain.DbzConnectors;
import com.ruoyi.project.dbz.domain.DbzSchemaChangeColumn;
import com.ruoyi.project.dbz.service.IDbzClusterService;
import com.ruoyi.project.dbz.service.IDbzConnectorsService;
import com.ruoyi.project.dbz.service.IDbzSchemaChangeColumnService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.project.dbz.mapper.DbzSchemaChangeMapper;
import com.ruoyi.project.dbz.domain.DbzSchemaChange;
import com.ruoyi.project.dbz.service.IDbzSchemaChangeService;

/**
 * 结构跟踪Service业务层处理
 *
 * @author ruoyi
 * @date 2024-05-31
 */
@Service
public class DbzSchemaChangeServiceImpl implements IDbzSchemaChangeService
{
  @Autowired
  private DbzSchemaChangeMapper dbzSchemaChangeMapper;

  @Autowired
  IDbzConnectorsService dbzConnectorsService;

  @Autowired
  private IDbzClusterService dbzClusterService;

  @Autowired
  IDbzSchemaChangeColumnService dbzSchemaChangeColumnService;

  /**
   * 查询结构跟踪
   *
   * @param id 结构跟踪主键
   * @return 结构跟踪
   */
  @Override
  public DbzSchemaChange selectDbzSchemaChangeById(Long id)
  {
    return dbzSchemaChangeMapper.selectDbzSchemaChangeById(id);
  }

  /**
   * 查询结构跟踪列表
   *
   * @param dbzSchemaChange 结构跟踪
   * @return 结构跟踪
   */
  @Override
  public List<DbzSchemaChange> selectDbzSchemaChangeList(DbzSchemaChange dbzSchemaChange)
  {
    return dbzSchemaChangeMapper.selectDbzSchemaChangeList(dbzSchemaChange);
  }

  /**
   * 新增结构跟踪
   *
   * @param dbzSchemaChange 结构跟踪
   * @return 结果
   */
  @Override
  public int insertDbzSchemaChange(DbzSchemaChange dbzSchemaChange)
  {
    dbzSchemaChange.setCreateTime(DateUtils.getNowDate());
    return dbzSchemaChangeMapper.insertDbzSchemaChange(dbzSchemaChange);
  }

  /**
   * 修改结构跟踪
   *
   * @param dbzSchemaChange 结构跟踪
   * @return 结果
   */
  @Override
  public int updateDbzSchemaChange(DbzSchemaChange dbzSchemaChange)
  {
    dbzSchemaChange.setUpdateTime(DateUtils.getNowDate());
    return dbzSchemaChangeMapper.updateDbzSchemaChange(dbzSchemaChange);
  }

  /**
   * 批量删除结构跟踪
   *
   * @param ids 需要删除的结构跟踪主键
   * @return 结果
   */
  @Override
  public int deleteDbzSchemaChangeByIds(Long[] ids)
  {
    return dbzSchemaChangeMapper.deleteDbzSchemaChangeByIds(ids);
  }

  /**
   * 删除结构跟踪信息
   *
   * @param id 结构跟踪主键
   * @return 结果
   */
  @Override
  public int deleteDbzSchemaChangeById(Long id)
  {
    return dbzSchemaChangeMapper.deleteDbzSchemaChangeById(id);
  }

  @Override
  public DbzSchemaChange selectDbzSchemaChangeByUniqueCols(DbzSchemaChange dbzSchemaChange) {
    List<DbzSchemaChange> dbzSchemaChanges = dbzSchemaChangeMapper.selectDbzSchemaChangeByUniqueCols(dbzSchemaChange);
    if (dbzSchemaChanges == null || dbzSchemaChanges.isEmpty()) {
      return null;
    } else {
      return dbzSchemaChanges.get(0);
    }
  }

  @Override
  public void getSchemaChangesFromClusterAndSave(Long clusterId, boolean isFromBeginning) {
    DbzCluster cluster = getClusterById(clusterId);
    if (cluster == null) {
      return;
    }
    DbzConnectors param = new DbzConnectors();
    param.setClusterId(clusterId);
    List<DbzConnectors> dbzConnectors = dbzConnectorsService.selectDbzConnectorsList(param);
    List<String> topics = new ArrayList<>();
    for (DbzConnectors item : dbzConnectors) {
      String schemaChangeTopic = item.getSchemaChangeTopic();
      if (schemaChangeTopic!=null && !schemaChangeTopic.isEmpty()) {
        topics.add(schemaChangeTopic);
      }
    }
    if (!topics.isEmpty()) {
      KafkaAPI api = new KafkaAPI(cluster.getBootstrapServers());
      api.processAllSchemaChange(topics, (record) -> {
        try {
          DbzSchemaChange schemaChange = new DbzSchemaChange();
          schemaChange.setClusterId(clusterId);
          schemaChange.setSchemaChangeTopic(record.topic());
          schemaChange.setPartition(record.partition());
          schemaChange.setOffset(record.offset());
          schemaChange.setTimestamp(record.timestamp());

          JSONObject jsonObject = JSONObject.parseObject(record.value());
          JSONObject payload = jsonObject.getJSONObject("payload");
          if (payload != null) {
            JSONObject source = payload.getJSONObject("source");
            if (source != null) {
              schemaChange.setConnector(source.getString("connector"));
              schemaChange.setTableName(source.getString("table"));
              schemaChange.setSourceTsMs(source.getLong("ts_ms"));
            }
            schemaChange.setDatabaseName(payload.getString("databaseName"));
            schemaChange.setSchemaName(payload.getString("schemaName"));
            schemaChange.setTsMs(payload.getLong("ts_ms"));
            schemaChange.setDdl(payload.getString("ddl"));

            JSONArray tableChanges = payload.getJSONArray("tableChanges");
            int seqNo = 0;
            if (tableChanges != null) {
              for (Object obj : tableChanges) {
                seqNo++;
                JSONObject tableChange = (JSONObject) obj;
                schemaChange.setType(tableChange.getString("type"));
                schemaChange.setTableId(tableChange.getString("id"));
                schemaChange.setSeqNo(seqNo);

                JSONObject table = tableChange.getJSONObject("table");
                Map<String, Integer> primaryKeyMap = new HashMap<>();
                if (table != null) {
                  JSONArray primaryKeyColumnNames = table.getJSONArray("primaryKeyColumnNames");
                  if (primaryKeyColumnNames != null) {
                    schemaChange.setPrimaryKeys(primaryKeyColumnNames.toJSONString());
                    int keySeqNo = 0;
                    for (Object key : primaryKeyColumnNames) {
                      keySeqNo ++;
                      primaryKeyMap.put(key.toString(), keySeqNo);
                    }
                  }
                }
                long parentId = insertOrUpdateDbzSchemaChange(schemaChange);

                if ((table != null) && (parentId > 0)) {
                  JSONArray columns = table.getJSONArray("columns");
                  if (columns != null) {
                    for (Object item : columns) {
                      JSONObject column = (JSONObject) item;
                      DbzSchemaChangeColumn changeColumn = new DbzSchemaChangeColumn();
                      changeColumn.setParentId(parentId);
                      changeColumn.setName(column.getString("name"));
                      changeColumn.setJdbcType(column.getString("jdbcType"));
                      changeColumn.setNativeType(column.getString("nativeType"));
                      changeColumn.setTypeName(column.getString("typeName"));
                      changeColumn.setTypeExpression(column.getString("typeExpression"));
                      changeColumn.setCharsetName(column.getString("charsetName"));
                      changeColumn.setLength(column.getInteger("length"));
                      changeColumn.setScale(column.getInteger("scale"));
                      changeColumn.setPosition(column.getInteger("position"));
                      changeColumn.setOptional(column.getBoolean("optional"));
                      changeColumn.setAutoIncremented(column.getBoolean("autoIncremented"));
                      changeColumn.setGenerated(column.getBoolean("generated"));
                      changeColumn.setComment(column.getString("comment"));
                      changeColumn.setDefaultValueExpression(column.getString("defaultValueExpression"));
                      changeColumn.setEnumValues(column.getString("enumValues"));
                      changeColumn.setKeySeq(primaryKeyMap.get(changeColumn.getName()));
                      dbzSchemaChangeColumnService.insertDbzSchemaChangeColumn(changeColumn);
                    }
                  }
                }
              }
            }
            if (tableChanges == null || tableChanges.isEmpty()) {
              schemaChange.setSeqNo(seqNo);
              insertOrUpdateDbzSchemaChange(schemaChange);
            }
          }
        } catch (Exception e) {
          e.printStackTrace();
        }
      }, isFromBeginning);
    }
  }

  @Override
  public void truncateDbzSchemaChange() {
    dbzSchemaChangeMapper.disableForeignKeyChecks();
    dbzSchemaChangeMapper.truncateDbzSchemaChange();
    dbzSchemaChangeMapper.enableForeignKeyChecks();
  }

  @Override
  public void truncateDbzSchemaChangeCascade() {
    dbzSchemaChangeColumnService.truncateDbzSchemaChangeColumn();
    truncateDbzSchemaChange();
  }

  private Long insertOrUpdateDbzSchemaChange(DbzSchemaChange dbzSchemaChange) {
    DbzSchemaChange schemaChange = selectDbzSchemaChangeByUniqueCols(dbzSchemaChange);
    if (schemaChange == null) {
      insertDbzSchemaChange(dbzSchemaChange);
      return dbzSchemaChange.getId();
    }  else {
      dbzSchemaChange.setId(schemaChange.getId());
      updateDbzSchemaChange(dbzSchemaChange);
      return schemaChange.getId();
    }
  }

  private DbzCluster getClusterById(Long clusterId) {
    return dbzClusterService.selectDbzClusterById(clusterId);
  }
}
