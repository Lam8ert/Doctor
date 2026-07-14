<template>
  <div class="checkin-page">
    <van-nav-bar title="健康打卡" left-arrow @click-left="$router.back()" />

    <!-- 今日是否已打卡 -->
    <div v-if="todayRecord" class="already-checkin">
      <van-notice-bar color="#07c160" background="#f0fff0">
        ✅ 今日已打卡 ({{ todayRecord.checkInDate || todayRecord.check_in_date }})
      </van-notice-bar>
      <div class="today-summary">
        <van-cell-group title="今日记录">
          <van-cell title="饮食" :label="todayRecord.mealsDescription || todayRecord.meals_description" />
          <van-cell title="运动" :label="todayRecord.exerciseDescription || todayRecord.exercise_description" />
          <van-cell title="就寝" :label="todayRecord.sleepAt || todayRecord.sleep_at || '未记录'" />
          <van-cell title="起床" :label="todayRecord.wakeAt || todayRecord.wake_at || '未记录'" />
        </van-cell-group>
      </div>
    </div>

    <!-- 打卡表单 -->
    <van-form v-else @submit="onSubmit">
      <van-cell-group title="今日打卡">
        <van-field
          v-model="form.mealsDescription"
          label="今天吃了什么"
          type="textarea"
          rows="2"
          placeholder="记录三餐饮食内容"
          :rules="[{ required: true, message: '请填写饮食内容' }]"
        />
        <van-field
          v-model="form.exerciseDescription"
          label="有什么运动"
          type="textarea"
          rows="2"
          placeholder="记录运动类型和时长"
          :rules="[{ required: true, message: '请填写运动内容' }]"
        />
        <van-field v-model="form.sleepAt" label="晚上几点睡" placeholder="如 23:00" />
        <van-field v-model="form.wakeAt" label="早晨几点起" placeholder="如 07:00" />
      </van-cell-group>
      <div style="margin: 16px;">
        <van-button round block type="primary" native-type="submit" :loading="submitting">
          提交打卡
        </van-button>
      </div>
    </van-form>

    <!-- 打卡历史 -->
    <div class="history-section" v-if="history.length > 0">
      <van-divider>打卡历史</van-divider>
      <van-cell
        v-for="item in history"
        :key="item.id"
        :title="item.checkInDate || item.check_in_date"
        :label="'饮食: ' + (item.mealsDescription || item.meals_description || '').substring(0, 30) + '...'"
        is-link
        @click="showDetail(item)"
      />
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { showToast, showDialog } from 'vant'
import { checkInApi } from '@/utils/api'
import { useUserStore } from '@/store'

const router = useRouter()
const userStore = useUserStore()

const submitting = ref(false)
const todayRecord = ref(null)
const history = ref([])

const form = ref({
  mealsDescription: '',
  exerciseDescription: '',
  sleepAt: '',
  wakeAt: ''
})

onMounted(async () => {
  if (!userStore.isLoggedIn) {
    router.push('/login')
    return
  }
  await loadData()
})

async function loadData() {
  try {
    const today = await checkInApi.getToday()
    todayRecord.value = today
  } catch { /* 无今日记录 */ }

  try {
    const now = new Date()
    const res = await checkInApi.getHistory({ year: now.getFullYear(), month: now.getMonth() + 1 })
    history.value = Array.isArray(res) ? res : (res.records || [])
  } catch { /* 无历史 */ }
}

async function onSubmit() {
  submitting.value = true
  try {
    await checkInApi.submit({
      mealsDescription: form.value.mealsDescription,
      exerciseDescription: form.value.exerciseDescription,
      sleepAt: form.value.sleepAt || undefined,
      wakeAt: form.value.wakeAt || undefined
    })
    showToast('打卡成功！🎉')
    await loadData()
  } catch (e) {
    showToast(e.message || '打卡失败')
  } finally {
    submitting.value = false
  }
}

function showDetail(item) {
  showDialog({
    title: item.checkInDate || item.check_in_date,
    message: `🥗 饮食：${item.mealsDescription || item.meals_description || '未记录'}\n\n🏃 运动：${item.exerciseDescription || item.exercise_description || '未记录'}\n\n😴 就寝：${item.sleepAt || item.sleep_at || '未记录'}\n\n🌅 起床：${item.wakeAt || item.wake_at || '未记录'}`,
    confirmButtonText: '关闭'
  })
}
</script>

<style scoped>
.already-checkin { padding: 16px; }
.history-section { padding: 0 16px 30px; }
</style>
