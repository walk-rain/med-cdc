package com.ruoyi.project.ogg.api;

import java.util.Date;

public class CheckPoint {
  private String groupName;
  private Long groupKey;
  private Long seqNo;
  private Long rba;
  private String auditTS;
  private Date createTS;
  private Date lastUpdateTS;
  private String currentDIR;
  private String logBSN;
  private String logCSN;
  private String logXID;
  private String logCmpltCSN;
  private String logCmpltXIDs;
  private int version;
  private String bizDesc;

  public String getGroupName() {
    return groupName;
  }

  public void setGroupName(String groupName) {
    this.groupName = groupName;
  }

  public Long getGroupKey() {
    return groupKey;
  }

  public void setGroupKey(Long groupKey) {
    this.groupKey = groupKey;
  }

  public Long getSeqNo() {
    return seqNo;
  }

  public void setSeqNo(Long seqNo) {
    this.seqNo = seqNo;
  }

  public Long getRba() {
    return rba;
  }

  public void setRba(Long rba) {
    this.rba = rba;
  }

  public String getAuditTS() {
    return auditTS;
  }

  public void setAuditTS(String auditTS) {
    this.auditTS = auditTS;
  }

  public Date getCreateTS() {
    return createTS;
  }

  public void setCreateTS(Date createTS) {
    this.createTS = createTS;
  }

  public Date getLastUpdateTS() {
    return lastUpdateTS;
  }

  public void setLastUpdateTS(Date lastUpdateTS) {
    this.lastUpdateTS = lastUpdateTS;
  }

  public String getCurrentDIR() {
    return currentDIR;
  }

  public void setCurrentDIR(String currentDIR) {
    this.currentDIR = currentDIR;
  }

  public String getLogBSN() {
    return logBSN;
  }

  public void setLogBSN(String logBSN) {
    this.logBSN = logBSN;
  }

  public String getLogCSN() {
    return logCSN;
  }

  public void setLogCSN(String logCSN) {
    this.logCSN = logCSN;
  }

  public String getLogXID() {
    return logXID;
  }

  public void setLogXID(String logXID) {
    this.logXID = logXID;
  }

  public String getLogCmpltCSN() {
    return logCmpltCSN;
  }

  public void setLogCmpltCSN(String logCmpltCSN) {
    this.logCmpltCSN = logCmpltCSN;
  }

  public String getLogCmpltXIDs() {
    return logCmpltXIDs;
  }

  public void setLogCmpltXIDs(String logCmpltXIDs) {
    this.logCmpltXIDs = logCmpltXIDs;
  }

  public int getVersion() {
    return version;
  }

  public void setVersion(int version) {
    this.version = version;
  }

  public String getBizDesc() {
    return bizDesc;
  }

  public void setBizDesc(String bizDesc) {
    this.bizDesc = bizDesc;
  }
}
