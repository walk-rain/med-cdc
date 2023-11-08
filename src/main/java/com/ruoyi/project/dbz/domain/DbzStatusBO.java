package com.ruoyi.project.dbz.domain;

import java.util.List;

public class DbzStatusBO {
  private int totalNum;
  private int runningNum;
  private int failedNum;
  private int pausedNum;
  private Connector connector;
  private List<Task> tasks;

  public int getTotalNum() {
    return totalNum;
  }

  public void setTotalNum(int totalNum) {
    this.totalNum = totalNum;
  }

  public int getRunningNum() {
    return runningNum;
  }

  public void setRunningNum(int runningNum) {
    this.runningNum = runningNum;
  }

  public int getFailedNum() {
    return failedNum;
  }

  public void setFailedNum(int failedNum) {
    this.failedNum = failedNum;
  }

  public int getPausedNum() {
    return pausedNum;
  }

  public void setPausedNum(int pausedNum) {
    this.pausedNum = pausedNum;
  }

  public List<Task> getTasks() {
    return tasks;
  }

  public void setTasks(List<Task> tasks) {
    this.tasks = tasks;
  }

  public Connector getConnector() {
    return connector;
  }

  public void setConnector(Connector connector) {
    this.connector = connector;
  }
}
