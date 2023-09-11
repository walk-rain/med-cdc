<template>
  <div class="app-container">
    <el-col :span="24" class="card-box">
      <el-select v-model="queryParams.taskMode" placeholder="任务分类" clearable
                 @change="selectTaskMode()">
        <el-option
          v-for="taskMode in taskModeList"
          :key="taskMode.value"
          :label="taskMode.label"
          :value="taskMode.value"
        />
      </el-select>
      <el-select v-model="queryParams.taskType" placeholder="任务分类" clearable
                 @change="selectTaskType()">
        <el-option
          v-for="taskType in taskTypeList"
          :key="taskType.value"
          :label="taskType.label"
          :value="taskType.value"
        />
      </el-select>
      <el-card>
        <div slot="header"><span><i class="el-icon-pie-chart"></i> 命令统计</span></div>
        <div class="el-table el-table--enable-row-hover el-table--medium">
          <div ref="initTaskTime" style="height: 600px" />
        </div>
      </el-card>
    </el-col>
  </div>
</template>
<script>
import { getTaskTime } from "@/api/dqc/task";
import * as echarts from "echarts";

export default {
  name: "DqcTask",
  data() {
    return {
      // 统计命令信息
      initTaskTime: null,
      taskTypeList: [
          {value: "dup_task", label: "去重任务"},
          {value: "table_count", label: "数据量计算"},
          {value: "rule_task", label: "规则校验"},
          {value: "rule_after_task", label: "规则校验结果处理"},
          {value: "sql_task", label: "关联校验"},
          {value: "table_statistics", label: "基于表的统计"},
          {value: "rule_statistics", label: "基于规则的统计"},
          {value: "field_statistics", label: "基于字段的统计"},
          {value: "level_statistics", label: "基于字段级别统计"},
      ],
      taskModeList: [
          {value: "init", label: "历史任务"},
          {value: "increment", label: "增量任务"},
      ],
      queryParams: {
          taskMode: "init",
          taskType: "dup_task",
      }
    }
  },
  created() {
    this.getList();
    this.openLoading();
  },
  methods: {
    /** 查缓存询信息 */
    getList() {
      getTaskTime(this.queryParams).then((response) => {
        this.$modal.closeLoading();

        console.log(response.rows)

        const batchList = [];
        const series = [];

        for(let i = 0; i<response.rows.length; i++){
          batchList.push(response.rows[i].batchNo);
          series.push({
            name: response.rows[i].batchNo,
            type: 'line',
            smooth: true,
            data: response.rows[i].timeList
          });
        };

        console.log(batchList);
        console.log(series);

        this.initTaskTime = echarts.init(this.$refs.initTaskTime);
        this.initTaskTime.setOption({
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
            type: 'value',
            interval: 1800000,
            axisLabel: {
                show: true,
                formatter: (value) => {
                    return (Math.round(value / 36000) / 100) + ' 小时'
                }
            }
          },
          series: series
        });
      });
    },
    // 打开加载层
    openLoading() {
      this.$modal.loading("正在加载数据，请稍候！");
    },
    selectTaskType() {
        this.getList();
        this.openLoading();
    },
    selectTaskMode() {
        this.getList();
        this.openLoading();
    }
  }
};
</script>
