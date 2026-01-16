为了使文档的逻辑更清晰，我将对内容进行重新组织，并调整部分顺序。以下是调整后的文档：

---

# README

## 版本信息
### v1.0
- **功能列表**
    - 配置基本信息：debezium（kafka、kafka Connect的连接信息）
    - 能够查看debezium的同步状态，以及对外部提供API

## 系统设计

### 1. 表结构设计

#### cdc_cluster_properties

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

#### mc_system (系统信息表)

| 字段名      | 类型             | 备注                         |
| ----------- | ---------------- | ---------------------------- |
| id          | bigint(20)       | 主键，自增                   |
| system_code | varchar(20)      | 系统代码                     |
| system_name | varchar(50)      | 系统名称                     |
| launch_date | date            | 上线日期                     |
| manufacturer| varchar(200)    | 厂商名称                     |
| create_by   | varchar(64)     | 创建者                       |
| create_time | datetime        | 创建时间                     |
| update_by   | varchar(64)     | 更新者                       |
| update_time | datetime        | 更新时间                     |

#### mc_database (数据库连接信息表)

| 字段名      | 类型             | 备注                         |
| ----------- | ---------------- | ---------------------------- |
| id          | bigint(20)       | 主键，自增                   |
| system_id   | bigint(20)       | 系统id                       |
| db_type     | varchar(20)      | 数据库类型                   |
| ip_addr     | varchar(20)      | IP地址                       |
| db_port     | varchar(10)      | 端口号                       |
| jdbc_url    | varchar(500)     | JDBC连接URL                  |
| jdbc_driver | varchar(100)     | JDBC驱动名称                 |
| username    | varchar(50)      | 数据库登录用户名             |
| password    | varchar(50)      | 数据库登录密码               |
| create_by   | varchar(64)     | 创建者                       |
| create_time | datetime        | 创建时间                     |
| update_by   | varchar(64)     | 更新者                       |
| update_time | datetime        | 更新时间                     |

### 2. 接口API

#### getTaskListStatus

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
| create_ts      | 创建时间     | yyyy-mm-dd HH:mi:ss |
| audit_ts       | 业务时间     | yyyy-mm-dd HH:mi:ss |
| last_update_ts | 最后更新时间 | yyyy-mm-dd HH:mi:ss |
| topics         |              |                     |

### 3. Debezium 操作接口

#### 添加同步配置

PUT `http://192.168.58.152:8083/connectors/source_mysql_test1/config`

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


#### 暂停同步

PUT `http://192.168.58.152:8083/connectors/source_mysql_test1/pause`
返回：1

#### 停止同步

PUT `http://192.168.58.152:8083/connectors/source_mysql_test1/stop`
返回：

```json
{
    "error_code": 404,
    "message": "HTTP 404 Not Found"
}
```


#### 启动/恢复同步

PUT `http://192.168.58.152:8083/connectors/source_mysql_test1/resume`
返回：1

#### 重启任务

POST `http://192.168.58.152:8083/connectors/source_mysql_test1/tasks/0/restart`
返回：1

#### 删除同步

DELETE `http://192.168.58.152:8083/connectors/source_mysql_test1`

#### 查看同步状态

GET `http://192.168.58.152:8083/connectors/source_mysql_test1/status`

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


#### 查看同步配置

GET `http://192.168.58.152:8083/connectors/source_mysql_test1/config`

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


#### 查看同步信息

GET `http://192.168.58.152:8083/connectors/source_mysql_test1`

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


#### 获取同步主题

GET `/connectors/{name}/topics`

```json
{
    "source_mysql_test1": {
        "topics": [
            "fullfillment"
        ]
    }
}
```


#### 重置同步主题

PUT `/connectors/{name}/topics/reset`

#### 获取偏移量

GET `/connectors/{name}/offsets`

```json
{
    "error_code": 404,
    "message": "HTTP 404 Not Found"
}
```


## 工作计划

### 状态列表

计划于 8 月 6 日前完成。

- 实现前端界面（进程名称，状态，类型，系统，创建时间）
- 后端接口（1. 获取所有进程信息，并保存到数据库中； 2. 提供给前端接口服务）

### 添加同步

- 配置的存储、修改； 进程的停止、启动

### 更新配置

PUT `http://192.168.58.152:8083/connectors/source_mysql_test1/config`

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


### 当前信息展示

1. 版本
2. 安装目录
3. 数据目录
4. binlog相关配置

## Bug 修复计划 (2024.4.24)

1. Kafka 测试时，如果连不上，避免后台一直连接
2. 删除sink后，需要删除消费者组
3. 删除消费者组后，offset explore 中是空的了，但是前台重建后，依然能看到offset（有个active状态），不过这个问题不影响重建后的数据同步，数据同步会从最开始同步
4. 新建进程/删除进程后，列表没刷新

## 功能计划 (2024.4.24)

1. 增加topic的查询界面（分页，可以根据offset查询数据）
2. 进程界面，刷新时更新延迟
3. 报警界面，添加进程当前状态显示，以及消息汇总
4. 增加配置模板功能
5. 新增进程时，添加一个可以格式化json的按钮
6. 修改消费组的偏移量
7. 增加消费速度的显示（每秒钟多少条记录）

## 发现bug

