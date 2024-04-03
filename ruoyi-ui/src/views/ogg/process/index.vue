<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="进程名称" prop="processName">
        <el-input
          v-model="queryParams.processName"
          placeholder="请输入进程名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="部署信息" prop="oggSyncInfoId">
        <el-select
          ref="syncSelect"
          v-model="queryParams.oggSyncInfoId"
          placeholder="请输入部署信息"
          :key="selectKey"
          clearable
          style="width: 240px"
        >
          <el-option
            v-for="item in syncList"
            :key="item.id"
            :label="item.syncInfo"
            :value="item.id"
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
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['ogg:process:add']"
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
          v-hasPermi="['ogg:process:edit']"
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
          v-hasPermi="['ogg:process:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['ogg:process:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="processList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="主键" align="center" prop="id" v-if="false"/>
      <el-table-column label="部署信息" align="center" prop="oggSyncInfoId" >
        <template slot-scope="scope">
          {{ getSyncInfo(scope.row.oggSyncInfoId) }}
        </template>
      </el-table-column>
      <el-table-column label="进程名称" align="center" prop="processName" />
      <el-table-column label="进程类型" align="center" prop="processType" />
      <el-table-column label="进程状态" align="center" prop="processStatus">
        <template slot-scope="scope">
          <el-tag size="small" :type="getTagType(scope.row.processStatus)">{{scope.row.processStatus}}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="审计时间" align="center" prop="auditTime" width="160">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.auditTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="上次同步时间" align="center" prop="lastSyncTime" width="160">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.lastSyncTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['ogg:process:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['ogg:process:remove']"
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

    <!-- 添加或修改ogg同步进程对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="进程名称" prop="processName">
          <el-input v-model="form.processName" placeholder="请输入进程名称" />
        </el-form-item>
        <el-form-item label="部署信息" prop="oggSyncInfoId">
          <el-select
            v-model="form.oggSyncInfoId"
            placeholder="请选择部署信息"
            clearable
            style="width: 240px"
          >
            <el-option
              v-for="item in syncList"
              :key="item.id"
              :label="item.syncInfo"
              :value="item.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="进程类型" prop="processType">
          <el-select
            v-model="form.processType"
            placeholder="请选择进程类型"
            clearable
            style="width: 240px"
          >
            <el-option
              v-for="item in processTypeList"
              :key="item.value"
              :label="item.value"
              :value="item.value"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="进程状态" prop="processStatus">
          <el-select
            v-model="form.processStatus"
            placeholder="请选择进程状态"
            clearable
            style="width: 240px"
          >
            <el-option
              v-for="item in processStatusList"
              :key="item.value"
              :label="item.value"
              :value="item.value"
            />
          </el-select>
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
import { listProcess, getProcess, delProcess, addProcess, updateProcess } from "@/api/ogg/syncprocess";
import { listInfo } from "@/api/ogg/syncinfo";
import {list} from "quill/ui/icons";

export default {
  name: "Process",
  data() {
    return {
      // 遮罩层
      loading: true,
      oggSyncInfoId: null,
      // 部署信息列表
      syncList: [],
      selectKey: 0,
      // 进程类型
      processTypeList: [ {value: '未知'}, {value: '抽取'}, {value: '投递'}, {value: '复制'} ],
      // 进程状态
      processStatusList: [ {value: 'UNKNOWN'}, {value: 'RUNNING'}, {value: 'STOPPED'}, {value: 'ABENDED'} ],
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
      // ogg同步进程表格数据
      processList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        processName: null,
        processType: null,
        processStatus: null,
        auditTime: null,
        lastSyncTime: null,
        oggSyncInfoId: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        processName: [
          { required: true, message: "进程名称不能为空", trigger: "blur" }
        ],
        processType: [
          { required: true, message: "进程类型不能为空", trigger: "change" }
        ],
        processStatus: [
          { required: true, message: "进程状态不能为空", trigger: "change" }
        ],
        oggSyncInfoId: [
          { required: true, message: "部署信息id不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    const oggSyncInfoId = this.$route.params && this.$route.params.id;
    if (oggSyncInfoId) {
      this.oggSyncInfoId = oggSyncInfoId;
      this.queryParams.oggSyncInfoId = oggSyncInfoId;
    }
    this.getSyncList();
    this.getList();
  },
  methods: {
    /** 查询ogg同步进程列表 */
    getList() {
      this.loading = true;
      listProcess(this.queryParams).then(response => {
        this.processList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    /** 查询ogg部署信息列表 */
    getSyncList() {
      listInfo().then(response => {
        this.syncList = response.rows;
        this.queryParams.oggSyncInfoId = parseInt(this.oggSyncInfoId, 10);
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
        processName: null,
        processType: null,
        processStatus: null,
        auditTime: null,
        lastSyncTime: null,
        oggSyncInfoId: null,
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
      this.title = "添加ogg同步进程";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getProcess(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改ogg同步进程";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateProcess(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addProcess(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除ogg同步进程编号为"' + ids + '"的数据项？').then(function() {
        return delProcess(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('ogg/process/export', {
        ...this.queryParams
      }, `process_${new Date().getTime()}.xlsx`)
    },
    getSyncInfo(syncId) {
      const sync = this.syncList.find(sys => sys.id === syncId);
      return sync ? sync.syncInfo : '未知数据源';
    },
    getTagType(status) {
      return status === 'RUNNING' ? 'success' : (status === 'STOPPED' ? 'info' : 'danger');
    },
    refreshSelect() {
      const oggSyncInfoId = this.queryParams.oggSyncInfoId; // 保存原来的值
      this.queryParams.oggSyncInfoId = ''; // 设置为空值
      this.$nextTick(() => {
        this.queryParams.oggSyncInfoId = oggSyncInfoId; // 重新设置原来的值
      });
    }
  }
};
</script>
