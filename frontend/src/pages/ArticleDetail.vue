<template>
  <div class="article-detail-page">
    <van-nav-bar :title="article.title" left-arrow @click-left="$router.back()">
      <template #right>
        <van-icon name="star-o" size="20" @click="toggleFavorite" />
      </template>
    </van-nav-bar>
    <div class="article-content" v-html="article.content"></div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { showToast } from 'vant'

const route = useRoute()
const article = ref({ title: '', content: '' })
const isFavorited = ref(false)

onMounted(() => {
  const id = route.params.id
  article.value = {
    title: '糖尿病饮食管理指南',
    content: '<p>糖尿病患者的饮食管理是控制血糖的重要环节...</p><p>建议：少食多餐，控制碳水化合物摄入...</p>'
  }
})

function toggleFavorite() {
  isFavorited.value = !isFavorited.value
  showToast(isFavorited.value ? '已收藏' : '已取消收藏')
}
</script>

<style scoped>
.article-content { padding: 16px; line-height: 1.8; }
</style>
