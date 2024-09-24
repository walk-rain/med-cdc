package com.ruoyi.project.dbz.api;

public class CpuUsageInfo {
  private double userUsage;
  private double systemUsage;
  private double idle;
  private double wait;

  public double getUserUsage() {
    return userUsage;
  }

  public void setUserUsage(double userUsage) {
    this.userUsage = userUsage;
  }

  public double getSystemUsage() {
    return systemUsage;
  }

  public void setSystemUsage(double systemUsage) {
    this.systemUsage = systemUsage;
  }

  public double getIdle() {
    return idle;
  }

  public void setIdle(double idle) {
    this.idle = idle;
  }

  public double getWait() {
    return wait;
  }

  public void setWait(double wait) {
    this.wait = wait;
  }

  @Override
  public String toString() {
    return String.format("User: %.1f%%, System: %.1f%%, Idle: %.1f%%, Wait: %.1f%%",
        userUsage, systemUsage, idle, wait);
  }
}
