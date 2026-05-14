<template>
  <div>
    <h2 style="margin-bottom: 20px">补产任务</h2>

    <el-table :data="tasks" border>
      <el-table-column prop="orderId" label="订单ID" width="200">
        <template #default="scope">
          {{ scope.row.orderId ? scope.row.orderId.substring(0, 15) + '...' : '-' }}
        </template>
      </el-table-column>
      <el-table-column prop="productName" label="产品名称" width="150"></el-table-column>
      <el-table-column prop="quantity" label="补产数量" width="120"></el-table-column>
      <el-table-column prop="reason" label="原因" width="200"></el-table-column>
      <el-table-column prop="createdAt" label="创建时间" width="180"></el-table-column>
      <el-table-column prop="completed" label="状态" width="100">
        <template #default="scope">
          <el-tag :type="scope.row.completed ? 'success' : 'warning'">{{ scope.row.completed ? '已完成' : '待完成' }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="120">
        <template #default="scope">
          <el-button size="small" type="success" @click="completeTask(scope.row.id)" :disabled="scope.row.completed">完成</el-button>
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script>
import axios from 'axios'

export default {
  name: 'Replenishment',
  data() {
    return {
      tasks: []
    }
  },
  mounted() {
    this.loadTasks()
  },
  methods: {
    async loadTasks() {
      try {
        const res = await axios.get('/api/replenishment')
        this.tasks = res.data
      } catch (e) {
        console.error(e)
      }
    },
    async completeTask(id) {
      try {
        await axios.post(`/api/replenishment/${id}/complete`)
        this.loadTasks()
      } catch (e) {
        console.error(e)
      }
    }
  }
}
</script>
