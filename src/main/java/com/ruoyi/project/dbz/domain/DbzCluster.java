package com.ruoyi.project.dbz.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.framework.aspectj.lang.annotation.Excel;
import com.ruoyi.framework.web.domain.BaseEntity;

/**
 * 集群配置对象 dbz_cluster
 *
 * @author ruoyi
 * @date 2023-09-03
 */
public class DbzCluster extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 集群名称 */
    @Excel(name = "集群名称")
    private String clusterName;

    /** zookeeper主机名 */
    @Excel(name = "zookeeper主机名")
    private String zkHost;

    /** zookeeper端口 */
    @Excel(name = "zookeeper端口")
    private String zkPort;

    /** kafka */
    @Excel(name = "kafka")
    private String bootstrapServers;

    /** kafka connect*/
    @Excel(name = "kafka connect")
    private String connectServers;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }
    public void setClusterName(String clusterName)
    {
        this.clusterName = clusterName;
    }

    public String getClusterName()
    {
        return clusterName;
    }
    public void setZkHost(String zkHost)
    {
        this.zkHost = zkHost;
    }

    public String getZkHost()
    {
        return zkHost;
    }
    public void setZkPort(String zkPort)
    {
        this.zkPort = zkPort;
    }

    public String getZkPort()
    {
        return zkPort;
    }
    public void setBootstrapServers(String bootstrapServers)
    {
        this.bootstrapServers = bootstrapServers;
    }

    public String getBootstrapServers()
    {
        return bootstrapServers;
    }
    public void setConnectServers(String connectServers)
    {
        this.connectServers = connectServers;
    }

    public String getConnectServers()
    {
        return connectServers;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("clusterName", getClusterName())
                .append("zkHost", getZkHost())
                .append("zkPort", getZkPort())
                .append("bootstrapServers", getBootstrapServers())
                .append("connectServers", getConnectServers())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}