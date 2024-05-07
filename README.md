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


## 2023-10-30

功能： 数据库连接配置（MySQL）

表结构设计

系统信息表 mc_system
id                  bigint(20)      not null auto_increment     comment 'id',
system_code         varchar(20)     comment '代码',
system_name         varchar(50)     comment '名称',
launch_date         date            comment '上线日期',
manufacturer        varchar(200)    comment '厂商名称',
create_by           varchar(64)     comment '创建者',
create_time 	    datetime        comment '创建时间',
update_by           varchar(64)     comment '更新者',
update_time         datetime        comment '更新时间',

数据库连接信息表 mc_database

id                  bigint(20)      not null auto_increment     comment 'id',
system_id           bigint(20)      comment '系统id',
db_type             varchar(20)     comment '数据库类型',
ip_addr             varchar(20)     comment 'ip地址',
db_port             varchar(10)     comment '端口号',
jdbc_url            varchar(500)    comment 'jdbc连接url',
jdbc_driver         varchar(100)    comment 'jdbc驱动名称',
username            varchar(50)     comment '数据库登录用户名',
password            varchar(50)     comment '数据库登录密码',
create_by           varchar(64)     comment '创建者',
create_time 	    datetime        comment '创建时间',
update_by           varchar(64)     comment '更新者',
update_time         datetime        comment '更新时间',

## 2023-11-03

数据库配置（MySQL）

当前信息展示

1. 版本
2. 安装目录
3. 数据目录
4. binlog相关配置


## 发现bug

当当前集群没有connector时，同步进程页面会报错

delete dbz_connectors where name not in 报错




## 2024.4.24 bug 修复计划

1. kafka 测试时，如果连不上，避免后台一直连接
2. 删除sink后，需要删除消费者组
3. 删除消费者组后，offset explore 中是空的了，但是前台重建后，依然能看到offset（有个active状态），不过这个问题不影响重建后的数据同步，数据同步会从最开始同步
4. 新建进程/删除进程后，列表没刷新

## 2024.4.24 功能计划

1. 增加topic的查询界面（分页，可以根据offset查询数据）
2. 进程界面，刷新时更新延迟
3. 报警界面，添加进程当前状态显示，以及消息汇总
4. 增加配置模板功能
5. 新增进程时，添加一个可以格式化json的按钮
6. 修改消费组的偏移量
7. 增加消费速度的显示（每秒钟多少条记录）
