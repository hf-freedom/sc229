<template>
  <el-container style="height: 100vh">
    <el-aside width="200px" style="background-color: #2e3b4e">
      <div style="color: white; padding: 20px; font-size: 18px; font-weight: bold">
        生产排产系统
      </div>
      <el-menu
        :default-active="$route.path"
        class="el-menu-vertical"
        router
        background-color="#2e3b4e"
        text-color="#fff"
        active-text-color="#ffd04b"
      >
        <el-menu-item index="/dashboard">
          <span>仪表盘</span>
        </el-menu-item>
        <el-menu-item index="/orders">
          <span>订单管理</span>
        </el-menu-item>
        <el-menu-item index="/devices">
          <span>设备管理</span>
        </el-menu-item>
        <el-menu-item index="/materials">
          <span>物料管理</span>
        </el-menu-item>
        <el-menu-item index="/processes">
          <span>工序流转</span>
        </el-menu-item>
        <el-menu-item index="/alerts">
          <span>交期预警</span>
        </el-menu-item>
        <el-menu-item index="/replenishment">
          <span>补产任务</span>
        </el-menu-item>
      </el-menu>
    </el-aside>
    <el-container>
      <el-main>
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script>
export default {
  name: 'App'
}
</script>

<style>
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}
</style>
