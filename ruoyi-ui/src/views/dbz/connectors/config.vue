<template>
  <div class="app-container">
<!--    <h4 class="form-header h4">详细信息</h4>-->
    <div style='position: relative;'>
      <el-tabs v-model="activeName" @tab-click="handleClick">
        <el-tab-pane label="概览" name="first"></el-tab-pane>
        <el-tab-pane label="配置" name="second"></el-tab-pane>
      </el-tabs>
      <el-button size='mini' style='position: absolute;right:220px;top:5px;'>暂停</el-button>
      <el-button size='mini' style='position: absolute;right:150px;top:5px;'>恢复</el-button>
      <el-button size='mini' style='position: absolute;right:80px;top:5px;'>重启</el-button>
      <el-button size='mini' style='position: absolute;right:10px;top:5px;'>删除</el-button>
    </div>
    <el-form ref="form" :model="form" label-width="80px">
      <div v-for="(value, key) in configMap" :key="key">
        <el-row>
          <el-col :span="8" :offset="2">
            <el-form-item :label="key" label-width="auto">
              <el-input v-bind:value="value"></el-input>
            </el-form-item>
          </el-col>
        </el-row>
      </div>
      <el-button type="primary" @click="">应用</el-button>
      <el-button @click="">取消</el-button>
    </el-form>
  </div>
</template>

<script>
  import {getInfo} from "@/api/dbz/config";

  export default {
      name: "Config",
      data() {
          return {
              activeName: "用户管理",
              configMap: {},
              configType: "",
              form: {}
          };
      },
      created() {
          const name = this.$route.params && this.$route.params.name;
          if (name) {
              getInfo(name).then((response) => {
                  if (response.data) {
                      this.configMap = response.data.configMap
                      this.configType = response.data.type
                      for (const key in this.configMap) {
                          console.log(key)
                          console.log(this.configMap[key])
                      }
                  }
              });
          }
      }
  }
</script>
