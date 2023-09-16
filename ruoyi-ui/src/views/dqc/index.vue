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
        <div slot="header"><span><i class="el-icon-data-line"></i> 任务耗时统计</span></div>
        <div class="el-table el-table--enable-row-hover el-table--medium">
          <div ref="initTaskTime" style="height: 600px" />
        </div>
      </el-card>
    </el-col>

    <el-col :span="24" class="card-box">
      <el-select v-model="queryParams2.taskMode" placeholder="任务分类" clearable
                 @change="selectTaskMode2()">
        <el-option
          v-for="taskMode in taskModeList"
          :key="taskMode.value"
          :label="taskMode.label"
          :value="taskMode.value"
        />
      </el-select>
      <el-card>
        <div slot="header"><span><i class="el-icon-data-line"></i> 任务耗时统计</span></div>
        <div class="el-table el-table--enable-row-hover el-table--medium">
          <div ref="taskPerType" style="height: 600px" />
        </div>
      </el-card>
    </el-col>
  </div>
</template>
<script>
import { getTaskTime, getTaskTimePerTypeList } from "@/api/dqc/task";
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
          {value: "total", label: "总和"},
      ],
      taskModeList: [
          {value: "init", label: "历史任务"},
          {value: "increment", label: "增量任务"},
      ],
      queryParams: {
          taskMode: "init",
          taskType: "dup_task",
      },
      queryParams2: {
        taskMode: "init"
      }
    }
  },
  created() {
    this.getList();
    this.getList2();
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
        }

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
    getList2() {
      getTaskTimePerTypeList(this.queryParams2).then((response) => {
        this.$modal.closeLoading();

        const batchList = [];
        for(let i = 0; i<response.rows.length; i++){
          batchList.push(response.rows[i].batchNo);
        }

        const series = [];
        for (let i=0; i<response.rows[0].typeList.length; i++) {
          const data = [];
          for (let j=0; j<response.rows.length; j++) {
            data.push(response.rows[j].timeList[i]);
          }
          series.push({
            name: response.rows[0].typeList[i],
            type: 'bar',
            stack: 'total',
            label: {
              show: true
            },
            emphasis: {
              focus: 'series'
            },
            data: data
          });
        }

          this.taskPerType = echarts.init(this.$refs.taskPerType);
          this.taskPerType.setOption( {
            tooltip: {
              trigger: 'axis',
              axisPointer: {
                // Use axis to trigger tooltip
                type: 'shadow' // 'shadow' as default; can also be 'line' or 'shadow'
              }
            },
            legend: {},
            grid: {
              left: '3%',
              right: '4%',
              bottom: '3%',
              containLabel: true
            },
            xAxis: {
              type: 'value',
              interval: 3600000,
              axisLabel: {
                show: true,
                formatter: (value) => {
                  return (Math.round(value / 36000) / 100)
                }
              }
            },
            yAxis: {
              type: 'category',
              data: batchList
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
    },
    selectTaskMode2() {
      this.getList2();
      this.openLoading();
    }
  }
};
</script>
