import { createRouter, createWebHistory } from 'vue-router'
export default createRouter({
  history: createWebHistory(),
  routes: [
    { path: '/', component: () => import('./views/Dashboard.vue') },
    { path: '/yonghu', component: () => import('./views/Yonghu.vue') },
    { path: '/yishi', component: () => import('./views/Yishi.vue') },
    { path: '/yaokuxinxi', component: () => import('./views/Yaokuxinxi.vue') },
    { path: '/prescription', component: () => import('./views/Prescription.vue') },
    { path: '/payment', component: () => import('./views/Payment.vue') }
  ]
})
