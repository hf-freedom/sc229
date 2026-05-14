<template>
  <div>
    <h2 style="margin-bottom: 20px">交期预警</h2>
    
    <el-button type="primary" style="margin-bottom: 20px" @click="checkAlerts">检查预警</el-button>

    <el-table :data="alerts" border>
      <el-table-column prop="productName" label="产品名称" width="150"></el-table-column>
      <el-table-column prop="deliveryDate" label="交期" width="180"></el-table-column>
      <el-table-column prop="remainingDays" label="剩余天数" width="120">
        <template #default="scope">
          <el-tag :type="scope.row.remainingDays <= 1 ? 'danger' : scope.row.remainingDays <= 3 ? 'warning' : 'success'">
            {{ scope.row.remainingDays }} 天
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="进度" width="150">
        <template #default="scope">
          <el-progress :percentage="scope.row.progress" :stroke-width="10"></el-progress>
        </template>
      </el-table-column>
      <el-table-column prop="createdAt" label="预警时间" width="180"></el-table-column>
      <el-table-column prop="handled" label="状态" width="100">
        <template #default="scope">
          <el-tag :type="scope.row.handled ? 'info' : 'danger'">{{ scope.row.handled ? '已处理' : '未处理' }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="120">
        <template #default="scope">
          <el-button size="small" @click="handleAlert(scope.row.id)" :disabled="scope.row.handled">处理</el-button>
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script>
import axios from 'axios'

export default {
  name: 'Alerts',
  data() {
    return {
      alerts: []
    }
  },
  mounted() {
    this.loadAlerts()
  },
  methods: {
    async loadAlerts() {
      try {
        const res = await axios.get('/api/alerts')
        this.alerts = res.data
      } catch (e) {
        console.error(e)
      }
    },
    async checkAlerts() {
      try {
        await axios.post('/api/alerts/check')
        this.loadAlerts()
      } catch (e) {
        console.error(e)
      }
    },
    async handleAlert(id) {
      try {
        await axios.post(`/api/alerts/${id}/handle`)
        this.loadAlerts()
      } catch (e) {
        console.error(e)
      }
    }
  }
}
</script>
