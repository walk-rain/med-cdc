<template>
  <div class="app-container">
    <!-- 添加下拉选择框 -->
    <el-row>
      <el-col :span="12" class="card-box">
        <el-select v-model="clusterId" placeholder="请选择" @change="handleSelectChange">
          <el-option
            v-for="item in clusterList"
            :key="item.id"
            :label="item.clusterName"
            :value="item.id">
          </el-option>
        </el-select>
      </el-col>
    </el-row>

    <el-row>
      <el-col :span="12" class="card-box">
        <el-card>
          <div slot="header"><span><i class="el-icon-s-grid"></i> Kafka 基本信息</span></div>
          <div class="el-table el-table--enable-row-hover el-table--medium">
            <table cellspacing="0" style="width: 100%;">
              <thead>
              <tr>
                <th class="el-table__cell is-leaf"><div class="cell">属性</div></th>
                <th class="el-table__cell is-leaf"><div class="cell">值</div></th>
              </tr>
              </thead>
              <tbody>
              <tr>
                <td class="el-table__cell is-leaf"><div class="cell">Bootstrap Servers</div></td>
                <td class="el-table__cell is-leaf"><div class="cell" v-if="kafka">{{ kafka.servers }}</div></td>
              </tr>
              <tr>
                <td class="el-table__cell is-leaf"><div class="cell">topic总数</div></td>
                <td class="el-table__cell is-leaf"><div class="cell" v-if="kafka">{{ kafka.topicNum }}</div></td>
              </tr>
              <tr>
                <td class="el-table__cell is-leaf"><div class="cell">topic总记录量</div></td>
                <td class="el-table__cell is-leaf"><div class="cell" v-if="kafka">{{ kafka.recordNum }}</div></td>
              </tr>
              </tbody>
            </table>
          </div>
        </el-card>
      </el-col>
      <el-col :span="12" class="card-box">
        <el-card>
          <div slot="header"><span><i class="el-icon-connection"></i> Kafka Connect 基本信息</span></div>
          <div class="el-table el-table--enable-row-hover el-table--medium">
            <table cellspacing="0" style="width: 100%;">
              <thead>
              <tr>
                <th class="el-table__cell is-leaf"><div class="cell">属性</div></th>
                <th class="el-table__cell is-leaf"><div class="cell">值</div></th>
              </tr>
              </thead>
              <tbody>
              <tr>
                <td class="el-table__cell is-leaf"><div class="cell">Servers</div></td>
                <td class="el-table__cell is-leaf"><div class="cell" v-if="connect">{{ connect.servers }}</div></td>
              </tr>
              <tr>
                <td class="el-table__cell is-leaf"><div class="cell">连接器数量</div></td>
                <td class="el-table__cell is-leaf"><div class="cell" v-if="connect">{{ connect.num }}</div></td>
              </tr>
              <tr>
                <td class="el-table__cell is-leaf"><div class="cell">处理速度</div></td>
                <td class="el-table__cell is-leaf"><div class="cell" v-if="connect">
                  {{ kafka.produceSpeed + ' 条/秒 (生产), ' + connect.consumerSpeed + ' 条/秒 (消费)' }}
                </div></td>
              </tr>
              </tbody>
            </table>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-row>
      <el-col :span="24" class="card-box">
        <el-card>
          <div slot="header"><span><i class="el-icon-data-line"></i> Topic记录量</span></div>
          <bar-chart :topicRecordCountData="topicRecordCountData"/>
        </el-card>
      </el-col>
    </el-row>

    <el-row>
      <el-col :span="24" class="card-box">
        <el-card>
          <div slot="header"><span><i class="el-icon-data-line"></i> topic出入量</span></div>
          <line-chart :offsetsData="offsetsData" />
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>
<script>
import { listTopic } from "@/api/dbz/topics"
import { getIncrement } from "@/api/dbz/topicOffsetsHistory"
import { getConsumerIncrement } from "@/api/dbz/consumerOffsetsHistory"

import LineChart from "@/views/dbz/dashboard/LineChart.vue";
import BarChart from "@/views/dbz/dashboard/BarChart.vue";
import { listCluster } from "@/api/dbz/cluster";

