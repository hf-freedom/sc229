<template>
  <div>
    <h2 style="margin-bottom: 20px">工序流转</h2>

    <el-table :data="processes" border>
      <el-table-column prop="name" label="工序名称" width="120"></el-table-column>
      <el-table-column prop="sequence" label="工序顺序" width="100"></el-table-column>
      <el-table-column label="前置工序" width="150">
        <template #default="scope">
          <span v-if="getPreviousProcessNames(scope.row).length > 0">
            {{ getPreviousProcessNames(scope.row).join(', ') }}
          </span>
          <span v-else style="color: #909399">无</span>
        </template>
      </el-table-column>
      <el-table-column label="前置工序状态" width="120">
        <template #default="scope">
          <el-tag :type="checkPreviousCompleted(scope.row) ? 'success' : 'warning'" size="small">
            {{ checkPreviousCompleted(scope.row) ? '已完成' : '未完成' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="orderId" label="订单ID" width="150">
        <template #default="scope">
          {{ scope.row.orderId ? scope.row.orderId.substring(0, 12) + '...' : '-' }}
        </template>
      </el-table-column>
      <el-table-column prop="quantity" label="总数量" width="100"></el-table-column>
      <el-table-column prop="completedQuantity" label="已完成" width="100"></el-table-column>
      <el-table-column label="进度" width="150">
        <template #default="scope">
          <el-progress :percentage="Math.round(scope.row.completedQuantity / scope.row.quantity * 100)" :stroke-width="10"></el-progress>
        </template>
      </el-table-column>
      <el-table-column prop="status" label="状态" width="120">
        <template #default="scope">
          <el-tag :type="getProcessStatusType(scope.row.status)">{{ getProcessStatusText(scope.row.status) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="150">
        <template #default="scope">
          <el-button 
            size="small" 
            @click="updateProgress(scope.row)" 
            :disabled="scope.row.status === 'COMPLETED' || (scope.row.status === 'PENDING' && !checkPreviousCompleted(scope.row))">
            更新进度
          </el-button>
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script>
import axios from 'axios'

export default {
  name: 'Processes',
  data() {
    return {
      processes: []
    }
  },
  mounted() {
    this.loadProcesses()
    this.interval = setInterval(() => this.loadProcesses(), 3000)
  },
  beforeUnmount() {
    clearInterval(this.interval)
  },
  methods: {
    async loadProcesses() {
      try {
        const res = await axios.get('/api/processes')
        this.processes = res.data
      } catch (e) {
        console.error(e)
      }
    },
    getPreviousProcessNames(process) {
      if (!process.previousProcessIds || process.previousProcessIds.length === 0) {
        return []
      }
      return process.previousProcessIds.map(id => {
        const prev = this.processes.find(p => p.id === id)
        return prev ? prev.name : '未知工序'
      })
    },
    checkPreviousCompleted(process) {
      if (!process.previousProcessIds || process.previousProcessIds.length === 0) {
        return true
      }
      return process.previousProcessIds.every(id => {
        const prev = this.processes.find(p => p.id === id)
        return prev && prev.status === 'COMPLETED'
      })
    },
    async updateProgress(process) {
      if (!this.checkPreviousCompleted(process)) {
        this.$message.error('前置工序未完成，无法更新进度')
        return
      }
      try {
        const newQty = prompt('请输入已完成数量:', process.completedQuantity)
        if (newQty !== null) {
          await axios.post('/api/processes/progress', {
            processId: process.id,
            completedQuantity: parseInt(newQty)
          })
          this.loadProcesses()
        }
      } catch (e) {
        console.error(e)
        this.$message.error('更新失败，请检查前置工序是否已完成')
      }
    },
    getProcessStatusType(status) {
      const map = {
        'PENDING': 'info',
        'IN_PROGRESS': 'primary',
        'COMPLETED': 'success'
      }
      return map[status] || 'info'
    },
    getProcessStatusText(status) {
      const map = {
        'PENDING': '待处理',
        'IN_PROGRESS': '进行中',
        'COMPLETED': '已完成'
      }
      return map[status] || status
    }
  }
}
</script>
