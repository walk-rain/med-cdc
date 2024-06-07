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
          v-model="queryParams.parentUniqueKey"
          placeholder="请输入主题信息"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
<!--      <el-form-item label="父表主键" prop="parentId">-->
<!--        <el-input-->
<!--          v-model="queryParams.parentId"-->
<!--          placeholder="请输入父表主键"-->
<!--          clearable-->
<!--          @keyup.enter.native="handleQuery"-->
<!--        />-->
<!--      </el-form-item>-->
      <el-form-item label="表名称" prop="tableName">
        <el-input
          v-model="queryParams.tableName"
          placeholder="请输入表名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="列名称" prop="name">
        <el-input
          v-model="queryParams.name"
          placeholder="请输入列名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
<!--      <el-form-item label="类型名称" prop="typeName">-->
<!--        <el-input-->
<!--          v-model="queryParams.typeName"-->
<!--          placeholder="请输入类型名称"-->
<!--          clearable-->
<!--          @keyup.enter.native="handleQuery"-->
<!--        />-->
<!--      </el-form-item>-->
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

<!--    <el-row :gutter="10" class="mb8">-->
<!--      <el-col :span="1.5">-->
<!--        <el-button-->
<!--          type="primary"-->
<!--          plain-->
<!--          icon="el-icon-plus"-->
<!--          size="mini"-->
<!--          @click="handleAdd"-->
<!--          v-hasPermi="['dbz:changeColumn:add']"-->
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
<!--          v-hasPermi="['dbz:changeColumn:edit']"-->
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
<!--          v-hasPermi="['dbz:changeColumn:remove']"-->
<!--        >删除</el-button>-->
<!--      </el-col>-->
<!--      <el-col :span="1.5">-->
<!--        <el-button-->
<!--          type="warning"-->
<!--          plain-->
<!--          icon="el-icon-download"-->
<!--          size="mini"-->
<!--          @click="handleExport"-->
<!--          v-hasPermi="['dbz:changeColumn:export']"-->
<!--        >导出</el-button>-->
<!--      </el-col>-->
<!--      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>-->
<!--    </el-row>-->

    <el-table v-loading="loading" :data="columnList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" v-if="false"/>
      <el-table-column label="自增主键" align="center" prop="id" v-if="false"/>
      <el-table-column label="主题信息" align="center" sortable min-width="14%">
        <template slot-scope="scope">
          <span>{{ scope.row.schemaChangeTopic + '_' + scope.row.partition + '_' + scope.row.offset + '_' + scope.row.seqNo}}</span>
        </template>
      </el-table-column>
      <el-table-column label="字段顺序" align="center" prop="position" sortable min-width="8%"/>
      <el-table-column label="表名称" align="center" prop="tableName" sortable min-width="12%"/>
      <el-table-column label="列名称" align="center" prop="name" sortable min-width="14%"/>
<!--      <el-table-column label="jdbc类型" align="center" prop="jdbcType" />-->
<!--      <el-table-column label="本地名称" align="center" prop="nativeType" />-->
      <el-table-column label="类型名称" align="center" prop="typeName" sortable min-width="10%"/>
<!--      <el-table-column label="类型说明" align="center" prop="typeExpression" />-->
<!--      <el-table-column label="字符集" align="center" prop="charsetName" />-->
      <el-table-column label="长度" align="center" prop="length" sortable min-width="8%"/>
      <el-table-column label="精度" align="center" prop="scale" min-width="8%"/>
      <el-table-column label="是否可空" align="center" prop="optional" sortable min-width="8%">
        <template slot-scope="scope">
          <el-checkbox true-label="1" false-label="0" v-model="scope.row.optional" :disabled="true"></el-checkbox>
        </template>
      </el-table-column>
<!--      <el-table-column label="是否自增" align="center" prop="autoIncremented" />-->
<!--      <el-table-column label="${comment}" align="center" prop="generated" />-->
      <el-table-column label="主键序号" align="center" prop="keySeq" sortable min-width="8%" >
        <template slot-scope="scope">
          <span v-if="scope.row.keySeq" class="key-num-circle">
            {{ scope.row.keySeq }}
          </span>
        </template>
      </el-table-column>
      <el-table-column label="注释" align="center" prop="comment" min-width="10%"/>
