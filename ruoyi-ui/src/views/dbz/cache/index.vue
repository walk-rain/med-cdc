<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline=true v-show="showSearch" label-width="68px">
      <el-form-item label="集群名称" prop="clusterId">
        <el-select
          v-model="queryParams.clusterId"
          placeholder="请选择集群"
          clearable
          style="width: 240px"
        >
          <el-option
            v-for="item in clusterList"
            :key="item.id"
            :label="item.clusterName"
            :value="item.id"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="缓存名" prop="variableName">
        <el-input
          v-model="queryParams.variableName"
          placeholder="请输入缓存名"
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
          v-hasPermi="['dbz:variable:add']"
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
          v-hasPermi="['dbz:variable:edit']"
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
          v-hasPermi="['dbz:variable:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['dbz:variable:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="variableList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="自增主键" align="center" prop="id" v-if="false" />
      <el-table-column label="集群名称" align="center" prop="clusterId" sortable >
        <template slot-scope="scope">
          {{ getClusterName(scope.row.clusterId) }}
        </template>
      </el-table-column>
      <el-table-column label="缓存名" align="center" prop="variableName" sortable />
      <el-table-column label="变量类型" align="center" prop="variableType" v-if="false" sortable />
      <el-table-column label="是否可用" align="center" prop="variableValue" >
        <template slot-scope="scope">
          <el-switch
            v-model="scope.row.variableValue"
            active-value="yes"
            inactive-value="no"
            :disabled=true
          ></el-switch>
        </template>
      </el-table-column>
      <el-table-column label="说明" align="center" prop="description" />
      <el-table-column label="更新时间" align="center" prop="updateTime" sortable />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['dbz:variable:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['dbz:variable:remove']"
          >删除</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-check"
            @click="handleCheck(scope.row)"
            v-hasPermi="['dbz:variable:query']"
          >查看</el-button>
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

    <!-- 添加或修改变量信息对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="集群名称" prop="clusterId">
          <el-select
            v-model="form.clusterId"
            placeholder="请选择集群"
            clearable
            style="width: 240px"
          >
            <el-option
              v-for="item in clusterList"
              :key="item.id"
              :label="item.clusterName"
              :value="item.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="缓存名" prop="variableName">
          <el-input v-model="form.variableName" placeholder="请输入缓存名" />
        </el-form-item>
        <el-form-item label="是否可用">
          <el-radio-group v-model="form.variableValue">
            <el-radio
              v-for="dict in isAvailableList"
              :key="dict.value"
              :label="dict.value"
            >{{dict.label}}</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="说明" prop="description">
          <el-input v-model="form.description" placeholder="请输入说明" />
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
import { listVariable, getVariable, delVariable, addVariable, updateVariable } from "@/api/dbz/variable";
import { listCluster } from "@/api/dbz/cluster";

export default {
  name: "Variable",
  data() {
    return {
      // 遮罩层
      loading: true,
      // 集群列表
      clusterList: [],
      // 可用状态字典
      isAvailableList: [ { value: 'yes', label: '是' }, { value: 'no', label: '否' } ],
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
      // 变量信息表格数据
      variableList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        variableName: null,
        variableType: 'availability',
        variableValue: null,
        description: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
      }
    };
  },
  created() {
    this.getClusters();
    this.getList();
  },
  methods: {
    getClusters() {
      listCluster().then(response => {
        this.clusterList = response.rows;
        if (this.clusterList.length > 0) {
          this.queryParams.clusterId = this.clusterList[0].id;
        }
      });
    },
    getClusterName(clusterId) {
      const cluster = this.clusterList.find(item => item.id === clusterId);
      return cluster ? cluster.clusterName : '未知集群';
    },
    /** 查询变量信息列表 */
    getList() {
      this.loading = true;
      listVariable(this.queryParams).then(response => {
        this.variableList = response.rows;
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
        variableName: null,
        variableType: 'availability',
        variableValue: null,
        description: null,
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
      this.title = "添加变量信息";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getVariable(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改变量信息";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateVariable(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addVariable(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除变量信息编号为"' + ids + '"的数据项？').then(function() {
        return delVariable(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('dbz/variable/export', {
        ...this.queryParams
      }, `variable_${new Date().getTime()}.xlsx`)
    },
    /** 常看详情 **/
    handleCheck(row) {
      const id = row.id;
      const clusterId = row.clusterId
      const input = clusterId + '@' + id
      if (row.variableName === 'connect_offsets_cache') {
        this.$router.push({
          path: "/dbz/cache-check/connect",
          name: 'ConnectorOffsets',
          params: {
            input: input,
            clusterId: clusterId,
            varId: id
          }
        });
        // this.$router.push("/dbz/cache-check/connect/" + id);
      } else if (row.variableName === 'consumer_offsets_cache') {
        this.$router.push({
          path: "/dbz/cache-check/consumer",
          name: 'ConsumerOffsets',
          params: {
            input: input,
            clusterId: clusterId,
            varId: id
          }
        });
        // this.$router.push("/dbz/cache-check/consumer/" + id);
      } else if (row.variableName === 'topic_partitions_cache') {
        this.$router.push({
          path: "/dbz/cache-check/topic",
          name: 'TopicPartitions',
          params: {
            input: input,
            clusterId: clusterId,
            varId: id
          }
        });
        // this.$router.push("/dbz/cache-check/topic/" + id);
      }
    },
  }
};
</script>
