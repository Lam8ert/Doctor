<template>
  <div class="lifestyle-page">
    <!-- 方案检查提示 -->
    <div v-if="!hasPlan" class="no-plan">
      <van-empty description="您还没有定制生活方案">
        <van-button round type="primary" @click="showForm = true">立即定制方案</van-button>
      </van-empty>
    </div>

    <!-- 定制表单 -->
    <van-form v-else-if="showForm" @submit="onSubmit">
      <van-cell-group title="请补充生活习惯">
        <van-field v-model="form.sleepHabit" label="作息习惯" placeholder="早睡早起/晚睡早起/晚睡晚起" />
        <van-field v-model="form.tastePreference" label="口味偏好" placeholder="偏咸/偏甜" />
        <van-field v-model="form.workType" label="工作类型" placeholder="脑力劳动者/体力劳动者" />
      </van-cell-group>
      <div style="margin: 16px;">
        <van-button round block type="primary" native-type="submit">提交并生成方案</van-button>
      </div>
    </van-form>

    <!-- 已有方案展示 -->
    <div v-else class="plan-detail">
      <van-cell-group title="饮食管理">
        <van-cell :label="plan.dietPlan" />
      </van-cell-group>
      <van-cell-group title="运动管理">
        <van-cell :label="plan.exercisePlan" />
      </van-cell-group>
      <van-cell-group title="作息管理">
        <van-cell :label="plan.sleepPlan" />
      </van-cell-group>

      <van-button round block type="success" class="checkin-btn" @click="$router.push('/check-in')">
        运动与饮食打卡
      </van-button>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'

const hasPlan = ref(false)
const showForm = ref(false)

const form = ref({
  sleepHabit: '',
  tastePreference: '',
  workType: ''
})

const plan = ref({
  dietPlan: '控制碳水化合物摄入，增加膳食纤维...',
  exercisePlan: '每周至少150分钟中等强度运动...',
  sleepPlan: '建议22:30前入睡，保证7-8小时睡眠...'
})

function onSubmit() {
  hasPlan.value = true
  showForm.value = false
}
</script>

<style scoped>
.checkin-btn { margin: 20px 16px; }
</style>
