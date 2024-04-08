package com.ruoyi.project.dbz.domain;

public class ConnectorParam {
  private Long clusterId;
  private String[] connectorNames;

  public Long getClusterId() {
    return clusterId;
  }

  public void setClusterId(Long clusterId) {
    this.clusterId = clusterId;
  }

  public String[] getConnectorNames() {
    return connectorNames;
  }

  public void setConnectorNames(String[] connectorNames) {
    this.connectorNames = connectorNames;
  }
}
