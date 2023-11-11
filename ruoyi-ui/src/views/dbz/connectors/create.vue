<template>
  <div class="app-container">
    <el-steps :active="step" space="100px" simple>
      <el-step title="基本信息"></el-step>
      <el-step title="编辑配置"></el-step>
      <el-step title="测试&确认"></el-step>
    </el-steps>

    <el-form ref="form" label-position="right" :model="form" :rules="rules"
             size="small" label-width="100px" style="margin-top: 25px">
      <div v-show="step == 0">
        <el-row>
          <el-col :span="12">
            <el-form-item label="名称" prop="name">
              <el-input v-model="form.name" placeholder="请输入名称" clearable></el-input>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="插件" prop="plugin">
              <el-select v-model="form.plugin" placeholder="请选择插件" clearable>
                <el-option
                  v-for="item in pluginList"
                  :key="item.id"
                  :label="item.name"
                  :value="item.id"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="数据源" prop="datasource">
              <el-select v-model="form.datasource" placeholder="请选择插件" clearable>
                <el-option
                  v-for="item in databaseList"
                  :key="item.id"
                  :label="item.name"
                  :value="item.id"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="采集范围">
              <el-checkbox v-model="itemExpand" @change="handleCheckedTreeExpand($event)">展开/折叠</el-checkbox>
              <el-checkbox v-model="itemNodeAll" @change="handleCheckedTreeNodeAll($event)">全选/全不选</el-checkbox>
              <el-checkbox v-model="form.checkStrictly" @change="handleCheckedTreeConnect($event)">父子联动</el-checkbox>
              <el-tree
                class="tree-border"
                :data="itemOptions"
                show-checkbox
                ref="item"
                node-key="id"
                :check-strictly="!form.checkStrictly"
                empty-text="加载中，请稍候"
                :props="defaultProps"
              ></el-tree>
            </el-form-item>
          </el-col>
        </el-row>
      </div>
    </el-form>
  </div>
</template>

<script>
import { listPlugin } from "@/api/dbz/plugin";
import { listDatabase } from "@/api/dbz/mcdatabase";

export default {
  name: "Create",
  data() {
    return {
      step: 0,
      // 插件列表
      pluginList: [],
      // 数据源列表
      databaseList:[],
      itemExpand: false,
      itemNodeAll: false,
      itemOptions: [],
      // 表单参数
      form: {
        name: "",
        checkStrictly: true
      },
      defaultProps: {
        children: "children",
        label: "label"
      },
      // 表单校验
      rules: {
        name: [
          { required: true, message: "名称不能为空", trigger: "blur" }
        ],
        plugin: [
          { required: true, message: "插件不能为空", trigger: "change" }
        ],
        datasource: [
          { required: true, message: "数据源不能为空", trigger: "change" }
        ],
      }
    }
  },
  created() {
    this.getPlugins();
    this.getDatabases();
    this.itemOptions = [{ id: 1, label: 'db1', children: [{id: 10, label: 'table1'},{id:11, label: 'table2'}]},
      { id: 2, label: 'db2', children: [{id: 12, label: 'table3'},{id:13, label: 'table4'}]}]
  },
  methods: {
    getPlugins() {
      listPlugin().then(response => {
        this.pluginList = response.rows;
      });
    },
    getDatabases() {
      listDatabase().then(response => {
        this.databaseList = response.rows;
      });
    },
    // 树权限（展开/折叠）
    handleCheckedTreeExpand(value) {
      let treeList = this.itemOptions;
      for (let i = 0; i < treeList.length; i++) {
        this.$refs.item.store.nodesMap[treeList[i].id].expanded = value;
      }
    },
    // 树权限（全选/全不选）
    handleCheckedTreeNodeAll(value) {
      this.$refs.item.setCheckedNodes(value ? this.itemOptions: []);
    },
    // 树权限（父子联动）
    handleCheckedTreeConnect(value) {
      this.item.checkStrictly = value ? true: false;
    },
  }
}
</script>
