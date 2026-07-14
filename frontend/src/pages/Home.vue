<template>
  <div class="home-page">
    <!-- 轮播图 -->
    <van-swipe :autoplay="3000" indicator-color="white" class="banner-swipe">
      <van-swipe-item v-for="banner in banners" :key="banner.id">
        <img :src="banner.imageUrl" class="banner-img" />
      </van-swipe-item>
    </van-swipe>

    <!-- 在线医师 -->
    <div class="section">
      <div class="section-title">在线医师</div>
      <div class="doctor-list">
        <div v-for="doctor in doctors" :key="doctor.id" class="doctor-card" @click="$router.push(`/doctor/${doctor.id}`)">
          <van-image round :src="doctor.avatar" width="60" height="60" />
          <div class="doctor-name">{{ doctor.name }}</div>
          <div class="doctor-title">{{ doctor.title }}</div>
        </div>
      </div>
    </div>

    <!-- 文章科普 -->
    <div class="section">
      <div class="section-title">健康科普</div>
      <div v-for="article in articles" :key="article.id" class="article-card" @click="$router.push(`/article/${article.id}`)">
        <img :src="article.coverImage" class="article-cover" />
        <div class="article-info">
          <div class="article-title">{{ article.title }}</div>
          <div class="article-summary">{{ article.summary }}</div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'

const banners = ref([
  { id: 1, imageUrl: 'https://fastly.jsdelivr.net/npm/@vant/assets/apple-1.jpeg' },
  { id: 2, imageUrl: 'https://fastly.jsdelivr.net/npm/@vant/assets/apple-2.jpeg' },
  { id: 3, imageUrl: 'https://fastly.jsdelivr.net/npm/@vant/assets/apple-3.jpeg' }
])

const doctors = ref([
  { id: 1, name: '赵晓峰', title: '副主任医师', avatar: '', specialty: '内分泌科' },
  { id: 2, name: '孙亚琴', title: '主治医师', avatar: '', specialty: '糖尿病防治' },
  { id: 3, name: '周伟', title: '主任医师', avatar: '', specialty: '内分泌疾病诊断' }
])

const articles = ref([
  { id: 1, title: '糖尿病饮食管理指南', summary: '科学饮食是控制血糖的关键...', coverImage: '' },
  { id: 2, title: '运动对血糖的影响', summary: '合理运动有助于改善胰岛素敏感性...', coverImage: '' }
])
</script>

<style scoped>
.banner-swipe { height: 180px; }
.banner-img { width: 100%; height: 180px; object-fit: cover; }
.section { padding: 16px; }
.section-title { font-size: 18px; font-weight: bold; margin-bottom: 12px; }
.doctor-list { display: flex; justify-content: space-around; }
.doctor-card { text-align: center; padding: 8px; }
.doctor-name { font-size: 14px; font-weight: bold; margin-top: 8px; }
.doctor-title { font-size: 12px; color: #666; }
.article-card { display: flex; padding: 12px 0; border-bottom: 1px solid #f0f0f0; }
.article-cover { width: 100px; height: 70px; border-radius: 8px; object-fit: cover; margin-right: 12px; }
.article-title { font-size: 15px; font-weight: bold; }
.article-summary { font-size: 13px; color: #999; margin-top: 4px; }
</style>
