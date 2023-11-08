package com.ruoyi.project.dbz.domain;

import java.util.HashMap;

public class DbzConfig {

  private String name;

  private String type;

  private String content;

  private HashMap<String, String> configMap;

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getType() {
    return type;
  }

  public void setType(String type) {
    this.type = type;
  }

  public HashMap<String, String> getConfigMap() {
    return configMap;
  }

  public void setConfigMap(HashMap<String, String> configMap) {
    this.configMap = configMap;
  }

  public String getContent() {
    return content;
  }

  public void setContent(String content) {
    this.content = content;
  }
}
