<template>
  <div class="app-container">
    <h4 class="form-header h4">详细信息</h4>
    <el-form ref="form" :model="form" label-width="80px">
      <div v-for="(value, key) in configMap" :key="key">
        <el-row>
          <el-col :span="8" :offset="2">
            <el-form-item :label="key" >
              <el-input disabled>{{value}}</el-input>
            </el-form-item>
          </el-col>
        </el-row>
      </div>
    </el-form>
  </div>
</template>

<script>
  import {getInfo} from "@/api/dbz/config";

  export default {
      name: "Config",
      data() {
          return {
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
