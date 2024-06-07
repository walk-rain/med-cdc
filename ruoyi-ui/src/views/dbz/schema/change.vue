<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="集群" prop="clusterId">
        <el-select
          v-model="queryParams.clusterId"
          placeholder="请选择集群"
          clearable
        >
          <el-option
            v-for="item in clusterList"
            :key="item.id"
            :label="item.clusterName"
            :value="item.id"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="主题信息" prop="schemaChangeTopic">
        <el-input
          v-model="queryParams.uniqueKeys"
          placeholder="请输入主题信息"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="表名称" prop="tableName">
        <el-input
          v-model="queryParams.tableName"
          placeholder="请输入表名称"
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
<!--      <el-col :span="1.5">-->
<!--        <el-button-->
<!--          type="primary"-->
<!--          plain-->
<!--          icon="el-icon-plus"-->
<!--          size="mini"-->
<!--          @click="handleAdd"-->
<!--          v-hasPermi="['dbz:change:add']"-->
<!--        >新增</el-button>-->
<!--      </el-col>-->
<!--      <el-col :span="1.5">-->
<!--        <el-button-->
<!--          type="success"-->
<!--          plain-->
<!--          icon="el-icon-edit"-->
<!--          size="mini"-->
<!--          :disabled="single"-->
<!--          @click="handleUpdate"-->
<!--          v-hasPermi="['dbz:change:edit']"-->
<!--        >修改</el-button>-->
<!--      </el-col>-->
<!--      <el-col :span="1.5">-->
<!--        <el-button-->
<!--          type="danger"-->
<!--          plain-->
<!--          icon="el-icon-delete"-->
<!--          size="mini"-->
<!--          :disabled="multiple"-->
<!--          @click="handleDelete"-->
<!--          v-hasPermi="['dbz:change:remove']"-->
<!--        >删除</el-button>-->
<!--      </el-col>-->
<!--      <el-col :span="1.5">-->
<!--        <el-button-->
<!--          type="warning"-->
<!--          plain-->
<!--          icon="el-icon-download"-->
<!--          size="mini"-->
<!--          @click="handleExport"-->
<!--          v-hasPermi="['dbz:change:export']"-->
<!--        >导出</el-button>-->
<!--      </el-col>-->
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          :icon="isPulling ? 'el-icon-loading' : 'el-icon-magic-stick'"
          size="mini"
          :disabled="isPulling"
          @click="handlePullFromCluster(true)"
          v-hasPermi="['dbz:change:add']"
        >从集群拉取</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="isTruncateRunning"
          @click="handleTruncate"
          v-hasPermi="['dbz:change:remove']"
        >清空</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          :icon="isPulling ? 'el-icon-loading' : 'el-icon-plus'"
          size="mini"
          :disabled="isPulling"
          @click="handlePullFromCluster(false)"
          v-hasPermi="['dbz:change:add']"
        >更新</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="changeList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" v-if="false"/>
      <el-table-column label="自增主键" align="center" prop="id" v-if="false"/>
      <el-table-column label="主题信息" align="center" prop="schemaChangeTopic" sortable >
        <template slot-scope="scope">
          <span>{{ scope.row.schemaChangeTopic + '_' + scope.row.partition + '_' + scope.row.offset + '_' + scope.row.seqNo}}</span>
        </template>
      </el-table-column>
