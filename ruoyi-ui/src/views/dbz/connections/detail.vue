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
    <div>
      <el-row>
        <el-card>
          <div slot="header" class="clearfix">
            <span>用户列表</span>
          </div>
          <div>
            <el-table v-loading="userLoading" :data="users">
              <el-table-column label="用户名称" align="center" prop="userName"/>
              <el-table-column label="默认表空间" align="center" prop="defaultTablespace"/>
              <el-table-column label="占用空间(MB)" align="center" prop="usedSpaceMB" />
            </el-table>

            <pagination
              v-show="userTotal>0"
              :total="userTotal"
              :auto-scroll="false"
              :page.sync="userQueryParams.pageNum"
              :limit.sync="userQueryParams.pageSize"
              @pagination="fetchUsers"
            />
          </div>
        </el-card>
      </el-row>
    </div>

    <div>
      <el-row>
        <el-card>
          <div slot="header" class="clearfix">
            <span>表空间情况</span>
          </div>
          <div>
            <el-table v-loading="dbaFileLoading" :data="dbaFiles">
              <el-table-column label="物理文件名" align="center" prop="fileName"/>
              <el-table-column label="表空间名称" align="center" prop="tablespaceName"/>
              <el-table-column label="大小(MB)" align="center" prop="totalSpaceMB" />
              <el-table-column label="已使用(MB)" align="center" prop="usedSpaceMB" />
              <el-table-column label="使用率(%)" align="center" prop="usedPercent" />
            </el-table>

            <pagination
              v-show="dbaFileTotal>0"
              :total="dbaFileTotal"
              :auto-scroll="false"
              :page.sync="dbaFileQueryParams.pageNum"
              :limit.sync="dbaFileQueryParams.pageSize"
              @pagination="fetchDbaFiles"
            />
          </div>
        </el-card>
      </el-row>
    </div>
  </div>
</template>
<script>
import { getVersion, getConfig, getUsers, getDbaFiles } from "@/api/dbz/databaseinfo"
import { listAllSystem } from "@/api/dbz/mcsystem";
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
        userTotal: 0,
        userLoading: true,
        users: [],
        userQueryParams: {
          dbId: null,
          pageNum: 1,
          pageSize: 10,
        },
        dbaFileTotal: 0,
        dbaFileLoading: true,
        dbaFiles: [],
        dbaFileQueryParams: {
          dbId: null,
          pageNum: 1,
          pageSize: 10,
        }
      }
    },
    created() {
      this.dbId = this.$route.params.dbId;
      this.userQueryParams.dbId = this.dbId;
      this.fetchOracleVersion();
      listAllSystem().then(response => {
        this.systemList = response.data
      })
      this.fetchOracleLogConfig();
      this.fetchUsers();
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
      },
      fetchUsers() {
        if (this.dbId) {
          this.userLoading = true;
          getUsers(this.userQueryParams).then(response => {
            this.users = response.rows
            this.userTotal = response.total;
            this.userLoading = false;
          })
        }
      },
      fetchDbaFiles() {
        if (this.dbId) {
          this.dbaFileLoading = true;
          getDbaFiles(this.userQueryParams).then(response => {
            this.dbaFiles = response.rows
            this.dbaFileTotal = response.total;
            this.dbaFileLoading = false;
          })
        }
      }
    },
  }
</script>
