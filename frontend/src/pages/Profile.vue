<template>
  <div class="profile-page">
    <!-- 用户信息 -->
    <div class="user-header">
      <van-image round :src="user.avatar" width="70" height="70" />
      <div class="user-name">{{ user.nickname || '点击登录' }}</div>
    </div>

    <!-- 功能菜单 -->
    <van-cell-group>
      <van-cell title="个人信息" icon="edit" is-link to="/profile/edit" />
      <van-cell title="糖尿病风险评估" icon="medal-o" is-link to="/risk-assessment" />
      <van-cell title="打卡记录" icon="records" is-link />
      <van-cell title="健康趋势" icon="chart-trending-o" is-link />
      <van-cell title="收藏夹" icon="star-o" is-link to="/favorites" />
    </van-cell-group>
  </div>
</template>

<script setup>
import { ref } from 'vue'

const user = ref({
  avatar: '',
  nickname: '用户'
})
</script>

<style scoped>
.user-header { text-align: center; padding: 30px 16px; background: linear-gradient(135deg, #1989fa, #07c160); color: white; }
.user-name { font-size: 18px; font-weight: bold; margin-top: 12px; }
</style>
