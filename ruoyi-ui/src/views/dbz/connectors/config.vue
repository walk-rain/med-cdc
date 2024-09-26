<template>
  <div class="app-container">
<!--    <h4 class="form-header h4">详细信息</h4>-->
    <div style='position: relative;'>
      <el-tabs v-model="activeName" @tab-click="handleClick">

        <el-tab-pane label="概览" name="first">
          <div style="margin-top: 25px">
            <el-row :gutter="50">
              <el-col :span="4">
                <div>
                  <el-statistic title="全部">
                    <template slot="formatter">
                        <span style="font-size: 35px; border: #1e1e1e">{{taskStatistics.totalNum}}</span>
                    </template>
                  </el-statistic>
                </div>
              </el-col>
              <el-col :span="4">
                <div>
                  <el-statistic title="运行">
                    <template slot="formatter">
                      <span style="font-size: 35px; color: green">{{taskStatistics.runningNum}}</span>
                    </template>
                  </el-statistic>
                </div>
              </el-col>
              <el-col :span="4">
                <div>
                  <el-statistic title="失败">
                    <template slot="formatter">
                      <span style="font-size: 35px; color: red">{{taskStatistics.failedNum}}</span>
                    </template>
                  </el-statistic>
                </div>
              </el-col>
              <el-col :span="4">
                <div>
                  <el-statistic title="暂停">
                    <template slot="formatter">
                      <span style="font-size: 35px; color: gray">{{taskStatistics.pausedNum}}</span>
                    </template>
                  </el-statistic>
                </div>
              </el-col>
              <el-col v-if="maxLastCommit" :span="4">
                <div>
                  <el-statistic title="最后提交时间">
                    <template slot="formatter">
                      <span style="font-size: 25px; color: dodgerblue">{{formatTimestamp(maxLastCommit)}}</span>
                    </template>
                  </el-statistic>
                </div>
              </el-col>
              <el-col v-if="maxLastCommit" :span="4">
                <div>
                  <el-statistic title="延迟">
                    <template slot="formatter">
                      <span style="font-size: 25px; color: dodgerblue">{{calculateDelay(maxLastCommit, new Date().getTime())}}</span>
                    </template>
                  </el-statistic>
                </div>
              </el-col>

            </el-row>
          </div>

          <br/>

          <el-descriptions title="" direction="vertical" :column="4" border>
            <el-descriptions-item label="名称">{{connector.name}}</el-descriptions-item>
            <el-descriptions-item label="状态">
              <el-tag size="small">{{connector.state}}</el-tag>
            </el-descriptions-item>
            <el-descriptions-item label="worker">{{connector.workerId}}</el-descriptions-item>
            <el-descriptions-item label="类型">
              <el-tag size="small">{{connector.type}}</el-tag>
            </el-descriptions-item>
            <el-descriptions-item label="模式历史主题" v-if="connector.type === 'source'">
              <template>
                <i v-if="kafkaMeta.schemaHistoryTopic" class="el-icon-search blue-icon" @click="checkTopicRecords(clusterId, kafkaMeta.schemaHistoryTopic)"></i>
                <span>{{kafkaMeta.schemaHistoryTopic}}</span>
              </template>
            </el-descriptions-item>
            <el-descriptions-item label="模式变更主题" v-if="connector.type === 'source'">
              <template>
                <i v-if="kafkaMeta.schemaChangeTopic" class="el-icon-search blue-icon" @click="checkTopicRecords(clusterId, kafkaMeta.schemaChangeTopic)"></i>
                <span>{{kafkaMeta.schemaChangeTopic}}</span>
              </template>
            </el-descriptions-item>
            <el-descriptions-item label="数据主题" v-if="connector.type === 'source'">
              <template>
                <i v-if="kafkaMeta.dataTopicRegex" class="el-icon-search blue-icon" @click="checkTopicRecords(clusterId, kafkaMeta.dataTopicRegex)"></i>
                <span>{{kafkaMeta.dataTopicRegex}}</span>
              </template>
            </el-descriptions-item>
            <el-descriptions-item label="消费主题" v-if="connector.type === 'sink'">
              <template>
                <i v-if="kafkaMeta.consumeTopic" class="el-icon-search blue-icon" @click="checkTopicRecords(clusterId, kafkaMeta.consumeTopic)"></i>
                <span>{{kafkaMeta.consumeTopic}}</span>
              </template>
            </el-descriptions-item>
            <el-descriptions-item label="操作">
              <el-button v-if="connector.type === 'sink'"
                size="mini"
                type="text"
                icon="el-icon-refresh"
                @click="resetConsumerOffsets()"
                v-hasPermi="['dbz:config:edit']"
              >重置偏移量</el-button>
              <el-button v-if="connector.type === 'sink'"
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="showConsumerOffsetDialog()"
                v-hasPermi="['dbz:config:edit']"
              >修改偏移量</el-button>
              <el-button v-if="connector.type === 'source'"
                         size="mini"
                         type="text"
                 icon="el-icon-refresh"
                         @click="resetSourceOffset()"
                 v-hasPermi="['dbz:config:edit']"
              >清空偏移量</el-button>
            </el-descriptions-item>

            <el-descriptions-item label="偏移量" span=2 v-if="connector.type === 'source'">{{kafkaMeta.connectOffset}}</el-descriptions-item>
          </el-descriptions>

          <el-table v-loading="loading" :data="taskList" style="margin-top: 25px">
            <el-table-column type="expand">
              <template #default="props">
                <!--<div>
                  <p>报错堆栈: {{ props.row.trace }}</p>
                </div>-->
                <code class="hljs" v-html="highlightedCode(props.row.trace, 'java')"></code>
              </template>
            </el-table-column>
            <el-table-column label="ID" align="center" prop="id" />
            <el-table-column label="状态" align="center" prop="state" />
            <el-table-column label="任务ID" align="center" prop="workerId" />
            <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
              <template slot-scope="scope">
                <el-button
                  size="mini"
                  type="text"
                  icon="el-icon-refresh"
                  @click="handleRestartWork(scope.row)"
                  v-hasPermi="['dbz:config:edit']"
                >重启</el-button>
                <el-button
                  size="mini"
                  type="text"
                  icon="el-icon-document"
                  @click="handleOpenLogFile(scope.row)"
                  v-hasPermi="['dbz:config:list']"
                >日志</el-button>
              </template>
            </el-table-column>
          </el-table>

          <el-table v-if="connector.type === 'source'" v-loading="recordsLoading" :data="lastTopicRecords" style="margin-top: 25px"
                    :default-sort="{prop: 'partition', order: 'ascending'}">
            <el-table-column label="Topic" align="center" prop="topic" sortable />
            <el-table-column label="Partition" align="center" prop="partition" sortable />
            <el-table-column label="Offset" align="center" prop="offset" sortable />
            <el-table-column label="Key" align="center" prop="key" :show-overflow-tooltip="true">
              <template slot-scope="scope">
                <el-button v-if="scope.row.key" size="mini" type="text"
                           icon="el-icon-search" @click="showValueDialog(scope.row.key)" />
                <span>{{ scope.row.key }}</span>
              </template>
            </el-table-column>
            <el-table-column label="Value" align="center" prop="value" :show-overflow-tooltip="true">
              <template slot-scope="scope">
                <el-button v-if="scope.row.value" size="mini" type="text"
                           icon="el-icon-search" @click="showValueDialog(scope.row.value)" />
                <span>{{ scope.row.value.length > 2000 ? scope.row.value.substr(0,2000) + '...' : scope.row.value }}</span>
              </template>
            </el-table-column>
            <el-table-column label="Timestamp" align="center" prop="timestamp" sortable >
              <template slot-scope="scope">
                <span>{{ formatTimestamp(scope.row.timestamp) }}</span>
              </template>
            </el-table-column>
          </el-table>

          <el-table v-if="connector.type === 'sink'" v-loading="offsetsLoading" :data="consumerOffsets" style="margin-top: 25px"
                    :default-sort="{prop: 'partition', order: 'ascending'}">
            <el-table-column label="Topic" align="center" prop="topic" sortable />
            <el-table-column label="Partition" align="center" prop="partition" sortable />
            <el-table-column label="Start" align="center" prop="start" sortable />
            <el-table-column label="End" align="center" prop="end" sortable />
            <el-table-column label="Offset" align="center" prop="offset" sortable />
            <el-table-column label="Lag" align="center" prop="lag" sortable />
            <el-table-column label="Last Commit" align="center" prop="lastCommit" sortable >
              <template slot-scope="scope">
                <span>{{ formatTimestamp(scope.row.lastCommit) }}</span>
              </template>
            </el-table-column>
          </el-table>

          <el-dialog
            title="Value Details"
            :visible.sync="dialogVisible"
            width="40%"
            :close-on-click-modal="false"
          >
            <pre><code class="json" v-html="dialogContent"></code></pre>
          </el-dialog>

          <el-dialog :visible.sync="consumerOffsetDialogVisible" title="修改偏移量">
            <el-table :data="sinkOffsets" v-loading="sinkOffsetsLoading"
                      style="width: 100%" stripe max-height="500px"
                      :default-sort="{prop: 'partition', order: 'ascending'}">
              <el-table-column prop="topic" label="主题" sortable></el-table-column>
              <el-table-column prop="partition" label="分区" sortable></el-table-column>
              <el-table-column prop="offset" label="偏移量" sortable>
                <template slot-scope="scope">
                  <el-input-number v-model="scope.row.offset" controls-position="right" :min="0" />
                </template>
              </el-table-column>
            </el-table>
            <span slot="footer" class="dialog-footer">
              <el-button @click="consumerOffsetDialogVisible = false">取消</el-button>
              <el-button type="primary" @click="submitConsumerOffsets">提交</el-button>
            </span>
          </el-dialog>

        </el-tab-pane>

        <el-tab-pane label="配置" name="second">

          <el-steps :active="step" space="100px" simple>
            <el-step title="编辑配置"></el-step>
            <el-step title="测试&确认"></el-step>
