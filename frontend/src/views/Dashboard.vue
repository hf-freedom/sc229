<template>
  <div>
    <h2 style="margin-bottom: 20px">数据统计</h2>
    <el-row :gutter="20">
      <el-col :span="6">
        <el-card>
          <div style="text-align: center">
            <div style="font-size: 36px; color: #409EFF">{{ statistics.orderCompletionRate.toFixed(1) }}%</div>
            <div style="color: #909399; margin-top: 10px">订单完成率</div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card>
          <div style="text-align: center">
            <div style="font-size: 36px; color: #67C23A">{{ statistics.deviceUtilizationRate.toFixed(1) }}%</div>
            <div style="color: #909399; margin-top: 10px">设备利用率</div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card>
          <div style="text-align: center">
            <div style="font-size: 36px; color: #E6A23C">{{ statistics.abnormalStopCount }}</div>
            <div style="color: #909399; margin-top: 10px">异常停机次数</div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card>
          <div style="text-align: center">
            <div style="font-size: 36px; color: #F56C6C">{{ statistics.delayedOrderCount }}</div>
            <div style="color: #909399; margin-top: 10px">延期订单数</div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <h2 style="margin: 20px 0">总览</h2>
    <el-row :gutter="20">
      <el-col :span="12">
        <el-card>
          <div style="text-align: center">
            <div style="font-size: 24px; color: #303133">{{ statistics.totalOrderCount }}</div>
            <div style="color: #909399; margin-top: 10px">总订单数</div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card>
          <div style="text-align: center">
            <div style="font-size: 24px; color: #303133">{{ statistics.totalDeviceCount }} (运行中 {{ statistics.runningDeviceCount }})</div>
            <div style="color: #909399; margin-top: 10px">总设备数 (运行中)</div>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import axios from 'axios'

export default {
  name: 'Dashboard',
  data() {
    return {
      statistics: {
        orderCompletionRate: 0,
        deviceUtilizationRate: 0,
        abnormalStopCount: 0,
        delayedOrderCount: 0,
        totalOrderCount: 0,
        completedOrderCount: 0,
        totalDeviceCount: 0,
        runningDeviceCount: 0
      }
    }
  },
  mounted() {
    this.loadStatistics()
    this.interval = setInterval(() => this.loadStatistics(), 5000)
  },
  beforeUnmount() {
    clearInterval(this.interval)
  },
  methods: {
    async loadStatistics() {
      try {
        const res = await axios.get('/api/statistics')
        this.statistics = res.data
      } catch (e) {
        console.error(e)
      }
    }
  }
}
</script>
