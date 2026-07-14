<template>
  <div class="health-info-page">
    <van-search
      v-model="keyword"
      placeholder="搜索健康资讯"
      @search="onSearch"
      @clear="onSearch"
    />

    <div class="info-list">
      <van-skeleton title :row="3" :loading="loading" v-for="i in 3" :key="i" v-if="loading" />

      <div v-for="article in articles" :key="article.id" class="info-card" @click="$router.push(`/article/${article.id}`)">
        <img :src="article.coverImage || article.cover_image" class="info-cover" />
        <div class="info-content">
          <div class="info-title van-multi-ellipsis--l2">{{ article.title }}</div>
          <div class="info-summary">{{ (article.summary || '').substring(0, 60) }}</div>
          <div class="info-meta">
            <span>{{ article.sourceName || article.source_name || '健康科普' }}</span>
            <span>{{ formatDate(article.publishedAt || article.published_at) }}</span>
          </div>
        </div>
      </div>

      <van-empty v-if="!loading && articles.length === 0" description="暂无资讯" />
    </div>

    <!-- 加载更多 -->
    <div v-if="hasMore" class="load-more">
      <van-button plain size="small" @click="loadMore" :loading="loadingMore">加载更多</van-button>
    </div>

    <!-- 漂浮收藏按钮 -->
    <div class="fab-favorites" @click="$router.push('/favorites')">
      <van-icon name="star-o" size="20" />
      <span class="fab-text">收藏夹</span>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { articleApi } from '@/utils/api'

const keyword = ref('')
const articles = ref([])
const loading = ref(true)
const loadingMore = ref(false)
const page = ref(1)
const total = ref(0)
const hasMore = ref(false)
const size = 10

onMounted(async () => {
  await loadArticles()
})

async function loadArticles() {
  loading.value = true
  try {
    const params = { page: page.value, size }
    if (keyword.value.trim()) {
      params.keyword = keyword.value.trim()
    }
    const res = await articleApi.list(params)
    const records = res.records || res || []
    total.value = res.total || records.length
    articles.value = records
    hasMore.value = page.value * size < total.value
  } catch {
    articles.value = []
  } finally {
    loading.value = false
  }
}

async function onSearch() {
  page.value = 1
  await loadArticles()
}

async function loadMore() {
  loadingMore.value = true
  page.value++
  try {
    const params = { page: page.value, size }
    if (keyword.value.trim()) {
      params.keyword = keyword.value.trim()
    }
    const res = await articleApi.list(params)
    const records = res.records || res || []
    articles.value.push(...records)
    hasMore.value = page.value * size < total.value
  } catch {
    page.value--
  } finally {
    loadingMore.value = false
  }
}

function formatDate(dateStr) {
  if (!dateStr) return ''
  return dateStr.substring(0, 10)
}
</script>

<style scoped>
.info-card { display: flex; padding: 12px 16px; border-bottom: 1px solid #f0f0f0; }
.info-cover { width: 100px; height: 70px; border-radius: 8px; margin-right: 12px; object-fit: cover; flex-shrink: 0; }
.info-content { flex: 1; min-width: 0; }
.info-title { font-size: 15px; font-weight: bold; margin-bottom: 4px; }
.info-summary { font-size: 13px; color: #999; margin-bottom: 4px; }
.info-meta { font-size: 12px; color: #ccc; display: flex; gap: 12px; }
.load-more { text-align: center; padding: 16px; }
.fab-favorites {
  position: fixed; bottom: 70px; right: 16px;
  background: #1989fa; color: white; width: 60px; height: 60px;
  border-radius: 50%; display: flex; flex-direction: column;
  align-items: center; justify-content: center; box-shadow: 0 2px 10px rgba(0,0,0,0.2);
  z-index: 10; cursor: pointer;
}
.fab-text { font-size: 10px; margin-top: 2px; }
</style>
