<template>
  <div id="app">
    <router-view />
    <van-tabbar route fixed placeholder v-if="showTabBar">
      <van-tabbar-item to="/" icon="home-o">首页</van-tabbar-item>
      <van-tabbar-item to="/lifestyle" icon="medal-o">生活方案</van-tabbar-item>
      <van-tabbar-item to="/health-info" icon="newspaper-o">健康咨询</van-tabbar-item>
      <van-tabbar-item to="/ai-assistant" icon="chat-o">AI助手</van-tabbar-item>
      <van-tabbar-item to="/profile" icon="contact-o">个人中心</van-tabbar-item>
    </van-tabbar>
  </div>
</template>

<script setup>
import { computed, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { useUserStore } from '@/store'

const route = useRoute()
const userStore = useUserStore()

const hideTabBarRoutes = ['DoctorChat', 'ArticleDetail', 'CheckIn', 'RiskAssessment', 'Login']
const showTabBar = computed(() => !hideTabBarRoutes.includes(route.name))

// 初始化：如果已有 Token，自动拉取用户信息
onMounted(async () => {
  if (userStore.isLoggedIn && !userStore.userInfo) {
    await userStore.fetchUserInfo()
  }
})
</script>
