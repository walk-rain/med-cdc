<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="集群名称" prop="clusterId">
        <el-select
          v-model="queryParams.clusterId"
          placeholder="请选择集群"
          clearable
          style="width: 150px"
        >
          <el-option
            v-for="item in clusterList"
            :key="item.id"
            :label="item.clusterName"
            :value="item.id"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="主题" prop="topicName">
        <el-select
          v-model="queryParams.topicName"
          placeholder="请选择集群"
          clearable
          style="width: 150px"
        >
          <el-option
            v-for="item in topicList"
            :key="item.name"
            :label="item.name"
            :value="item.name"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="分区" prop="partition">
        <el-input
          v-model="queryParams.partition"
          placeholder="请输入分区"
          clearable
          style="width: 150px"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="开始" prop="start">
        <el-input
          v-model.number="queryParams.start"
          placeholder="请输入起始的偏移量"
          clearable
          style="width: 150px"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="结束" prop="end">
        <el-input
          v-model="queryParams.end"
          placeholder="请输入结束的偏移量"
          clearable
          style="width: 150px"
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="查询类型" prop="retrieveType">
        <el-select
          v-model="queryParams.retrieveType"
          placeholder="请选择集群"
          clearable
          style="width: 150px"
        >
          <el-option
            v-for="item in retrieveTypeList"
            :key="item.value"
            :label="item.value"
            :value="item.value"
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
          icon="el-icon-edit"
          size="mini"
          @click="showTopicConfigDialog"
          v-hasPermi="['dbz:partitions:add']"
        >修改配置</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          @click="handleDelete"
          v-hasPermi="['dbz:partitions:remove']"
        >删除主题</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="topicRecordList" @selection-change="handleSelectionChange"
              :default-sort="{prop: 'partition', order: 'ascending'}">
      <el-table-column type="selection" width="55" align="center" v-if="false"/>
      <el-table-column label="主题" align="center" prop="topic" sortable v-if="false"/>
      <el-table-column label="分区" align="center" prop="partition" sortable />
      <el-table-column label="偏移量" align="center" prop="offset" sortable />
      <el-table-column label="key" align="center" prop="key" :show-overflow-tooltip="true" >
        <template slot-scope="scope">
          <i v-if="scope.row.key" class="el-icon-search blue-icon" @click="showValueDialog(scope.row.key)"></i>
          <span>{{ scope.row.key }}</span>
        </template>
      </el-table-column>
      <el-table-column label="value" align="center" prop="value" :show-overflow-tooltip="true" >
        <template slot-scope="scope">
          <i v-if="scope.row.value" class="el-icon-search blue-icon" @click="showValueDialog(scope.row.value)"></i>
          <span>{{ scope.row.value.length > 2000 ? scope.row.value.substr(0,2000) + '...' : scope.row.value }}</span>
        </template>
      </el-table-column>
      <el-table-column label="时间戳" align="center" prop="timestamp" sortable >
        <template slot-scope="scope">
          <span>{{ formatTimestamp(scope.row.timestamp) }}</span>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="currentPage"
      :limit.sync="pageSize"
      @pagination="updatePageData"
    />

    <!-- 添加或修改connect偏移量信息缓存对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">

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

    <el-dialog :visible.sync="topicConfigDialogVisible" title="配置参数" @open="clearModifiedConfigs">
      <el-input v-if="topicConfigDialogVisible" v-model="searchText" clearable placeholder="请输入搜索内容" style="margin-bottom: 20px;"></el-input>
      <el-table :data="filteredTopicConfigs()" v-loading="topicConfigsLoading"
                style="width: 100%" stripe max-height="500px"
                :default-sort="{prop: 'partition', order: 'ascending'}">
        <el-table-column prop="name" label="名称" sortable>
          <template slot-scope="scope">
            <span :class="{'modified-cell': scope.row.isModified}">{{ scope.row.name }}</span>
            <el-button v-if="!scope.row.isModified" size="mini" type="text"
                       icon="el-icon-edit" @click="handleAlterTopicConfig(scope.row)" />
            <el-button v-else size="mini" type="text"
                       icon="el-icon-refresh" @click="handleResetTopicConfig(scope.row)" />
          </template>
        </el-table-column>
        <el-table-column prop="value" label="值" sortable>
          <template slot-scope="scope">
            <el-input v-model="scope.row.value" controls-position="right" :min="0"
                      :disabled="!scope.row.isModified" @change="markConfigChanged(scope.row)" />
          </template>
        </el-table-column>
      </el-table>
      <span slot="footer" class="dialog-footer">
        <el-button @click="topicConfigDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="submitTopicConfigs">提交</el-button>
      </span>
    </el-dialog>
  </div>
