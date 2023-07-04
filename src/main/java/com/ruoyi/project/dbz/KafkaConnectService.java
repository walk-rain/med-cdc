package com.ruoyi.project.dbz;

import com.alibaba.fastjson2.JSONObject;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;
import springfox.documentation.spring.web.json.Json;

public class KafkaConnectService {
  RestTemplate restTemplate = new RestTemplate();
  String resourceUrl = "http://192.168.58.152:8083/connectors";

  public void listConnectors() {
    ResponseEntity<String> response
            = restTemplate.getForEntity(resourceUrl, String.class);
    System.out.println(response.getBody());
    System.out.println(response.getStatusCode());
  }

  /**
   * 新增connector
   */
  public void createConnector() {
    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_JSON);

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
    System.out.println(jsonString);

    HttpEntity<String> request = new HttpEntity<>(jsonString, headers);
    try {
      ResponseEntity<String> responseEntity = restTemplate.postForEntity(resourceUrl, request, String.class);
      System.out.println(responseEntity.getBody());
      System.out.println(responseEntity.getStatusCode());
    } catch (HttpStatusCodeException e) {
      System.out.println(e.getStatusCode());
//      e.getMessage();
//      e.getRawStatusCode();
//      e.getResponseBodyAsString();
    }
  }

  public static void main(String[] args) {
    KafkaConnectService service = new KafkaConnectService();
    service.createConnector();
    service.listConnectors();
  }
}
