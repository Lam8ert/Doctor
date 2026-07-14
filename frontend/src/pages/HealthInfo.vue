<template>
  <div class="health-info-page">
    <van-search v-model="keyword" placeholder="搜索健康资讯" />

    <div class="info-list">
      <div v-for="article in articles" :key="article.id" class="info-card" @click="$router.push(`/article/${article.id}`)">
        <img :src="article.coverImage" class="info-cover" />
        <div class="info-content">
          <div class="info-title">{{ article.title }}</div>
          <div class="info-meta">
            <span>{{ article.sourceName }}</span>
            <span>{{ article.publishedAt }}</span>
          </div>
        </div>
      </div>
    </div>

    <van-tabbar fixed placeholder>
      <van-tabbar-item to="/favorites" icon="star-o">收藏夹</van-tabbar-item>
    </van-tabbar>
  </div>
</template>

<script setup>
import { ref } from 'vue'

const keyword = ref('')
const articles = ref([
  { id: 1, title: '糖尿病饮食管理指南', coverImage: '', sourceName: '健康时报', publishedAt: '2026-07-13' },
  { id: 2, title: '运动对血糖的影响', coverImage: '', sourceName: '医学百科', publishedAt: '2026-07-12' }
])
</script>

<style scoped>
.info-card { display: flex; padding: 12px 16px; border-bottom: 1px solid #f0f0f0; }
.info-cover { width: 100px; height: 70px; border-radius: 8px; margin-right: 12px; object-fit: cover; }
.info-title { font-size: 15px; font-weight: bold; margin-bottom: 8px; }
.info-meta { font-size: 12px; color: #999; }
</style>
