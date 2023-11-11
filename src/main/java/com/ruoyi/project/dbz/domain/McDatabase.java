package com.ruoyi.project.dbz.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.framework.aspectj.lang.annotation.Excel;
import com.ruoyi.framework.web.domain.BaseEntity;

/**
 * 数据库连接信息对象 mc_database
 *
 * @author ruoyi
 * @date 2023-10-30
 */
public class McDatabase extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键 */
    private Long id;

    @Excel(name = "名称")
    private String name;

    /** 系统id */
    @Excel(name = "系统id")
    private Long systemId;

    /** 数据库类型 */
    @Excel(name = "数据库类型")
    private String dbType;

    /** ip地址 */
    @Excel(name = "ip地址")
    private String ipAddr;

    /** 端口号 */
    @Excel(name = "端口号")
    private String dbPort;

    /** jdbc连接url */
    @Excel(name = "jdbc连接url")
    private String jdbcUrl;

    /** jdbc驱动名称 */
    @Excel(name = "jdbc驱动名称")
    private String jdbcDriver;

    /** 数据库登录用户名 */
    @Excel(name = "数据库登录用户名")
    private String username;

    /** 数据库登录密码 */
    @Excel(name = "数据库登录密码")
    private String password;

    private McSystem system;

    public McSystem getSystem() {
        return system;
    }

    public void setSystem(McSystem system) {
        this.system = system;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }
    public void setSystemId(Long systemId)
    {
        this.systemId = systemId;
    }

    public Long getSystemId()
    {
        return systemId;
    }
    public void setDbType(String dbType)
    {
        this.dbType = dbType;
    }

    public String getDbType()
    {
        return dbType;
    }
    public void setIpAddr(String ipAddr)
    {
        this.ipAddr = ipAddr;
    }

    public String getIpAddr()
    {
        return ipAddr;
    }
    public void setDbPort(String dbPort)
    {
        this.dbPort = dbPort;
    }

    public String getDbPort()
    {
        return dbPort;
    }
    public void setJdbcUrl(String jdbcUrl)
    {
        this.jdbcUrl = jdbcUrl;
    }

    public String getJdbcUrl()
    {
        return jdbcUrl;
    }
    public void setJdbcDriver(String jdbcDriver)
    {
        this.jdbcDriver = jdbcDriver;
    }

    public String getJdbcDriver()
    {
        return jdbcDriver;
    }
    public void setUsername(String username)
    {
        this.username = username;
    }

    public String getUsername()
    {
        return username;
    }
    public void setPassword(String password)
    {
        this.password = password;
    }

    public String getPassword()
    {
        return password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("systemId", getSystemId())
                .append("dbType", getDbType())
                .append("ipAddr", getIpAddr())
                .append("dbPort", getDbPort())
                .append("jdbcUrl", getJdbcUrl())
                .append("jdbcDriver", getJdbcDriver())
                .append("username", getUsername())
                .append("password", getPassword())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}