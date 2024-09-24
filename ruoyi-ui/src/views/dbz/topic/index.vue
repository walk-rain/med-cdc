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
      <el-form-item label="主题" prop="className">
        <el-input
          v-model="queryParams.topicName"
          placeholder="请输入类名"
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
          v-hasPermi="['dbz:partitions:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['dbz:partitions:remove']"
        >删除</el-button>
      </el-col>
<!--      <el-col :span="1.5">-->
<!--        <el-button-->
<!--          type="warning"-->
<!--          plain-->
<!--          icon="el-icon-close"-->
<!--          size="mini"-->
<!--          @click="handleTruncate"-->
<!--          v-hasPermi="['dbz:partitions:remove']"-->
<!--        >清空记录</el-button>-->
<!--      </el-col>-->
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          :icon="isBuilding ? 'el-icon-loading' : 'el-icon-magic-stick'"
          size="mini"
          :disabled="isBuilding"
          @click="handleRebuild"
          v-hasPermi="['dbz:partitions:add']"
        >集群拉取</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="topicList" @selection-change="handleSelectionChange"
              :default-sort="{prop: 'topicName', order: 'ascending'}">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="集群" align="center" prop="clusterId" sortable >
        <template slot-scope="scope">
          {{ getClusterName(scope.row.clusterId) }}
        </template>
      </el-table-column>
      <el-table-column label="主题" align="center" prop="topicName" sortable />
      <el-table-column label="分区数" align="center" prop="partitionNum" sortable />
      <el-table-column label="数据量" align="center" prop="topicSize" sortable />
      <el-table-column label="最后提交" align="center" prop="lastTimestamp" sortable >
        <template slot-scope="scope">
          <span>{{ formatTimestamp(scope.row.lastTimestamp) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="showTopicConfigDialog(scope.row)"
            v-hasPermi="['dbz:partitions:edit']"
          >配置</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-search"
            @click="handleCheck(scope.row)"
            v-hasPermi="['dbz:partitions:query']"
          >查询</el-button>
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

    <!-- 添加或修改同步插件对话框 -->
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
        <el-form-item label="主题名称" prop="topicName">
          <el-input v-model="form.topicName" placeholder="请输入主题名称" />
        </el-form-item>
        <el-form-item label="分区数" prop="partitions">
          <el-input-number v-model="form.partitions" :min="1" />
        </el-form-item>
        <el-form-item label="副本数" prop="replicationFactor">
          <el-input-number v-model="form.replicationFactor" :min="1" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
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
import { getTopicConfigs, listTopic, updateTopicConfigs, createTopic, listAll, deleteTopic, deleteCacheTopic, getTopicPartitions } from "@/api/dbz/topics"

export default {
  name: "Plugin",
  data() {
    return {
      // 遮罩层
      loading: true,
      // 选中数组
      selectedTopics: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 主题列表
      topicList: [],
      // 总条数
      total: 0,
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        clusterId: null,
        topicName: null,
      },
      // 表单参数
      form: {
        clusterId: null,
        topicName: null,
        partitions: null,
        replicationFactor: null,
      },
      // 表单校验
      rules: {
        clusterId: [
          { required: true, message: "集群名称不能为空", trigger: "change" }
        ],
        topicName: [
          { required: true, message: "主题名称不能为空", trigger: "blur" }
        ],
        partitions: [
          { required: true, message: "分区数不能为空", trigger: "blur" }
        ],
        replicationFactor: [
          { required: true, message: "副本数不能为空", trigger: "blur" }
        ],
      },
      // 集群列表
      clusterList: [],
      // 从后端获取的配置列表
      topicConfigData: null,
      topicConfigDialogVisible: false,
      topicConfigs: [],
      topicConfigsLoading: true,
      searchText: '',
      // 用于存储已修改的配置，键为配置名称，值为修改前后的值
      modifiedConfigs: new Map(),
      rowClusterId: null,
      rowTopicName: null,
      isBuilding: false,
    };
  },
  created() {
    const clusterId = this.$route.params && this.$route.params.id;
    if (clusterId) {
      this.clusterId = clusterId;
      this.queryParams.clusterId = clusterId;
    }
    this.getClusters();
    this.getList();
  },
  methods: {
    getClusters() {
      listCluster().then(response => {
        this.clusterList = response.rows;
        if ((this.clusterList.length > 0) && (!this.queryParams.clusterId)) {
          this.queryParams.clusterId = this.clusterList[0].id;
        }
      });
    },
    /** 查询同步插件列表 */
    getList() {
      this.loading = true;
      listTopic(this.queryParams).then(response => {
        this.topicList = response.rows;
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
        clusterId: null,
        topicName: null,
        partitions: null,
        replicationFactor: null,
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
      this.selectedTopics = selection.map(item => {
        return { clusterId: item.clusterId, topicName: item.topicName }
      });
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加主题";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          createTopic(this.form).then(response => {
            if (response.data) {
              this.$modal.msgSuccess("新增成功");
              getTopicPartitions({ clusterId: this.form.clusterId, topic: this.form.topicName});
            } else {
              this.$modal.msgError("新增失败");
            }
            this.open = false;
            this.getList();
          });
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const selectedTopics = this.selectedTopics;
      // 使用 reduce 方法创建一个 Promise 链
      selectedTopics.reduce((promise, topic) => {
        return promise.then(() => {
          const { clusterId, topicName } = topic;

          return this.$modal.confirm('是否确认删除主题：' + topicName).then(() => {
            // 调用删除主题的方法
            return deleteTopic({ clusterId: clusterId, topicName: topicName }).then(response => {
              if (response.data) {
                this.$modal.msgSuccess(topicName + "删除成功");
                return deleteCacheTopic({ clusterId: clusterId, topicName: topicName });
              } else {
                this.$modal.msgError(topicName + "删除失败");
              }
            });
          }).catch(() => {});
        });
      }, Promise.resolve()).then(() => {
        // 所有删除操作完成后刷新页面
        this.getList();
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('dbz/partitions/export', {
        ...this.queryParams
      }, `topic_${new Date().getTime()}.xlsx`)
    },
    /** 常看配置项 **/
    handleCheck(row) {
      const input = row.clusterId + '@' + row.topicName
      this.$router.push({
        path: "/dbz/cache-check/connect",
        name: 'TopicRecords',
        params: {
          input: input,
          clusterId: row.clusterId,
          topicName: row.topicName
        }
      });
    },
    getClusterName(clusterId) {
      const cluster = this.clusterList.find(item => item.id === clusterId);
      return cluster ? cluster.clusterName : '未知集群';
    },
    formatTimestamp(timestamp) {
      // Add your logic to format timestamp to a readable string here
      return new Date(timestamp).toLocaleString(); // Example: format as local date/time string
    },
    submitTopicConfigs() {
      const modifiedJSON = this.convertMapToJSON(this.modifiedConfigs);
      if (this.modifiedConfigs.size > 0) {
        updateTopicConfigs({ clusterId: this.rowClusterId, topicName: this.rowTopicName }, modifiedJSON)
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
    showTopicConfigDialog(row) {
      this.topicConfigsLoading = true;
      this.topicConfigDialogVisible = true;
      this.rowClusterId = row.clusterId;
      this.rowTopicName = row.topicName;
      this.resetTopicConfig();
      getTopicConfigs({ clusterId: row.clusterId, topicName: row.topicName})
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
    handleTruncate() {

    },
    handleRebuild() {
      if (this.queryParams.clusterId) {
        this.$modal.confirm('是否确认从集群拉取').then(() => {
          this.isBuilding = true;
          return listAll(this.queryParams.clusterId);
        }).then(() => {
          this.getList();
          this.$modal.msgSuccess("拉取成功");
          this.isBuilding = false;
        }).catch(() => {});
      } else {
        this.$modal.msgError("请先选择集群");
      }
    },
  }
};
</script>
<style scoped>
.modified-cell {
  color: orange;
}
</style>
