<template>
  <div class="favorites-page">
    <van-nav-bar title="我的收藏" left-arrow @click-left="$router.back()" />
    <div v-if="favorites.length === 0">
      <van-empty description="暂无收藏" />
    </div>
    <div v-else class="fav-list">
      <div v-for="item in favorites" :key="item.id" class="fav-card" @click="$router.push(`/article/${item.articleId}`)">
        <div class="fav-title">{{ item.title }}</div>
        <div class="fav-time">{{ item.createdAt }}</div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'

const favorites = ref([])
</script>

<style scoped>
.fav-card { padding: 14px 16px; border-bottom: 1px solid #f0f0f0; }
.fav-title { font-size: 15px; font-weight: bold; }
.fav-time { font-size: 12px; color: #999; margin-top: 4px; }
</style>
