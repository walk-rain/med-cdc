package com.ruoyi.project.dbz.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.framework.aspectj.lang.annotation.Excel;
import com.ruoyi.framework.web.domain.BaseEntity;

/**
 * 结构跟踪字段信息对象 dbz_schema_change_column
 *
 * @author ruoyi
 * @date 2024-06-06
 */
public class DbzSchemaChangeColumn extends BaseEntity
{
  private static final long serialVersionUID = 1L;

  /** 自增主键 */
  private Long id;

  /** 父表主键 */
  @Excel(name = "父表主键")
  private Long parentId;

  /** 列名称 */
  @Excel(name = "列名称")
  private String name;

  /** jdbc类型 */
  @Excel(name = "jdbc类型")
  private String jdbcType;

  /** 本地名称 */
  @Excel(name = "本地名称")
  private String nativeType;

  /** 类型名称 */
  @Excel(name = "类型名称")
  private String typeName;

  /** 类型说明 */
  @Excel(name = "类型说明")
  private String typeExpression;

  /** 字符集 */
  @Excel(name = "字符集")
  private String charsetName;

  /** 长度 */
  @Excel(name = "长度")
  private Integer length;

  /** 精度 */
  @Excel(name = "精度")
  private Integer scale;

  /** 字段顺序 */
  @Excel(name = "字段顺序")
  private Integer position;

  /** 是否可选 */
  @Excel(name = "是否可选")
  private Boolean optional;

  /** 是否自增 */
  @Excel(name = "是否自增")
  private Boolean autoIncremented;

  /** $column.columnComment */
  @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
  private Boolean generated;

  /** 注释 */
  @Excel(name = "注释")
  private String comment;

  /** 默认值 */
  @Excel(name = "默认值")
  private String defaultValueExpression;

  /** 枚举 */
  @Excel(name = "枚举")
  private String enumValues;

  /** 主键序号 */
  @Excel(name = "主键序号")
  private Integer keySeq;

  private Long clusterId;

  private String schemaChangeTopic;

  private Integer partition;

  private Long offset;

  private Integer seqNo;

  private String tableName;

  public void setId(Long id)
  {
    this.id = id;
  }

  public Long getId()
  {
    return id;
  }
  public void setParentId(Long parentId)
  {
    this.parentId = parentId;
  }

  public Long getParentId()
  {
    return parentId;
  }
  public void setName(String name)
  {
    this.name = name;
  }

  public String getName()
  {
    return name;
  }
  public void setJdbcType(String jdbcType)
  {
    this.jdbcType = jdbcType;
  }

  public String getJdbcType()
  {
    return jdbcType;
  }
  public void setNativeType(String nativeType)
  {
    this.nativeType = nativeType;
  }

  public String getNativeType()
  {
    return nativeType;
  }
  public void setTypeName(String typeName)
  {
    this.typeName = typeName;
  }

  public String getTypeName()
  {
    return typeName;
  }
  public void setTypeExpression(String typeExpression)
  {
    this.typeExpression = typeExpression;
  }

  public String getTypeExpression()
  {
    return typeExpression;
  }
  public void setCharsetName(String charsetName)
  {
    this.charsetName = charsetName;
  }

  public String getCharsetName()
  {
    return charsetName;
  }
  public void setLength(Integer length)
  {
    this.length = length;
  }

  public Integer getLength()
  {
    return length;
  }
  public void setScale(Integer scale)
  {
    this.scale = scale;
  }

  public Integer getScale()
  {
    return scale;
  }
  public void setPosition(Integer position)
  {
    this.position = position;
  }

  public Integer getPosition()
  {
    return position;
  }
  public void setOptional(Boolean optional)
  {
    this.optional = optional;
  }

  public Boolean getOptional()
  {
    return optional;
  }
  public void setAutoIncremented(Boolean autoIncremented)
  {
    this.autoIncremented = autoIncremented;
  }

  public Boolean getAutoIncremented()
  {
    return autoIncremented;
  }
  public void setGenerated(Boolean generated)
  {
    this.generated = generated;
  }

  public Boolean getGenerated()
  {
    return generated;
  }
  public void setComment(String comment)
  {
    this.comment = comment;
  }

  public String getComment()
  {
    return comment;
  }
  public void setDefaultValueExpression(String defaultValueExpression)
  {
    this.defaultValueExpression = defaultValueExpression;
  }

  public String getDefaultValueExpression()
  {
    return defaultValueExpression;
  }
  public void setEnumValues(String enumValues)
  {
    this.enumValues = enumValues;
  }

  public String getEnumValues()
  {
    return enumValues;
  }
  public void setKeySeq(Integer keySeq)
  {
    this.keySeq = keySeq;
  }

  public Integer getKeySeq()
  {
    return keySeq;
  }

  public Long getClusterId() {
    return clusterId;
  }

  public void setClusterId(Long clusterId) {
    this.clusterId = clusterId;
  }

  public String getSchemaChangeTopic() {
    return schemaChangeTopic;
  }

  public void setSchemaChangeTopic(String schemaChangeTopic) {
    this.schemaChangeTopic = schemaChangeTopic;
  }

  public Integer getPartition() {
    return partition;
  }

  public void setPartition(Integer partition) {
    this.partition = partition;
  }

  public Long getOffset() {
    return offset;
  }

  public void setOffset(Long offset) {
    this.offset = offset;
  }

  public Integer getSeqNo() {
    return seqNo;
  }

  public void setSeqNo(Integer seqNo) {
    this.seqNo = seqNo;
  }

  public String getTableName() {
    return tableName;
  }

  public void setTableName(String tableName) {
    this.tableName = tableName;
  }

  @Override
  public String toString() {
    return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
        .append("id", getId())
        .append("parentId", getParentId())
        .append("name", getName())
        .append("jdbcType", getJdbcType())
        .append("nativeType", getNativeType())
        .append("typeName", getTypeName())
        .append("typeExpression", getTypeExpression())
        .append("charsetName", getCharsetName())
        .append("length", getLength())
        .append("scale", getScale())
        .append("position", getPosition())
        .append("optional", getOptional())
        .append("autoIncremented", getAutoIncremented())
        .append("generated", getGenerated())
        .append("comment", getComment())
        .append("defaultValueExpression", getDefaultValueExpression())
        .append("enumValues", getEnumValues())
        .append("keySeq", getKeySeq())
        .append("createBy", getCreateBy())
        .append("createTime", getCreateTime())
        .append("updateBy", getUpdateBy())
        .append("updateTime", getUpdateTime())
        .toString();
  }
}
