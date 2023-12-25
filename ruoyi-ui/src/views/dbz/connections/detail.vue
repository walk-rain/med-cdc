<template>
  <div class="app-container">
    <div>
      <el-card>
        <div slot="header" class="clearfix">
          <span>数据库版本</span>
        </div>
        <div>
          <el-row>
            <el-col :span="12">
              <el-form :model="oracleInfo" label-width="120px">
                <el-form-item label="类型">
                  {{ oracleInfo.dbType }}
                </el-form-item>
                <el-form-item label="版本号">
                  {{ oracleInfo.shortName }}
                </el-form-item>
                <el-form-item label="详细">
                  {{ oracleInfo.fullName }}
                </el-form-item>
              </el-form>
            </el-col>
          </el-row>
        </div>
      </el-card>
    </div>
    <div>
      <el-row>
        <el-card>
          <div slot="header" class="clearfix">
            <span>日志配置</span>
          </div>
          <div>
            <el-table v-loading="loading" :data="logConfig">
              <el-table-column label="归档模式" align="center" prop="logMode"/>
              <el-table-column label="最小附加日志" align="center" prop="logMin"/>
              <el-table-column label="附加日志(主键)" align="center" prop="logPK" />
              <el-table-column label="附加日志(唯一键)" align="center" prop="logUI" />
              <el-table-column label="附加日志(外键)" align="center" prop="logFK" />
              <el-table-column label="附加日志(所有列)" align="center" prop="logALL" />
            </el-table>
          </div>
        </el-card>
      </el-row>
    </div>
  </div>
</template>
<script>
import { getVersion, getConfig } from "@/api/dbz/databaseinfo"
import {listSystem} from "@/api/dbz/mcsystem";
  export default {
    name: "DbDetail",
    data() {
      return {
        loading: true,
        logConfig: [],
        dbId: null,
        oracleInfo: {
          dbType: "",
          shortName: "",
          fullName: ""
        },
      }
    },
    created() {
      this.dbId = this.$route.params.dbId;
      this.fetchOracleVersion();
      listSystem().then(response => {
        this.systemList = response.rows
      })
      this.fetchOracleLogConfig();
    },
    methods: {
      fetchOracleVersion() {
        // 调用后端接口获取 Oracle 版本信息
        if (this.dbId) {
          getVersion(this.dbId).then(response => {
            this.oracleInfo = response.data
          });
        }
      },
      fetchOracleLogConfig() {
        if (this.dbId) {
          getConfig(this.dbId).then(response => {
            this.logConfig.push(response.data)
            this.loading = false;
          });
        }
      }
    },
  }
</script>
