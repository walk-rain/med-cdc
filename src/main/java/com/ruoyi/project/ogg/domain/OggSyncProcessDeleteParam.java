package com.ruoyi.project.ogg.domain;

public class OggSyncProcessDeleteParam {
  private Long syncInfoId;
  private String[] processNames;

  public Long getSyncInfoId() {
    return syncInfoId;
  }

  public void setSyncInfoId(Long syncInfoId) {
    this.syncInfoId = syncInfoId;
  }

  public String[] getProcessNames() {
    return processNames;
  }

  public void setProcessNames(String[] processNames) {
    this.processNames = processNames;
  }
}