- 当当前集群没有connector时，同步进程页面会报错
- delete dbz_connectors where name not in 报错

## 本地开发环境搭建

### 创建CentOS7虚拟机环境

在虚拟机上安装：
- MySQL 8
- Redis
- Confluent 7.5

### 配置yum源

1. 备份清除原有的 Yum 源
   ```bash
   cp -r /etc/yum.repos.d /etc/yum.repos.d.bak
   rm -f /etc/yum.repos.d/*
   ```


2. 下载新的 Yum 源配置
   ```bash
   curl -o /etc/yum.repos.d/CentOS-Base.repo http://mirrors.aliyun.com/repo/Centos-7.repo
   ```


3. 更新缓存
   ```bash
   yum clean all
   yum makecache
   ```


### 安装 Docker

1. 安装必要的依赖
   ```bash
   yum install -y yum-utils device-mapper-persistent-data lvm2
   ```


2. 添加 Docker 官方的 Yum 源
   ```bash
   yum-config-manager --add-repo https://download.docker.com/linux/centos/docker-ce.repo
   ```


3. 安装 Docker CE
   ```bash
   yum install -y docker-ce docker-ce-cli containerd.io
   ```


4. 启动 Docker 服务并设置开机自启
   ```bash
   sudo systemctl start docker
   sudo systemctl enable docker
   ```


5. 配置docker使用宿主机代理（科学上网）
   ```bash
   mkdir -p /etc/systemd/system/docker.service.d
   tee /etc/systemd/system/docker.service.d/http-proxy.conf <<-'EOF'
   [Service]
   Environment="HTTP_PROXY=http://<Windows主机IP>:<代理端口>"
   Environment="HTTPS_PROXY=http://<Windows主机IP>:<代理端口>"
   EOF
   ```


### 部署 MySQL

1. 拉取镜像
   ```bash
   docker pull mysql:8.0
   ```


2. 部署 MySQL 容器
   ```bash
   docker run -d \
   --name mysql8 \
   -e MYSQL_ROOT_PASSWORD=123456 \
   -e MYSQL_DATABASE=demo \
   -e MYSQL_USER=test \
   -e MYSQL_PASSWORD=123456 \
   -p 3306:3306 \
   -v /my/mysql/conf:/etc/mysql/conf.d \
   -v /my/mysql/data:/var/lib/mysql \
   mysql:8.0
   ```


3. 测试登录 MySQL
   ```bash
   docker exec -it mysql8 mysql -uroot -p
   ```


4. 允许 MySQL 远程访问
   ```sql
   ALTER USER 'root'@'%' IDENTIFIED WITH mysql_native_password BY '123456';
   FLUSH PRIVILEGES;
   ```


5. 停止运行的 MySQL 容器
   ```bash
   docker stop mysql8
   ```


### 部署 Redis

1. 拉取 Redis 镜像
   ```bash
   docker pull redis:6.0
   ```


2. 启动 Redis 容器
   ```bash
   docker run -d \
   --name redis-server \
   -p 6379:6379 \
   -v /my/redis/data:/data \
   redis:6.0 \
   redis-server --requirepass 123456 --appendonly yes
   ```


3. 验证 Redis 服务
   ```bash
   docker exec -it redis-server redis-cli
   ```


---


### 部署 Confluent
1. 下载 Confluent Platform 7.5.0 的安装包
   ```bash
   wget https://packages.confluent.io/archive/7.5/confluent-community-7.5.0.tar.gz
   ```
2. 解压安装包
   ```bash
   tar -zxvf confluent-community-7.5.0.tar.gz
   ```
3. 进入解压后的目录
   ```bash
    cd confluent-7.5.0
    ```
4. 启动 Zookeeper
   ```bash
   ./bin/zookeeper-server-start ./etc/kafka/zookeeper.properties
   ```
5. 启动 Kafka
   ```bash
    ./bin/kafka-server-start ./etc/kafka/server.properties
    ```
6. 启动 Kafka Connect
   ```bash
    ./bin/connect-distributed ./etc/kafka/connect-distributed.properties
    ```
   
## 2026.1.16

潍坊人民短信告警

oracle 中间库里添加了表 GGATE.OGG_BUSINESS_MAPPING

```sql
-- 1. 创建表结构
CREATE TABLE GGATE."OGG_BUSINESS_MAPPING" (
  "GROUP_NAME" VARCHAR2(50) NOT NULL,
  "BIZ_DESC" VARCHAR2(100) NOT NULL,
  CONSTRAINT "PK_OGG_BUSINESS_MAPPING" PRIMARY KEY ("GROUP_NAME")
);

-- 2. 添加表注释
COMMENT ON TABLE GGATE."OGG_BUSINESS_MAPPING" IS 'OGG进程与业务系统映射关系表';

-- 3. 添加字段注释
COMMENT ON COLUMN GGATE."OGG_BUSINESS_MAPPING"."GROUP_NAME" IS 'OGG进程名 (如: REPRA)';
COMMENT ON COLUMN GGATE."OGG_BUSINESS_MAPPING"."BIZ_DESC" IS '业务名称 (如: 病案系统)';
```

元数据表  ogg_sync_process 添加了字段 biz_desc

```sql
alter table ogg_sync_process add column `biz_desc` varchar(100) CHARACTER 
SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '业务名称';
```

短信格式做了调整

```

```