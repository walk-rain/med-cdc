<template>
  <div class="app-container">
    <el-steps :active="step" space="100px" simple>
      <el-step title="基本信息"></el-step>
      <el-step title="编辑配置"></el-step>
      <el-step title="测试&确认"></el-step>
    </el-steps>

    <el-form ref="form" label-position="right" :model="form" :rules="rules"
             size="small" :label-width="getLabelWidth()" style="margin-top: 25px">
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
              <el-select v-model="form.plugin" placeholder="请选择插件" clearable
                         @change="handlePluginChange">
                <el-option
                  v-for="item in pluginList"
                  :key="item.id"
                  :label="item.name"
                  :value="item.id"
                  :item="item"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="类型" prop="type">
              <el-radio-group v-model="form.type" :disabled="!!this.form.plugin">
                <el-radio
                  v-for="type in typeList"
                  :key="type.value"
                  :label="type.value"
                >{{type.value}}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="数据源" prop="datasource">
              <el-select v-model="form.datasource" placeholder="请选择插件" clearable
                         @change="handleDatasourceChange"
                         @clear="handleDatasourceClear">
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
            <el-form-item label="采集范围" v-if="form.type === 'source'">
              <el-checkbox v-model="itemExpand" @change="handleCheckedTreeExpand($event)">展开/折叠</el-checkbox>
              <el-checkbox v-model="itemNodeAll" @change="handleCheckedTreeNodeAll($event)">全选/全不选</el-checkbox>
              <el-checkbox v-model="form.checkStrictly" @change="handleCheckedTreeConnect($event)">父子联动</el-checkbox>
              <el-input
                placeholder="输入关键字进行过滤"
                v-model="filterText">
              </el-input>
              <el-tree
                class="tree-border"
                max-height="300px"
                :data="itemOptions"
                show-checkbox
                ref="item"
                node-key="id"
                :check-strictly="!form.checkStrictly"
                empty-text="加载中，请稍候"
                :props="defaultProps"
                @node-click="handleNodeClick"
                :filter-node-method="filterNode"
              ></el-tree>
            </el-form-item>
          </el-col>
        </el-row>
      </div>

      <div v-show="step == 1">
        <el-form-item v-for="(value, key) in form.properties" prop="properties"
                      :key="key" :label="key" :required="form.isRequiredMap && form.isRequiredMap[key]">
<!--          :rules="[{ required: true, message: '名称不能为空', trigger: 'blur' }]"-->
          <el-row :gutter="10">
            <el-col :span="12">
              <el-input clearable v-model="form.properties[key]"/>
            </el-col>
            <el-col :span="4">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-delete"
                @click="handleDeleteProperty(key)"
              >删除</el-button>
            </el-col>
          </el-row>
        </el-form-item>

        <el-form-item>
          <el-row>
            <el-col :span="2">
              <el-button @click="addDomain">新增属性</el-button>
            </el-col>
            <el-col :span="10">
              <el-select v-model="form.newPropertyName"
                         placeholder="请选择或输入要新增的属性名"
                         clearable
                         filterable
                         allow-create>
                <el-option
                  v-for="(value, key) in form.others"
                  :key="key"
                  :label="key"
                  :value="key"
                />
              </el-select>
            </el-col>
          </el-row>
        </el-form-item>
      </div>

      <div v-show="step == 2">
        <!--              <code class="hljs" v-html="highlightedCode(configJson, 'json')"></code>-->
        <el-input
          v-model="form.json"
          :autosize="{ minRows: 2, maxRows: 50 }"
          type="textarea"
          placeholder="Please input"
        />
      </div>

    </el-form>
    <div slot="footer" class="dialog-footer" style="margin-top: 12px;">
      <el-button v-if="step >= 1" @click="prev">上一步</el-button>
      <el-button v-if="step < 2" style="margin-top: 12px;" @click="next">下一步</el-button>
      <el-button v-else type="primary" @click="submit">确 定</el-button>
      <el-button @click="cancel">取 消</el-button>
    </div>
    <div v-show="step == 2" v-if="responseBody" style="margin-top: 12px;">
      <el-input
        v-model="responseBody"
        :autosize="{ minRows: 2, maxRows: 50 }"
        type="textarea"
      />
    </div>
  </div>
</template>

<script>
import { listPlugin } from "@/api/dbz/plugin";
import { listDatabase } from "@/api/dbz/mcdatabase";
import { listAllTables , listProperties } from "@/api/dbz/create"
import {create, update} from "@/api/dbz/config";

