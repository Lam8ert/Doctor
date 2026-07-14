<template>
  <div class="lifestyle-page">
    <!-- 加载中 -->
    <div v-if="loading" class="loading-wrap">
      <van-loading size="24px">加载中...</van-loading>
    </div>

    <!-- 无方案 → 引导定制 -->
    <div v-else-if="!hasPlan && !showForm" class="no-plan">
      <van-empty description="您还没有定制生活方案">
        <van-button round type="primary" @click="showForm = true">立即定制方案</van-button>
      </van-empty>
    </div>

    <!-- 定制表单：录入生活习惯 -->
    <van-form v-else-if="showForm" @submit="onSubmit">
      <van-cell-group title="请补充生活习惯（第二次信息录入）">
        <van-field
          v-model="form.sleepHabit"
          label="作息习惯"
          placeholder="如：早睡早起"
          :rules="[{ required: true, message: '请选择作息习惯' }]"
        />
        <van-field
          v-model="form.tastePreference"
          label="口味偏好"
          placeholder="如：偏咸/偏甜"
          :rules="[{ required: true, message: '请选择口味偏好' }]"
        />
        <van-field
          v-model="form.workType"
          label="工作类型"
          placeholder="如：脑力劳动者"
          :rules="[{ required: true, message: '请选择工作类型' }]"
        />
        <van-field v-model="form.workDescription" label="工作说明" type="textarea" rows="2" placeholder="工作情况补充说明（选填）" />
      </van-cell-group>
      <div style="margin: 16px;">
        <van-button round block type="primary" native-type="submit" :loading="submitting">
          提交并生成方案
        </van-button>
      </div>
    </van-form>

    <!-- 已有方案展示 -->
    <div v-else-if="plan" class="plan-detail">
      <div class="plan-header">
        <div class="plan-version">方案 v{{ plan.version }} · {{ formatDate(plan.createdAt || plan.created_at) }}</div>
      </div>

      <van-cell-group :border="false">
        <van-cell title="🥗 饮食管理">
          <template #label>
            <div class="plan-content">{{ plan.dietPlan || plan.diet_plan }}</div>
          </template>
        </van-cell>
        <van-cell title="🏃 运动管理">
          <template #label>
            <div class="plan-content">{{ plan.exercisePlan || plan.exercise_plan }}</div>
          </template>
        </van-cell>
        <van-cell title="😴 作息管理">
          <template #label>
            <div class="plan-content">{{ plan.sleepPlan || plan.sleep_plan }}</div>
          </template>
        </van-cell>
        <van-cell title="💡 综合建议">
          <template #label>
            <div class="plan-content">{{ plan.aiAdvice || plan.ai_advice }}</div>
          </template>
        </van-cell>
      </van-cell-group>

      <div class="plan-actions">
        <van-button round block type="success" class="action-btn" @click="$router.push('/check-in')">
          ✅ 运动与饮食打卡
        </van-button>
        <van-button round plain block type="primary" class="action-btn" @click="reGenerate" :loading="regenerating">
          🔄 重新生成方案
        </van-button>
      </div>
    </div>

    <!-- 无方案（加载后） -->
    <van-empty v-else description="暂无方案数据" />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { showToast } from 'vant'
import { lifestyleApi, planApi } from '@/utils/api'
import { useUserStore } from '@/store'

const router = useRouter()
const userStore = useUserStore()

const loading = ref(true)
const submitting = ref(false)
const regenerating = ref(false)
const hasPlan = ref(false)
const showForm = ref(false)
const plan = ref(null)

const form = ref({
  sleepHabit: '',
  tastePreference: '',
  workType: '',
  workDescription: ''
})

onMounted(async () => {
  if (!userStore.isLoggedIn) {
    router.push('/login')
    return
  }
  await loadPlan()
  loading.value = false
})

async function loadPlan() {
  try {
    const res = await planApi.getActive()
    plan.value = res
    hasPlan.value = true
  } catch {
    hasPlan.value = false
  }
}

async function onSubmit() {
  if (!userStore.isLoggedIn) {
    showToast('请先登录')
    router.push('/login')
    return
  }

  submitting.value = true
  try {
    // 保存生活习惯
    await lifestyleApi.saveOrUpdate({
      sleepHabit: form.value.sleepHabit,
      tastePreference: form.value.tastePreference,
      workType: form.value.workType,
      workDescription: form.value.workDescription || undefined
    })

    // 生成方案
    const res = await planApi.generate()
    plan.value = res
    hasPlan.value = true
    showForm.value = false
    showToast('方案生成成功！')
  } catch (e) {
    showToast(e.message || '方案生成失败')
  } finally {
    submitting.value = false
  }
}

async function reGenerate() {
  regenerating.value = true
  try {
    const res = await planApi.generate()
    plan.value = res
    showToast('方案已重新生成')
  } catch {
    showToast('重新生成失败')
  } finally {
    regenerating.value = false
  }
}

function formatDate(dateStr) {
  if (!dateStr) return ''
  return dateStr.substring(0, 10)
}
</script>

<style scoped>
.loading-wrap { display: flex; justify-content: center; align-items: center; min-height: 60vh; }
.plan-detail { padding: 16px; }
.plan-header { text-align: center; margin-bottom: 16px; }
.plan-version { font-size: 13px; color: #999; }
.plan-content { font-size: 14px; color: #333; line-height: 1.6; white-space: pre-wrap; margin-top: 8px; }
.plan-actions { margin-top: 24px; }
.action-btn { margin-bottom: 12px; }
</style>
