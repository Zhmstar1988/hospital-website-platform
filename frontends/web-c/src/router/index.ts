import { createRouter, createWebHistory } from 'vue-router'
export default createRouter({
  history: createWebHistory(),
  routes: [
    { path: '/', component: () => import('./views/Home.vue') },
    { path: '/login', component: () => import('./views/Login.vue') },
    { path: '/appointment', component: () => import('./views/Appointment.vue') },
    { path: '/prescription', component: () => import('./views/Prescription.vue') },
    { path: '/news', component: () => import('./views/News.vue') }
  ]
})
