package com.ruoyi.project.dbz.domain;

public class Connector {
  private String name;
  private String state;
  private String workerId;
  private String type;

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getState() {
    return state;
  }

  public void setState(String state) {
    this.state = state;
  }

  public String getWorkerId() {
    return workerId;
  }

  public void setWorkerId(String workerId) {
    this.workerId = workerId;
  }

  public String getType() {
    return type;
  }

  public void setType(String type) {
    this.type = type;
  }

  @Override
  public String toString() {
    return "Connector{" +
            "name='" + name + '\'' +
            ", state='" + state + '\'' +
            ", workerId='" + workerId + '\'' +
            ", type='" + type + '\'' +
            '}';
  }
}
