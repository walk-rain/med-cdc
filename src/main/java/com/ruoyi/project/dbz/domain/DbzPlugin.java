package com.ruoyi.project.dbz.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.framework.aspectj.lang.annotation.Excel;
import com.ruoyi.framework.web.domain.BaseEntity;

/**
 * 同步插件对象 dbz_plugin
 *
 * @author ruoyi
 * @date 2023-09-02
 */
public class DbzPlugin extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 类名 */
    @Excel(name = "类名称")
    private String className;

    /** 类型 */
    @Excel(name = "类型")
    private String type;

    /** 版本 */
    @Excel(name = "版本")
    private String version;

    /** 集群id */
    @Excel(name = "集群id")
    private Long clusterId;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public Long getClusterId() {
        return clusterId;
    }

    public void setClusterId(Long clusterId) {
        this.clusterId = clusterId;
    }

    @Override
    public String toString() {
        return "DbzPlugin{" +
            "id=" + id +
            ", className='" + className + '\'' +
            ", type='" + type + '\'' +
            ", version='" + version + '\'' +
            ", clusterId=" + clusterId +
            '}';
    }
}