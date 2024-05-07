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
      <el-form-item label="消费者组" prop="consumerGroup">
        <el-input
          v-model="queryParams.consumerGroup"
          placeholder="请输入消费者组"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="主题名称" prop="topic">
        <el-input
          v-model="queryParams.topic"
          placeholder="请输入主题名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
        <el-button v-if="isAvailable" type="success" icon="el-icon-check" round :disabled=true>数据可用</el-button>
        <el-button v-else type="warning" icon="el-icon-close" round :disabled=true>数据不可用</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          :icon="isBuilding ? 'el-icon-loading' : 'el-icon-magic-stick'"
          size="mini"
          :disabled="isBuilding"
          @click="handleRebuild"
          v-hasPermi="['dbz:offsets:add']"
        >重建</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="isBuilding"
          @click="handleTruncate"
          v-hasPermi="['dbz:offsets:remove']"
        >清空</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['dbz:offsets:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="offsetsList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="自增主键" align="center" prop="id" v-if="false" />
      <el-table-column label="消费者组" align="center" prop="consumerGroup" :show-overflow-tooltip="true" sortable/>
      <el-table-column label="主题名称" align="center" prop="topic" :show-overflow-tooltip="true" sortable/>
      <el-table-column label="分区" align="center" prop="partition" sortable/>
      <el-table-column label="开始" align="center" prop="start" sortable/>
      <el-table-column label="结束" align="center" prop="end" sortable/>
      <el-table-column label="偏移量" align="center" prop="offset" sortable/>
      <el-table-column label="延迟" align="center" prop="lag" sortable/>
      <el-table-column label="上次提交" align="center" prop="lastCommit" :show-overflow-tooltip="true" sortable >
        <template slot-scope="scope">
          <span>{{ formatTimestamp(scope.row.lastCommit) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="更新时间" align="center" prop="updateTime" :show-overflow-tooltip="true" sortable />
<!--      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">-->
<!--        <template slot-scope="scope">-->
<!--          <el-button-->
<!--            size="mini"-->
<!--            type="text"-->
<!--            icon="el-icon-edit"-->
<!--            @click="handleUpdate(scope.row)"-->
<!--            v-hasPermi="['dbz:offsets:edit']"-->
<!--          >修改</el-button>-->
<!--          <el-button-->
<!--            size="mini"-->
<!--            type="text"-->
<!--            icon="el-icon-delete"-->
<!--            @click="handleDelete(scope.row)"-->
<!--            v-hasPermi="['dbz:offsets:remove']"-->
<!--          >删除</el-button>-->
<!--        </template>-->
<!--      </el-table-column>-->
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改消费者偏移量信息缓存对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="topic名称" prop="topic">
          <el-input v-model="form.topic" placeholder="请输入topic名称" />
        </el-form-item>
        <el-form-item label="分区" prop="partition">
          <el-input v-model="form.partition" placeholder="请输入分区" />
        </el-form-item>
        <el-form-item label="开始的偏移量" prop="start">
          <el-input v-model="form.start" placeholder="请输入开始的偏移量" />
        </el-form-item>
        <el-form-item label="结束的偏移量" prop="end">
          <el-input v-model="form.end" placeholder="请输入结束的偏移量" />
        </el-form-item>
        <el-form-item label="消费的偏移量" prop="offset">
          <el-input v-model="form.offset" placeholder="请输入消费的偏移量" />
        </el-form-item>
        <el-form-item label="消费延迟" prop="lag">
          <el-input v-model="form.lag" placeholder="请输入消费延迟" />
        </el-form-item>
        <el-form-item label="上次提交的时间" prop="lastCommit">
          <el-input v-model="form.lastCommit" placeholder="请输入上次提交的时间" />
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
import { listOffsets, getOffsets, delOffsets, addOffsets, updateOffsets, listAll, truncate } from "@/api/dbz/consumerOffsets";
import {listCluster} from "@/api/dbz/cluster";
import {getVariable} from "@/api/dbz/variable";

export default {
  name: "ConsumerOffsets",
  data() {
    return {
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 集群id
      clusterId: null,
      // 变量id
      varId: null,
      // 集群列表
      clusterList: [],
      // 数据是否可用
      isAvailable: false,
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 是否正在重建
      isBuilding: false,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 消费者偏移量信息缓存表格数据
      offsetsList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        clusterId: null,
        consumerGroup: null,
        topic: null,
        partition: null,
        start: null,
        end: null,
        offset: null,
        lag: null,
        lastCommit: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
      }
    };
  },
  created() {
    this.clusterId = this.$route.params.clusterId;
    this.varId = this.$route.params.varId;

    // 如果 clusterId 或 connectorId 未定义，则尝试从 input 参数中获取
    if (!this.clusterId || !this.varId) {
      const inputParam = this.$route.params.input;
      if (inputParam) {
        const [clusterId, varId] = inputParam.split("@");
        if (clusterId && varId) {
          this.clusterId = clusterId;
          this.varId = varId;
        } else {
          console.error('从 input 参数中获取的 clusterId 或 varId 无效');
        }
      } else {
        console.error('未提供有效的 input 参数');
      }
    }

    if (this.clusterId) {
      this.queryParams.clusterId = this.clusterId;
    }

    this.getClusters();
    this.getList();
  },
  methods: {
    getClusters() {
      listCluster().then(response => {
        this.clusterList = response.rows;
      });
    },
    /** 查询消费者偏移量信息缓存列表 */
    getList() {
      this.loading = true;
      listOffsets(this.queryParams).then(response => {
        this.offsetsList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
      this.updateAvailableState();
    },
    updateAvailableState() {
      if (this.varId) {
        getVariable(this.varId).then(response => {
          if (response.data) {
            this.isAvailable = response.data.variableValue === 'yes';
          }
        })
      }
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
        topic: null,
        partition: null,
        start: null,
        end: null,
        offset: null,
        lag: null,
        lastCommit: null,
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
      this.title = "添加消费者偏移量信息缓存";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getOffsets(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改消费者偏移量信息缓存";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateOffsets(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addOffsets(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除消费者偏移量信息缓存编号为"' + ids + '"的数据项？').then(function() {
        return delOffsets(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    handleTruncate() {
      this.$modal.confirm('是否确认清空数据').then(() => {
        this.isAvailable = false;
        return truncate();
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("清空成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('dbz/consumer-offsets/export', {
        ...this.queryParams
      }, `offsets_${new Date().getTime()}.xlsx`)
    },
    handleRebuild() {
      if (this.queryParams.clusterId) {
        this.$modal.confirm('是否确认重建数据').then(() => {
          this.isAvailable = false;
          this.isBuilding = true;
          return listAll(this.queryParams.clusterId);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("重建成功");
          this.isBuilding = false;
        }).catch(() => {
        });
      } else {
        this.$modal.msgError("请先选择集群");
      }
    },
    formatTimestamp(timestamp) {
      const date = new Date(timestamp);
      const year = date.getFullYear();
      const month = String(date.getMonth() + 1).padStart(2, '0');
      const day = String(date.getDate()).padStart(2, '0');
      const hours = String(date.getHours()).padStart(2, '0');
      const minutes = String(date.getMinutes()).padStart(2, '0');
      const seconds = String(date.getSeconds()).padStart(2, '0');

      return `${year}-${month}-${day} ${hours}:${minutes}:${seconds}`;
    }
  }
};
</script>
