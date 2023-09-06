<template>
  <div class="app-container">

    <div style="margin-top: 25px; margin-bottom: 25px">
      <el-row :gutter="50">
        <el-col :span="4">
          <div>
            <el-statistic title="全部">
              <template style="font-size: 60px" slot="formatter"> {{connectorStatistics.totalNum}} </template>
            </el-statistic>
          </div>
        </el-col>
        <el-col :span="4">
          <div>
            <el-statistic title="运行">
              <template style="font-size: 60px" slot="formatter"> {{connectorStatistics.runningNum}} </template>
            </el-statistic>
          </div>
        </el-col>
        <el-col :span="4">
          <div>
            <el-statistic title="失败">
              <template style="font-size: 60px" slot="formatter"> {{connectorStatistics.degradedNum}} </template>
            </el-statistic>
          </div>
        </el-col>
        <el-col :span="4">
          <div>
            <el-statistic title="失败">
              <template style="font-size: 60px" slot="formatter"> {{connectorStatistics.failedNum}} </template>
            </el-statistic>
          </div>
        </el-col>
        <el-col :span="4">
          <div>
            <el-statistic title="暂停">
              <template style="font-size: 60px" slot="formatter"> {{connectorStatistics.pausedNum}} </template>
            </el-statistic>
          </div>
        </el-col>
      </el-row>
    </div>

    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="集群id" prop="clusterId">
        <el-input
          v-model="queryParams.clusterId"
          placeholder="请输入集群id"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="名称" prop="name">
        <el-input
          v-model="queryParams.name"
          placeholder="请输入名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="所属系统名称" prop="systemName">
        <el-input
          v-model="queryParams.systemName"
          placeholder="请输入所属系统名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="运行状态" prop="state">
        <el-input
          v-model="queryParams.state"
          placeholder="请输入运行状态"
          clearable
          @keyup.enter.native="handleQuery"
        />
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
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['dbz:connectors:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['dbz:connectors:remove']"
        >删除</el-button>
      </el-col>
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
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="connectorsList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="id" align="center" prop="id" />
      <el-table-column label="集群id" align="center" prop="clusterId" />
      <el-table-column label="名称" align="center" prop="name" />
      <el-table-column label="所属系统名称" align="center" prop="systemName" />
      <el-table-column label="运行状态" align="center" prop="state" />
      <el-table-column label="同步类型" align="center" prop="type" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['dbz:connectors:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['dbz:connectors:remove']"
          >删除</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-circle-check"
            @click="handleCheck(scope.row)"
            v-hasPermi="['dbz:connectors:check']"
          >详细</el-button>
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
        <el-form-item label="集群id" prop="clusterId">
          <el-input v-model="form.clusterId" placeholder="请输入集群id" />
        </el-form-item>
        <el-form-item label="名称" prop="name">
          <el-input v-model="form.name" placeholder="请输入名称" />
        </el-form-item>
        <el-form-item label="所属系统名称" prop="systemName">
          <el-input v-model="form.systemName" placeholder="请输入所属系统名称" />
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
  </div>
</template>

<script>
    import { listConnectors, getConnectors, delConnectors, addConnectors, updateConnectors, listConnectorsByClusterId } from "@/api/dbz/connectors";

    export default {
        name: "Connectors",
        data() {
            return {
                // 遮罩层
                loading: true,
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
                connectorStatistics: {
                    totalNum: 0,
                    runningNum: 0,
                    degradedNum: 0,
                    failedNum: 0,
                    pausedNum: 0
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
                    systemName: null,
                    state: null,
                    type: null,
                },
                // 表单参数
                form: {},
                // 表单校验
                rules: {
                }
            };
        },
        created() {
          const clusterId = this.$route.params && this.$route.params.id;
          if (clusterId) {
            this.queryParams.clusterId = clusterId;
            this.loading = true;
            listConnectorsByClusterId(clusterId).then(response => {
              this.connectorsList = response.rows;
              this.total = response.total;
              this.loading = false;
              this.connectorStatistics.totalNum = response.total
              this.connectorsList.forEach((value)=>{
                if (value.state === "RUNNING") {
                  this.connectorStatistics.runningNum ++;
                } else if (value.state === "DEGRADED") {
                  this.connectorStatistics.degradedNum ++;
                } else if (value.state === "FAILED") {
                  this.connectorStatistics.failedNum ++;
                } else if (value.state === "PAUSED") {
                  this.connectorStatistics.pausedNum ++;
                }
              })
            });
          } else {
            this.getList();
          }
        },
        methods: {
            /** 查询同步进程列表 */
            getList() {
                this.loading = true;
                listConnectors(this.queryParams).then(response => {
                    this.connectorsList = response.rows;
                    this.total = response.total;
                    this.loading = false;
                    this.connectorStatistics.totalNum = response.total
                    this.connectorsList.forEach((value)=>{
                        if (value.state === "RUNNING") {
                            this.connectorStatistics.runningNum ++;
                        } else if (value.state === "DEGRADED") {
                            this.connectorStatistics.degradedNum ++;
                        } else if (value.state === "FAILED") {
                            this.connectorStatistics.failedNum ++;
                        } else if (value.state === "PAUSED") {
                            this.connectorStatistics.pausedNum ++;
                        }
                    })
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
                    clusterId: null,
                    name: null,
                    systemName: null,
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
                this.open = true;
                this.title = "添加同步进程";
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
                const connectorName = row.name;
                console.log(connectorName)
                this.$router.push("/dbz/connectors-check/config/" + connectorName);
            }
        }
    };
</script>
