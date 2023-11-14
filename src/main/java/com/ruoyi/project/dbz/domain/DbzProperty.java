package com.ruoyi.project.dbz.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.framework.aspectj.lang.annotation.Excel;
import com.ruoyi.framework.web.domain.BaseEntity;

/**
 * 同步配置对象 dbz_property
 *
 * @author ruoyi
 * @date 2023-08-26
 */
public class DbzProperty extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 类型 */
    @Excel(name = "插件id")
    private Long pid;

    /** 配置名称 */
    @Excel(name = "配置名称")
    private String key;

    /** 配置分类 */
    @Excel(name = "配置分类")
    private String configClass;

    /** 值类型 */
    @Excel(name = "值类型")
    private String valueType;

    /** 默认值 */
    @Excel(name = "默认值")
    private String defaultValue;

    /** 说明 */
    @Excel(name = "说明")
    private String description;

    /** 是否必填 */
    @Excel(name = "是否必填")
    private int isRequired;

    public int getIsRequired() {
        return isRequired;
    }

    public void setIsRequired(int isRequired) {
        this.isRequired = isRequired;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }
    public void setPid(Long pid)
    {
        this.pid = pid;
    }

    public Long getPid()
    {
        return pid;
    }
    public void setKey(String key)
    {
        this.key = key;
    }

    public String getKey()
    {
        return key;
    }
    public void setConfigClass(String configClass)
    {
        this.configClass = configClass;
    }

    public String getConfigClass()
    {
        return configClass;
    }
    public void setValueType(String valueType)
    {
        this.valueType = valueType;
    }

    public String getValueType()
    {
        return valueType;
    }
    public void setDefaultValue(String defaultValue)
    {
        this.defaultValue = defaultValue;
    }

    public String getDefaultValue()
    {
        return defaultValue;
    }
    public void setDescription(String description)
    {
        this.description = description;
    }

    public String getDescription()
    {
        return description;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("pid", getPid())
                .append("key", getKey())
                .append("class", getConfigClass())
                .append("valueType", getValueType())
                .append("defaultValue", getDefaultValue())
                .append("description", getDescription())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}