<template>
  <div>
    <h2 style="margin-bottom: 20px">订单管理</h2>
    
    <el-card style="margin-bottom: 20px">
      <el-form :inline="true" :model="orderForm" label-width="80px">
        <el-form-item label="产品名称">
          <el-input v-model="orderForm.productName" placeholder="请输入产品名称"></el-input>
        </el-form-item>
        <el-form-item label="数量">
          <el-input-number v-model="orderForm.quantity" :min="1"></el-input-number>
        </el-form-item>
        <el-form-item label="交期">
          <el-date-picker v-model="orderForm.deliveryDate" type="datetime" placeholder="选择日期"></el-date-picker>
        </el-form-item>
        <el-form-item label="优先级">
          <el-select v-model="orderForm.priority" placeholder="请选择">
            <el-option label="低" :value="1"></el-option>
            <el-option label="中" :value="2"></el-option>
            <el-option label="高" :value="3"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="addOrder">添加订单</el-button>
          <el-button type="success" @click="autoSchedule">自动排产</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <el-table :data="orders" border>
      <el-table-column prop="productName" label="产品名称" width="120"></el-table-column>
      <el-table-column prop="quantity" label="数量" width="80"></el-table-column>
      <el-table-column prop="completedQuantity" label="已完成" width="80"></el-table-column>
      <el-table-column label="进度" width="120">
        <template #default="scope">
          <el-progress :percentage="Math.round(scope.row.completedQuantity / scope.row.quantity * 100)" :stroke-width="10"></el-progress>
        </template>
      </el-table-column>
      <el-table-column prop="deliveryDate" label="交期" width="180"></el-table-column>
      <el-table-column prop="priority" label="优先级" width="80">
        <template #default="scope">
          <el-tag :type="scope.row.priority === 3 ? 'danger' : scope.row.priority === 2 ? 'warning' : 'success'">
            {{ scope.row.priority === 3 ? '高' : scope.row.priority === 2 ? '中' : '低' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="status" label="状态" width="120">
        <template #default="scope">
          <el-tag :type="getStatusType(scope.row.status)">{{ getStatusText(scope.row.status) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="350">
        <template #default="scope">
          <el-button size="small" @click="validateMaterials(scope.row.id)" :disabled="scope.row.status === 'COMPLETED'">校验物料</el-button>
          <el-button size="small" type="primary" @click="openMaterialDialog(scope.row.id)" :disabled="scope.row.status === 'COMPLETED'">配置物料</el-button>
          <el-button size="small" @click="scheduleOrder(scope.row.id)" :disabled="scope.row.status !== 'PENDING' && scope.row.status !== 'WAITING_MATERIAL'">排产</el-button>
          <el-button size="small" type="danger" @click="deleteOrder(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 物料校验结果对话框 -->
    <el-dialog v-model="materialCheckDialogVisible" title="物料库存校验结果" width="600px">
      <el-alert
        :title="materialCheckResult.allSufficient ? '物料库存充足，可以排产！' : '物料库存不足，无法排产！'"
        :type="materialCheckResult.allSufficient ? 'success' : 'error'"
        :closable="false"
        style="margin-bottom: 20px"
      ></el-alert>
      <el-table :data="materialCheckResult.results" border>
        <el-table-column prop="materialName" label="物料名称" width="150"></el-table-column>
        <el-table-column prop="requiredQuantity" label="需求数量" width="120"></el-table-column>
        <el-table-column prop="availableStock" label="可用库存" width="120"></el-table-column>
        <el-table-column prop="shortageQuantity" label="缺口数量" width="120">
          <template #default="scope">
            <span v-if="scope.row.shortageQuantity > 0" style="color: #f56c6c; font-weight: bold">
              {{ scope.row.shortageQuantity }}
            </span>
            <span v-else style="color: #67c23a">0</span>
          </template>
        </el-table-column>
        <el-table-column prop="sufficient" label="状态" width="100">
          <template #default="scope">
            <el-tag :type="scope.row.sufficient ? 'success' : 'danger'">
              {{ scope.row.sufficient ? '充足' : '不足' }}
            </el-tag>
          </template>
        </el-table-column>
      </el-table>
      <template #footer>
        <el-button @click="materialCheckDialogVisible = false">关闭</el-button>
        <el-button type="primary" @click="confirmSchedule" :disabled="!materialCheckResult.allSufficient">确认排产</el-button>
      </template>
    </el-dialog>

    <!-- 物料配置对话框 -->
    <el-dialog v-model="materialConfigDialogVisible" title="配置订单物料" width="600px">
      <el-table :data="orderMaterials" border>
        <el-table-column label="物料名称" width="150">
          <template #default="scope">
            <el-select v-model="scope.row.materialId" placeholder="选择物料" @change="onMaterialChange(scope.$index)">
              <el-option v-for="material in allMaterials" :key="material.id" :label="material.name" :value="material.id">
              </el-option>
            </el-select>
          </template>
        </el-table-column>
        <el-table-column label="需求数量" width="150">
          <template #default="scope">
            <el-input-number v-model="scope.row.requiredQuantity" :min="1"></el-input-number>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="100">
          <template #default="scope">
            <el-button size="small" type="danger" @click="removeMaterial(scope.$index)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-button type="primary" style="margin-top: 15px" @click="addMaterialRow" size="small">+ 添加物料</el-button>
      <template #footer>
        <el-button @click="materialConfigDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveOrderMaterials">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script>
import axios from 'axios'

export default {
  name: 'Orders',
  data() {
    return {
      orderForm: {
        productName: '',
        quantity: 100,
        deliveryDate: new Date(),
        priority: 2
      },
      orders: [],
      materialCheckDialogVisible: false,
      materialCheckResult: {
        allSufficient: false,
        orderId: '',
        results: []
      },
      currentOrderId: '',
      materialConfigDialogVisible: false,
      orderMaterials: [],
      allMaterials: []
    }
  },
  mounted() {
    this.loadOrders()
    this.loadMaterials()
    this.interval = setInterval(() => this.loadOrders(), 3000)
  },
  beforeUnmount() {
    clearInterval(this.interval)
  },
  methods: {
    async loadOrders() {
      try {
        const res = await axios.get('/api/orders')
        this.orders = res.data
      } catch (e) {
        console.error(e)
      }
    },
    async loadMaterials() {
      try {
        const res = await axios.get('/api/materials')
        this.allMaterials = res.data
      } catch (e) {
        console.error(e)
      }
    },
    async addOrder() {
      try {
        await axios.post('/api/orders', this.orderForm)
        this.orderForm.productName = ''
        this.orderForm.quantity = 100
        this.loadOrders()
      } catch (e) {
        console.error(e)
      }
    },
    async validateMaterials(id) {
      try {
        const res = await axios.get(`/api/orders/${id}/validate-materials`)
        this.materialCheckResult = res.data
        this.currentOrderId = id
        this.materialCheckDialogVisible = true
      } catch (e) {
        console.error(e)
      }
    },
    async confirmSchedule() {
      await this.scheduleOrder(this.currentOrderId)
      this.materialCheckDialogVisible = false
    },
    async scheduleOrder(id) {
      try {
        await axios.post('/api/orders/schedule', { orderId: id })
        this.loadOrders()
      } catch (e) {
        console.error(e)
      }
    },
    async autoSchedule() {
      try {
        await axios.post('/api/orders/auto-schedule')
        this.loadOrders()
      } catch (e) {
        console.error(e)
      }
    },
    async deleteOrder(id) {
      try {
        await axios.delete(`/api/orders/${id}`)
        this.loadOrders()
      } catch (e) {
        console.error(e)
      }
    },
    async openMaterialDialog(orderId) {
      this.currentOrderId = orderId
      try {
        const res = await axios.get(`/api/orders/${orderId}/materials`)
        this.orderMaterials = res.data.length > 0 ? res.data : []
        this.materialConfigDialogVisible = true
      } catch (e) {
        console.error(e)
      }
    },
    addMaterialRow() {
      this.orderMaterials.push({
        materialId: '',
        materialName: '',
        requiredQuantity: 10
      })
    },
    removeMaterial(index) {
      this.orderMaterials.splice(index, 1)
    },
    onMaterialChange(index) {
      const material = this.allMaterials.find(m => m.id === this.orderMaterials[index].materialId)
      if (material) {
        this.orderMaterials[index].materialName = material.name
      }
    },
    async saveOrderMaterials() {
      try {
        await axios.post(`/api/orders/${this.currentOrderId}/materials`, this.orderMaterials)
        this.materialConfigDialogVisible = false
        this.$message.success('物料配置保存成功')
      } catch (e) {
        console.error(e)
        this.$message.error('保存失败')
      }
    },
    getStatusType(status) {
      const map = {
        'PENDING': 'info',
        'WAITING_MATERIAL': 'warning',
        'SCHEDULED': 'primary',
        'IN_PRODUCTION': 'primary',
        'RISK': 'danger',
        'COMPLETED': 'success',
        'DELAYED': 'danger'
      }
      return map[status] || 'info'
    },
    getStatusText(status) {
      const map = {
        'PENDING': '待处理',
        'WAITING_MATERIAL': '待物料',
        'SCHEDULED': '已排产',
        'IN_PRODUCTION': '生产中',
        'RISK': '风险',
        'COMPLETED': '已完成',
        'DELAYED': '已延期'
      }
      return map[status] || status
    }
  }
}
</script>
