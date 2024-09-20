<template>
  <div class="app-container">

    <div style="margin-top: 25px; margin-bottom: 25px">
      <el-row :gutter="50">
        <el-col :span="4">
          <div>
            <el-statistic title="全部">
              <template slot="formatter">
                <el-button
                  type="primary"
                  round="true"
                  plain="true"
                  @click="getListBySates('-')"
                  style="font-size: 40px; padding: 0; line-height: inherit;"
                >
                  {{connectorStatistics.totalNum}}
                </el-button>
              </template>
            </el-statistic>
          </div>
        </el-col>
        <el-col :span="4">
          <div>
            <el-statistic title="运行">
              <template slot="formatter">
                <el-button
                  type="success"
                  round="true"
                  plain="true"
                  @click="getListBySates('RUNNING')"
                  style="font-size: 40px; padding: 0; line-height: inherit;"
                >
                  {{connectorStatistics.runningNum}}
                </el-button>
              </template>
            </el-statistic>
          </div>

        </el-col>
        <el-col :span="4">
          <div >
            <el-statistic title="失败">
              <template slot="formatter">
                <el-button
                  type="danger"
                  round="true"
                  plain="true"
                  @click="getListBySates('FAILED')"
                  style="font-size: 40px; padding: 0; line-height: inherit;"
                >
                  {{connectorStatistics.failedNum}}
                </el-button>
              </template>
            </el-statistic>
          </div>
        </el-col>
        <el-col :span="4">
          <div >
            <el-statistic title="停止">
              <template slot="formatter">
                <el-button
                  type="info"
                  round="true"
                  plain="true"
                  @click="getListBySates('PAUSE,STOPPED')"
                  style="font-size: 40px; padding: 0; line-height: inherit;"
                >
                  {{connectorStatistics.stoppedNum}}
                </el-button>
              </template>
            </el-statistic>
          </div>
        </el-col>
        <el-col :span="4">
          <div>
            <el-statistic title="其他">
              <template slot="formatter">
                <el-button
                  type="warning"
                  round="true"
                  plain="true"
                  @click="getListBySates('DEGRADED')"
                  style="font-size: 40px; padding: 0; line-height: inherit;"
                >
                  {{connectorStatistics.otherNum}}
                </el-button>
              </template>
            </el-statistic>
          </div>
        </el-col>
      </el-row>
    </div>

    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="名称" prop="name">
        <el-input
          v-model="queryParams.name"
          placeholder="请输入名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="所属系统" prop="systemId">
        <el-select
          v-model="queryParams.systemId"
          placeholder="请选择所属系统"
          clearable
          style="width: 240px"
        >
          <el-option
            v-for="item in systemList"
            :key="item.id"
            :label="item.systemName"
            :value="item.id"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="运行状态" prop="state">
        <el-select
          v-model="queryParams.state"
          placeholder="请选择运行状态"
          clearable
          style="width: 240px"
        >
          <el-option
            v-for="item in stateList"
            :key="item.code"
            :label="item.code"
            :value="item.code"
          />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['dbz:connectors:add']"
        >新增</el-button>
      </el-col>
<!--      <el-col :span="1.5">-->
<!--        <el-button-->
<!--          type="success"-->
<!--          plain-->
<!--          icon="el-icon-edit"-->
<!--          size="mini"-->
<!--          :disabled="single"-->
<!--          @click="handleUpdate"-->
<!--          v-hasPermi="['dbz:connectors:edit']"-->
<!--        >修改</el-button>-->
<!--      </el-col>-->
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['dbz:connectors:export']"
        >导出</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-video-play"
          size="mini"
          :disabled="multiple"
          @click="handleStartTask"
          v-hasPermi="['dbz:connectors:edit']"
        >启动</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-video-pause"
          size="mini"
          :disabled="multiple"
          @click="handleStopTask"
          v-hasPermi="['dbz:connectors:export']"
        >停止</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-refresh-left"
          size="mini"
          :disabled="multiple"
          @click="handleRestartTask"
          v-hasPermi="['dbz:connectors:export']"
        >重启</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          :icon="isRefreshDelay ? 'el-icon-loading' : 'el-icon-magic-stick'"
          size="mini"
          :disabled="isRefreshDelay"
          @click="handleRefreshDelay"
          v-hasPermi="['dbz:connectors:query']"
        >刷新延迟</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="connectorsList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="id" align="center" prop="id" v-if="false"/>
      <el-table-column label="集群id" align="center" prop="clusterId" v-if="false"/>
      <el-table-column label="名称" align="center" prop="name" sortable />
      <el-table-column label="所属系统" align="center" prop="systemId" sortable >
        <template slot-scope="scope">
          {{ getSystemName(scope.row.systemId) }}
        </template>
      </el-table-column>
      <el-table-column label="运行状态" align="center" prop="state" sortable>
        <template slot-scope="scope">
          <el-tag size="small" :type="getTagType(scope.row.state)">{{scope.row.state}}</el-tag>
          <span v-if="scope.row.taskNum != null" class="task-num-circle">
            {{ scope.row.taskNum }}
          </span>
        </template>
      </el-table-column>