export default {
  name: "ClusterInfo",
  components: {
    BarChart,
    LineChart
  },
  data() {
    return {
      // 服务器信息
      kafka: {
        servers: '',
        topicNum: 0,
        recordNum: 0,
        produceSpeed: 0,
      },
      connect: {
        servers: '',
        num: 0,
        consumerSpeed: 0,
      },
      // 集群列表
      clusterList: [],
      currentCluster: null,
      clusterId: null,
      topicRecordCountData: {
        topics: [],
        counts: [],
      },
      topicRecordCountList: null,
      offsetList: null,
      offsetsData: {
        source: [],
        sourceInc: [],
        sink: [],
        sinkInc: [],
      },
      consumerOffsetList: null,
    };
  },
  created() {
    this.getList();
    // this.openLoading();
  },
  methods: {
    /** 查询服务器信息 */
    getList() {
      listCluster().then(response => {
        this.clusterList = response.rows;
        if (this.clusterList.length > 0) {
          this.currentCluster = this.clusterList[0];
          this.clusterId = this.clusterList[0].id;
          if (this.currentCluster) {
            this.kafka.servers = this.currentCluster.bootstrapServers
            this.connect.servers = this.currentCluster.connectServers
          }
          this.getData();
        }
      });
    },
    handleSelectChange() {
      this.getData();
    },
    // 打开加载层
    openLoading() {
      // this.$modal.loading("正在加载数据，请稍候！");
    },
    getData() {
      listTopic({ clusterId: this.clusterId, pageSize: 10000 }).then(response => {
        this.topicRecordCountList = response.rows;
        this.kafka.topicNum = this.topicRecordCountList.length;
        let count = 0;
        for (let i = 0; i < this.topicRecordCountList.length; i++) {
          this.topicRecordCountData.topics.push(this.topicRecordCountList[i].topicName);
          this.topicRecordCountData.counts.push(this.topicRecordCountList[i].topicSize);
          count += this.topicRecordCountList[i].topicSize;
        }
        this.kafka.recordNum = count;
      });
      getIncrement(this.clusterId).then(response => {
        this.offsetList = response.data
        for (let i = 0; i < this.offsetList.length; i++) {
          this.offsetsData.source.push([this.offsetList[i].timestamp, this.offsetList[i].offset])
          this.offsetsData.sourceInc.push([this.offsetList[i].timestamp, this.offsetList[i].offsetIncrement])
        }
        if (this.offsetList.length >= 2) {
          // 获取最后两条数据
          const lastIndex = this.offsetList.length - 1;
          const lastData = this.offsetList[lastIndex];
          const secondLastData = this.offsetList[lastIndex - 1];

          // 将ISO 8601格式的时间戳转换为Date对象
          const lastTimestamp = new Date(lastData.timestamp);
          const secondLastTimestamp = new Date(secondLastData.timestamp);

          // 计算timestamp差值，以秒为单位
          const timestampDifference = (lastTimestamp - secondLastTimestamp) / 1000;

          if (timestampDifference > 0) {
            this.kafka.produceSpeed = lastData.offsetIncrement / timestampDifference;
          }
        }
      });
      getConsumerIncrement(this.clusterId).then(response => {
        this.consumerOffsetList = response.data
        this.connect.num = this.consumerOffsetList.length;
        for (let i = 0; i < this.consumerOffsetList.length; i++) {
          this.offsetsData.sink.push([this.consumerOffsetList[i].timestamp, this.consumerOffsetList[i].offset])
          this.offsetsData.sinkInc.push([this.consumerOffsetList[i].timestamp, this.consumerOffsetList[i].offsetIncrement])
        }
        // 检查是否有足够的数据来计算速度
        if (this.consumerOffsetList.length >= 2) {
          // 获取最后两条数据
          const lastIndex = this.consumerOffsetList.length - 1;
          const lastData = this.consumerOffsetList[lastIndex];
          const secondLastData = this.consumerOffsetList[lastIndex - 1];

          // 将ISO 8601格式的时间戳转换为Date对象
          const lastTimestamp = new Date(lastData.timestamp);
          const secondLastTimestamp = new Date(secondLastData.timestamp);

          // 计算timestamp差值，以秒为单位
          const timestampDifference = (lastTimestamp - secondLastTimestamp) / 1000;

          if (timestampDifference > 0) {
            this.connect.consumerSpeed = lastData.offsetIncrement / timestampDifference;
          }
        }
      });
    },
  }
};
</script>
