package com.ruoyi.project.dbz.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.framework.aspectj.lang.annotation.Excel;
import com.ruoyi.framework.web.domain.BaseEntity;

/**
 * 服务器信息对象 dbz_server
 *
 * @author ruoyi
 * @date 2024-09-24
 */
public class DbzServer extends BaseEntity
{
  private static final long serialVersionUID = 1L;

  /** 主键 */
  private Long id;

  /** ip地址 */
  @Excel(name = "ip地址")
  private String ipaddr;

  /** 主机名 */
  @Excel(name = "主机名")
  private String hostname;

  /** 登录端口 */
  @Excel(name = "登录端口")
  private Long port;

  /** 登录用户 */
  @Excel(name = "登录用户")
  private String user;

  /** 登录密码 */
  @Excel(name = "登录密码")
  private String password;

  /** 服务器类型： */
  @Excel(name = "服务器类型：")
  private String type;

  public void setId(Long id)
  {
    this.id = id;
  }

  public Long getId()
  {
    return id;
  }
  public void setIpaddr(String ipaddr)
  {
    this.ipaddr = ipaddr;
  }

  public String getIpaddr()
  {
    return ipaddr;
  }
  public void setHostname(String hostname)
  {
    this.hostname = hostname;
  }

  public String getHostname()
  {
    return hostname;
  }
  public void setPort(Long port)
  {
    this.port = port;
  }

  public Long getPort()
  {
    return port;
  }
  public void setUser(String user)
  {
    this.user = user;
  }

  public String getUser()
  {
    return user;
  }
  public void setPassword(String password)
  {
    this.password = password;
  }

  public String getPassword()
  {
    return password;
  }
  public void setType(String type)
  {
    this.type = type;
  }

  public String getType()
  {
    return type;
  }

  @Override
  public String toString() {
    return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
        .append("id", getId())
        .append("ipaddr", getIpaddr())
        .append("hostname", getHostname())
        .append("port", getPort())
        .append("user", getUser())
        .append("password", getPassword())
        .append("type", getType())
        .append("remark", getRemark())
        .append("createBy", getCreateBy())
        .append("createTime", getCreateTime())
        .append("updateBy", getUpdateBy())
        .append("updateTime", getUpdateTime())
        .toString();
  }
}

