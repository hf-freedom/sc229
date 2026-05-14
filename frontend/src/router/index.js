import { createRouter, createWebHistory } from 'vue-router'
import Dashboard from '../views/Dashboard.vue'
import Orders from '../views/Orders.vue'
import Devices from '../views/Devices.vue'
import Materials from '../views/Materials.vue'
import Processes from '../views/Processes.vue'
import Alerts from '../views/Alerts.vue'
import Replenishment from '../views/Replenishment.vue'

const routes = [
  { path: '/', redirect: '/dashboard' },
  { path: '/dashboard', component: Dashboard },
  { path: '/orders', component: Orders },
  { path: '/devices', component: Devices },
  { path: '/materials', component: Materials },
  { path: '/processes', component: Processes },
  { path: '/alerts', component: Alerts },
  { path: '/replenishment', component: Replenishment }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router
