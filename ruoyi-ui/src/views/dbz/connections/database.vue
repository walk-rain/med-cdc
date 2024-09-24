<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="名称" prop="name">
        <el-input
          v-model="queryParams.name"
          placeholder="请输入名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="所属系统" prop="systemId">
        <el-select
          v-model="queryParams.systemId"
          placeholder="所属系统"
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
      <el-form-item label="ip地址" prop="ipAddr">
        <el-input
          v-model="queryParams.ipAddr"
          placeholder="请输入ip地址"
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
          v-hasPermi="['dbz:database:add']"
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
          v-hasPermi="['dbz:database:edit']"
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
          v-hasPermi="['dbz:database:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['dbz:database:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="databaseList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="主键" align="center" prop="id" v-if="false"/>
      <el-table-column label="名称" align="center" prop="name" sortable />
      <el-table-column label="所属系统" align="center" prop="system.systemName" sortable />
      <el-table-column label="数据库类型" align="center" prop="dbType" sortable />
      <el-table-column label="ip地址" align="center" prop="ipAddr" />
      <el-table-column label="端口号" align="center" prop="dbPort" />
      <el-table-column label="jdbc url" align="center" prop="jdbcUrl" :show-overflow-tooltip="true" />
      <el-table-column label="驱动名称" align="center" prop="jdbcDriver" />
      <el-table-column label="用户名" align="center" prop="username" v-if="false" />
      <el-table-column label="密码" align="center" prop="password" v-if="false" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['dbz:database:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['dbz:database:remove']"
          >删除</el-button>
          <el-dropdown size="mini" @command="(command) => handleCommand(command, scope.row)" v-hasPermi="['dbz:database:query']">
            <el-button size="mini" type="text" icon="el-icon-d-arrow-right">更多</el-button>
            <el-dropdown-menu slot="dropdown">
              <el-dropdown-item command="handleView" icon="el-icon-view"
                                v-hasPermi="['dbz:database:query']">详细信息</el-dropdown-item>
            </el-dropdown-menu>
          </el-dropdown>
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

    <!-- 添加或修改数据库连接信息对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="700px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="名称" prop="name">
          <el-input v-model="form.name" placeholder="请输入名称" />
        </el-form-item>
        <el-form-item label="所属系统">
          <el-select v-model="form.systemId" placeholder="请选择系统">
            <el-option
              v-for="item in systemList"
              :key="item.id"
              :label="item.systemName"
              :value="item.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="数据库类型" prop="dbType">
          <el-select v-model="form.dbType" placeholder="请选择数据库类型">
            <el-option
              v-for="item in dbTypeList"
              :key="item"
              :label="item"
              :value="item"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="ip地址" prop="ipAddr">
          <el-input v-model="form.ipAddr" placeholder="请输入ip地址" />
        </el-form-item>
        <el-form-item label="端口号" prop="dbPort">
          <el-input v-model="form.dbPort" placeholder="请输入端口号" />
        </el-form-item>
        <el-form-item label="jdbc url" prop="jdbcUrl">
          <el-input v-model="form.jdbcUrl" type="textarea" placeholder="请输入jdbc url" />
        </el-form-item>
        <el-form-item label="驱动名称" prop="jdbcDriver">
          <el-input v-model="form.jdbcDriver" placeholder="请输入jdbc驱动名称" />
        </el-form-item>
        <el-form-item label="登录用户" prop="username">
          <el-input v-model="form.username" placeholder="请输入数据库登录用户名" />
        </el-form-item>
        <el-form-item label="登录密码" prop="password">
          <el-input v-model="form.password" type="password" placeholder="请输入数据库登录密码" />
        </el-form-item>
        <el-form-item>
          <p>{{dbTestResult}}</p>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="testDatabase">测 试</el-button>
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <!-- 数据库详细 -->
    <el-dialog title="数据库详细" :visible.sync="openView" width="700px" append-to-body>
      <el-form ref="form" :model="properties" label-width="120px" size="mini">
        <div v-for="item in properties">
          <el-row>
            <el-col>
              <el-form-item :label=item.name>{{ item.value }}</el-form-item>
            </el-col>
          </el-row>
        </div>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="openView = false">关 闭</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listDatabase, getDatabase, delDatabase, addDatabase, updateDatabase , test , check } from "@/api/dbz/mcdatabase";
import { listAllSystem } from "@/api/dbz/mcsystem"

export default {
  name: "Database",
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
      // 数据库连接信息表格数据
      databaseList: [],
      // 系统列表
      systemList: [],
      // 数据库类型
      dbTypeList: ["MySQL", "Oracle", "SQLServer"],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        systemId: null,
        dbType: null,
        ipAddr: null,
        dbPort: null,
        jdbcUrl: null,
        jdbcDriver: null,
        username: null,
        password: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        name: [
          { required: true, message: "名称不能为空", trigger: "blur" }
        ],
        dbType: [
          { required: true, message: "数据库类型不能为空", trigger: "change" }
        ],
        ipAddr: [
          { required: true, message: "ip地址不能为空", trigger: "blur" }
        ],
        dbPort: [
          { required: true, message: "端口号不能为空", trigger: "blur" }
        ],
        jdbcUrl: [
          { required: true, message: "jdbc连接url不能为空", trigger: "blur" }
        ],
      },
      dbTestResult: "",
      openView: false,
      properties: []
    };
  },
  created() {
    this.getList();
    listAllSystem().then(response => {
      this.systemList = response.data
    })
  },
  methods: {
    /** 查询数据库连接信息列表 */
    getList() {
      this.loading = true;
      listDatabase(this.queryParams).then(response => {
        this.databaseList = response.rows;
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
        systemId: null,
        dbType: null,
        ipAddr: null,
        dbPort: null,
        jdbcUrl: null,
        jdbcDriver: null,
        username: null,
        password: null,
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
      this.title = "添加数据库连接信息";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getDatabase(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改数据库连接信息";
        this.dbTestResult = ""
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateDatabase(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addDatabase(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    testDatabase() {
      this.$refs["form"].validate(valid => {
          if (valid) {
            test(this.form).then(response => {
              this.dbTestResult = response.msg;
            })
          }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除数据库连接信息编号为"' + ids + '"的数据项？').then(function() {
        return delDatabase(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('dbz/database/export', {
        ...this.queryParams
      }, `database_${new Date().getTime()}.xlsx`)
    },
    // 更多操作触发
    handleCommand(command, row) {
      switch (command) {
        case "handleView":
          this.handleView(row);
          break;
        default:
          break;
      }
    },
    // 查看数据库详情
    handleView(row) {
      this.$router.push({
        path: "/dbz/database-check/detail",
        name: 'DbDetail',
        params: {
          dbId: row.id
        }
      });
      // check(row).then(response => {
      //   this.properties = response.rows
      //   this.openView = true;
      // });
    }
  },
};
</script>