<!--            <el-step title="Edit connection"></el-step>-->
<!--            <el-step title="Test and verify"></el-step>-->
          </el-steps>

          <el-form ref="form" label-position="right" :model="form" size="small" label-width="300px" style="margin-top: 25px">
            <div v-show="step == 0">
              <el-form-item v-for="(value, key) in form.properties"
                            :key="key" :label="key">
                <el-row :gutter="10">
                  <el-col :span="12">
                    <el-input v-model="form.properties[key]" />
                  </el-col>
                  <el-col :span="4">
                    <el-button
                      size="mini"
                      type="text"
                      icon="el-icon-delete"
                      @click="handleDeleteProperty(key)"
                    >删除</el-button>
                  </el-col>
                </el-row>
              </el-form-item>

              <el-form-item>
                <el-row>
                  <el-col :span="2">
                    <el-button @click="addDomain">新增属性</el-button>
                  </el-col>
                  <el-col :span="10">
                    <el-input v-model="newPropertyName" placeholder="请输入要新增的属性名" />
                  </el-col>
                </el-row>
              </el-form-item>
            </div>

            <div v-show="step == 1">
<!--              <code class="hljs" v-html="highlightedCode(configJson, 'json')"></code>-->
              <el-input
                v-model="form.json"
                :autosize="{ minRows: 2, maxRows: 50 }"
                type="textarea"
                placeholder="Please input"
              />
            </div>
          </el-form>

          <el-button v-if="step >= 1" type="primary" @click="submitForm">应用</el-button>
          <el-button v-else style="margin-top: 12px;" @click="next">下一步</el-button>
          <el-button v-if="step >= 1" style="margin-top: 12px;" @click="prev">上一步</el-button>
          <el-button @click="cancel">取消</el-button>

        </el-tab-pane>

      </el-tabs>

      <el-button size='mini' :icon="isRefresh ? 'el-icon-refresh' : 'el-icon-loading'" round type="primary"
                 style="position: absolute; right: 220px; top: 5px;" @click="isRefresh && refreshData()"
                 :disabled="!isRefresh">
      </el-button>
