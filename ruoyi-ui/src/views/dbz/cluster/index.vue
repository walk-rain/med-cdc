<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="集群名称" prop="clusterName">
        <el-input
          v-model="queryParams.clusterName"
          placeholder="请输入集群名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="zookeeper主机名" prop="zkHost">
        <el-input
          v-model="queryParams.zkHost"
          placeholder="请输入zookeeper主机名"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="zookeeper端口" prop="zkPort">
        <el-input
          v-model="queryParams.zkPort"
          placeholder="请输入zookeeper端口"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="kafka连接" prop="bootstrapServers">
        <el-input
          v-model="queryParams.bootstrapServers"
          placeholder="请输入kafka连接"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="kafaka" prop="connectServers">
        <el-input
          v-model="queryParams.connectServers"
          placeholder="请输入kafaka"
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
          v-hasPermi="['dbz:cluster:add']"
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
          v-hasPermi="['dbz:cluster:edit']"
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
          v-hasPermi="['dbz:cluster:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['dbz:cluster:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="clusterList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="id" align="center" prop="id" />
      <el-table-column label="集群名称" align="center" prop="clusterName" />
      <el-table-column label="zookeeper主机名" align="center" prop="zkHost" />
      <el-table-column label="zookeeper端口" align="center" prop="zkPort" />
      <el-table-column label="kafka连接" align="center" prop="bootstrapServers" />
      <el-table-column label="kafaka" align="center" prop="connectServers" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['dbz:cluster:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['dbz:cluster:remove']"
          >删除</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-check"
            @click="handleCheck(scope.row)"
            v-hasPermi="['dbz:cluster:check']"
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

    <!-- 添加或修改集群配置对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="集群名称" prop="clusterName">
          <el-input v-model="form.clusterName" placeholder="请输入集群名称" />
        </el-form-item>
        <el-row>
          <el-col :span="12">
            <el-form-item label="zookeeper host" prop="zkHost">
              <el-input v-model="form.zkHost" placeholder="请输入zookeeper主机名" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="port" prop="zkPort">
              <el-input v-model="form.zkPort" placeholder="请输入zookeeper端口" />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-button type="primary" size="mini" @click="testZookeeper">测试</el-button>
          </el-col>
          <el-col :span="6">
            <span v-if="isZookeeperValid === 0" style="color: gray"><i class="el-icon-info"></i> 未知</span>
            <span v-else-if="isZookeeperValid === 1" style="color: limegreen"><i class="el-icon-success"></i> 成功</span>
            <span v-else style="color: red"><i class="el-icon-error"></i> 失败</span>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="kafka连接" prop="bootstrapServers">
              <el-input v-model="form.bootstrapServers" placeholder="请输入kafka连接" />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-button type="primary" size="mini" @click="testKafka">测试</el-button>
          </el-col>
          <el-col :span="6">
            <span v-if="isKafkaValid === 0" style="color: gray"><i class="el-icon-info"></i> 未知</span>
            <span v-else-if="isKafkaValid === 1" style="color: limegreen"><i class="el-icon-success"></i> 成功</span>
            <span v-else style="color: red"><i class="el-icon-error"></i> 失败</span>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="kafka" prop="connectServers">
              <el-input v-model="form.connectServers" placeholder="请输入kafka" />
            </el-form-item>
          </el-col>
          <el-col :span="6">
            <el-button type="primary" size="mini" @click="testConnect">测试</el-button>
          </el-col>
          <el-col :span="6">
            <span v-if="isConnectValid === 0" style="color: gray"><i class="el-icon-info"></i> 未知</span>
            <span v-else-if="isConnectValid === 1" style="color: limegreen"><i class="el-icon-success"></i> 成功</span>
            <span v-else style="color: red"><i class="el-icon-error"></i> 失败</span>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listCluster, getCluster, delCluster, addCluster, updateCluster } from "@/api/dbz/cluster";

export default {
  name: "Cluster",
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
      // 集群配置表格数据
      clusterList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        clusterName: null,
        zkHost: null,
        zkPort: null,
        bootstrapServers: null,
        connectServers: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        clusterName: [
          { required: true, message: "集群名称不能为空", trigger: "blur" }
        ]
      },
      isZookeeperValid: 0,
      isKafkaValid: 0,
      isConnectValid: 0
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询集群配置列表 */
    getList() {
      this.loading = true;
      listCluster(this.queryParams).then(response => {
        this.clusterList = response.rows;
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
        clusterName: null,
        zkHost: null,
        zkPort: null,
        bootstrapServers: null,
        connectServers: null,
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
      this.title = "添加集群配置";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getCluster(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改集群配置";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateCluster(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addCluster(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除集群配置编号为"' + ids + '"的数据项？').then(function() {
        return delCluster(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('dbz/cluster/export', {
        ...this.queryParams
      }, `cluster_${new Date().getTime()}.xlsx`)
    },
    testKafka() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.isKafkaValid = 1;
          console.log(this.form.zkHost);
          console.log(this.form.zkPort);
        }
      });
    },
    testZookeeper() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.isZookeeperValid = 1;
        }
      });
    },
    testConnect() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          this.isConnectValid = 1;
        }
      });
    },
    handleCheck(row) {
      const id = row.id;
      console.log(id)
      this.$router.push("/dbz/cluster-check/connectors/" + id);
    }
  }
};
</script>
