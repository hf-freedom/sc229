<template>
  <div>
    <h2 style="margin-bottom: 20px">物料管理</h2>
    
    <el-card style="margin-bottom: 20px">
      <el-form :inline="true" :model="materialForm" label-width="80px">
        <el-form-item label="物料名称">
          <el-input v-model="materialForm.name" placeholder="请输入物料名称"></el-input>
        </el-form-item>
        <el-form-item label="物料编码">
          <el-input v-model="materialForm.code" placeholder="请输入物料编码"></el-input>
        </el-form-item>
        <el-form-item label="库存">
          <el-input-number v-model="materialForm.stock" :min="0"></el-input-number>
        </el-form-item>
        <el-form-item label="安全库存">
          <el-input-number v-model="materialForm.safetyStock" :min="0"></el-input-number>
        </el-form-item>
        <el-form-item label="单位">
          <el-input v-model="materialForm.unit" placeholder="如: 个, kg"></el-input>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="addMaterial">添加物料</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <el-table :data="materials" border>
      <el-table-column prop="name" label="物料名称" width="150"></el-table-column>
      <el-table-column prop="code" label="物料编码" width="120"></el-table-column>
      <el-table-column prop="stock" label="总库存" width="100"></el-table-column>
      <el-table-column prop="reservedStock" label="已预留" width="100"></el-table-column>
      <el-table-column label="可用库存" width="100">
        <template #default="scope">
          <el-tag :type="scope.row.stock - scope.row.reservedStock < scope.row.safetyStock ? 'danger' : 'success'">
            {{ scope.row.stock - scope.row.reservedStock }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="safetyStock" label="安全库存" width="100"></el-table-column>
      <el-table-column prop="unit" label="单位" width="80"></el-table-column>
      <el-table-column label="操作" width="150">
        <template #default="scope">
          <el-button size="small" @click="updateMaterial(scope.row)">更新</el-button>
          <el-button size="small" type="danger" @click="deleteMaterial(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script>
import axios from 'axios'

export default {
  name: 'Materials',
  data() {
    return {
      materialForm: {
        name: '',
        code: '',
        stock: 1000,
        safetyStock: 100,
        unit: '个'
      },
      materials: []
    }
  },
  mounted() {
    this.loadMaterials()
  },
  methods: {
    async loadMaterials() {
      try {
        const res = await axios.get('/api/materials')
        this.materials = res.data
      } catch (e) {
        console.error(e)
      }
    },
    async addMaterial() {
      try {
        await axios.post('/api/materials', this.materialForm)
        this.materialForm.name = ''
        this.materialForm.code = ''
        this.loadMaterials()
      } catch (e) {
        console.error(e)
      }
    },
    async updateMaterial(material) {
      try {
        const newStock = prompt('请输入新的库存数量:', material.stock)
        if (newStock !== null) {
          material.stock = parseInt(newStock)
          await axios.put(`/api/materials/${material.id}`, material)
          this.loadMaterials()
        }
      } catch (e) {
        console.error(e)
      }
    },
    async deleteMaterial(id) {
      try {
        await axios.delete(`/api/materials/${id}`)
        this.loadMaterials()
      } catch (e) {
        console.error(e)
      }
    }
  }
}
</script>
