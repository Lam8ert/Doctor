import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/pages/Login.vue'),
    meta: { title: '登录', noAuth: true }
  },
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
    meta: { title: '生活方案', requiresAuth: true }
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
    meta: { title: '个人中心', requiresAuth: true }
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
    meta: { title: '健康打卡', requiresAuth: true }
  },
  {
    path: '/favorites',
    name: 'Favorites',
    component: () => import('@/pages/Favorites.vue'),
    meta: { title: '我的收藏', requiresAuth: true }
  },
  {
    path: '/risk-assessment',
    name: 'RiskAssessment',
    component: () => import('@/pages/RiskAssessment.vue'),
    meta: { title: '风险评估', requiresAuth: true }
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

// 登录守卫
router.beforeEach((to, from, next) => {
  document.title = to.meta.title || '糖尿病健康管理'
  const token = localStorage.getItem('token')

  if (to.meta.requiresAuth && !token) {
    next({ path: '/login', query: { redirect: to.fullPath } })
  } else {
    next()
  }
})

export default router
