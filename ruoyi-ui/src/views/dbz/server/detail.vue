<template>
  <div class="app-container">
    <el-row>
      <el-col :span="14" class="card-box">
        <el-card>
          <div slot="header">
            <span><i class="el-icon-monitor"></i> 文件系统信息</span>
          </div>
          <div class="el-table el-table--enable-row-hover el-table--medium">
            <table cellspacing="0" style="width: 100%">
              <thead class="custom-table-header">
              <tr>
                <th>文件系统</th>
                <th>类型</th>
                <th>大小</th>
                <th>已用</th>
                <th>可用</th>
                <th>使用率</th>
                <th>挂载点</th>
              </tr>
              </thead>
              <tbody>
              <tr v-for="item in fileSystems" :key="item.filesystem">
                <td class="el-table__cell is-leaf"><div class="cell">{{ item.filesystem }}</div></td>
                <td class="el-table__cell is-leaf"><div class="cell">{{ item.type }}</div></td>
                <td class="el-table__cell is-leaf"><div class="cell">{{ item.size }}</div></td>
                <td class="el-table__cell is-leaf"><div class="cell">{{ item.used }}</div></td>
                <td class="el-table__cell is-leaf"><div class="cell">{{ item.avail }}</div></td>
                <td class="el-table__cell is-leaf">
                  <div class="cell">
                    <el-progress
                      :text-inside="true"
                      :stroke-width="26"
                      :percentage="parseInt(item.usePercent)">
                    </el-progress>
                  </div>
                </td>
                <td class="el-table__cell is-leaf"><div class="cell">{{ item.mountedOn }}</div></td>
              </tr>
              </tbody>
            </table>
          </div>
        </el-card>
      </el-col>

      <el-col :span="10" class="card-box">
        <el-card>
          <div slot="header"><span><i class="el-icon-pie-chart"></i> CPU & 内存信息</span></div>
          <div class="el-table el-table--enable-row-hover el-table--medium">
            <div ref="cpuAndMemInfo" style="height: 420px" />
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import { getFileSystemInfo, getCpuUsageInfo, getMemoryUsageInfo } from "@/api/dbz/server";
import * as echarts from "echarts";

export default {
  name: "ServerDetail",
  data() {
    return {
      serverId: null,
      fileSystems: [],
      cpuAndMemInfo: null,
      cpuUsage: null,
      memoryUsage: null,
      // cache信息
      cache: []
    }
  },
  created() {
    this.serverId = this.$route.params.id;
    this.getList();
    this.openLoading();
  },
  methods: {
    /** 查缓存信息 */
    getList() {
      this.openLoading(); // 打开加载层

      // 使用 Promise.all 来等待 getCpuUsageInfo 和 getMemoryUsageInfo 都完成
      Promise.all([
        getCpuUsageInfo(this.serverId),
        getMemoryUsageInfo(this.serverId)
      ]).then(([cpuResponse, memoryResponse]) => {
        // 关闭加载层
        this.$modal.closeLoading();

        // 处理 CPU 使用信息
        this.cpuUsage = cpuResponse.data;

        // 处理内存使用信息
        this.memoryUsage = memoryResponse.data;

        // 初始化 ECharts 图表
        this.cpuAndMemInfo = echarts.init(this.$refs.cpuAndMemInfo, "macarons");

        // 设置图表配置
        this.cpuAndMemInfo.setOption({
          series: [
            {
              type: 'gauge',
              data: [
                // 内存使用率
                {
                  name: 'mem',
                  value: parseFloat(((this.memoryUsage.usedMemory / this.memoryUsage.totalMemory) * 100).toFixed(1)), // 保留1位小数
                  itemStyle: {
                    color: 'purple'
                  },
                  title: {
                    offsetCenter: ['-40%', '80%']
                  },
                  detail: {
                    offsetCenter: ['-40%', '95%']
                  }
                },
                // CPU 使用率
                {
                  name: 'cpu',
                  value: parseFloat((this.cpuUsage.systemUsage + this.cpuUsage.userUsage).toFixed(1)), // 保留1位小数
                  itemStyle: {
                    color: 'blue'
                  },
                  title: {
                    offsetCenter: ['40%', '80%']
                  },
                  detail: {
                    offsetCenter: ['40%', '95%']
                  }
                }
              ],
              detail: {
                width: 40,
                height: 14,
                fontSize: 14,
                color: '#fff',
                backgroundColor: 'auto',
                borderRadius: 3,
                formatter: '{value}%'
              },
              title: {
                fontSize: 20
              },
              progress: {
                show: true,
                overlap: true,
                roundCap: true
              },
              max: 100,
              min: 0
            }
          ]
        });
      }).catch(error => {
        console.error('Error loading CPU or memory data:', error);
        this.$modal.closeLoading(); // 确保发生错误时关闭加载层
      });

      // 继续获取文件系统信息
      getFileSystemInfo(this.serverId).then((response) => {
        this.fileSystems = response.data;
      });
    },

    // 打开加载层
    openLoading() {
      this.$modal.loading("正在加载缓存监控数据，请稍候！");
    }
  }
};
</script>

<style scoped>
.custom-table-header th {
  text-align: left;
  padding: 8px; /* 调整内边距，让布局更美观 */
}
</style>
