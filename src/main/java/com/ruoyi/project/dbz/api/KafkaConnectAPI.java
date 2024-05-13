package com.ruoyi.project.dbz.api;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import org.springframework.http.*;
import org.springframework.web.client.*;

import java.util.ArrayList;
import java.util.List;

public class KafkaConnectAPI {
  private final RestTemplate restTemplate = new RestTemplate();
  private final String baseUrl;
  private final String homeUrl;
  private String message;
  private String statusCode;
  private boolean isRequestSuccessful;

  public String getMessage() {
    return message;
  }

  public String getStatusCode() {
    return statusCode;
  }

  public boolean isRequestSuccessful() {
    return isRequestSuccessful;
  }

  public KafkaConnectAPI(String endPoint) {
    this.baseUrl = "http://" + endPoint + "/connectors";
    this.homeUrl = "http://" + endPoint;
  }

  public static void main(String[] args) {
    KafkaConnectAPI api = new KafkaConnectAPI("192.168.230.128:8083");
    List<String> connectors = api.listConnectors();
    System.out.println(connectors);
    for (String item : connectors) {
      String status = api.getConnectorStatus(item);
      System.out.println(status);
    }
  }

  public List<String> listConnectors() {
    List<String> connectors = new ArrayList<>();
    try {
      ResponseEntity<String> response = restTemplate.getForEntity(baseUrl, String.class);
      handleResponse(response);
      connectors = JSONArray.parseArray(response.getBody(), String.class);
    } catch (RestClientException e) {
      handleRestTemplateException(e);
    }
    return connectors;
  }

  public String createConnector(String configInJson) {
    try {
      HttpHeaders headers = new HttpHeaders();
      headers.setContentType(MediaType.APPLICATION_JSON);
      HttpEntity<String> request = new HttpEntity<>(configInJson, headers);
      ResponseEntity<String> response = restTemplate.postForEntity(baseUrl, request, String.class);
      handleResponse(response);
      return response.getBody();
    } catch (RestClientException e) {
      handleRestTemplateException(e);
      return "";
    }
  }

  public String getConnectorStatus(String connector) {
    try {
      ResponseEntity<String> response = restTemplate.getForEntity(baseUrl + "/" + connector + "/status", String.class);
      handleResponse(response);
      return response.getBody();
    } catch (RestClientException e) {
      handleRestTemplateException(e);
      return "";
    }
  }

  private void handleResponse(ResponseEntity<String> response) {
    statusCode = String.valueOf(response.getStatusCodeValue());
    message = response.getBody();
    isRequestSuccessful = response.getStatusCode().is2xxSuccessful();
  }

  public static boolean isStatusHealthy(String status) {
    boolean result = true;
    try {
      JSONObject jsonObject = JSONObject.parseObject(status);
      JSONArray taskArray = (JSONArray) jsonObject.get("tasks");
      for (Object obj : taskArray) {
        JSONObject taskJsonObject = (JSONObject) obj;
        if (!"RUNNING".equalsIgnoreCase(taskJsonObject.getString("state"))) {
          result = false;
          break;
        }
      }
    } catch (Exception ignored) {
      result = false;
    }
    return result;
  }

  public String getOffsets(String connector) {
    try {
      ResponseEntity<String> response = restTemplate.getForEntity(baseUrl + "/" + connector + "/offsets", String.class);
      handleResponse(response);
      return response.getBody();
    } catch (RestClientException e) {
      handleRestTemplateException(e);
      return "";
    }
  }

  public String getConnectorPlugins() {
    try {
      ResponseEntity<String> response = restTemplate.getForEntity(homeUrl + "/connector-plugins", String.class);
      handleResponse(response);
      return response.getBody();
    } catch (RestClientException e) {
      handleRestTemplateException(e);
      return "";
    }
  }

  public String getConnectorPluginConfigs(String pluginName) {
    try {
      ResponseEntity<String> response = restTemplate.getForEntity(homeUrl + "/connector-plugins/" + pluginName + "/config" , String.class);
      handleResponse(response);
      return response.getBody();
    } catch (RestClientException e) {
      handleRestTemplateException(e);
      return "";
    }
  }

  private void handleRestTemplateException(RestClientException e) {
    isRequestSuccessful = false;
    if (e instanceof HttpClientErrorException.NotFound) {
      statusCode = "404";
      message = "Resource not found: " + e.getMessage();
    } else if (e instanceof HttpClientErrorException.BadRequest) {
      statusCode = "400";
      message = "Bad request: " + e.getMessage();
    } else if (e instanceof HttpServerErrorException) {
      statusCode = "5xx";
      message = "Server error: " + e.getMessage();
    } else if (e instanceof ResourceAccessException) {
      statusCode = "";
      message = "Resource access failed: " + e.getMessage();
    } else {
      statusCode = "";
      message = "Rest client exception: " + e.getMessage();
    }
  }
}