<!--      <el-table-column label="任务数" align="center" prop="taskNum" sortable >-->
<!--        <template slot-scope="scope">-->
<!--          <span v-if="scope.row.taskNum" class="task-num-circle">-->
<!--            {{ scope.row.taskNum }}-->
<!--          </span>-->
<!--        </template>-->
<!--      </el-table-column>-->
      <el-table-column label="同步类型" align="center" prop="type" sortable />
      <el-table-column label="配置" align="center" prop="config" :show-overflow-tooltip="true" >
        <template slot-scope="scope">
          <i v-if="scope.row.config" class="el-icon-search blue-icon" @click="showValueDialog(scope.row.config)"></i>
          <span>{{ scope.row.config }}</span>
        </template>
      </el-table-column>
      <el-table-column label="主题" align="center" prop="topic" sortable />
      <el-table-column label="延迟" align="center" prop="timestamp" sortable >
        <template slot-scope="scope">
          <span v-if="scope.row.timestamp" style="font-weight: bold; color: dodgerblue">
            {{ calculateDelay(scope.row.timestamp, new Date().getTime()) }}
          </span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-tooltip content="修改" placement="top">
            <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['dbz:connectors:edit']"
            ></el-button>
          </el-tooltip>
          <el-tooltip content="启动" placement="top">
            <el-button
              size="mini"
              type="text"
              icon="el-icon-video-play"
              :disabled="scope.row.state === 'RUNNING'"
              @click="handleStartTask(scope.row)"
              v-hasPermi="['dbz:connectors:edit']"
            ></el-button>
          </el-tooltip>
          <el-tooltip content="停止" placement="top">
            <el-button
              size="mini"
              type="text"
              icon="el-icon-video-pause"
              :disabled="scope.row.state !== 'RUNNING'"
              @click="handleStopTask(scope.row)"
              v-hasPermi="['dbz:connectors:edit']"
            ></el-button>
          </el-tooltip>
          <el-tooltip content="重启" placement="top">
            <el-button
              size="mini"
              type="text"
              icon="el-icon-refresh-left"
              :disabled="scope.row.state !== 'RUNNING'"
              @click="handleRestartTask(scope.row)"
              v-hasPermi="['dbz:connectors:edit']"
            ></el-button>
          </el-tooltip>
          <el-tooltip content="详细" placement="top">
            <el-button
              size="mini"
              type="text"
              icon="el-icon-circle-check"
              @click="handleCheck(scope.row)"
              v-hasPermi="['dbz:connectors:query']"
            ></el-button>
          </el-tooltip>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改同步进程对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="名称" prop="name">
          <el-input v-model="form.name" placeholder="请输入名称" />
        </el-form-item>
        <el-form-item label="所属系统" prop="systemId">
          <el-select
            v-model="form.systemId"
            placeholder="请选择所属系统"
            clearable
            style="width: 240px"
          >
            <el-option
              v-for="item in systemList"
              :key="item.id"
              :label="item.systemName"
              :value="item.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="运行状态" prop="state">
          <el-input v-model="form.state" placeholder="请输入运行状态" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <el-dialog
      title="Value Details"
      :visible.sync="dialogVisible"
      width="40%"
      :close-on-click-modal="false"
    >
      <pre><code class="json" v-html="dialogContent"></code></pre>
    </el-dialog>

    <el-dialog
      title="任务进度"
      :visible.sync="isProgressDialogVisible"
      :lock-scroll="true"
      width="30%">

      <!-- Progress title -->
      <span v-html="progressTitle"></span>
      <i v-if="!tasksFinished" class="el-icon-loading" style="margin-left: 10px;"></i>
      <!-- Progress bar -->
      <el-progress :percentage="progressPercentage" :status="progressStatus"></el-progress>

      <!-- Use preformatted text for the content -->
      <pre v-html="progressContent"></pre>

      <!-- Confirm button, only enabled when tasks are finished -->
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" :disabled="!tasksFinished" @click="handleProgressConfirm">
          确认
        </el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
    import { listConnectors, getConnectors, delConnectors, addConnectors,
      updateConnectors, listConnectorsByClusterId, getCountByClusterId,
      refreshDelay, listByStates } from "@/api/dbz/connectors";
    import { listPlugin } from "@/api/dbz/plugin";
    import { listAllSystem } from "@/api/dbz/mcsystem"
    import {restart, start, stop} from "@/api/dbz/config";

    import hljs from "highlight.js/lib/highlight";
    import "highlight.js/styles/github-gist.css";
    import {delUser} from "@/api/system/user";

    hljs.registerLanguage("json", require("highlight.js/lib/languages/json"));

    export default {
        name: "Connectors",
        data() {
            return {
              clusterId: "",
              // 遮罩层
              loading: true,
              // 系统列表
              systemList: [],
              // 选中数组
              ids: [],
              // 非单个禁用
              single: true,
              // 非多个禁用
              multiple: true,
              // 显示搜索条件
              showSearch: true,
              // 总条数
              total: 0,
              // 同步进程表格数据
              connectorsList: [],
              connectorsMap: {},
                connectorStatistics: {
                    totalNum: 0,
                    runningNum: 0,
                    failedNum: 0,
                    stoppedNum: 0,
                    otherNum: 0,
                },
                // 弹出层标题
                title: "",
                // 是否显示弹出层
                open: false,
                // 查询参数
                queryParams: {
                    pageNum: 1,
                    pageSize: 10,
                    clusterId: null,
                    name: null,
                    systemId: null,
                    state: null,
                    type: null,
                    deleted: false
                },
                // 表单参数
                form: {},
                // 表单校验
                rules: {
                },
              stateList: [{code: "RUNNING"},
                {code: "DEGRADED"},
                {code: "FAILED"},
                {code: "PAUSED"},
                {code: "STOPPED"}],
              dialogVisible: false,
              dialogContent: '',
              isRefreshDelay: false,
              isProgressDialogVisible: false,
              progressTitle: '',
              progressContent: '',
              progressPercentage: 0,
              progressStatus: 'active', // active or success
              tasksFinished: false, // Controls the enable/disable state of the confirm button
            };
        },
        created() {
          const clusterId = this.$route.params && this.$route.params.id;
          if (clusterId) {
            this.clusterId = clusterId;
            this.queryParams.clusterId = clusterId;
          }
          this.getSystems();
          this.getList();
        },
        methods: {
            getSystems() {
              listAllSystem().then(response => {
                this.systemList = response.data;
              });
            },
            /** 查询同步进程列表 */
            getList() {
                this.loading = true;
                listConnectors(this.queryParams).then(response => {
                  this.connectorsList = response.rows;
                  // Iterate over connectorsList and update or add entries to connectorsMap
                  this.connectorsList.forEach(connector => {
                    // Update the map with new or existing entries
                    this.$set(this.connectorsMap, connector.id, connector.name);
                  });
                  this.total = response.total;
                  this.connectorStatistics.totalNum = 0;
                  this.connectorStatistics.runningNum = 0;
                  this.connectorStatistics.failedNum = 0;
                  this.connectorStatistics.stoppedNum = 0;
                  this.connectorStatistics.otherNum = 0;
                  getCountByClusterId(this.clusterId).then(response => {
                    this.connectorStatistics.totalNum = response.data.total
                    response.data.stateCounts.forEach((item)=>{
                      if (item.state === "RUNNING") {
                        this.connectorStatistics.runningNum = item.count;
                      } else if (item.state === "FAILED") {
                        this.connectorStatistics.failedNum = item.count;
                      } else if (item.state === "PAUSED" || item.state === "STOPPED") {
                        this.connectorStatistics.stoppedNum = item.count;
                      } else {
                        this.connectorStatistics.otherNum += item.count;
                      }
                    })
                  });
                  this.loading = false;
                });
            },
            getListBySates(states) {
              this.loading = true;
              listByStates({ clusterId: this.clusterId, states: states}).then(response => {
                this.connectorsList = response.rows;
                this.connectorsList.forEach(connector => {
                  this.$set(this.connectorsMap, connector.id, connector.name);
                });
                this.total = response.total;
                this.loading = false;
              });
            },
            // 取消按钮
            cancel() {
                this.open = false;
                this.reset();
            },
            // 表单重置
            reset() {
                this.form = {
                    id: null,
                    clusterId: this.clusterId,
                    name: null,
                    systemId: null,
                    state: null,
                    type: null,
                    createBy: null,
                    createTime: null,
                    updateBy: null,
                    updateTime: null
                };
                this.resetForm("form");
            },
            /** 搜索按钮操作 */
            handleQuery() {
                this.queryParams.pageNum = 1;
                this.getList();
            },
            /** 重置按钮操作 */
            resetQuery() {
                this.resetForm("queryForm");
                this.handleQuery();
            },
            // 多选框选中数据
            handleSelectionChange(selection) {
                this.ids = selection.map(item => item.id)
                this.single = selection.length!==1
                this.multiple = !selection.length
            },
            /** 新增按钮操作 */
            handleAdd() {
                this.reset();
                // this.open = true;
                // this.title = "添加同步进程";
                // this.$router.push("/dbz/connectors-check/create");
                const clusterId = this.clusterId;
                this.$router.push("/dbz/connectors-check/create/" + clusterId);
            },
            /** 修改按钮操作 */
            handleUpdate(row) {
                this.reset();
                const id = row.id || this.ids
                getConnectors(id).then(response => {
                    this.form = response.data;
                    this.open = true;
                    this.title = "修改同步进程";
                });
            },
            /** 提交按钮 */
            submitForm() {
                this.$refs["form"].validate(valid => {
                    if (valid) {
                        if (this.form.id != null) {
                            updateConnectors(this.form).then(response => {
                                this.$modal.msgSuccess("修改成功");
                                this.open = false;
                                this.getList();
                            });
                        } else {
                            addConnectors(this.form).then(response => {
                                this.$modal.msgSuccess("新增成功");
                                this.open = false;
                                this.getList();
                            });
                        }
                    }
                });
            },
            /** 删除按钮操作 */
            handleDelete(row) {
                const ids = row.id || this.ids;
                this.$modal.confirm('是否确认删除同步进程编号为"' + ids + '"的数据项？').then(function() {
                    return delConnectors(ids);
                }).then(() => {
                    this.getList();
                    this.$modal.msgSuccess("删除成功");
                }).catch(() => {});
            },
            /** 导出按钮操作 */
            handleExport() {
                this.download('dbz/connectors/export', {
                    ...this.queryParams
                }, `connectors_${new Date().getTime()}.xlsx`)
            },
            /** 常看详情 **/
            handleCheck(row) {
                const connectorId = row.id;
                const clusterId = this.clusterId
                const input = this.clusterId + '@' + connectorId
                this.$router.push({
                  path: "/dbz/connectors-check/config",
                  name: 'Config',
                  params: {
                    input: input,
                    clusterId: clusterId,
                    connectorId: connectorId
                  }
                });
            },
            getSystemName(systemId) {
              const system = this.systemList.find(sys => sys.id === systemId);
              return system ? system.systemName : '未知系统';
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
          handleRefreshDelay() {
              if (this.clusterId) {
                this.isRefreshDelay = true;
                refreshDelay(this.clusterId).then(response => {
                  this.getList();
                  this.$modal.msgSuccess("刷新成功");
                  this.isRefreshDelay = false;
                });
              }
          },
          getTagType(state) {
            if (state === 'RUNNING') {
              return 'success';
            } else if (state === 'STOPPED' || state === 'PAUSE') {
              return 'info';
            } else {
              return 'danger';
            }
          },
          handleStartTask(row) {
            this.executeTasks(row, 'start');
          },
          handleStopTask(row) {
            this.executeTasks(row, 'stop');
            // this.$modal.confirm('是否确认停止').then(function() {
            //   return stop(id);
            // }).then((response) => {
            //   this.getList();
            //   if (response.data.good === true) {
            //     this.$modal.msgSuccess("停止成功");
            //   } else {
            //     this.$modal.msgError("停止失败：" + response.data.msg);
            //   }
            // }).catch(() => {
            //   this.$modal.msgError("停止失败");
            // });
          },
          handleRestartTask(row) {
            this.executeTasks(row, 'restart');
            // this.$modal.confirm('是否确认重启').then(function() {
            //   return restart(id);
            // }).then((response) => {
            //   this.getList();
            //   if (response.data.good === true) {
            //     this.$modal.msgSuccess("重启成功");
            //   } else {
            //     this.$modal.msgError("重启失败：" + response.data.msg);
            //   }
            // }).catch(() => {
            //   this.$modal.msgError("重启失败");
            // });
          },
          executeTasks(row, actionType) {
            const ids = row.id ? [row.id] : this.ids;

            const actionMap = {
              start: { verb: '启动', method: start },
              stop: { verb: '停止', method: stop },
              restart: { verb: '重启', method: restart }
            };

            const actionVerb = actionMap[actionType].verb;
            const actionMethod = actionMap[actionType].method;

            // Check if there are any IDs to process
            if (!ids.length) {
              this.$modal.msgError(`没有要${actionVerb}的任务`);
              return;
            }

            this.$modal.confirm(`是否确认${actionVerb}: ` +
              ids.map(id => this.connectorsMap[id] || id).join(', ')).then(() => {
              // Reset progress dialog states
              this.resetProgressDialog();
              this.isProgressDialogVisible = true;
              this.progressTitle = `正在${actionVerb}任务 0/${ids.length}`;
              this.progressContent = '';

              let index = 0;
              const nextTask = () => {
                if (index >= ids.length) {
                  // All tasks finished
                  this.progressStatus = 'success';
                  this.progressPercentage = 100;
                  this.tasksFinished = true;
                  this.$modal.msgSuccess(`所有任务${actionVerb}成功`);
                  return;
                }

                const currentId = ids[index];
                this.progressTitle = `正在${actionVerb}任务 ${index + 1}/${ids.length}`;
                this.progressPercentage = Math.round(((index + 1) / ids.length) * 100);

                // Call the method associated with the action (start, stop, restart)
                actionMethod(currentId).then((response) => {
                  if (response.data.good === true) {
                    index++;
                    this.progressContent += `<div style="color: dodgerblue;">任务 ${this.connectorsMap[currentId]} ${actionVerb}成功</div>`;
                    nextTask(); // Continue to the next task
                  } else {
                    index++;
                    this.progressContent += `<div style="color: indianred;">任务 ${this.connectorsMap[currentId]} ${actionVerb}失败: ${response.data.msg}</div>`;
                    this.progressStatus = 'exception';
                    this.tasksFinished = true;
                    this.$modal.msgError(`${actionVerb}失败：` + response.data.msg);
                  }
                }).catch((error) => {
                  this.progressContent += `<div style="color: indianred;">任务 ${index} ${actionVerb}失败：程序异常</div>`;
                  this.progressStatus = 'exception';
                  this.tasksFinished = true;
                  const errorMessage = error?.message || error?.response?.data?.msg || `${actionVerb}失败`;
                  this.$modal.msgError(`详细信息：${errorMessage}`);
                });
              };

              nextTask(); // Start the first task
            });
          },
          resetProgressDialog() {
            this.progressTitle = ``;
            this.progressContent = ``;
            this.progressPercentage = 0;
            this.progressStatus = 'active';
            this.tasksFinished = false;
          },
          handleProgressConfirm() {
            this.isProgressDialogVisible = false; // Close the dialog
            this.getList(); // Refresh list
          },
        }
    };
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

.task-num-circle {
  display: inline-block;
  font-weight: bold;
  color: white;
  background-color: darkgray;
  padding: 5px; /* 适当的内边距，使内容位于圆形中心 */
  border-radius: 50%; /* 圆形边框 */
  text-align: center; /* 使文本居中 */
  width: 24px; /* 固定宽度和高度，确保是圆形 */
  height: 24px; /* 固定宽度和高度，确保是圆形 */
  line-height: 14px; /* 控制行高，使文本在圆形中居中 */
  white-space: nowrap;
}

pre {
  background: #f0f0f0;
  padding: 10px;
  overflow: auto;
  border-radius: 5px;
}
</style>
