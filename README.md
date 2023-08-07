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