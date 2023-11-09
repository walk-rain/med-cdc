package com.ruoyi.project.dbz.domain;

import java.util.List;

public class Status {
  private Connector connector;
  private List<Task> tasks;
  private String state;

  public Connector getConnector() {
    return connector;
  }

  public void setConnector(Connector connector) {
    this.connector = connector;
  }

  public List<Task> getTasks() {
    return tasks;
  }

  public void setTasks(List<Task> tasks) {
    this.tasks = tasks;
  }

  public String getState() {
    return state;
  }

  public void setState(String state) {
    this.state = state;
  }

  @Override
  public String toString() {
    return "Status{" +
            "connector=" + connector +
            ", tasks=" + tasks +
            '}';
  }
}
