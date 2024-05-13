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
public class DbzPluginConfig extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 类型 */
    @Excel(name = "插件id")
    private Long pid;

    /** 名称 */
    @Excel(name = "名称")
    private String name;

    /** 类型 */
    @Excel(name = "类型")
    private String type;

    /** 是否必需 */
    @Excel(name = "是否必需")
    private Boolean required;

    /** 默认值 */
    @Excel(name = "默认值")
    private String defaultValue;

    /** 重要性 */
    @Excel(name = "重要性")
    private String importance;

    /** 文档说明 */
    @Excel(name = "文档说明")
    private String documentation;

    /** 分组名称 */
    @Excel(name = "分组名称")
    private String groupName;

    /** 宽度 */
    @Excel(name = "宽度")
    private String width;

    /** 显示名称 */
    @Excel(name = "显示名称")
    private String displayName;

    /** 依赖关系 */
    @Excel(name = "依赖关系")
    private String dependents;

    /** 排序 */
    @Excel(name = "排序")
    private Integer orderNum;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPid() {
        return pid;
    }

    public void setPid(Long pid) {
        this.pid = pid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Boolean isRequired() {
        return required;
    }

    public void setRequired(Boolean required) {
        this.required = required;
    }

    public String getDefaultValue() {
        return defaultValue;
    }

    public void setDefaultValue(String defaultValue) {
        this.defaultValue = defaultValue;
    }

    public String getImportance() {
        return importance;
    }

    public void setImportance(String importance) {
        this.importance = importance;
    }

    public String getDocumentation() {
        return documentation;
    }

    public void setDocumentation(String documentation) {
        this.documentation = documentation;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public String getWidth() {
        return width;
    }

    public void setWidth(String width) {
        this.width = width;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getDependents() {
        return dependents;
    }

    public void setDependents(String dependents) {
        this.dependents = dependents;
    }

    public Integer getOrderNum() {
        return orderNum;
    }

    public void setOrderNum(Integer orderNum) {
        this.orderNum = orderNum;
    }

    @Override
    public String toString() {
        return "DbzPluginConfig{" +
            "id=" + id +
            ", pid=" + pid +
            ", name='" + name + '\'' +
            ", type='" + type + '\'' +
            ", required='" + required + '\'' +
            ", defaultValue='" + defaultValue + '\'' +
            ", importance='" + importance + '\'' +
            ", documentation='" + documentation + '\'' +
            ", groupName='" + groupName + '\'' +
            ", width='" + width + '\'' +
            ", displayName='" + displayName + '\'' +
            ", dependents='" + dependents + '\'' +
            ", orderNum=" + orderNum +
            '}';
    }
}