<!--      <el-button v-if="isRefresh" icon="el-icon-refresh" round type="primary"-->
<!--                 style='position: absolute;right:220px;top:1px;'-->
<!--                 @click="refreshData()"></el-button>-->
<!--      <el-button v-if="!isRefresh" icon="el-icon-loading" round type="primary"-->
<!--                 style='position: absolute;right:220px;top:1px;'></el-button>-->
<!--      <el-button size="mini" style='position: absolute;right:220px;top:5px;'-->
<!--                 @click="refreshData()">刷新</el-button>-->
      <el-button v-if="connector.state === 'RUNNING'" size='mini' style='position: absolute;right:150px;top:5px;'
                 @click="handleStop(connectorId)">停止</el-button>
      <el-button v-else size='mini' style='position: absolute;right:150px;top:5px;'
                 @click="handleStart(connectorId)">启动</el-button>
      <el-button size='mini' style='position: absolute;right:80px;top:5px;' :disabled="connector.state !== 'RUNNING'"
                 @click="handleRestart(connectorId)">重启</el-button>
      <el-button size='mini' style='position: absolute;right:10px;top:5px;' type="danger"
                 @click="handleDelete(connectorId)">删除</el-button>
    </div>

    <el-dialog
      title="日志"
      :visible.sync="logVisible"
      width="60%"
      :close-on-click-modal="false"
      @close="handleLogfileClose"
    >
      <div style="display: flex; justify-content: space-between; align-items: center;">
        <el-switch
          v-model="isRefreshing"
          @change="toggleRefresh"
          active-text="开始刷新"
          inactive-text="停止刷新"
        ></el-switch>
      </div>
      <pre id="log-content"
           style="white-space: pre-wrap; max-height: 500px; overflow-y: auto;"></pre>
    </el-dialog>
  </div>
</template>