</template>

<script>
import { listCluster } from "@/api/dbz/cluster";
import {
  getTopicRecords,
  getTopics,
  deleteTopic,
  deleteCacheTopic,
  getTopicConfigs,
  updateTopicConfigs
} from "@/api/dbz/topics"

import hljs from "highlight.js/lib/highlight";
import "highlight.js/styles/github-gist.css";
import {delPlugin} from "@/api/dbz/plugin";

hljs.registerLanguage("json", require("highlight.js/lib/languages/json"));

export default {
  name: "TopicRecords",
  data() {
    return {
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 集群id
      clusterId: null,
      // 集群列表
      clusterList: [],
      // topic列表
      topicList: [],
      // 所有topic数据
      allRecords: [],
      // 分页topic数据
      topicRecordList: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        clusterId: null,
        topicName: null,
        partition: null,
        start: null,
        end: null,
        retrieveType: 'Newest'
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
      },
      retrieveTypeList: [{ value: 'Newest'}, { value: 'Oldest'}],
      dialogVisible: false,
      dialogContent: '',
      pageSize: 10, // 每页数据量
      currentPage: 1, // 当前页数
      // 从后端获取的配置列表
      topicConfigData: null,
      topicConfigDialogVisible: false,
      topicConfigs: [],
      topicConfigsLoading: true,
      searchText: '',
      // 用于存储已修改的配置，键为配置名称，值为修改前后的值
      modifiedConfigs: new Map(),
    };
  },
  created() {
    this.queryParams.clusterId = this.$route.params.clusterId;
    this.queryParams.topicName = this.$route.params.topicName;

    // 如果 clusterId 或 connectorId 未定义，则尝试从 input 参数中获取
    if (!this.queryParams.clusterId || !this.queryParams.topicName) {
      const inputParam = this.$route.params.input;
      if (inputParam) {
        const [clusterId, topicName] = inputParam.split("@");
        if (clusterId && topicName) {
          this.queryParams.clusterId = clusterId;
          this.queryParams.topicName = topicName;
        } else {
          console.error('从 input 参数中获取的 clusterId 或 topicName 无效');
        }
      } else {
        console.error('未提供有效的 input 参数');
      }
    }

    this.getClusters();
    this.getTopics();
    this.getList();
  },
  methods: {
    getClusters() {
      listCluster().then(response => {
        this.clusterList = response.rows;
      });
    },
    getTopics() {
      if (this.queryParams.clusterId) {
        getTopics({ clusterId: this.queryParams.clusterId }).then(response => {
          if (response.data) {
            this.topicList = response.data.map(topic => {
              return {name: `${topic}`};
            });
          }
        })
      }

    },
    /** 查询connect偏移量信息缓存列表 */
    getList() {
      this.loading = true;
      if (this.queryParams.clusterId && this.queryParams.topicName) {
        getTopicRecords(this.queryParams).then(response => {
          this.allRecords = response.rows;
          this.topicRecordList = this.paginatedData(this.allRecords);
          this.total = response.total;
          this.loading = false;
        });
      } else {
        this.$modal.msgError("“集群”和“主题”不能为空")
        this.loading = false;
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
        key: null,
        value: null,
        partition: null,
        offset: null,
        timestamp: null,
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
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
    },
    /** 提交按钮 */
    submitForm() {
    },
    /** 删除按钮操作 */
    handleDelete() {
      if (this.queryParams.clusterId && this.queryParams.topicName) {
        const clusterId = this.queryParams.clusterId;
        const topicName = this.queryParams.topicName;
        this.$modal.confirm('是否确认删除主题：' + topicName).then(function () {
          return deleteTopic({clusterId: clusterId, topicName: topicName});
        }).then(response => {
          this.getList();
          if (response.data) {
            this.$modal.msgSuccess("删除成功");
            deleteCacheTopic({ clusterId: clusterId, topicName: topicName });
          } else {
            this.$modal.msgError("删除失败");
          }
        }).catch(() => {
        });
      }
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('dbz/partitions/export', {
        ...this.queryParams
      }, `offsets_${new Date().getTime()}.xlsx`)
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
    showValueDialog(value) {
      this.dialogVisible = true; // 设置对话框可见
      this.dialogContent = hljs.highlight('json', this.formatJSON(value)).value; // 将内容传递给对话框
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
    paginatedData() {
      const startIndex = (this.currentPage - 1) * this.pageSize;
      const endIndex = startIndex + this.pageSize;
      return this.allRecords.slice(startIndex, endIndex);
    },
    updatePageData() {
      this.topicRecordList = this.paginatedData();
    },
    showTopicConfigDialog() {
      this.topicConfigsLoading = true;
      this.topicConfigDialogVisible = true;
      this.resetTopicConfig();
      getTopicConfigs({ clusterId: this.queryParams.clusterId, topicName: this.queryParams.topicName})
        .then(response => {
          if (response.data) {
            this.topicConfigData = response.data
            this.topicConfigs = Object.entries(response.data).map(([key, value]) => {
              return { name: key, value: value, isModified: false };
            });
          }
          this.topicConfigsLoading = false;
        });
    },
    filteredTopicConfigs() {
      if (this.searchText) {
        // 根据搜索内容过滤配置参数
        return this.topicConfigs.filter(config => config.name.toLowerCase().includes(this.searchText.toLowerCase()));
      } else {
        return this.topicConfigs
      }
    },
    markConfigChanged(row) {
      // 当配置发生修改时，将其名称添加到 modifiedConfigs 中
      this.modifiedConfigs.set(row.name, row.value);
    },
    isModified(config) {
      // 判断配置是否被修改
      return this.modifiedConfigs.has(config.name);
    },
    clearModifiedConfigs() {
      // 清空 modifiedConfigs
      this.modifiedConfigs.clear();
    },
    resetTopicConfig() {
      this.topicConfigData = null;
      this.topicConfigs = null;
    },
    handleAlterTopicConfig(row) {
      row.isModified = true;
    },
    handleResetTopicConfig(row) {
      row.value = this.topicConfigData[row.name];
      this.modifiedConfigs.delete(row.name);
      row.isModified = false;
    },
    convertMapToJSON(map) {
      // 将 Map 转换为普通的 JavaScript 对象
      let configObject = {};
      map.forEach((value, key) => {
        configObject[key] = value;
      });
      // 将 JavaScript 对象转换为 JSON 字符串
      return JSON.stringify(configObject);
    },
    submitTopicConfigs() {
      const modifiedJSON = this.convertMapToJSON(this.modifiedConfigs);
      if (this.modifiedConfigs.size > 0) {
        updateTopicConfigs({ clusterId: this.queryParams.clusterId, topicName: this.queryParams.topicName }, modifiedJSON)
          .then(response => {
            if (response.data) {
              this.$modal.msgSuccess("修改成功");
            } else {
              this.$modal.msgError("修改失败")
            }
            this.topicConfigDialogVisible = false;
          });
      } else {
        this.$modal.msgSuccess("没有更新，不需要修改");
      }
    },
  }
};
</script>
<style lang="scss">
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

.modified-cell {
  color: orange;
}

pre {
  background: #f0f0f0;
  padding: 10px;
  overflow: auto;
  border-radius: 5px;
}
</style>

