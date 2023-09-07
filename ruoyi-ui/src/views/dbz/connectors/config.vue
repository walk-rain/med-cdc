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


          <el-steps :active="step" finish-status="success">
            <el-step title="Edit connection"></el-step>
            <el-step title="Test and verify"></el-step>
          </el-steps>

          <el-form ref="form" label-position="top" :model="form" label-width="100px" style="margin-top: 25px">

            <div v-for="(value, key) in configMap" :key="key">
              <el-row>
                <el-col :span="8" :offset="2">
                  <el-form-item :label="key" label-width="auto">
                    <el-input v-bind:value="value"></el-input>
                  </el-form-item>
                </el-col>
              </el-row>
            </div>

            <el-form-item
              v-for="(domain, index) in form.domains"
              :label="'域名' + index"
              :key="domain.key"
              :prop="'domains.' + index + '.value'"
              :rules="{
                required: true, message: '域名不能为空', trigger: 'blur'
              }">
              <el-input v-model="domain.value"></el-input>
              <el-button @click.prevent="removeDomain(domain)">删除</el-button>
            </el-form-item>
            <el-form-item>
              <el-button @click="addDomain">新增域名</el-button>
            </el-form-item>
          </el-form>

          <el-button v-if="step >= 1" type="primary" @click="submitForm">应用</el-button>
          <el-button v-else style="margin-top: 12px;" @click="next">下一步</el-button>
          <el-button v-if="step >= 1" style="margin-top: 12px;" @click="prev">上一步</el-button>
          <el-button v-else @click="cancel">取消</el-button>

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
              connectorName: null,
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
              form: {
                domains: [{
                  value: ''
                }],
              },
              step: 0,
          };
      },
      created() {
          this.connectorName = this.$route.params && this.$route.params.name;
          this.getList();
      },
      methods: {
        getList() {
          if (this.connectorName) {
            getInfo(this.connectorName).then((response) => {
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
            getStatus(this.connectorName).then((response) => {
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
        handleClick(tab, event) {
          // console.log(tab, event);
        },
        next() {
          if (this.step++ > 1) this.step = 0;
        },
        prev() {
          this.step--;
        },
        cancel() {
          this.activeName = "first"
        },
        submitForm() {
          this.activeName = "first"
        },
        removeDomain(item) {
          const index = this.form.domains.indexOf(item);
          if (index !== -1) {
            this.form.domains.splice(index, 1)
          }
        },
        addDomain() {
          this.form.domains.push({
            value: '',
            key: Date.now()
          });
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
