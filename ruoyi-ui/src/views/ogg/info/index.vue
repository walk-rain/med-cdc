<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="系统" prop="systemId">
        <el-select
          v-model="queryParams.systemId"
          placeholder="请选择系统"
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
      <el-form-item label="服务器IP" prop="serverIp">
        <el-input
          v-model="queryParams.serverIp"
          placeholder="请输入服务器IP"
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
          v-hasPermi="['ogg:info:add']"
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
          v-hasPermi="['ogg:info:edit']"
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
          v-hasPermi="['ogg:info:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['ogg:info:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="infoList" @selection-change="handleSelectionChange">

      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="主键" align="center" prop="id" v-if="false" />
      <el-table-column label="系统" align="center" prop="systemId" >
        <template slot-scope="scope">
          {{ getSystemName(scope.row.systemId) }}
        </template>
      </el-table-column>
      <el-table-column label="操作系统类型" align="center" prop="serverType" />
      <el-table-column label="服务器IP" align="center" prop="serverIp" />
      <el-table-column label="类型" align="center" prop="syncType" />
      <el-table-column label="mgr端口" align="center" prop="oggManagerPort" />
      <el-table-column label="ogg目录" align="center" prop="oggInstallDir" />
      <el-table-column label="数据源" align="center" prop="databaseId" >
        <template slot-scope="scope">
          {{ getDatabaseSourceName(scope.row.databaseId) }}
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['ogg:info:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['ogg:info:remove']"
          >删除</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-check"
            @click="handleCheck(scope.row)"
            v-hasPermi="['ogg:info:edit']"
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

    <!-- 添加或修改ogg部署信息对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="系统" prop="systemId">
          <el-select
            v-model="form.systemId"
            placeholder="请选择系统"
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
        <el-form-item label="服务器类型">
          <el-radio-group v-model="form.serverType">
            <el-radio
              v-for="dict in serverTypeList"
              :key="dict.value"
              :label="dict.value"
            >{{dict.value}}</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="服务器IP" prop="serverIp">
          <el-input v-model="form.serverIp" placeholder="请输入服务器IP" />
        </el-form-item>
        <el-form-item label="同步类型">
          <el-radio-group v-model="form.syncType">
            <el-radio
              v-for="dict in syncTypeList"
              :key="dict.value"
              :label="dict.value"
            >{{dict.value}}</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="mgr端口" prop="oggManagerPort">
          <el-input v-model="form.oggManagerPort" placeholder="请输入mgr端口" />
        </el-form-item>
        <el-form-item label="ogg目录" prop="oggInstallDir">
          <el-input v-model="form.oggInstallDir" placeholder="请输入ogg的安装目录" />
        </el-form-item>
        <el-form-item label="数据源" prop="databaseId">
          <el-select
            v-model="form.databaseId"
            placeholder="请选择数据源"
            clearable
            style="width: 240px"
            @change="handleDatabaseChange"
          >
            <el-option
              v-for="item in databaseList"
              :key="item.id"
              :label="item.name"
              :value="item.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="检查点表名" prop="checkpointTableName">
          <el-input v-model="form.checkpointTableName" placeholder="请输入检查点表名" />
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
import { listInfo, getInfo, delInfo, addInfo, updateInfo } from "@/api/ogg/syncinfo";
import { listAllSystem } from "@/api/dbz/mcsystem"
import { listAllDatabase } from "@/api/dbz/mcdatabase";

export default {
  name: "OggSyncInfo",
  data() {
    return {
      // 遮罩层
      loading: true,
      // 系统列表
      systemList: [],
      // 数据源列表
      databaseList:[],
      // 服务器类型
      serverTypeList: [ { value: 'windows' }, { value: 'linux' } ],
      // 同步类型
      syncTypeList: [ { value: '源端' }, { value: '目标端' } ],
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
      // ogg部署信息表格数据
      infoList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        syncType: null,
        serverType: null,
        systemId: null,
        serverIp: null,
        oggManagerPort: null,
        oggInstallDir: null,
        databaseId: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        syncType: [
          { required: true, message: "类型不能为空", trigger: "change" }
        ],
        systemId: [
          { required: true, message: "系统id不能为空", trigger: "blur" }
        ],
        databaseId: [
          { required: true, message: "数据库id不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getSystems();
    this.getDatabases();
    this.getList();
  },
  methods: {
    /** 查询ogg部署信息列表 */
    getList() {
      this.loading = true;
      listInfo(this.queryParams).then(response => {
        this.infoList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    // 获取系统列表
    getSystems() {
      listAllSystem().then(response => {
        this.systemList = response.data;
      });
    },
    // 获取数据源列表
    getDatabases() {
      listAllDatabase().then(response => {
        this.databaseList = response.data;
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
        syncType: null,
        serverType: null,
        systemId: null,
        serverIp: null,
        oggManagerPort: null,
        oggInstallDir: null,
        databaseId: null,
        checkpointTableName: null,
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
      this.title = "添加ogg部署信息";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getInfo(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改ogg部署信息";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateInfo(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addInfo(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除ogg部署信息编号为"' + ids + '"的数据项？').then(function() {
        return delInfo(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('ogg/info/export', {
        ...this.queryParams
      }, `info_${new Date().getTime()}.xlsx`)
    },
    getSystemName(systemId) {
      const system = this.systemList.find(sys => sys.id === systemId);
      return system ? system.systemName : '未知系统';
    },
    getDatabaseSourceName(databaseId) {
      const ds = this.databaseList.find(sys => sys.id === databaseId);
      return ds ? ds.name : '未知数据源';
    },
    handleDatabaseChange(value) {
      // 根据选中的数据源ID查找对应的数据源对象
      const selectedDatabase = this.databaseList.find(item => item.id === value);
      if (selectedDatabase) {
        // 将选中的数据源的ipAddr赋值给服务器IP表单属性
        this.form.serverIp = selectedDatabase.ipAddr;
      } else {
        // 如果未找到对应的数据源，清空服务器IP表单属性
        this.form.serverIp = '';
      }
    },
    handleCheck(row) {
      const id = row.id;
      this.$router.push("/ogg/info-check/process/" + id);
    }
  }
};
</script>