export default {
  name: "Create",
  data() {
    return {
      step: 0,
      clusterId: "",
      // 插件列表
      pluginList: [],
      // 被选中的插件
      selectedPlugin: {},
      // 数据源列表
      databaseList:[],
      itemExpand: false,
      itemNodeAll: false,
      itemOptions: [],
      typeList: [{ value: "source" } , { value: "sink" }],
      // 表单参数
      form: {
        name: "",
        type: "",
        checkStrictly: true,
        properties: {},
        others: new Map(),
        newPropertyName: "",
        isRequiredMap: "",
        json: ""
      },
      filterText: '',
      defaultProps: {
        children: "tables",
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
      },
      queryParams: {
        name: "",
        pluginId: "",
        datasourceId: "",
        databases: [],
        tables: []
      },
      responseBody: null
    }
  },
  created() {
    const clusterId = this.$route.params && this.$route.params.id;
    if (clusterId) {
      this.clusterId = clusterId;
    }
    this.getPlugins();
    this.getDatabases();
  },
  watch: {
    filterText(val) {
      this.$refs.item.filter(val);
    }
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
    getLabelWidth() {
      if (this.step === 1) {
        return "300px";
      } else {
        return "100px";
      }
    },
    filterNode(value, data) {
      if (!value) return true;
      return data.label.indexOf(value) !== -1;
    },
    handleDatasourceChange() {
      if ((this.form.datasource) && (this.form.type === "source")) {
        listAllTables(this.form.datasource).then(response => {
          console.log(response)
          this.itemOptions = response.data
        });
      }
    },
    handleDatasourceClear() {
      this.itemOptions = [];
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
    // 所有节点数据
    getAllCheckedKeys() {
      // 目前被选中的节点
      // let checkedKeys = this.$refs.item.getCheckedKeys();
      if (this.$refs.item) {
        let nodes = this.$refs.item.getCheckedNodes();
        nodes.forEach(value => {
          // console.log(value.isLeaf)
          let self = this.$refs.item.getNode(value.id);
          // console.log(self.parent)
          if (self.parent && self.parent.label) {
            // console.log(self.parent.label + "." + self.label)
            this.queryParams.tables.push(self.parent.label + "." + self.label)
          } else {
            this.queryParams.databases.push(self.label)
          }
          //
        })

        // 半选中的节点
        // let halfCheckedKeys = this.$refs.item.getHalfCheckedKeys();
        // console.log(halfCheckedKeys)
        // checkedKeys.unshift.apply(checkedKeys, halfCheckedKeys);
        // console.log(checkedKeys)
        // console.log(halfCheckedKeys.concat(checkedKeys))
        let halfCheckedNodes = this.$refs.item.getHalfCheckedNodes();
        halfCheckedNodes.forEach(value => {
          let self = this.$refs.item.getNode(value.id);
          if (self.parent && self.parent.label) {
          } else {
            this.queryParams.databases.push(self.label)
          }
        })
      }
    },
    // 点击节点的时候触发事件
    handleNodeClick(nodes, node, self) {
      console.log(node)
      console.log(node.parent)
      // 如果不是根节点
      if (node.parent) {
        console.log(node.parent)
      }
    },
    submit() {
      this.responseBody = null
      const clusterId = this.clusterId
      const configJson = this.form.json
      this.$modal.confirm('是否确认新增').then(function() {
        return create({ id: clusterId, configJson: configJson });
      }).then((response) => {
        if (response.data.good) {
          this.$modal.msgSuccess("新增成功");
          this.$store.dispatch("tagsView/delView", this.$route);
          this.$router.push("/dbz/cluster-check/connectors/" + this.clusterId);
        } else {
          this.$modal.msgError("新增失败：" + response.data.code)
        }
        // this.$router.push("/dbz/cluster-check/connectors/" + clusterId);
        console.log(response)
        this.responseBody = JSON.stringify(JSON.parse(response.data.msg), null, 4)
      }).catch(() => {});
    },
    cancel() {
      this.$store.dispatch("tagsView/delView", this.$route);
      this.$router.push("/dbz/cluster-check/connectors/" + this.clusterId);
    },
    next() {
      if (this.step === 0) {
        this.getProperties();
      } else if (this.step === 1) {
        this.form.json = JSON.stringify({ name: this.form.properties.name, config: this.form.properties }, null, 4)
        this.responseBody = null
      }
      if (this.step++ > 2) this.step = 0;
    },
    prev() {
      if (this.step === 2) {
        this.form.properties = JSON.parse(this.form.json).config;
      }
      this.step--;
    },
    handleDeleteProperty(key) {
      delete this.form.properties[key]
      this.$forceUpdate()
    },
    addDomain() {
      if (typeof this.form.newPropertyName  == 'string' && this.form.newPropertyName.length > 0) {
        this.$set(this.form.properties, this.form.newPropertyName, "")
        this.$forceUpdate()
        console.log(this.form.properties)
      }
    },
    resetQueryParam() {
      this.queryParams = {
        name: "",
        pluginId: "",
        datasourceId: "",
        databases: [],
        tables: []
      }
    },
    getProperties() {
      this.resetQueryParam()
      this.queryParams.name = this.form.name;
      this.queryParams.pluginId = this.form.plugin;
      this.queryParams.datasourceId = this.form.datasource;
      this.getAllCheckedKeys();
      console.log(this.queryParams);
      listProperties(this.queryParams).then(response => {
        const map = response.data.propertyMap;
        for(const key in map) {
          this.$set(this.form.properties, key, map[key])
        }
        this.form.others = response.data.othersMap;
        this.form.isRequiredMap = response.data.isRequiredMap
      });
    },
    handlePluginChange(value) {
      const selectedPlugin = this.pluginList.find(item => item.id === value);
      if (selectedPlugin) {
        this.selectedPlugin = selectedPlugin
        this.form.type = this.selectedPlugin.type
      }
    }
  }
}
</script>
