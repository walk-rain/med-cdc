package com.ruoyi.project.dbz.service;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.ruoyi.project.dbz.domain.*;
import org.springframework.http.*;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

public class KafkaConnectService {
//  RestTemplate restTemplate = new RestTemplate();
//  String resourceUrl = "http://192.168.58.152:8083/connectors";

  public static List<String> listConnectors(String resourceUrl) {
    RestTemplate restTemplate = new RestTemplate();
//    String resourceUrl = "http://" + connectServers + "/connectors";
    ResponseEntity<String> response
            = restTemplate.getForEntity(resourceUrl, String.class);
    System.out.println(response.getBody());
    System.out.println(response.getStatusCode());
    return JSONArray.parseArray(response.getBody(), String.class);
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

    /*
    JSONObject jsonObject = new JSONObject();
    jsonObject.put("name", "g02-sqlserver-source");
    JSONObject config = new JSONObject();
    config.put("connector.class", "io.debezium.connector.sqlserver.SqlServerConnector");
    config.put("database.hostname", "132.147.100.65");
    config.put("database.port", "1433");
    config.put("database.user", "ggate");
    config.put("database.password", "bjyyggate");
    config.put("database.dbname", "medrec");
    config.put("database.server.name", "g02");
    config.put("database.history.kafka.bootstrap.servers", "kundb1:9092,kundb2:9092,kundb3:9092");
    config.put("database.history.kafka.topic", "g02-sqlserver-history");
    config.put("table.include.list", "dbo.CLINIC_INFO_PATS,dbo.DIAGNOSIS");
    config.put("tasks.max", "1");
    config.put("time.precision.mode", "connect");
    config.put("transforms", "unwrap,Reroute");
    config.put("transforms.unwrap.type", "io.debezium.transforms.ExtractNewRecordState");
    config.put("transforms.unwrap.add.fields", "op,table,source.ts_ms:ts_ms");
    config.put("transforms.unwrap.add.fields.prefix", "ods_");
    config.put("transforms.unwrap.delete.handling.mode", "none");
    config.put("transforms.Reroute.type", "io.debezium.transforms.ByLogicalTableRouter");
    config.put("transforms.Reroute.topic.regex", "g02.(.*)");
    config.put("transforms.Reroute.topic.replacement", "g02.data");
    config.put("transforms.Reroute.key.enforce.uniqueness", "false");
    jsonObject.put("config", config);

    String jsonString = jsonObject.toString();
     */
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
//      e.getMessage();
//      e.getRawStatusCode();
      System.out.println(e.getResponseBodyAsString());
    }
  }

  public static Status getConnectorStatus(String resourceUrl, String connectorName) {
    RestTemplate restTemplate = new RestTemplate();
    ResponseEntity<String> response
            = restTemplate.getForEntity(resourceUrl + "/" + connectorName + "/status", String.class);
    System.out.println(response.getBody());
    System.out.println(response.getStatusCode());
    JSONObject jsonObject = JSONObject.parseObject(response.getBody());
//    String response = "{\n" +
//            "    \"name\": \"source_mysql_test1\",\n" +
//            "    \"connector\": {\n" +
//            "        \"state\": \"RUNNING\",\n" +
//            "        \"worker_id\": \"127.0.0.1:8083\"\n" +
//            "    },\n" +
//            "    \"tasks\": [\n" +
//            "        {\n" +
//            "            \"id\": 0,\n" +
//            "            \"state\": \"RUNNING\",\n" +
//            "            \"worker_id\": \"127.0.0.1:8083\"\n" +
//            "        }\n" +
//            "    ],\n" +
//            "    \"type\": \"source\"\n" +
//            "}";
//    JSONObject jsonObject = JSONObject.parseObject(response);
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
    System.out.println(status);
    return status;
  }

  public static DbzConfig getConnectorInfo(String resourceUrl, String connectorName) {
    RestTemplate restTemplate = new RestTemplate();
    ResponseEntity<String> response
            = restTemplate.getForEntity(resourceUrl + "/" + connectorName, String.class);
    System.out.println(response.getBody());
    System.out.println(response.getStatusCode());
    String content = response.getBody();
    JSONObject jsonObject = JSONObject.parseObject(content);
//    String response = "{\n" +
//            "    \"name\": \"source_mysql_test1\",\n" +
//            "    \"config\": {\n" +
//            "        \"connector.class\": \"io.debezium.connector.mysql.MySqlConnector\",\n" +
//            "        \"database.user\": \"root\",\n" +
//            "        \"database.server.id\": \"1\",\n" +
//            "        \"database.hostname\": \"localhost\",\n" +
//            "        \"database.password\": \"123456\",\n" +
//            "        \"database.history.kafka.bootstrap.servers\": \"localhost:9092\",\n" +
//            "        \"database.history.kafka.topic\": \"dbhistory.fullfillment\",\n" +
//            "        \"name\": \"source_mysql_test1\",\n" +
//            "        \"database.server.name\": \"fullfillment\",\n" +
//            "        \"database.port\": \"3306\",\n" +
//            "        \"database.include.list\": \"test?allowPublicKeyRetrieval=true\",\n" +
//            "        \"include.schema.changes\": \"true\"\n" +
//            "    },\n" +
//            "    \"tasks\": [\n" +
//            "        {\n" +
//            "            \"connector\": \"source_mysql_test1\",\n" +
//            "            \"task\": 0\n" +
//            "        }\n" +
//            "    ],\n" +
//            "    \"type\": \"source\"\n" +
//            "}";
//    JSONObject jsonObject = JSONObject.parseObject(response);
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
  }

  public List<Status> getAllConnectorStatus(DbzCluster dbzCluster) {
    String resourceUrl = "http://" + dbzCluster.getConnectServers() + "/connectors";
    List<Status> statusList = new ArrayList<>();
    List<String> list = listConnectors(resourceUrl);
    for (String item : list) {
      statusList.add(getConnectorStatus(resourceUrl, item));
    }
//    Status status = new Status();
//    Connector connector = new Connector();
//    connector.setType("source");
//    connector.setName("source_mysql_test1");
//    connector.setState("RUNNING");
//    status.setConnector(connector);
//    Task task = new Task();
//    task.setWorkerId("192.168.58.152:8086");
//    task.setState("RUNNING");
//    task.setId(0);
//    List<Task> taskList = new ArrayList<>();
//    taskList.add(task);
//    status.setTasks(taskList);
//    statusList.add(status);
    return statusList;
  }

  public static DbzResponse restartWorker(String resourceUrl, String connectorName, int taskId) {
    RestTemplate restTemplate = new RestTemplate();
    HttpHeaders headers = new HttpHeaders();
    HttpEntity<String> request = new HttpEntity<>("", headers);
    headers.setContentType(MediaType.APPLICATION_JSON);
    ResponseEntity<String> response
            = restTemplate.postForEntity(resourceUrl + "/" + connectorName + "/tasks/" + taskId + "/restart", request, String.class);
    System.out.println("重启worker返回code: " + response.getStatusCode());
    System.out.println("重启worker返回body：" + response.getBody());
    DbzResponse result = new DbzResponse();
    result.setCode(response.getStatusCode().toString());
    result.setMsg(response.getBody());
    result.setGood("204 NO_CONTENT".equalsIgnoreCase(result.getCode()));
    return result;
  }

  public static DbzResponse start(String resourceUrl, String connectorName) {
    RestTemplate restTemplate = new RestTemplate();
    ResponseEntity<String> resultEntity = restTemplate.exchange(resourceUrl + "/" + connectorName + "/resume",
            HttpMethod.PUT, null, String.class);
    //202 ACCEPTED
    System.out.println("启动返回code: " + resultEntity.getStatusCode());
    System.out.println("启动返回body：" + resultEntity.getBody());
    DbzResponse result = new DbzResponse();
    result.setCode(resultEntity.getStatusCode().toString());
    result.setMsg(resultEntity.getBody());
    result.setGood("202 ACCEPTED".equalsIgnoreCase(result.getCode()));
    return result;
  }

  public static DbzResponse stop(String resourceUrl, String connectorName) {
    RestTemplate restTemplate = new RestTemplate();
    ResponseEntity<String> resultEntity = restTemplate.exchange(resourceUrl + "/" + connectorName + "/stop",
            HttpMethod.PUT, null, String.class);
    //204 NO_CONTENT
    System.out.println(resultEntity.getStatusCode());
    System.out.println(resultEntity.getBody());
    System.out.println("停止返回code: " + resultEntity.getStatusCode());
    System.out.println("停止返回body：" + resultEntity.getBody());
    DbzResponse result = new DbzResponse();
    result.setCode(resultEntity.getStatusCode().toString());
    result.setMsg(resultEntity.getBody());
    result.setGood("204 NO_CONTENT".equalsIgnoreCase(result.getCode()));
    return result;
  }

  public static DbzResponse restart(String resourceUrl, String connectorName) {
    //restart?includeTasks=true&onlyFailed=false
    RestTemplate restTemplate = new RestTemplate();
    HttpHeaders headers = new HttpHeaders();
    HttpEntity<String> request = new HttpEntity<>("", headers);
    headers.setContentType(MediaType.APPLICATION_JSON);
    ResponseEntity<String> response
            = restTemplate.postForEntity(resourceUrl + "/" + connectorName +
            "/restart?includeTasks=true&onlyFailed=false", request, String.class);
    System.out.println("重启返回code: " + response.getStatusCode());
    System.out.println("重启返回body：" + response.getBody());
    DbzResponse result = new DbzResponse();
    result.setCode(response.getStatusCode().toString());
    result.setMsg(response.getBody());
    result.setGood("202 ACCEPTED".equalsIgnoreCase(result.getCode()));
    return result;
  }

  public static DbzResponse updateConfig(String resourceUrl, String connectorName, String configJson) {
    RestTemplate restTemplate = new RestTemplate();
    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_JSON);
    HttpEntity<String> request = new HttpEntity<>(configJson, headers);
    ResponseEntity<String> response = restTemplate.exchange(resourceUrl + "/" + connectorName + "/config",
            HttpMethod.PUT, request, String.class);
    System.out.println("更新配置返回code: " + response.getStatusCode());
    System.out.println("更新配置返回body：" + response.getBody());
    DbzResponse result = new DbzResponse();
    result.setCode(response.getStatusCode().toString());
    result.setMsg(response.getBody());
    result.setGood("200 OK".equalsIgnoreCase(result.getCode()));
    return result;
  }

  public static DbzResponse createConfig(String resourceUrl, String configJson) {
    DbzResponse result = new DbzResponse();
    try {
      RestTemplate restTemplate = new RestTemplate();
      HttpHeaders headers = new HttpHeaders();
      headers.setContentType(MediaType.APPLICATION_JSON);
      HttpEntity<String> request = new HttpEntity<>(configJson, headers);
      ResponseEntity<String> response
              = restTemplate.postForEntity(resourceUrl, request, String.class);
      System.out.println("新增配置返回code: " + response.getStatusCode());
      System.out.println("新增配置返回body：" + response.getBody());
      result.setCode(response.getStatusCode().toString());
      result.setMsg(response.getBody());
      result.setGood("201 CREATED".equalsIgnoreCase(result.getCode()));
    } catch (Exception e) {
      result.setGood(false);
      if (e instanceof HttpClientErrorException.BadRequest) {
        result.setCode(String.valueOf(((HttpClientErrorException.BadRequest) e).getStatusCode()));
        result.setMsg(((HttpClientErrorException.BadRequest) e).getResponseBodyAsString());
      }
    }
    return result;
  }

  public static DbzResponse delete(String resourceUrl, String connectorName) {
    DbzResponse result = new DbzResponse();
    try {
      RestTemplate restTemplate = new RestTemplate();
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

}
