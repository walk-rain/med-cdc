<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="配置名称" prop="name">
        <el-input
          v-model="queryParams.name"
          placeholder="请输入配置名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="配置分类" prop="type">
        <el-input
          v-model="queryParams.type"
          placeholder="请输入配置分类"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
        <el-button v-if="pluginData.className" type="success" round :disabled=true>{{pluginData.className}}</el-button>
        <el-button v-if="pluginData.type" type="primary" round :disabled=true>{{pluginData.type}}</el-button>
        <el-button v-if="pluginData.version" type="warning" round :disabled=true>{{pluginData.version}}</el-button>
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
          v-hasPermi="['dbz:plugin:add']"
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
          v-hasPermi="['dbz:plugin:edit']"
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
          v-hasPermi="['dbz:plugin:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['dbz:plugin:export']"
        >导出</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          :icon="isPulling ? 'el-icon-loading' : 'el-icon-magic-stick'"
          size="mini"
          :disabled="isPulling"
          @click="handlePullFromCluster"
          v-hasPermi="['dbz:plugin:add']"
        >从集群拉取</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="configList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="id" align="center" prop="id" v-if="false" />
      <el-table-column label="插件id" align="center" prop="pid" v-if="false" />
      <el-table-column label="名称" align="center" prop="name" sortable />
      <el-table-column label="类型" align="center" prop="type" sortable />
      <el-table-column label="是否必填" align="center" prop="required" sortable >
        <template slot-scope="scope">
          <el-tag size="small" :type="scope.row.required === true ? 'primary' : 'warning'">
            {{scope.row.required === true ? '是' : '否'}}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="默认值" align="center" prop="defaultValue" />
      <el-table-column label="重要性" align="center" prop="importance" sortable />
      <el-table-column label="文档说明" align="center" prop="documentation" :show-overflow-tooltip="true" >
        <template slot-scope="scope">
          <i v-if="scope.row.documentation" class="el-icon-search blue-icon" @click="showValueDialog(scope.row.documentation)"></i>
          <span>{{ scope.row.documentation }}</span>
        </template>
      </el-table-column>
      <el-table-column label="分组" align="center" prop="groupName" sortable />
      <el-table-column label="宽度" align="center" prop="width" sortable />
      <el-table-column label="显示名称" align="center" prop="displayName" />
      <el-table-column label="依赖关系" align="center" prop="dependents" />
      <el-table-column label="排序" align="center" prop="orderNum" sortable />
<!--      <el-table-column label="说明" align="center" prop="description" :show-overflow-tooltip="true"/>-->
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['dbz:plugin:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['dbz:plugin:remove']"
          >删除</el-button>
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

    <!-- 添加或修改同步配置对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="名称" prop="key">
          <el-input v-model="form.name" placeholder="请输入名称" />
        </el-form-item>
        <el-form-item label="类型" prop="class">
          <el-input v-model="form.type" placeholder="请输入类型" />
        </el-form-item>
        <el-form-item label="是否必填" prop="required">
          <el-radio-group v-model="form.required">
            <el-radio
              v-for="item in yesNoOptions"
              :key="item.value"
              :label="item.value"
            >{{item.label}}</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="默认值" prop="defaultValue">
          <el-input v-model="form.defaultValue" placeholder="请输入默认值" />
        </el-form-item>
        <el-form-item label="文档说明" prop="description">
          <el-input type="textarea" v-model="form.documentation"></el-input>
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
      <pre class="pre-wrap">{{ dialogContent }}</pre>
    </el-dialog>
  </div>
</template>

<script>
import { listConfig, getConfig, delConfig, addConfig, updateConfig, getConfigByPid, pullFromCluster } from "@/api/dbz/pluginConfig";
import { getPlugin } from "@/api/dbz/plugin";

export default {
  name: "PluginConfig",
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
      // 同步配置表格数据
      configList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        pid: null,
        name: null,
        type: null,
        required: null,
        importance: null,
        groupName: null,
        defaultValue: null,
        documentation: null,
        width: null,
        displayName: null,
        dependents: null,
        orderNum: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
      },
      yesNoOptions: [{value: true, label: '是'}, {value: false, label: '否'}],
      isPulling: false,
      dialogVisible: false,
      dialogContent: '',
      pluginData: null,
    };
  },
  created() {
    const pid = this.$route.params && this.$route.params.id;
    if (pid) {
      this.queryParams.pid = pid;
      getConfigByPid(pid).then(response => {
        this.configList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
      getPlugin(pid).then(response => {
        this.pluginData = response.data;
      });
    } else {
      this.getList();
    }
  },
  methods: {
    /** 查询同步配置列表 */
    getList() {
      this.loading = true;
      listConfig(this.queryParams).then(response => {
        this.configList = response.rows;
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
        pid: null,
        name: null,
        type: null,
        required: null,
        importance: null,
        groupName: null,
        defaultValue: null,
        documentation: null,
        width: null,
        displayName: null,
        dependents: null,
        orderNum: null,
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
      this.form.pid = this.queryParams.pid
      this.open = true;
      this.title = "添加同步配置";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getConfig(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改同步配置";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateConfig(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addConfig(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除同步配置编号为"' + ids + '"的数据项？').then(function() {
        return delConfig(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('dbz/property/export', {
        ...this.queryParams
      }, `property_${new Date().getTime()}.xlsx`)
    },
    handlePullFromCluster() {
      if (this.queryParams.pid) {
        this.$modal.confirm('是否确认从集群拉取数据').then(() => {
          this.isPulling = true;
          return pullFromCluster({ pluginId: this.queryParams.pid }).then(() => {
            this.getList();
            this.$modal.msgSuccess("拉取成功");
          });
        }).catch(() => {
          // 在发生错误时处理
        }).finally(() => {
          this.isPulling= false;
        });
      }
    },
    showValueDialog(value) {
      this.dialogVisible = true;
      this.dialogContent = value;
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

.dialog-textarea {
  width: calc(100% - 10px); /* 20px是padding的总和 */
  resize: vertical;
  overflow-y: auto;
  height: 300px;
  word-break: keep-all;
  border: 1px solid #ccc;
  padding: 10px; /* 可选：根据需要调整 */
}

.el-tooltip__popper {
  max-width: 800px;
}

.pre-wrap {
  white-space: pre-wrap; /* 保持格式化的同时自动换行 */
  background: #f0f0f0;
  padding: 10px;
  overflow: auto;
  border-radius: 5px;
  word-wrap: break-word; /* 自动换行 */
}

pre {
  background: #f0f0f0;
  padding: 10px;
  overflow: auto;
  border-radius: 5px;
}
</style>
