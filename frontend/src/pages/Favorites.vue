<template>
  <div class="favorites-page">
    <van-nav-bar title="我的收藏" left-arrow @click-left="$router.back()" />

    <van-skeleton title :row="3" :loading="loading" v-if="loading" />

    <div v-else-if="list.length === 0">
      <van-empty description="暂无收藏" />
    </div>

    <div v-else class="fav-list">
      <div
        v-for="item in list"
        :key="item.id"
        class="fav-card"
        @click="$router.push(`/article/${item.articleId || item.article_id}`)"
      >
        <div class="fav-title van-ellipsis">{{ item.title || '文章' }}</div>
        <div class="fav-summary van-ellipsis">{{ item.summary || '' }}</div>
        <div class="fav-time">{{ formatDate(item.createdAt || item.created_at) }}</div>
      </div>

      <div v-if="hasMore" class="load-more">
        <van-button plain size="small" @click="loadMore" :loading="loadingMore">加载更多</van-button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { showToast } from 'vant'
import { favoriteApi } from '@/utils/api'
import { useUserStore } from '@/store'

const router = useRouter()
const userStore = useUserStore()

const loading = ref(true)
const loadingMore = ref(false)
const list = ref([])
const page = ref(1)
const total = ref(0)
const hasMore = ref(false)
const size = 10

onMounted(async () => {
  if (!userStore.isLoggedIn) {
    router.push('/login')
    return
  }
  await loadData()
})

async function loadData() {
  loading.value = true
  try {
    const res = await favoriteApi.list({ page: page.value, size })
    const records = res.records || res || []
    total.value = res.total || records.length
    list.value = records
    hasMore.value = page.value * size < total.value
  } catch {
    list.value = []
  } finally {
    loading.value = false
  }
}

async function loadMore() {
  loadingMore.value = true
  page.value++
  try {
    const res = await favoriteApi.list({ page: page.value, size })
    const records = res.records || res || []
    list.value.push(...records)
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
.fav-card { padding: 14px 16px; border-bottom: 1px solid #f0f0f0; cursor: pointer; }
.fav-title { font-size: 15px; font-weight: bold; margin-bottom: 4px; }
.fav-summary { font-size: 13px; color: #999; margin-bottom: 4px; }
.fav-time { font-size: 12px; color: #ccc; }
.load-more { text-align: center; padding: 16px; }
</style>
