package com.ruoyi.project.dbz.domain;

public class Property {
  private String key;
  private String value;
  private String type;
  private String defaultValue;
  private String description;
  private boolean isChangeable;

  public String getKey() {
    return key;
  }

  public void setKey(String key) {
    this.key = key;
  }

  public String getValue() {
    return value;
  }

  public void setValue(String value) {
    this.value = value;
  }

  public String getType() {
    return type;
  }

  public void setType(String type) {
    this.type = type;
  }

  public String getDefaultValue() {
    return defaultValue;
  }

  public void setDefaultValue(String defaultValue) {
    this.defaultValue = defaultValue;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public boolean isChangeable() {
    return isChangeable;
  }

  public void setChangeable(boolean changeable) {
    isChangeable = changeable;
  }
}
