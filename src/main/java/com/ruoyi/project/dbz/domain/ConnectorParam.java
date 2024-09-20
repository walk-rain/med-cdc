package com.ruoyi.project.dbz.domain;

public class ConnectorParam {
  private Long clusterId;
  private String[] connectorNames;

  private String[] states;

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

  public String[] getStates() {
    return states;
  }

  public void setStates(String[] states) {
    this.states = states;
  }
}
