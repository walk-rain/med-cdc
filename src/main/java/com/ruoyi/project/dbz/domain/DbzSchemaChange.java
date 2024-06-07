package com.ruoyi.project.dbz.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.framework.aspectj.lang.annotation.Excel;
import com.ruoyi.framework.web.domain.BaseEntity;

/**
 * 结构跟踪对象 dbz_schema_change
 *
 * @author ruoyi
 * @date 2024-05-31
 */
public class DbzSchemaChange extends BaseEntity
{
  private static final long serialVersionUID = 1L;

  /** 自增主键 */
  private Long id;

  private Long clusterId;

  /** kafka中schema的变更主题名称 */
  @Excel(name = "kafka中schema的变更主题名称")
  private String schemaChangeTopic;

  /** 主题的分区 */
  @Excel(name = "主题的分区")
  private Integer partition;

  /** 记录的偏移量 */
  @Excel(name = "记录的偏移量")
  private Long offset;

  @Excel(name = "序号")
  private Integer seqNo;

  /** key */
  @Excel(name = "key")
  private String key;

  /** 值 */
  @Excel(name = "值")
  private String value;

  /** 时间戳 */
  @Excel(name = "时间戳")
  private Long timestamp;

  /** 连接器 */
  @Excel(name = "连接器")
  private String connector;

  /** 表的id */
  @Excel(name = "表的id")
  private String tableId;

  /** 数据库名 */
  @Excel(name = "数据库名")
  private String databaseName;

  /** schema名称 */
  @Excel(name = "schema名称")
  private String schemaName;

  /** 表名称 */
  @Excel(name = "表名称")
  private String tableName;

  /** 业务发生的时间 */
  @Excel(name = "业务发生的时间")
  private Long sourceTsMs;

  /** 同步到kafka主题里的时间 */
  @Excel(name = "同步到kafka主题里的时间")
  private Long tsMs;

  /** 表结构变化的类型 */
  @Excel(name = "表结构变化的类型")
  private String type;

  /** sql语句 */
  @Excel(name = "sql语句")
  private String ddl;

  /** 主键列表 */
  @Excel(name = "主键列表")
  private String primaryKeys;

  public void setId(Long id)
  {
    this.id = id;
  }

  public Long getId()
  {
    return id;
  }
  public void setSchemaChangeTopic(String schemaChangeTopic)
  {
    this.schemaChangeTopic = schemaChangeTopic;
  }

  public String getSchemaChangeTopic()
  {
    return schemaChangeTopic;
  }
  public void setPartition(Integer partition)
  {
    this.partition = partition;
  }

  public Integer getPartition()
  {
    return partition;
  }
  public void setOffset(Long offset)
  {
    this.offset = offset;
  }

  public Long getOffset()
  {
    return offset;
  }
  public void setKey(String key)
  {
    this.key = key;
  }

  public String getKey()
  {
    return key;
  }
  public void setValue(String value)
  {
    this.value = value;
  }

  public String getValue()
  {
    return value;
  }
  public void setTimestamp(Long timestamp)
  {
    this.timestamp = timestamp;
  }

  public Long getTimestamp()
  {
    return timestamp;
  }
  public void setConnector(String connector)
  {
    this.connector = connector;
  }

  public String getConnector()
  {
    return connector;
  }
  public void setTableId(String tableId)
  {
    this.tableId = tableId;
  }

  public String getTableId()
  {
    return tableId;
  }
  public void setDatabaseName(String databaseName)
  {
    this.databaseName = databaseName;
  }

  public String getDatabaseName()
  {
    return databaseName;
  }
  public void setSchemaName(String schemaName)
  {
    this.schemaName = schemaName;
  }

  public String getSchemaName()
  {
    return schemaName;
  }
  public void setTableName(String tableName)
  {
    this.tableName = tableName;
  }

  public String getTableName()
  {
    return tableName;
  }
  public void setSourceTsMs(Long sourceTsMs)
  {
    this.sourceTsMs = sourceTsMs;
  }

  public Long getSourceTsMs()
  {
    return sourceTsMs;
  }
  public void setTsMs(Long tsMs)
  {
    this.tsMs = tsMs;
  }

  public Long getTsMs()
  {
    return tsMs;
  }
  public void setType(String type)
  {
    this.type = type;
  }

  public String getType()
  {
    return type;
  }
  public void setDdl(String ddl)
  {
    this.ddl = ddl;
  }

  public String getDdl()
  {
    return ddl;
  }
  public void setPrimaryKeys(String primaryKeys)
  {
    this.primaryKeys = primaryKeys;
  }

  public String getPrimaryKeys()
  {
    return primaryKeys;
  }

  public Integer getSeqNo() {
    return seqNo;
  }

  public void setSeqNo(Integer seqNo) {
    this.seqNo = seqNo;
  }

  public Long getClusterId() {
    return clusterId;
  }

  public void setClusterId(Long clusterId) {
    this.clusterId = clusterId;
  }

  @Override
  public String toString() {
    return "DbzSchemaChange{" +
        "id=" + id +
        ", schemaChangeTopic='" + schemaChangeTopic + '\'' +
        ", partition=" + partition +
        ", offset=" + offset +
        ", seqNo=" + seqNo +
        ", key='" + key + '\'' +
        ", value='" + value + '\'' +
        ", timestamp=" + timestamp +
        ", connector='" + connector + '\'' +
        ", tableId='" + tableId + '\'' +
        ", databaseName='" + databaseName + '\'' +
        ", schemaName='" + schemaName + '\'' +
        ", tableName='" + tableName + '\'' +
        ", sourceTsMs=" + sourceTsMs +
        ", tsMs=" + tsMs +
        ", type='" + type + '\'' +
        ", ddl='" + ddl + '\'' +
        ", primaryKeys='" + primaryKeys + '\'' +
        '}';
  }
}