<!--      <el-table-column label="分区" width="55" align="center" prop="partition" />-->
<!--      <el-table-column label="偏移量" width="100" align="center" prop="offset" />-->
      <el-table-column label="类型" width="100" align="center" prop="type" >
        <template slot-scope="scope">
          <el-tag v-if="scope.row.type" size="small" :type="getChangeType(scope.row.type)">{{ scope.row.type }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="表名称" align="center" prop="tableName" sortable />
      <el-table-column label="主键" width="70" align="center" prop="primaryKeys" sortable >
        <template slot-scope="scope">
          <el-tooltip class="item" effect="dark" :content="scope.row.primaryKeys" placement="top">
<!--            <span v-if="scope.row.primaryKeys" class="key-num-circle">-->
<!--              {{ primaryKeyCount(scope.row.primaryKeys) }}-->
<!--            </span>-->
            <div v-html="scope.row.primaryKeys" slot="content"></div>
            <div class="oneLine">
              <span v-if="scope.row.primaryKeys" class="key-num-circle">
                {{ primaryKeyCount(scope.row.primaryKeys) }}
              </span>
            </div>
          </el-tooltip>
        </template>
      </el-table-column>
      <el-table-column label="业务时间" align="center" prop="sourceTsMs" sortable >
        <template slot-scope="scope">
          <span>{{ formatTimestamp(scope.row.sourceTsMs) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="时间戳" align="center" prop="timestamp" sortable >
        <template slot-scope="scope">
          <span>{{ formatTimestamp(scope.row.timestamp) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="DDL" align="center" prop="ddl" :show-overflow-tooltip="true" >
        <template slot-scope="scope">
          <el-button v-if="scope.row.ddl" size="mini" type="text"
                     icon="el-icon-search" @click="showSqlDialog(scope.row.ddl)" />
          <span>{{ scope.row.ddl > 3000 ? scope.row.ddl.substr(0,3000) + '...' : scope.row.ddl }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" width="100" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-search"
            @click="handleCheck(scope.row)"
            v-hasPermi="['dbz:change:query']"
          >字段详情</el-button>
<!--          <el-button-->
<!--            size="mini"-->
<!--            type="text"-->
<!--            icon="el-icon-delete"-->
<!--            @click="handleDelete(scope.row)"-->
<!--            v-hasPermi="['dbz:change:remove']"-->
<!--          >删除</el-button>-->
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

    <el-dialog
      title="Value Details"
      :visible.sync="sqlDialogVisible"
      width="40%"
      :close-on-click-modal="false"
    >
      <pre v-html="sqlContent"></pre>
    </el-dialog>

    <!-- 添加或修改结构跟踪对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="kafka中schema的变更主题名称" prop="schemaChangeTopic">
          <el-input v-model="form.schemaChangeTopic" placeholder="请输入kafka中schema的变更主题名称" />
        </el-form-item>
        <el-form-item label="主题的分区" prop="partition">
          <el-input v-model="form.partition" placeholder="请输入主题的分区" />
        </el-form-item>
        <el-form-item label="记录的偏移量" prop="offset">
          <el-input v-model="form.offset" placeholder="请输入记录的偏移量" />
        </el-form-item>
        <el-form-item label="时间戳" prop="timestamp">
          <el-input v-model="form.timestamp" placeholder="请输入时间戳" />
        </el-form-item>
        <el-form-item label="连接器" prop="connector">
          <el-input v-model="form.connector" placeholder="请输入连接器" />
        </el-form-item>
        <el-form-item label="表的id" prop="tableId">
          <el-input v-model="form.tableId" placeholder="请输入表的id" />
        </el-form-item>
        <el-form-item label="数据库名" prop="databaseName">
          <el-input v-model="form.databaseName" placeholder="请输入数据库名" />
        </el-form-item>
        <el-form-item label="schema名称" prop="schemaName">
          <el-input v-model="form.schemaName" placeholder="请输入schema名称" />
        </el-form-item>
        <el-form-item label="表名称" prop="tableName">
          <el-input v-model="form.tableName" placeholder="请输入表名称" />
        </el-form-item>
        <el-form-item label="业务发生的时间" prop="sourceTsMs">
          <el-input v-model="form.sourceTsMs" placeholder="请输入业务发生的时间" />
        </el-form-item>
        <el-form-item label="同步到kafka主题里的时间" prop="tsMs">
          <el-input v-model="form.tsMs" placeholder="请输入同步到kafka主题里的时间" />
        </el-form-item>
        <el-form-item label="sql语句" prop="ddl">
          <el-input v-model="form.ddl" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="主键列表" prop="primaryKeys">
          <el-input v-model="form.primaryKeys" placeholder="请输入主键列表" />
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
import {
  addChange,
  delChange,
  getChange,
  listChange,
  pullFromCluster,
  truncate,
  updateChange
} from "@/api/dbz/schemaChange";
import {listCluster} from "@/api/dbz/cluster";

import hljs from "highlight.js/lib/highlight";
//import sql from "highlight.js/lib/languages/sql";
import "highlight.js/styles/idea.css";

hljs.registerLanguage("sql", require("highlight.js/lib/languages/sql"));

export default {
  name: "SchemaChange",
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
      // 结构跟踪表格数据
      changeList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        schemaChangeTopic: null,
        partition: null,
        offset: null,
        key: null,
        value: null,
        timestamp: null,
        connector: null,
        tableId: null,
        databaseName: null,
        schemaName: null,
        tableName: null,
        sourceTsMs: null,
        tsMs: null,
        type: null,
        ddl: null,
        primaryKeys: null,
        seqNo: null,
        clusterId: null,
        uniqueKeys: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        schemaChangeTopic: [
          { required: true, message: "kafka中schema的变更主题名称不能为空", trigger: "blur" }
        ],
        partition: [
          { required: true, message: "主题的分区不能为空", trigger: "blur" }
        ],
        offset: [
          { required: true, message: "记录的偏移量不能为空", trigger: "blur" }
        ],
      },
      // 集群列表
      clusterList: [],
      isPulling: false,
      sqlDialogVisible: false,
      sqlContent: '',
      isTruncateRunning: false,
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
    /** 查询结构跟踪列表 */
    getList() {
      this.loading = true;
      if (this.queryParams.uniqueKeys) {
        [this.queryParams.schemaChangeTopic,
          this.queryParams.partition,
          this.queryParams.offset,
          this.queryParams.seqNo] = this.queryParams.uniqueKeys.split('_');
      }
      listChange(this.queryParams).then(response => {
        this.changeList = response.rows;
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
        schemaChangeTopic: null,
        partition: null,
        offset: null,
        key: null,
        value: null,
        timestamp: null,
        connector: null,
        tableId: null,
        databaseName: null,
        schemaName: null,
        tableName: null,
        sourceTsMs: null,
        tsMs: null,
        type: null,
        ddl: null,
        primaryKeys: null,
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
      this.title = "添加结构跟踪";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getChange(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改结构跟踪";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateChange(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addChange(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除结构跟踪编号为"' + ids + '"的数据项？').then(function() {
        return delChange(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('dbz/change/export', {
        ...this.queryParams
      }, `change_${new Date().getTime()}.xlsx`)
    },
    handlePullFromCluster(isFromBeginning) {
      let type = "全量";
      if (!isFromBeginning) {
        type = "增量";
      }
      if (this.queryParams.clusterId) {
        this.$modal.confirm('是否确认从集群拉取' + type + '数据').then(() => {
          this.isPulling = true;
          return pullFromCluster({ clusterId: this.queryParams.clusterId, isFromBeginning: isFromBeginning });
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("拉取成功");
        }).catch((error) => {
          // this.$modal.msgError("拉取失败", error);
        }).finally(() => {
          this.isPulling = false;
        });
      } else {
        this.$modal.msgError("请选择集群");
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
    },
    getChangeType(type) {
      switch (type) {
        case 'CREATE':
          return 'success';
        case 'ALTER':
          return 'warning';
        case 'DROP':
          return 'danger';
        default:
          return '';
      }
    },
    showSqlDialog(value) {
      this.sqlDialogVisible = true;
      this.sqlContent = hljs.highlight('sql', value).value;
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
    primaryKeyCount(primaryKeysString) {
      try {
        const primaryKeys = JSON.parse(primaryKeysString);
        return primaryKeys.length;
      } catch (e) {
        console.error("Invalid JSON string for primaryKeys:", e);
        return 0;
      }
    },
    handleCheck(row) {
      const uniqueKey = row.schemaChangeTopic + '_' + row.partition + '_' + row.offset + '_' + row.seqNo
      const input = row.id + '@' + uniqueKey + '@' + row.clusterId
      this.$router.push({
        path: "/dbz/change-check/column",
        name: 'ChangeColumn',
        params: {
          input: input,
          id: row.id,
          uniqueKey: uniqueKey
        }
      });
    },
    handleTruncate() {
      this.$modal.confirm('是否清空数据').then(() => {
        this.isTruncateRunning = true;
        return truncate();
      }).then(response => {
        this.$modal.msgSuccess("清空成功");
      }).catch(() => {
        this.$modal.msgError("清空失败");
      }).finally(() => {
        this.isTruncateRunning = false;
      });
    },
  }
};
</script>
<style lang="scss">
.el-tooltip__popper {
max-width: 800px;
}

pre {
  background: #f0f0f0;
  padding: 10px;
  overflow: auto;
  border-radius: 5px;
}

.key-num-circle {
  display: inline-block;
  font-weight: bold;
  color: white;
  background-color: blue;
  padding: 4px; /* 适当的内边距，使内容位于圆形中心 */
  border-radius: 50%; /* 圆形边框 */
  text-align: center; /* 使文本居中 */
  width: 20px; /* 固定宽度和高度，确保是圆形 */
  height: 20px; /* 固定宽度和高度，确保是圆形 */
  line-height: 12px; /* 控制行高，使文本在圆形中居中 */
}

.oneLine {
  overflow: hidden;
  white-space: nowrap;
  text-overflow: ellipsis;
}
</style>
