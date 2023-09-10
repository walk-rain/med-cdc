<template>
  <div class="app-container">
    <el-col :span="24" class="card-box">
      <el-card>
        <div slot="header"><span><i class="el-icon-pie-chart"></i> 命令统计</span></div>
        <div class="el-table el-table--enable-row-hover el-table--medium">
          <div ref="initTaskTime" style="height: 840px" />
        </div>
      </el-card>
    </el-col>
  </div>
</template>
<script>
import { getTaskTimeByType } from "@/api/dqc/task";
import * as echarts from "echarts";
export default {
  name: "DqcTask",
  data() {
    return {
      // 统计命令信息
      initTaskTime: null
    }
  },
  created() {
    this.getList();
    this.openLoading();
  },
  methods: {
    /** 查缓存询信息 */
    getList() {
      getTaskTimeByType("sql_task").then((response) => {
        this.$modal.closeLoading();

        console.log(response.rows)

        const batchList = [];
        const series = [];

        for(let i = 0; i<response.rows.length; i++){
          batchList.push(response.rows[i].batchNo);
          series.push({
            name: response.rows[i].batchNo,
            type: 'line',
            stack: 'Total',
            data: response.rows[i].timeList
          });
        };

        console.log(batchList);
        console.log(series);

        this.initTaskTime = echarts.init(this.$refs.initTaskTime);
        this.initTaskTime.setOption({
          title: {
            text: 'Stacked Line'
          },
          tooltip: {
            trigger: 'axis'
          },
          legend: {
            data: batchList
          },
          grid: {
            left: '3%',
            right: '4%',
            bottom: '3%',
            containLabel: true
          },
          toolbox: {
            feature: {
              saveAsImage: {}
            }
          },
          xAxis: {
            type: 'category',
            boundaryGap: false,
            data: response.rows[0].tableList
          },
          yAxis: {
            type: 'value'
          },
          series: series
        });
      });
    },
    // 打开加载层
    openLoading() {
      this.$modal.loading("正在加载数据，请稍候！");
    }
  }
};
</script>