<script>
import {
  deleteConfig,
  getConsumerOffsets,
  getInfo,
  getLastConnectOffset,
  getLastTopicRecords,
  getStatus,
  restart,
  restartWorker,
  start,
  stop,
  update, resetConsumerOffsets, getSinkOffsets, alterSinkOffsets, resetSourceOffset
} from "@/api/dbz/config";
import { getVariableByName } from "@/api/dbz/variable";
import { updateConnectors } from "@/api/dbz/connectors";
import { getPluginByUnique } from "@/api/dbz/plugin"
import hljs from "highlight.js/lib/highlight";
import "highlight.js/styles/github-gist.css";

hljs.registerLanguage("java", require("highlight.js/lib/languages/java"));
hljs.registerLanguage("json", require("highlight.js/lib/languages/json"));
hljs.registerLanguage('prolog', require('highlight.js/lib/languages/prolog'));
hljs.registerLanguage('verilog', require('highlight.js/lib/languages/verilog'));

  export default {
      name: "Config",
      data() {
          return {
              clusterId: null,
              connectorId: null,
              loading: true,
              connector: {
                name: null,
                state: null,
                type: null,
                workerId: null,
              },
            kafkaMeta: {
              connectOffset: null,
              schemaHistoryTopic: null,
              dataTopicRegex: null,
              schemaChangeTopic: null,
              consumeTopic: null,
              serverName: null,
              connectKey: null,
            },
              taskList: [],
              taskStatistics: {
                  totalNum: 0,
                  runningNum: 0,
                  failedNum: 0,
                  pausedNum: 0
              },
              activeName: "first",
              configMap: {},
              configType: "",
              configJson: "",
              form: {
                properties: {},
                json: ""
              },
              step: 0,
              newPropertyName: "",
            lastTopicRecords: [],
            recordsLoading: true,
            dialogVisible: false,
            dialogContent: '',
            consumerOffsets: [],
            offsetsLoading: true,
            isRefresh: true,
            maxLastCommit: null,
            consumerOffsetDialogVisible: false,
            sinkOffsets: [],
            sinkOffsetsLoading: true,
            logVisible: false,
            logContent: '',
            url: "ws://127.0.0.1:8080/websocket/logfile",
            message: "",
            ws: null,
            isRefreshing: true,
            taskRow: null,
          };
      },
    created() {
      // 从路由参数中获取 clusterId 和 connectorId
      this.clusterId = this.$route.params.clusterId;
      this.connectorId = this.$route.params.connectorId;

      // 如果 clusterId 或 connectorId 未定义，则尝试从 input 参数中获取
      if (!this.clusterId || !this.connectorId) {
        const inputParam = this.$route.params.input;
        if (inputParam) {
          const [clusterId, connectorId] = inputParam.split("@");
          if (clusterId && connectorId) {
            this.clusterId = clusterId;
            this.connectorId = connectorId;
          } else {
            console.error('从 input 参数中获取的 clusterId 或 connectorId 无效');
          }
        } else {
          console.error('未提供有效的 input 参数');
        }
      }

      // 获取数据
      if (this.clusterId && this.connectorId) {
        this.getList();
        this.getConnectorConfig();
      } else {
        console.error('无法获取有效的 clusterId 或 connectorId，无法继续加载数据');
      }
    },
    methods: {
        getList() {
          if (this.connectorId) {
            getStatus(this.connectorId).then((response) => {
              if (response.data) {
                this.connector = response.data.connector
                this.taskStatistics.totalNum = response.data.totalNum
                this.taskStatistics.runningNum = response.data.runningNum
                this.taskStatistics.failedNum = response.data.failedNum
                this.taskStatistics.pausedNum = response.data.pausedNum
                this.taskList = response.data.tasks
              }
              this.loading = false;
            });
          }
        },
        handleClick(tab, event) {
          // console.log(tab, event);
          // if (tab.name === 'second') {
          //
          // }
        },
        next() {
          this.form.json = JSON.stringify(this.form.properties, null, 4)
          if (this.step++ > 1) this.step = 0;
        },
        prev() {
          this.form.properties = JSON.parse(this.form.json);
          this.step--;
        },
        cancel() {
          this.activeName = "first"
          this.reSetConfig()
        },
        submitForm() {
          const connectorId = this.connectorId
          const configJson = this.form.json
          this.$modal.confirm('是否确认更新').then(function() {
            return update({id: connectorId, configJson: configJson});
          }).then((response) => {
            this.$modal.msgSuccess("更新成功");
            this.getList();
            this.getConnectorConfig();
            this.activeName = "first"
          }).catch(() => {});
        },
        addDomain() {
          if (typeof this.newPropertyName  == 'string' && this.newPropertyName.length > 0) {
            // this.form.properties[this.newPropertyName] = ""
            this.$set(this.form.properties, this.newPropertyName, "")
            this.$forceUpdate()
          }
        },
        handleRestartWork(row) {
          const connectorId = this.connectorId
          this.$modal.confirm('是否确认重启任务' + row.id).then(function() {
            return restartWorker({ id: connectorId, taskId: row.id});
          }).then((response) => {
            this.getList();
            this.$modal.msgSuccess("重启成功");
          }).catch(() => {});
        },
        /** 高亮显示 */
        highlightedCode(code, language) {
          const result = hljs.highlight(language, code || "", true);
          return result.value || '&nbsp;';
        },
        handleDeleteProperty(key) {
          delete this.form.properties[key]
          this.$forceUpdate()
        },
        getConnectorConfig() {
          this.isRefresh = false;
          if (this.connectorId) {
            getInfo(this.connectorId).then((response) => {
              if (response.data) {
                const keyName = "configMap"
                this.configMap = this.sortMapByKey(response.data[keyName])
                this.configJson = JSON.stringify(JSON.parse(response.data.content).config, null, 4)
                this.form.properties = this.configMap
                this.form.json = this.configJson
                // this.configMap = new Map(Object.entries(response.data[keyName]))
                this.configType = response.data.type
                // this.configJson = response.data.content
                // for (const key in this.configMap) {
                //   console.log(key)
                //   console.log(this.configMap[key])
                // }
                if (this.configType === 'source') {
                  if (this.clusterId && this.form.properties['connector.class'] && this.configType) {
                    getPluginByUnique({
                      clusterId: this.clusterId,
                      className: this.form.properties['connector.class'],
                      type: this.configType}).then(res => {
                        if (res.data) {
                          const version = res.data.version;
                          console.log(version)
                          if (this.compareVersions(version, '2.3') > 0) {
                            this.kafkaMeta.schemaHistoryTopic = this.form.properties['schema.history.internal.kafka.topic'];
                            this.kafkaMeta.serverName = this.form.properties['topic.prefix'];
                          } else {
                            this.kafkaMeta.schemaHistoryTopic = this.form.properties['database.history.kafka.topic'];
                            this.kafkaMeta.serverName = this.form.properties['database.server.name'];
                          }
                          if ((this.compareVersions(version, '2.3') > 0) && (/sqlserver/i.test(this.form.properties['connector.class']))) {
                            this.kafkaMeta.connectKey = '["' + this.form.properties['name'] + '",{"server":"' + this.kafkaMeta.serverName + '","database":"' + this.form.properties['database.names'] + '"}]';
                          } else {
                            this.kafkaMeta.connectKey = '["' + this.form.properties['name'] + '",{"server":"' + this.kafkaMeta.serverName + '"}]';
                          }
                          this.kafkaMeta.schemaChangeTopic = this.kafkaMeta.serverName;
                          if (this.form.properties['transforms.Reroute.topic.replacement']) {
                            this.kafkaMeta.dataTopicRegex = this.form.properties['transforms.Reroute.topic.replacement'];
                          } else {
                            if (this.form.properties['table.include.list']) {
                              const tableArray = this.form.properties['table.include.list'].split(',');
                              const subExpressions = tableArray.map(table => {
                                const [dbName, tableName] = table.split('.');
                                return `${dbName}\\.${tableName}`;
                              });
                              this.kafkaMeta.dataTopicRegex = this.kafkaMeta.serverName + `\\.((` + subExpressions.join(')|(') + `))`
                            } else if (this.form.properties['database.include.list']) {
                              const tableArray = this.form.properties['database.include.list'].split(',');
                              this.kafkaMeta.dataTopicRegex = this.kafkaMeta.serverName + `\\.(` + tableArray.join('|') + `)\\.\\w+`
                            }
                          }
                        }

                      this.lastConnectOffset();
                      this.readLastTopicRecords();
                    });
                  }
                } else if (this.configType === 'sink') {
                  this.kafkaMeta.consumeTopic = this.form.properties['topics']
                  this.readConsumerOffsets();
                }
              }
              this.isRefresh = true;

              if (this.connectorId) {
                if (this.configType === 'source') {
                  updateConnectors({
                    id: this.connectorId,
                    key: this.kafkaMeta.connectKey,
                    config: this.form.json,
                    topic: this.kafkaMeta.dataTopicRegex,
                    schemaHistoryTopic: this.kafkaMeta.schemaHistoryTopic,
                    schemaChangeTopic: this.kafkaMeta.schemaChangeTopic
                  });
                } else if (this.configType === 'sink') {
                  updateConnectors({
                    id: this.connectorId,
                    config: this.form.json,
                    topic: this.kafkaMeta.consumeTopic
                  });
                }
              }
            });
          }
        },
        lastConnectOffset() {
          if (this.clusterId) {
            getVariableByName({ clusterId: this.clusterId, varName: 'connect_offsets_cache' })
              .then(response => {
                if (response.data) {
                  const isAvailable = response.data.variableValue === 'yes';
                  if (isAvailable) {
                    if (this.kafkaMeta.connectKey) {
                      const clusterId = this.clusterId;
                      const key = this.kafkaMeta.connectKey;
                      getLastConnectOffset({ id: clusterId, key: key })
                        .then((response) => {
                          if (response.msg) {
                            this.kafkaMeta.connectOffset = response.msg;
                          } else {
                            this.$modal.msgError("未能获取连接偏移量信息");
                          }
                        })
                        .catch(error => {
                          this.$modal.msgError("获取连接偏移量时发生错误，请稍后重试");
                        });
                    } else {
                      this.$modal.msgError("未获取到connect-offsets的Key");
                    }
                  } else {
                    this.$modal.msgError("缓存数据不可用，请重建");
                  }
                } else {
                  this.$modal.msgError("未能获取缓存数据");
                }
              })
              .catch(error => {
                console.error("获取缓存数据时发生错误:", error);
                this.$modal.msgError("获取缓存数据时发生错误，请稍后重试");
              });
          } else {
            this.$modal.msgError("未找到集群");
          }
        },
      readLastTopicRecords() {
        this.recordsLoading = true;
        if (this.kafkaMeta.dataTopicRegex) {
          const clusterId = this.clusterId
          getLastTopicRecords({id: clusterId, regex: this.kafkaMeta.dataTopicRegex}).then((response) => {
            if (response.data) {
              this.lastTopicRecords = response.data
              const maxLastCommit = this.lastTopicRecords.reduce((max, record) => {
                // 将每个 record 的 timestamp 与当前最大值比较，更新最大值
                return Math.max(max, record.timestamp);
              }, -Infinity); // 初始值设为负无穷大
              console.log('最大的 lastCommit 值为:', maxLastCommit);
              if (maxLastCommit > 0) {
                this.maxLastCommit = maxLastCommit;
              }
            }
            this.recordsLoading = false;
          });
        } else {
          this.recordsLoading = false;
        }
      },
      readConsumerOffsets() {
        if (!this.clusterId) {
          this.$modal.msgError("未找到集群");
          return;
        }

        getVariableByName({ clusterId: this.clusterId, varName: 'connect_offsets_cache' })
          .then(response => {
            if (!response.data || response.data.variableValue !== 'yes') {
              this.$modal.msgError("缓存数据不可用");
              return;
            }

            const connectorName = this.form.properties['name'];
            if (!connectorName) {
              this.$modal.msgError("未指定连接器名称");
              return;
            }

            const clusterId = this.clusterId;
            const topic = this.kafkaMeta.consumeTopic
            getConsumerOffsets({ id: clusterId, connectorName: connectorName, topic: topic })
              .then((response) => {
                if (response.data) {
                  this.consumerOffsets = response.data;
                  const maxLastCommit = this.consumerOffsets.reduce((max, offset) => {
                    return Math.max(max, offset.lastCommit);
                  }, -Infinity);
                  // console.log('最大的 lastCommit 值为:', maxLastCommit);
                  if (maxLastCommit > 0) {
                    this.maxLastCommit = maxLastCommit;
                  }
                }
                this.offsetsLoading = false;
              })
              .catch(error => {
                console.error("获取消费者偏移量时发生错误:", error);
                this.$modal.msgError("获取消费者偏移量时发生错误，请稍后重试");
                this.offsetsLoading = false;
              });
          })
          .catch(error => {
            console.error("获取缓存数据时发生错误:", error);
            this.$modal.msgError("获取缓存数据时发生错误，请稍后重试");
            this.offsetsLoading = false;
          });
      },
        reSetConfig() {
          this.form.json = this.configJson
          this.form.properties = JSON.parse(this.form.json)
        },
        handleStop(id) {
          this.$modal.confirm('是否确认停止').then(function() {
            return stop(id);
          }).then((response) => {
            this.getList();
            this.$modal.msgSuccess("停止成功");
          }).catch(() => {});
        },
        handleStart(id) {
          this.$modal.confirm('是否确认启动').then(function() {
            return start(id);
          }).then((response) => {
            this.getList();
            this.$modal.msgSuccess("启动成功");
          }).catch(() => {});
        },
        handleRestart(id) {
          this.$modal.confirm('是否确认重启').then(function() {
            return restart(id);
          }).then((response) => {
            this.getList();
            this.$modal.msgSuccess("重启成功");
          }).catch(() => {});
        },
        handleDelete(id) {
          this.$modal.confirm('是否确认删除').then(function() {
            return deleteConfig(id);
          }).then((response) => {
            console.log(response)
            if (response && response.data.good === true) {
              const clusterId = this.clusterId;
              const groupId = 'connect-' + this.connector.name;
              const topic = this.kafkaMeta.consumeTopic;
              if (this.connector.type === 'sink') {
                this.resetConsumerOffsets();
              }
              this.$modal.msgSuccess("删除成功");
              this.$store.dispatch("tagsView/delView", this.$route);
              this.$router.push("/dbz/cluster-check/connectors/" + this.clusterId);
            } else {
              this.$modal.msgError("删除失败", response.data.msg);
            }
          }).catch(() => {});
        },
      resetConsumerOffsets() {
        if (this.connector.state === 'RUNNING') {
          this.$modal.msgError("请先停止任务后再试");
        } else {
          const clusterId = this.clusterId;
          const groupId = 'connect-' + this.connector.name;
          const topic = this.kafkaMeta.consumeTopic;
          this.$modal.confirm('是否重置偏移量').then(function (){
            return resetConsumerOffsets({
              clusterId: clusterId,
              groupId: groupId,
              topic: topic
            });
          }).then(response => {
            if (response && response.data) {
              this.$modal.msgSuccess("成功重置偏移量");
            } else {
              this.$modal.msgError("重置偏移量失败", response.msg);
            }
          })
        }
      },
      refreshData() {
          this.isRefresh = false;
        // 在这个方法中重新加载数据
        this.loading = true;
        this.recordsLoading = true;
        this.offsetsLoading = true;
        this.getList();
        this.getConnectorConfig();
      },
      formatJSON(jsonString) {
        try {
          const jsonObj = JSON.parse(jsonString);
          return JSON.stringify(jsonObj, null, 2); // 使用null和2进行缩进，以增加可读性
        } catch (error) {
          console.error('JSON解析错误:', error);
          return jsonString; // 如果无法解析为JSON，则返回原始字符串
        }
      },
      formatTimestamp(timestamp) {
        // Add your logic to format timestamp to a readable string here
        return new Date(timestamp).toLocaleString(); // Example: format as local date/time string
      },
      showValueDialog(value) {
        this.dialogVisible = true; // 设置对话框可见
        this.dialogContent = hljs.highlight('json', this.formatJSON(value)).value; // 将内容传递给对话框
      },
      calculateDelay(startTime, endTime) {
        // 计算时间差（单位：毫秒）
        const timeDiff = Math.abs(endTime - startTime);

        // 计算各个时间单位的值
        const hours = Math.floor(timeDiff / (1000 * 60 * 60));
        const minutes = Math.floor((timeDiff % (1000 * 60 * 60)) / (1000 * 60));
        const seconds = Math.floor((timeDiff % (1000 * 60)) / 1000);

        // 格式化输出
        const formattedHours = this.padZero(hours);
        const formattedMinutes = this.padZero(minutes);
        const formattedSeconds = this.padZero(seconds);

        return `${formattedHours}:${formattedMinutes}:${formattedSeconds}`;
      },
      // 辅助函数：补零
      padZero(num) {
        return num < 10 ? `0${num}` : num;
      },
      sortMapByKey(obj) {
        // 将对象转换为数组
        const entries = Object.entries(obj);

        // 根据键进行排序
        entries.sort((a, b) => a[0].localeCompare(b[0]));

        // 重建对象
        return Object.fromEntries(entries);
      },
      showConsumerOffsetDialog() {
        this.sinkOffsetsLoading = true;
        // Here you should fetch Kafka connector consumer offsets and set them to this.offsets
        // For demonstration purpose, I'm assuming you already have the offsets data
        this.consumerOffsetDialogVisible = true;
        const clusterId = this.clusterId;
        const connector = this.connector.name
        getSinkOffsets({ id: clusterId, connector: connector})
          .then((response) => {
            if (response.data) {
              this.sinkOffsets = response.data;
            }
            this.sinkOffsetsLoading = false;
          })
          .catch(error => {
            console.error("获取偏移量时发生错误:", error);
            this.$modal.msgError("获取偏移量时发生错误，请稍后重试");
          });
      },
      submitConsumerOffsets() {
        // Handle submission of offsets here
        // You can access modified offsets from this.offsets and perform necessary actions
        // After handling, you can close the dialog

        if (this.connector.state === 'RUNNING') {
          this.$modal.msgError("请先停止任务后再试");
        } else {
          const clusterId = this.clusterId;
          const connector = this.connector.name
          alterSinkOffsets({ id: clusterId, connector: connector}, this.sinkOffsets)
            .then((response) => {
              console.log(response)
              if (response.data) {
                this.$modal.msgSuccess("成功修改偏移量");
              } else {
                this.$modal.msgError("修改偏移量失败", response.msg);
              }
            })
            .catch(error => {
              console.error("修改偏移量时发生错误:", error);
              this.$modal.msgError("修改偏移量时发生错误，请稍后重试");
            });
          this.consumerOffsetDialogVisible = false;
        }
      },
      resetSourceOffset() {
        if (this.connector.state === 'RUNNING') {
          this.$modal.msgError("请先停止任务后再试");
        } else if (this.kafkaMeta.connectKey) {
          const clusterId = this.clusterId;
          const key = this.kafkaMeta.connectKey;
          this.$modal.confirm('是否清空偏移量').then(function (){
            return resetSourceOffset({ id: clusterId, key: key});
          }).then(response => {
            if (response && response.data) {
              this.$modal.msgSuccess("成功清空偏移量");
            } else {
              this.$modal.msgError("清空偏移量失败");
            }
          })
        } else {
          this.$modal.msgError("获取 key 失败");
        }
      },
      compareVersions(version1, version2) {
        const parts1 = version1.split('.').map(Number);
        const parts2 = version2.split('.').map(Number);

        for (let i = 0; i < Math.max(parts1.length, parts2.length); i++) {
          const part1 = parts1[i] || 0;
          const part2 = parts2[i] || 0;

          if (part1 < part2) {
            return -1;
          } else if (part1 > part2) {
            return 1;
          }
        }

        return 0;
      },
      checkTopicRecords(clusterId, topicName) {
        if (clusterId && topicName) {
          const input = clusterId + '@' + topicName
          this.$router.push({
            path: "/dbz/cache-check/connect",
            name: 'TopicRecords',
            params: {
              input: input,
              clusterId: clusterId,
              topicName: topicName
            }
          });
        }
      },
      async handleOpenLogFile(row) {
        this.taskRow = row;
        this.logVisible = true;
        this.logContent = "";
        this.message = "start," + this.connector.name + ',' + row.id + ',' + row.workerId;
        await this.join();  // 等待 WebSocket 连接成功
        this.send();  // 连接成功后再发送消息
      },
      async handleLogfileClose() {
        this.message = "stop";
        await this.send();  // 等待消息发送完成
        this.exit();        // 消息发送完成后再关闭连接
      },
      join() {
        return new Promise((resolve, reject) => {
          const wsuri = this.url;
          this.ws = new WebSocket(wsuri);
          const self = this;

          this.ws.onopen = function (event) {
            self.logContent += "已经打开连接!" + "\n";
            resolve();  // WebSocket 连接成功，Promise resolve
          };

          this.ws.onmessage = function (event) {
            const newContent = document.createElement('code');
            newContent.className = 'prolog';
            newContent.textContent = event.data + "\n";

            // 使用 highlightAuto 自动高亮
            const highlighted = hljs.highlightAuto(newContent.textContent, ['prolog']);
            newContent.innerHTML = highlighted.value;

            const logElement = document.getElementById('log-content');
            if (logElement) {
              logElement.appendChild(newContent);

              const lines = logElement.querySelectorAll('code');
              if (lines.length > 100) {
                logElement.removeChild(lines[0]);
              }

              logElement.scrollTop = logElement.scrollHeight;
            }
            // self.logContent += event.data + "\n";
          };

          this.ws.onclose = function (event) {
            self.logContent += "已经关闭连接!" + "\n";
          };

          this.ws.onerror = function (error) {
            self.logContent += "WebSocket 连接出现错误!" + "\n";
            reject(error);  // WebSocket 连接失败，Promise reject
          };
        });
      },
      exit() {
        if (this.ws) {
          this.ws.close();
          this.ws = null;
        }
      },
      send() {
        if (this.ws) {
          this.ws.send(this.message);
        } else {
          alert("未连接到服务器");
        }
      },
      toggleRefresh(value) {
        if (value) {
          this.startRefreshing(); // 开始刷新
        } else {
          this.stopRefreshing(); // 停止刷新
        }
      },
      async startRefreshing() {
        // 开始刷新日志的逻辑，比如重新建立 WebSocket 连接等
        if (this.taskRow) {
          this.logContent = "";
          this.message = "start," + this.connector.name + ',' + this.taskRow.id + ',' + this.taskRow.workerId;
          await this.join();  // 等待 WebSocket 连接成功
          this.send();  // 连接成功后再发送消息
        }
      },
      stopRefreshing() {
        // 停止刷新日志的逻辑
        this.handleLogfileClose();
      },
    }
  }
</script>
<style lang="scss">
.like {
  cursor: pointer;
  font-size: 25px;
  display: inline-block;
}
.blue-icon {
  color: blue; /* 设置图标颜色为蓝色 */
  cursor: pointer; /* 将鼠标悬停样式设置为手型 */
}

.blue-icon:hover {
  color: darkblue; /* 鼠标悬停时改变图标颜色 */
}

.el-tooltip__popper {
  max-width: 800px;
}

pre {
  background: #f0f0f0;
  padding: 10px;
  overflow: auto;
  border-radius: 5px;
}
</style>
