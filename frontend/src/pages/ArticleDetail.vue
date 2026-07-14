<template>
  <div class="article-detail-page">
    <van-nav-bar :title="article.title || '文章详情'" left-arrow @click-left="$router.back()">
      <template #right>
        <van-icon
          :name="isFavorited ? 'star' : 'star-o'"
          :color="isFavorited ? '#ff6b35' : '#333'"
          size="20"
          @click="toggleFavorite"
        />
      </template>
    </van-nav-bar>

    <van-loading v-if="loading" class="loading-wrap" size="24px">加载中...</van-loading>

    <div v-else class="article-body">
      <h1 class="article-title">{{ article.title }}</h1>
      <div class="article-meta">
        <span>{{ article.sourceName || article.source_name || '健康科普' }}</span>
        <span>{{ formatDate(article.publishedAt || article.published_at) }}</span>
      </div>
      <van-divider />
      <div class="article-content" v-html="article.content"></div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { showToast } from 'vant'
import { articleApi } from '@/utils/api'
import { useUserStore } from '@/store'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()

const loading = ref(true)
const article = ref({ title: '', content: '' })
const isFavorited = ref(false)

onMounted(async () => {
  const id = Number(route.params.id)
  try {
    const res = await articleApi.getById(id)
    article.value = res
  } catch {
    showToast('文章加载失败')
    article.value = { title: '文章加载失败', content: '<p>请稍后再试</p>' }
  } finally {
    loading.value = false
  }

  // 检查收藏状态
  if (userStore.isLoggedIn) {
    try {
      isFavorited.value = await articleApi.checkFavorite(id)
    } catch { /* 忽略 */ }
  }
})

async function toggleFavorite() {
  if (!userStore.isLoggedIn) {
    showToast('请先登录')
    router.push('/login')
    return
  }

  const id = Number(route.params.id)
  try {
    if (isFavorited.value) {
      await articleApi.unfavorite(id)
      isFavorited.value = false
      showToast('已取消收藏')
    } else {
      await articleApi.favorite(id)
      isFavorited.value = true
      showToast('已收藏')
    }
  } catch (e) {
    showToast(e.message || '操作失败')
  }
}

function formatDate(dateStr) {
  if (!dateStr) return ''
  return dateStr.substring(0, 10)
}
</script>

<style scoped>
.loading-wrap { display: flex; justify-content: center; align-items: center; min-height: 60vh; }
.article-body { padding: 16px; }
.article-title { font-size: 22px; font-weight: bold; line-height: 1.4; margin-bottom: 8px; }
.article-meta { font-size: 13px; color: #999; }
.article-content { line-height: 1.8; font-size: 15px; color: #333; }
.article-content :deep(p) { margin-bottom: 12px; }
.article-content :deep(img) { max-width: 100%; border-radius: 8px; }
</style>
