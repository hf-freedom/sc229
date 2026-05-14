<template>
  <div>
    <h2 style="margin-bottom: 20px">设备管理</h2>
    
    <el-card style="margin-bottom: 20px">
      <el-form :inline="true" :model="deviceForm" label-width="80px">
        <el-form-item label="设备名称">
          <el-input v-model="deviceForm.name" placeholder="请输入设备名称"></el-input>
        </el-form-item>
        <el-form-item label="设备编码">
          <el-input v-model="deviceForm.code" placeholder="请输入设备编码"></el-input>
        </el-form-item>
        <el-form-item label="每小时产能">
          <el-input-number v-model="deviceForm.capacityPerHour" :min="1" placeholder="请输入每小时产能"></el-input-number>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="addDevice">添加设备</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <el-table :data="devices" border>
      <el-table-column prop="name" label="设备名称" width="150"></el-table-column>
      <el-table-column prop="code" label="设备编码" width="150"></el-table-column>
      <el-table-column prop="capacityPerHour" label="每小时产能" width="120">
        <template #default="scope">
          <span>{{ scope.row.capacityPerHour || 0 }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="status" label="状态" width="120">
        <template #default="scope">
          <el-tag :type="getDeviceStatusType(scope.row.status)">{{ getDeviceStatusText(scope.row.status) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="currentOrderId" label="当前订单" width="200">
        <template #default="scope">
          {{ scope.row.currentOrderId ? scope.row.currentOrderId.substring(0, 8) + '...' : '-' }}
        </template>
      </el-table-column>
      <el-table-column prop="abnormalStopCount" label="异常停机次数" width="120"></el-table-column>
      <el-table-column label="操作" width="300">
        <template #default="scope">
          <el-button size="small" @click="updateDeviceStatus(scope.row.id, 'IDLE')" :disabled="scope.row.status === 'IDLE'">设为空闲</el-button>
          <el-button size="small" type="warning" @click="updateDeviceStatus(scope.row.id, 'MAINTENANCE')" :disabled="scope.row.status === 'MAINTENANCE'">维修</el-button>
          <el-button size="small" type="danger" @click="updateDeviceStatus(scope.row.id, 'STOPPED')" :disabled="scope.row.status === 'STOPPED'">停机</el-button>
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script>
import axios from 'axios'

export default {
  name: 'Devices',
  data() {
    return {
      deviceForm: {
        name: '',
        code: '',
        capacityPerHour: 100
      },
      devices: []
    }
  },
  mounted() {
    this.loadDevices()
    this.interval = setInterval(() => this.loadDevices(), 3000)
  },
  beforeUnmount() {
    clearInterval(this.interval)
  },
  methods: {
    async loadDevices() {
      try {
        const res = await axios.get('/api/devices')
        this.devices = res.data
      } catch (e) {
        console.error(e)
      }
    },
    async addDevice() {
      try {
        await axios.post('/api/devices', this.deviceForm)
        this.deviceForm.name = ''
        this.deviceForm.code = ''
        this.deviceForm.capacityPerHour = 100
        this.loadDevices()
      } catch (e) {
        console.error(e)
      }
    },
    async updateDeviceStatus(id, status) {
      try {
        await axios.post('/api/devices/status', { deviceId: id, status })
        this.loadDevices()
      } catch (e) {
        console.error(e)
      }
    },
    getDeviceStatusType(status) {
      const map = {
        'RUNNING': 'primary',
        'IDLE': 'success',
        'MAINTENANCE': 'warning',
        'STOPPED': 'danger'
      }
      return map[status] || 'info'
    },
    getDeviceStatusText(status) {
      const map = {
        'RUNNING': '运行中',
        'IDLE': '空闲',
        'MAINTENANCE': '维修中',
        'STOPPED': '停机'
      }
      return map[status] || status
    }
  }
}
</script>
