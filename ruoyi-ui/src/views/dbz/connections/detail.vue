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
  </div>
</template>
<script>
import { getVersion } from "@/api/dbz/databaseinfo"
import {listSystem} from "@/api/dbz/mcsystem";
  export default {
    name: "DbDetail",
    data() {
      return {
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
    },
  }
</script>
