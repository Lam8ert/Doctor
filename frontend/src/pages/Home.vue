<template>
  <div class="home-page">
    <van-pull-refresh v-model="refreshing" @refresh="onRefresh">
      <!-- 轮播图 -->
      <van-swipe :autoplay="3000" indicator-color="white" class="banner-swipe">
        <van-swipe-item v-for="banner in banners" :key="banner.id">
          <img :src="banner.imageUrl" class="banner-img" />
        </van-swipe-item>
        <template #indicator="{ active, total }">
          <div class="custom-indicator">{{ active + 1 }}/{{ total }}</div>
        </template>
      </van-swipe>

      <!-- 在线医师 -->
      <div class="section">
        <div class="section-title">👨‍⚕️ 在线医师</div>
        <div class="doctor-list">
          <div
            v-for="doctor in doctors"
            :key="doctor.id"
            class="doctor-card"
            @click="$router.push(`/doctor/${doctor.id}`)"
          >
            <AvatarImage :name="doctor.name" :size="60" />
            <div class="doctor-name">{{ doctor.name }}</div>
            <div class="doctor-title">{{ doctor.title }}</div>
          </div>
        </div>
      </div>

      <!-- 快捷入口 -->
      <div class="section">
        <div class="quick-actions">
          <van-grid :column-num="4" :border="false">
            <van-grid-item icon="medal-o" text="生活方案" to="/lifestyle" />
            <van-grid-item icon="chart-trending-o" text="风险评估" to="/risk-assessment" />
            <van-grid-item icon="records" text="健康打卡" to="/check-in" />
            <van-grid-item icon="star-o" text="收藏夹" to="/favorites" />
          </van-grid>
        </div>
      </div>

      <!-- 健康科普 -->
      <div class="section">
        <div class="section-title">
          📰 健康科普
          <span class="more-link" @click="$router.push('/health-info')">更多 ></span>
        </div>
        <van-skeleton title :row="3" :loading="articlesLoading" v-if="articlesLoading">
          <div v-for="article in articles" :key="article.id" class="article-card" @click="$router.push(`/article/${article.id}`)">
            <img :src="article.coverImage || article.cover_image" class="article-cover" />
            <div class="article-info">
              <div class="article-title">{{ article.title }}</div>
              <div class="article-summary">{{ article.summary }}</div>
              <div class="article-meta">
                <span>{{ article.sourceName || article.source_name }}</span>
                <span>{{ formatDate(article.publishedAt || article.published_at) }}</span>
              </div>
            </div>
          </div>
          <van-empty v-if="!articlesLoading && articles.length === 0" description="暂无资讯" />
        </van-skeleton>
      </div>
    </van-pull-refresh>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { bannerApi, doctorApi, articleApi } from '@/utils/api'
import AvatarImage from '@/components/AvatarImage.vue'

const refreshing = ref(false)
const articlesLoading = ref(false)
const banners = ref([])
const doctors = ref([])
const articles = ref([])

async function loadData() {
  try {
    const [bannerRes, doctorRes] = await Promise.all([
      bannerApi.list().catch(() => []),
      doctorApi.list().catch(() => [])
    ])
    banners.value = bannerRes || []
    doctors.value = doctorRes || []
  } catch (e) { /* ignore */ }

  articlesLoading.value = true
  try {
    const res = await articleApi.list({ page: 1, size: 5 })
    articles.value = res.records || res || []
  } catch (e) {
    articles.value = []
  } finally {
    articlesLoading.value = false
  }
}

async function onRefresh() {
  await loadData()
  refreshing.value = false
}

function formatDate(dateStr) {
  if (!dateStr) return ''
  return dateStr.substring(0, 10)
}

onMounted(loadData)
</script>

<style scoped>
.banner-swipe { height: 180px; }
.banner-img { width: 100%; height: 180px; object-fit: cover; }
.custom-indicator {
  position: absolute; bottom: 6px; right: 6px; color: #fff;
  font-size: 12px; background: rgba(0,0,0,0.4); border-radius: 10px;
  padding: 2px 8px;
}
.section { padding: 16px 16px 0; }
.section-title {
  font-size: 18px; font-weight: bold; margin-bottom: 12px;
  display: flex; justify-content: space-between; align-items: center;
}
.more-link { font-size: 13px; color: #1989fa; font-weight: normal; cursor: pointer; }
.doctor-list { display: flex; justify-content: space-around; gap: 8px; }
.doctor-card { text-align: center; padding: 8px; flex: 1; background: #f7f8fa; border-radius: 12px; }
.doctor-name { font-size: 14px; font-weight: bold; margin-top: 8px; }
.doctor-title { font-size: 12px; color: #666; }
.quick-actions { margin: 0 -16px; }
.article-card { display: flex; padding: 12px 0; border-bottom: 1px solid #f0f0f0; }
.article-cover { width: 100px; height: 70px; border-radius: 8px; object-fit: cover; margin-right: 12px; flex-shrink: 0; }
.article-info { flex: 1; min-width: 0; }
.article-title { font-size: 15px; font-weight: bold; overflow: hidden; text-overflow: ellipsis; white-space: nowrap; }
.article-summary { font-size: 13px; color: #999; margin-top: 4px; overflow: hidden; text-overflow: ellipsis; white-space: nowrap; }
.article-meta { font-size: 12px; color: #ccc; margin-top: 4px; display: flex; gap: 12px; }
</style>
