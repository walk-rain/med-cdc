package com.ruoyi.project.dqc.domain;

public class Request {
  private String taskMode;
  private String taskType;

  public String getTaskMode() {
    return taskMode;
  }

  public void setTaskMode(String taskMode) {
    this.taskMode = taskMode;
  }

  public String getTaskType() {
    return taskType;
  }

  public void setTaskType(String taskType) {
    this.taskType = taskType;
  }

  @Override
  public String toString() {
    return "Request{" +
            "taskMode='" + taskMode + '\'' +
            ", taskType='" + taskType + '\'' +
            '}';
  }
}
