package com.ruoyi.project.dbz.service;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.project.dbz.domain.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.*;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class KafkaConnectService {

  private static final Logger log = LoggerFactory.getLogger(KafkaConnectService.class);

  public static List<String> listConnectors(String resourceUrl) {
    RestTemplate restTemplate = new RestTemplate();
    setTimeout(restTemplate);
//    String resourceUrl = "http://" + connectServers + "/connectors";
    try {
      ResponseEntity<String> response
          = restTemplate.getForEntity(resourceUrl, String.class);
      System.out.println(response.getBody());
      System.out.println(response.getStatusCode());
      return JSONArray.parseArray(response.getBody(), String.class);
    } catch (Exception e) {
      log.error("Failed to get connectors. " + e.getMessage());
      return new ArrayList<>();
    }
  }

  public static List<String> listConnectors(String ip, String port) {
    String resourceUrl = "http://" + ip + ":" + port + "/connectors";
    return listConnectors(resourceUrl);
  }

  /**
   * 新增connector
   */
  public void createConnector(String resourceUrl) {
    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_JSON);

    String jsonString = "{\n" +
            "    \"name\": \"source_mysql_test1\", \n" +
            "    \"config\": {\n" +
            "        \"connector.class\": \"io.debezium.connector.mysql.MySqlConnector\", \n" +
            "        \"database.hostname\": \"localhost\", \n" +
            "        \"database.port\": \"3306\", \n" +
            "        \"database.user\": \"root\", \n" +
            "        \"database.password\": \"123456\", \n" +
            "        \"database.server.id\": \"1\", \n" +
            "        \"database.server.name\": \"fullfillment\", \n" +
            "        \"database.include.list\": \"test?allowPublicKeyRetrieval=true\", \n" +
            "        \"database.history.kafka.bootstrap.servers\": \"localhost:9092\", \n" +
            "        \"database.history.kafka.topic\": \"dbhistory.fullfillment\", \n" +
            "        \"include.schema.changes\": \"true\" \n" +
            "    }\n" +
            "}";
    System.out.println(jsonString);

    RestTemplate restTemplate = new RestTemplate();
    HttpEntity<String> request = new HttpEntity<>(jsonString, headers);
    try {
      ResponseEntity<String> responseEntity = restTemplate.postForEntity(resourceUrl, request, String.class);
      System.out.println(responseEntity.getBody());
      System.out.println(responseEntity.getStatusCode());
    } catch (HttpStatusCodeException e) {
      System.out.println(e.getStatusCode());
      System.out.println(e.getResponseBodyAsString());
    }
  }

  public static Status getConnectorStatus(String resourceUrl, String connectorName) {
    try {
      RestTemplate restTemplate = new RestTemplate();
      setTimeout(restTemplate);
      ResponseEntity<String> response
          = restTemplate.getForEntity(resourceUrl + "/" + connectorName + "/status", String.class);
      System.out.println(response.getBody());
      System.out.println(response.getStatusCode());
      JSONObject jsonObject = JSONObject.parseObject(response.getBody());
      Connector connector = new Connector();
      connector.setName(connectorName);
      connector.setType(jsonObject.getString("type"));
      JSONObject connectorJsonObject = (JSONObject) jsonObject.get("connector");
      connector.setState(connectorJsonObject.getString("state"));
      connector.setWorkerId(connectorJsonObject.getString("worker_id"));
      JSONArray taskArray = (JSONArray) jsonObject.get("tasks");
      List<Task> taskList = new ArrayList<>();
      taskArray.forEach(o -> {
        JSONObject taskJsonObject = (JSONObject) o;
        Task task = new Task();
        task.setId(taskJsonObject.getInteger("id"));
        task.setState(taskJsonObject.getString("state"));
        task.setWorkerId(taskJsonObject.getString("worker_id"));
        task.setTrace(taskJsonObject.getString("trace"));
        taskList.add(task);
      });
      String state = connector.getState();
      if (!taskList.isEmpty()) {
        state = "RUNNING";
      }
      for (Task task : taskList) {
        if (!"RUNNING".equalsIgnoreCase(task.getState())) {
          state = task.getState();
          break;
        }
      }
      Status status = new Status();
      status.setConnector(connector);
      status.setTasks(taskList);
      status.setState(state);
      return status;
    } catch (Exception e) {
      log.error("Failed to get connector status. " + e.getMessage());
      return null;
    }
  }

  public static DbzConfig getConnectorInfo(String resourceUrl, String connectorName) {
    try {
      RestTemplate restTemplate = new RestTemplate();
      setTimeout(restTemplate);
      ResponseEntity<String> response
          = restTemplate.getForEntity(resourceUrl + "/" + connectorName, String.class);
      System.out.println(response.getBody());
      System.out.println(response.getStatusCode());
      String content = response.getBody();
      JSONObject jsonObject = JSONObject.parseObject(content);
      DbzConfig dbzConfig = new DbzConfig();
      dbzConfig.setType(jsonObject.getString("type"));
      dbzConfig.setName(jsonObject.getString("name"));
      dbzConfig.setContent(content);
      JSONObject configMapObject = jsonObject.getJSONObject("config");
      HashMap<String, String> configMap = new HashMap<>();
      for (String item : configMapObject.keySet()) {
        configMap.put(item, configMapObject.getString(item));
      }
      dbzConfig.setConfigMap(configMap);
      return dbzConfig;
    } catch (Exception e) {
      log.error("Failed to get connector config. " + e.getMessage());
      return null;
    }
  }

  public List<Status> getAllConnectorStatus(DbzCluster dbzCluster) {
    String resourceUrl = "http://" + dbzCluster.getConnectServers() + "/connectors";
    List<Status> statusList = new ArrayList<>();
    List<String> list = listConnectors(resourceUrl);
    for (String item : list) {
      statusList.add(getConnectorStatus(resourceUrl, item));
    }
    return statusList;
  }

  public List<Status> getAllConnectorStatus(DbzCluster dbzCluster, List<String> names) {
    String resourceUrl = "http://" + dbzCluster.getConnectServers() + "/connectors";
    List<Status> statusList = new ArrayList<>();
    for (String item : names) {
      statusList.add(getConnectorStatus(resourceUrl, item));
    }
    return statusList;
  }

  public List<String> lisConnectors(DbzCluster dbzCluster) {
    return listConnectors("http://" + dbzCluster.getConnectServers() + "/connectors");
  }

  public static DbzResponse restartWorker(String resourceUrl, String connectorName, int taskId) {
    DbzResponse result = new DbzResponse();
    try {
      RestTemplate restTemplate = new RestTemplate();
      setTimeout(restTemplate);
      HttpHeaders headers = new HttpHeaders();
      HttpEntity<String> request = new HttpEntity<>("", headers);
      headers.setContentType(MediaType.APPLICATION_JSON);
      ResponseEntity<String> response
          = restTemplate.postForEntity(resourceUrl + "/" + connectorName + "/tasks/" + taskId + "/restart", request, String.class);
      result.setCode(response.getStatusCode().toString());
      result.setMsg(response.getBody());
      result.setGood("204 NO_CONTENT".equalsIgnoreCase(result.getCode()));
    } catch (Exception e) {
      result.setCode("ERROR");
      result.setMsg(e.getMessage());
    }
    return result;
  }

  public static DbzResponse start(String resourceUrl, String connectorName) {
    DbzResponse result = new DbzResponse();
    try {
      RestTemplate restTemplate = new RestTemplate();
      setTimeout(restTemplate);
      ResponseEntity<String> resultEntity = restTemplate.exchange(resourceUrl + "/" + connectorName + "/resume",
          HttpMethod.PUT, null, String.class);
      //202 ACCEPTED
      System.out.println("启动返回code: " + resultEntity.getStatusCode());
      System.out.println("启动返回body：" + resultEntity.getBody());
      result.setCode(resultEntity.getStatusCode().toString());
      result.setMsg(resultEntity.getBody());
      result.setGood("202 ACCEPTED".equalsIgnoreCase(result.getCode()));
    } catch (Exception e) {
      result.setCode("ERROR");
      result.setMsg(e.getMessage());
    }
    return result;
  }

  public static DbzResponse stop(String resourceUrl, String connectorName) {
    DbzResponse result = new DbzResponse();
    try {
      RestTemplate restTemplate = new RestTemplate();
      setTimeout(restTemplate);
      ResponseEntity<String> resultEntity = restTemplate.exchange(resourceUrl + "/" + connectorName + "/stop",
          HttpMethod.PUT, null, String.class);
      //204 NO_CONTENT
      result.setCode(resultEntity.getStatusCode().toString());
      result.setMsg(resultEntity.getBody());
      result.setGood("204 NO_CONTENT".equalsIgnoreCase(result.getCode()));
    } catch (Exception e) {
      result.setCode("ERROR");
      result.setMsg(e.getMessage());
    }
    return result;
  }

  public static DbzResponse restart(String resourceUrl, String connectorName) {
    DbzResponse result = new DbzResponse();
    try {
      //restart?includeTasks=true&onlyFailed=false
      RestTemplate restTemplate = new RestTemplate();
      setTimeout(restTemplate);
      HttpHeaders headers = new HttpHeaders();
      HttpEntity<String> request = new HttpEntity<>("", headers);
      headers.setContentType(MediaType.APPLICATION_JSON);
      ResponseEntity<String> response
          = restTemplate.postForEntity(resourceUrl + "/" + connectorName +
          "/restart?includeTasks=true&onlyFailed=false", request, String.class);
      result.setCode(response.getStatusCode().toString());
      result.setMsg(response.getBody());
      result.setGood("202 ACCEPTED".equalsIgnoreCase(result.getCode()));
    } catch (Exception e) {
      result.setCode("ERROR");
      result.setMsg(e.getMessage());
    }
    return result;
  }

  public static DbzResponse updateConfig(String resourceUrl, String connectorName, String configJson) {
    DbzResponse result = new DbzResponse();
    try {
      RestTemplate restTemplate = new RestTemplate();
      setTimeout(restTemplate);
      HttpHeaders headers = new HttpHeaders();
      headers.setContentType(MediaType.APPLICATION_JSON);
      HttpEntity<String> request = new HttpEntity<>(configJson, headers);
      ResponseEntity<String> response = restTemplate.exchange(resourceUrl + "/" + connectorName + "/config",
          HttpMethod.PUT, request, String.class);
      result.setCode(response.getStatusCode().toString());
      result.setMsg(response.getBody());
      result.setGood("200 OK".equalsIgnoreCase(result.getCode()));
    } catch (Exception e) {
      result.setCode("ERROR");
      result.setMsg(e.getMessage());
    }
    return result;
  }

  public static DbzResponse createConfig(String resourceUrl, String configJson) {
    DbzResponse result = new DbzResponse();
    try {
      RestTemplate restTemplate = new RestTemplate();
      setTimeout(restTemplate);
      HttpHeaders headers = new HttpHeaders();
      headers.setContentType(MediaType.APPLICATION_JSON);
      HttpEntity<String> request = new HttpEntity<>(configJson, headers);
      ResponseEntity<String> response
              = restTemplate.postForEntity(resourceUrl, request, String.class);
      result.setCode(response.getStatusCode().toString());
      result.setMsg(response.getBody());
      result.setGood("201 CREATED".equalsIgnoreCase(result.getCode()));
    } catch (Exception e) {
      result.setGood(false);
      if (e instanceof HttpClientErrorException.BadRequest) {
        result.setCode(String.valueOf(((HttpClientErrorException.BadRequest) e).getStatusCode()));
        result.setMsg(((HttpClientErrorException.BadRequest) e).getResponseBodyAsString());
      } else {
        result.setCode("ERROR");
        result.setMsg(e.getMessage());
      }
    }
    return result;
  }

  public static DbzResponse delete(String resourceUrl, String connectorName) {
    DbzResponse result = new DbzResponse();
    try {
      RestTemplate restTemplate = new RestTemplate();
      setTimeout(restTemplate);
      ResponseEntity<String> response = restTemplate.exchange(resourceUrl + "/" + connectorName,
              HttpMethod.DELETE, null, String.class);
      System.out.println("删除返回code: " + response.getStatusCode());
      System.out.println("删除返回body：" + response.getBody());

      result.setCode(response.getStatusCode().toString());
      result.setMsg(response.getBody());
      result.setGood("204 NO_CONTENT".equalsIgnoreCase(result.getCode()));
    } catch (Exception e) {
      result.setGood(false);
      if (e instanceof HttpClientErrorException.NotFound) {
        result.setCode(String.valueOf(((HttpClientErrorException.NotFound) e).getStatusCode()));
        result.setMsg(((HttpClientErrorException.NotFound) e).getResponseBodyAsString());
      } else {
        result.setCode("ERROR");
        result.setMsg(e.getMessage());
      }
    }
    return result;
  }

  public static void main(String[] args) {
//    KafkaConnectService service = new KafkaConnectService();
//    service.createConnector();
//    service.listConnectors();
//    service.getConnectorStatus("source_mysql_test1");
//    listConnectors("192.168.230.128","8083");

    delete("http://192.168.230.128:8083/connectors", "test01");

  }

  public static void setTimeout(RestTemplate restTemplate) {
    // 设置连接超时时间为5秒
    SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
    requestFactory.setConnectTimeout(5000);

    // 设置读取超时时间为10秒
    requestFactory.setReadTimeout(10000);

    restTemplate.setRequestFactory(requestFactory);
  }

}
