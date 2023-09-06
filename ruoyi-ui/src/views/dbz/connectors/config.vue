<template>
  <div class="app-container">
<!--    <h4 class="form-header h4">详细信息</h4>-->
    <div style='position: relative;'>
      <el-tabs v-model="activeName" @tab-click="handleClick">

        <el-tab-pane label="概览" name="first">

          <div style="margin-top: 25px">
            <el-row :gutter="50">
              <el-col :span="4">
                <div>
                  <el-statistic title="全部">
                    <template style="font-size: 60px" slot="formatter"> {{taskStatistics.totalNum}} </template>
                  </el-statistic>
                </div>
              </el-col>
              <el-col :span="4">
                <div>
                  <el-statistic title="运行">
                    <template style="font-size: 60px" slot="formatter"> {{taskStatistics.runningNum}} </template>
                  </el-statistic>
                </div>
              </el-col>
              <el-col :span="4">
                <div>
                  <el-statistic title="失败">
                    <template style="font-size: 60px" slot="formatter"> {{taskStatistics.failedNum}} </template>
                  </el-statistic>
                </div>
              </el-col>
              <el-col :span="4">
                <div>
                  <el-statistic title="暂停">
                    <template style="font-size: 60px" slot="formatter"> {{taskStatistics.pausedNum}} </template>
                  </el-statistic>
                </div>
              </el-col>
            </el-row>
          </div>

          <el-table v-loading="loading" :data="taskList" style="margin-top: 25px">
            <el-table-column label="状态" align="center" prop="state" />
            <el-table-column label="任务ID" align="center" prop="workerId" />
          </el-table>

        </el-tab-pane>

        <el-tab-pane label="配置" name="second">

          <el-form ref="form" :model="form" label-width="80px" style="margin-top: 25px">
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

        </el-tab-pane>

      </el-tabs>

      <el-button size='mini' style='position: absolute;right:220px;top:5px;'>暂停</el-button>
      <el-button size='mini' style='position: absolute;right:150px;top:5px;'>恢复</el-button>
      <el-button size='mini' style='position: absolute;right:80px;top:5px;'>重启</el-button>
      <el-button size='mini' style='position: absolute;right:10px;top:5px;'>删除</el-button>
    </div>
  </div>
</template>

<script>
  import {getInfo, getStatus} from "@/api/dbz/config";

  export default {
      name: "Config",
      data() {
          return {
              loading: true,
              taskList: [],
              taskStatistics: {
                  totalNum: 0,
                  runningNum: 0,
                  failedNum: 0,
                  pausedNum: 0
              },
              activeName: "first",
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
                      // this.configMap = response.data.configMap
                      const keyName = "configMap"
                      this.configMap = response.data[keyName]
                      this.configType = response.data.type
                      for (const key in this.configMap) {
                          console.log(key)
                          console.log(this.configMap[key])
                      }
                  }
              });
              getStatus(name).then((response) => {
                  if (response.data) {
                      console.log(response.data)
                      this.taskStatistics.totalNum = response.data.totalNum
                      this.taskStatistics.runningNum = response.data.runningNum
                      this.taskStatistics.failedNum = response.data.failedNum
                      this.taskStatistics.pausedNum = response.data.pausedNum
                      this.taskList = response.data.tasks
                  };
                  this.loading = false;
              });
          }
      },
      methods: {
        handleClick(tab, event) {
          // console.log(tab, event);
        }
      }
  }
</script>
<style lang="scss">
.like {
  cursor: pointer;
  font-size: 25px;
  display: inline-block;
}
</style>
