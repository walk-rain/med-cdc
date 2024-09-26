<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="IP地址" prop="ipaddr">
        <el-input
          v-model="queryParams.ipaddr"
          placeholder="请输入ip地址"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="主机名" prop="hostname">
        <el-input
          v-model="queryParams.hostname"
          placeholder="请输入主机名"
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
          v-hasPermi="['dbz:server:add']"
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
          v-hasPermi="['dbz:server:edit']"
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
          v-hasPermi="['dbz:server:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['dbz:server:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="serverList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="50" align="center" />
      <el-table-column label="主键" align="center" prop="id" v-if="false" />
      <el-table-column label="IP地址" align="center" prop="ipaddr" >
        <template v-slot="scope">
          <span>{{ scope.row.ipaddr }}</span>
          <span style="margin-left: 3px;">
            <el-tooltip v-if="scope.row.isReachable === true" content="可访问" placement="top">
              <i class="el-icon-success" style="color: dodgerblue;"></i>
            </el-tooltip>
            <el-tooltip v-else-if="scope.row.isReachable === false" content="不可访问" placement="top">
              <i class="el-icon-warning" style="color: darkorange"></i>
            </el-tooltip>
            <el-tooltip v-else content="未知" placement="top">
              <i class="el-icon-question"></i>
            </el-tooltip>
          </span>
        </template>
      </el-table-column>
      <el-table-column label="服务器类型" align="center" prop="type" />
      <el-table-column label="主机名" align="center" prop="hostname" :show-overflow-tooltip="true" />
      <el-table-column label="登录端口" align="center" prop="port" />
      <el-table-column label="登录用户" align="center" prop="user" />
<!--      <el-table-column label="登录密码" align="center" prop="password" />-->
      <el-table-column label="备注" align="center" prop="remark" :show-overflow-tooltip="true" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-tooltip content="测试登录" placement="top">
            <el-button
              size="mini"
              type="text"
              icon="el-icon-video-play"
              @click="handleTest(scope.row)"
              v-hasPermi="['dbz:server:list']"
            ></el-button>
          </el-tooltip>
          <el-tooltip content="修改" placement="top">
            <el-button
              size="mini"
              type="text"
              icon="el-icon-edit"
              @click="handleUpdate(scope.row)"
              v-hasPermi="['dbz:server:edit']"
            ></el-button>
          </el-tooltip>
          <el-tooltip content="删除" placement="top">
            <el-button
              size="mini"
              type="text"
              icon="el-icon-delete"
              @click="handleDelete(scope.row)"
              v-hasPermi="['dbz:server:remove']"
            ></el-button>
          </el-tooltip>
          <el-tooltip content="详细" placement="top">
            <el-button
              size="mini"
              type="text"
              icon="el-icon-view"
              @click="handleServerDetail(scope.row)"
              v-hasPermi="['dbz:server:list']"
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

    <!-- 添加或修改服务器信息对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="ip地址" prop="ipaddr">
          <el-input v-model="form.ipaddr" placeholder="请输入ip地址" />
        </el-form-item>
        <el-form-item label="主机名" prop="hostname">
          <el-input v-model="form.hostname" placeholder="请输入主机名" />
        </el-form-item>
        <el-form-item label="类型" prop="type">
          <el-select
            v-model="form.type"
            placeholder="服务器类型"
            clearable
            style="width: 240px"
          >
            <el-option
              v-for="item in serverTypeDict"
              :key="item.value"
              :label="item.value"
              :value="item.value"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="登录端口" prop="port">
          <el-input v-model="form.port" placeholder="请输入登录端口" />
        </el-form-item>
        <el-form-item label="登录用户" prop="user">
          <el-input v-model="form.user" placeholder="请输入登录用户" />
        </el-form-item>
        <el-form-item label="登录密码" prop="password">
          <el-input v-model="form.password" type="password" placeholder="请输入登录密码" maxlength="50" show-password/>
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="form.remark" type="textarea" placeholder="请输入备注" />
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
import { listServer, getServer, delServer, addServer, updateServer, testLogin } from "@/api/dbz/server";

export default {
  name: "Server",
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
      // 服务器信息表格数据
      serverList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        ipaddr: null,
        hostname: null,
        port: null,
        user: null,
        password: null,
        type: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        ipaddr: [
          { required: true, message: "IP地址不能为空", trigger: "blur" }
        ]
      },
      serverTypeDict: [ { value: 'linux' }, { value: 'windows' } ],
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询服务器信息列表 */
    getList() {
      this.loading = true;
      listServer(this.queryParams).then(response => {
        this.serverList = response.rows;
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
        ipaddr: null,
        hostname: null,
        port: null,
        user: null,
        password: null,
        type: null,
        remark: null,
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
      this.title = "添加服务器信息";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getServer(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改服务器信息";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateServer(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addServer(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除服务器信息编号为"' + ids + '"的数据项？').then(function() {
        return delServer(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('dbz/server/export', {
        ...this.queryParams
      }, `server_${new Date().getTime()}.xlsx`)
    },
    async handleTest(row) {
      this.loading = true;
      try {
        // 设置超时时间，例如5秒
        const timeout = 5000;

        // 通过 Promise.race 来处理超时逻辑
        const result = await this.testLoginWithTimeout(row, timeout);

        // 判断是否成功
        this.$set(row, 'isReachable', result.data);
      } catch (error) {
        // console.error('登录测试失败:', error);
        // 如果发生错误，设置为不可访问
        this.$set(row, 'isReachable', false);
      } finally {
        this.loading = false;
      }
    },
    // 实际的 testLogin 调用接口方法，带有超时控制
    testLoginWithTimeout(row, timeout) {
      return Promise.race([
        testLogin(row), // 实际的后台请求
        new Promise((_, reject) =>
          setTimeout(() => reject(new Error('请求超时')), timeout) // 超时处理
        )
      ]);
    },
    handleServerDetail: function(row) {
      const id = row.id;
      this.$router.push("/dbz/server-check/detail/" + id);
    },
  }
};
</script>