<!--      <el-table-column label="默认值" align="center" prop="defaultValueExpression" />-->
<!--      <el-table-column label="枚举" align="center" prop="enumValues" />-->
<!--      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">-->
<!--        <template slot-scope="scope">-->
<!--          <el-button-->
<!--            size="mini"-->
<!--            type="text"-->
<!--            icon="el-icon-edit"-->
<!--            @click="handleUpdate(scope.row)"-->
<!--            v-hasPermi="['dbz:changeColumn:edit']"-->
<!--          >修改</el-button>-->
<!--          <el-button-->
<!--            size="mini"-->
<!--            type="text"-->
<!--            icon="el-icon-delete"-->
<!--            @click="handleDelete(scope.row)"-->
<!--            v-hasPermi="['dbz:changeColumn:remove']"-->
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

    <!-- 添加或修改结构跟踪字段信息对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">

      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listColumn, getColumn, delColumn, addColumn, updateColumn } from "@/api/dbz/schemaChangeColumn";
import {listCluster} from "@/api/dbz/cluster";

export default {
  name: "Column",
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
      // 结构跟踪字段信息表格数据
      columnList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        parentId: null,
        name: null,
        jdbcType: null,
        nativeType: null,
        typeName: null,
        typeExpression: null,
        charsetName: null,
        length: null,
        scale: null,
        position: null,
        optional: null,
        autoIncremented: null,
        generated: null,
        comment: null,
        defaultValueExpression: null,
        enumValues: null,
        keySeq: null,
        parentUniqueKey: null,
        clusterId: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        parentId: [
          { required: true, message: "父表主键不能为空", trigger: "blur" }
        ],
        name: [
          { required: true, message: "列名称不能为空", trigger: "blur" }
        ],
        position: [
          { required: true, message: "字段顺序不能为空", trigger: "blur" }
        ],
        optional: [
          { required: true, message: "是否可选不能为空", trigger: "blur" }
        ],
        autoIncremented: [
          { required: true, message: "是否自增不能为空", trigger: "blur" }
        ],
      },
      clusterList: [],
      parentId: null,
      parentUniqueKey: null,
    };
  },
  created() {
    this.queryParams.parentId = this.$route.params.id;
    this.queryParams.parentUniqueKey = this.$route.params.uniqueKey;

    // 如果 parentId 或 parentUniqueKey 未定义，则尝试从 input 参数中获取
    if (!this.queryParams.parentId || !this.queryParams.parentUniqueKey) {
      const inputParam = this.$route.params.input;
      if (inputParam) {
        const [parentId, parentUniqueKey, clusterId] = inputParam.split("@");
        if (parentId) {
          this.queryParams.parentId = parentId;
          this.parentId = parentId;
        }
        if (parentUniqueKey) {
          this.queryParams.parentUniqueKey = parentUniqueKey;
          this.parentUniqueKey = parentUniqueKey;
        }
        if (clusterId) {
          this.queryParams.clusterId = clusterId;
        }
      } else {
        console.error('未提供有效的 input 参数');
      }
    }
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
    /** 查询结构跟踪字段信息列表 */
    getList() {
      this.loading = true;
      if (this.queryParams.parentUniqueKey !== this.parentUniqueKey) {
        this.queryParams.parentId = null;
        [this.queryParams.schemaChangeTopic,
          this.queryParams.partition,
          this.queryParams.offset,
          this.queryParams.seqNo] = this.queryParams.parentUniqueKey.split('_');
      }
      listColumn(this.queryParams).then(response => {
        this.columnList = response.rows;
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
        parentId: null,
        name: null,
        jdbcType: null,
        nativeType: null,
        typeName: null,
        typeExpression: null,
        charsetName: null,
        length: null,
        scale: null,
        position: null,
        optional: null,
        autoIncremented: null,
        generated: null,
        comment: null,
        defaultValueExpression: null,
        enumValues: null,
        keySeq: null,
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
      this.title = "添加结构跟踪字段信息";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getColumn(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改结构跟踪字段信息";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateColumn(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addColumn(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除结构跟踪字段信息编号为"' + ids + '"的数据项？').then(function() {
        return delColumn(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('dbz/change_column/export', {
        ...this.queryParams
      }, `changeColumns_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
<style lang="scss">
.key-num-circle {
  display: inline-block;
  font-weight: bold;
  color: white;
  background-color: gold;
  padding: 4px; /* 适当的内边距，使内容位于圆形中心 */
  border-radius: 50%; /* 圆形边框 */
  text-align: center; /* 使文本居中 */
  width: 20px; /* 固定宽度和高度，确保是圆形 */
  height: 20px; /* 固定宽度和高度，确保是圆形 */
  line-height: 12px; /* 控制行高，使文本在圆形中居中 */
}
</style>
