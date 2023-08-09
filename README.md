## v1.0 
### 功能列表

- 配置基本信息：debezium（kafka、kafka Connect的连接信息）
- 能够查看debezium的同步状态，以及对外部提供API

### 程序设计

#### 1. 表结构设计

cdc_cluster_properties

| 字段名      | 类型         | 说明           |
| ----------- | ------------ | -------------- |
| id          | int          |                |
| code        | varchar(200) | zookeeper.host |
| desc        | varchar(200) | Zookeeper Host |
| value       | varchar(200) | 192.168.0.1    |
| status      | char(1)      |                |
| create_by   | varchar(64)  |                |
| create_time | datetime     |                |
| update_by   | varchar(64)  |                |
| update_time | datetime     |                |
| remark      | varchar(500) |                |

#### 2. 接口API

getTaskListStatus

```json
[
    {
        "name": "",
        "status": "",
        "create_ts": "",
        "audit_ts": "",
        "last_update_ts": "",
        "topics": ""
    }
]
```

| 字段名         | 说明         | 格式                |
| -------------- | ------------ | ------------------- |
| name           | 名称         |                     |
| status         | 状态         | RUNNING             |
| create_ts      | 创建时间     | yyyy-mm-hh HH:mi:ss |
| audit_ts       | 业务时间     | yyyy-mm-hh HH:mi:ss |
| last_update_ts | 最后更新时间 | yyyy-mm-hh HH:mi:ss |
| topics         |              |                     |


### 工作计划

#### 状态列表

计划于 8 月 6 日 前完成。

- 实现前端界面（进程名称，状态，类型，系统，创建时间）


- 后端接口（1. 获取所有进程信息，并保存到数据库中； 2. 提供给前端接口服务）


#### 添加同步

- 配置的存储、修改； 进程的停止、启动


#### 更新配置

PUT 192.168.58.152:8083/connectors/source_mysql_test1/config

```json
{
        "connector.class": "io.debezium.connector.mysql.MySqlConnector",
        "database.user": "root",
        "transforms.unwrap.delete.handling.mode": "none",
        "transforms.Reroute.type": "io.debezium.transforms.ByLogicalTableRouter",
        "database.server.id": "184054",
        "tasks.max": "1",
        "database.history.kafka.bootstrap.servers": "192.168.58.152:9092",
        "database.history.kafka.topic": "dbhistory.mysql",
        "transforms": "unwrap,Reroute",
        "database.server.name": "mysql",
        "transforms.Reroute.topic.regex": "(.*)stu(.*)",
        "database.port": "3306",
        "transforms.Reroute.topic.replacement": "$1stu_new",
        "transforms.unwrap.add.fields.prefix": "ods_",
        "database.hostname": "192.168.58.152",
        "database.password": "123456",
        "name": "mysql-source",
        "transforms.unwrap.add.fields": "op,table,source.ts_ms:ts_ms",
        "transforms.unwrap.type": "io.debezium.transforms.ExtractNewRecordState",
        "database.include.list": "test",
        "transforms.Reroute.key.enforce.uniqueness": false
}
```

返回：
错误的情况

```json
{
    "error_code": 400,
    "message": "Connector name configuration (source_mysql_test1) doesn't match connector name in the URL (mysql-source)"
}
```

正确的情况
```json
{
    "name": "source_mysql_test1",
    "config": {
        "connector.class": "io.debezium.connector.mysql.MySqlConnector",
        "database.user": "root",
        "database.server.id": "1",
        "database.hostname": "localhost",
        "database.password": "123456",
        "database.history.kafka.bootstrap.servers": "localhost:9092",
        "database.history.kafka.topic": "dbhistory.fullfillment",
        "name": "source_mysql_test1",
        "database.server.name": "fullfillment",
        "database.port": "3306",
        "database.include.list": "test?allowPublicKeyRetrieval=true",
        "include.schema.changes": "true"
    },
    "tasks": [
        {
            "connector": "source_mysql_test1",
            "task": 0
        }
    ],
    "type": "source"
}
```



#### 暂停（暂停后状态变为 PAUSED ）

PUT 192.168.58.152:8083/connectors/source_mysql_test1/pause
返回：1

#### 停止

PUT 192.168.58.152:8083/connectors/source_mysql_test1/stop
```json
{
    "error_code": 404,
    "message": "HTTP 404 Not Found"
}
```



#### 启动/恢复

PUT 192.168.58.152:8083/connectors/source_mysql_test1/resume
返回： 1

#### 重启

POST 192.168.58.152:8083/connectors/source_mysql_test1/tasks/0/restart
返回： 1

#### 删除

DELETE 192.168.58.152:8083/connectors/source_mysql_test1

#### 查看状态

GET 192.168.58.152:8083/connectors/source_mysql_test1/status
```json
{
    "name": "source_mysql_test1",
    "connector": {
        "state": "RUNNING",
        "worker_id": "127.0.0.1:8083"
    },
    "tasks": [
        {
            "id": 0,
            "state": "RUNNING",
            "worker_id": "127.0.0.1:8083"
        }
    ],
    "type": "source"
}
```



#### 查看connector信息

GET 192.168.58.152:8083/connectors/source_mysql_test1
```json
{
    "name": "source_mysql_test1",
    "config": {
        "connector.class": "io.debezium.connector.mysql.MySqlConnector",
        "database.user": "root",
        "database.server.id": "1",
        "database.hostname": "localhost",
        "database.password": "123456",
        "database.history.kafka.bootstrap.servers": "localhost:9092",
        "database.history.kafka.topic": "dbhistory.fullfillment",
        "name": "source_mysql_test1",
        "database.server.name": "fullfillment",
        "database.port": "3306",
        "database.include.list": "test?allowPublicKeyRetrieval=true",
        "include.schema.changes": "true"
    },
    "tasks": [
        {
            "connector": "source_mysql_test1",
            "task": 0
        }
    ],
    "type": "source"
}
```



#### 查看配置

GET 192.168.58.152:8083/connectors/source_mysql_test1/config
```json
{
    "connector.class": "io.debezium.connector.mysql.MySqlConnector",
    "database.user": "root",
    "database.server.id": "1",
    "database.hostname": "localhost",
    "database.password": "123456",
    "database.history.kafka.bootstrap.servers": "localhost:9092",
    "database.history.kafka.topic": "dbhistory.fullfillment",
    "name": "source_mysql_test1",
    "database.server.name": "fullfillment",
    "database.port": "3306",
    "database.include.list": "test?allowPublicKeyRetrieval=true",
    "include.schema.changes": "true"
}
```



GET /connectors/{name}/topics
{
    "source_mysql_test1": {
        "topics": [
            "fullfillment"
        ]
    }
}

PUT /connectors/{name}/topics/reset

GET /connectors/{name}/offsets
{"error_code":404,"message":"HTTP 404 Not Found"}
