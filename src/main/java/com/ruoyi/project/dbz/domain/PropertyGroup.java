package com.ruoyi.project.dbz.domain;

import java.util.ArrayList;
import java.util.List;

public class PropertyGroup {
  /*  */
  private List<Property> connectorProperties = new ArrayList<>();
  private List<Property> commonProperties = new ArrayList<>();
  private List<Property> transformProperties = new ArrayList<>();
  private List<Property> predicateProperties = new ArrayList<>();
  private List<Property> errorHandleProperties = new ArrayList<>();
  private List<Property> topicProperties = new ArrayList<>();
  private List<Property> generalProperties = new ArrayList<>();
  private List<Property> additionalProperties = new ArrayList<>();

  public List<Property> getConnectorProperties() {
    return connectorProperties;
  }

  public void setConnectorProperties(List<Property> connectorProperties) {
    this.connectorProperties = connectorProperties;
  }

  public List<Property> getCommonProperties() {
    return commonProperties;
  }

  public void setCommonProperties(List<Property> commonProperties) {
    this.commonProperties = commonProperties;
  }

  public List<Property> getTransformProperties() {
    return transformProperties;
  }

  public void setTransformProperties(List<Property> transformProperties) {
    this.transformProperties = transformProperties;
  }

  public List<Property> getPredicateProperties() {
    return predicateProperties;
  }

  public void setPredicateProperties(List<Property> predicateProperties) {
    this.predicateProperties = predicateProperties;
  }

  public List<Property> getErrorHandleProperties() {
    return errorHandleProperties;
  }

  public void setErrorHandleProperties(List<Property> errorHandleProperties) {
    this.errorHandleProperties = errorHandleProperties;
  }

  public List<Property> getTopicProperties() {
    return topicProperties;
  }

  public void setTopicProperties(List<Property> topicProperties) {
    this.topicProperties = topicProperties;
  }

  public List<Property> getGeneralProperties() {
    return generalProperties;
  }

  public void setGeneralProperties(List<Property> generalProperties) {
    this.generalProperties = generalProperties;
  }

  public List<Property> getAdditionalProperties() {
    return additionalProperties;
  }

  public void setAdditionalProperties(List<Property> additionalProperties) {
    this.additionalProperties = additionalProperties;
  }
}
