import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/',
    name: 'Home',
    component: () => import('@/pages/Home.vue'),
    meta: { title: '首页' }
  },
  {
    path: '/lifestyle',
    name: 'Lifestyle',
    component: () => import('@/pages/Lifestyle.vue'),
    meta: { title: '生活方案' }
  },
  {
    path: '/health-info',
    name: 'HealthInfo',
    component: () => import('@/pages/HealthInfo.vue'),
    meta: { title: '健康咨询' }
  },
  {
    path: '/ai-assistant',
    name: 'AIAssistant',
    component: () => import('@/pages/AIAssistant.vue'),
    meta: { title: 'AI助手' }
  },
  {
    path: '/profile',
    name: 'Profile',
    component: () => import('@/pages/Profile.vue'),
    meta: { title: '个人中心' }
  },
  {
    path: '/doctor/:id',
    name: 'DoctorChat',
    component: () => import('@/pages/DoctorChat.vue'),
    meta: { title: '医师咨询' }
  },
  {
    path: '/article/:id',
    name: 'ArticleDetail',
    component: () => import('@/pages/ArticleDetail.vue'),
    meta: { title: '文章详情' }
  },
  {
    path: '/check-in',
    name: 'CheckIn',
    component: () => import('@/pages/CheckIn.vue'),
    meta: { title: '健康打卡' }
  },
  {
    path: '/favorites',
    name: 'Favorites',
    component: () => import('@/pages/Favorites.vue'),
    meta: { title: '我的收藏' }
  },
  {
    path: '/risk-assessment',
    name: 'RiskAssessment',
    component: () => import('@/pages/RiskAssessment.vue'),
    meta: { title: '风险评估' }
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router
