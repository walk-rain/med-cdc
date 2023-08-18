package com.ruoyi.project.dbz.domain;

import java.util.List;

public class DbzConnectorBO {
  private int totalNum;
  private int runningNum;
  private int degradedNum;
  private int failedNum;
  private int pausedNum;
  private List<DbzConnectors> connectors;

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

  public int getDegradedNum() {
    return degradedNum;
  }

  public void setDegradedNum(int degradedNum) {
    this.degradedNum = degradedNum;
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

  public List<DbzConnectors> getConnectors() {
    return connectors;
  }

  public void setConnectors(List<DbzConnectors> connectors) {
    this.connectors = connectors;
  }
}
