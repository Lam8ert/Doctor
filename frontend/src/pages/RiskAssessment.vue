<template>
  <div class="risk-assessment-page">
    <van-nav-bar title="糖尿病风险评估" left-arrow @click-left="$router.back()" />

    <van-form @submit="onSubmit">
      <van-cell-group title="请输入您的信息">
        <van-field
          v-model="form.age"
          label="年龄"
          placeholder="请输入年龄"
          :rules="[{ required: true, message: '请输入年龄' }]"
          type="number"
        />
        <van-field
          v-model="form.height"
          label="身高(cm)"
          placeholder="请输入身高"
          :rules="[{ required: true, message: '请输入身高' }]"
          type="number"
        />
        <van-field
          v-model="form.weight"
          label="体重(kg)"
          placeholder="请输入体重"
          :rules="[{ required: true, message: '请输入体重' }]"
          type="number"
        />
        <van-field
          v-model="form.fastingBloodSugar"
          label="空腹血糖(mmol/L)"
          placeholder="请输入空腹血糖值"
          :rules="[{ required: true, message: '请输入空腹血糖' }]"
          type="number"
        />
        <van-field v-model="form.systolic" label="收缩压(mmHg)" placeholder="如 120" type="number" />
        <van-field v-model="form.diastolic" label="舒张压(mmHg)" placeholder="如 80" type="number" />
      </van-cell-group>
      <div style="margin: 16px;">
        <van-button round block type="primary" native-type="submit" :loading="submitting">
          开始评估
        </van-button>
      </div>
    </van-form>

    <!-- 评估结果弹窗 -->
    <van-dialog v-model:show="showResult" title="评估结果" :closeOnClickOverlay="true">
      <div class="result-content">
        <div class="risk-level">
          风险等级：
          <span :class="'level-' + levelClass">{{ result.riskLevel || result.risk_level }}</span>
        </div>
        <div class="risk-score">风险评分：{{ result.riskScore || result.risk_score }} 分</div>
        <van-divider />
        <div class="risk-advice">{{ result.aiSuggestion || result.ai_suggestion }}</div>
      </div>
    </van-dialog>

    <!-- 历史记录 -->
    <div class="history-section" v-if="history.length > 0">
      <van-divider>评估历史</van-divider>
      <van-cell
        v-for="item in history"
        :key="item.id"
        :title="'评分: ' + (item.riskScore || item.risk_score) + ' · ' + (item.riskLevel || item.risk_level)"
        :label="formatDate(item.createdAt || item.created_at)"
      />
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'
import { useRouter } from 'vue-router'
import { showToast } from 'vant'
import { riskApi } from '@/utils/api'
import { useUserStore } from '@/store'

const router = useRouter()
const userStore = useUserStore()

const submitting = ref(false)
const showResult = ref(false)
const result = ref({})
const history = ref([])

const form = ref({
  age: '',
  height: '',
  weight: '',
  fastingBloodSugar: '',
  systolic: '',
  diastolic: ''
})

const levelClass = computed(() => {
  const level = result.value.riskLevel || result.value.risk_level
  if (level === '高风险') return 'high'
  if (level === '中风险') return 'mid'
  return 'low'
})

onMounted(async () => {
  if (!userStore.isLoggedIn) {
    router.push('/login')
    return
  }
  try {
    const res = await riskApi.getHistory()
    history.value = Array.isArray(res) ? res : []
  } catch { /* 忽略 */ }
})

async function onSubmit() {
  submitting.value = true
  try {
    const data = {
      age: Number(form.value.age),
      height: Number(form.value.height),
      weight: Number(form.value.weight),
      fastingBloodSugar: Number(form.value.fastingBloodSugar),
      bloodPressureSystolic: form.value.systolic ? Number(form.value.systolic) : undefined,
      bloodPressureDiastolic: form.value.diastolic ? Number(form.value.diastolic) : undefined
    }
    const res = await riskApi.assess(data)
    result.value = res
    showResult.value = true
    // 刷新历史
    const h = await riskApi.getHistory()
    history.value = Array.isArray(h) ? h : []
  } catch (e) {
    showToast(e.message || '评估失败')
  } finally {
    submitting.value = false
  }
}

function formatDate(dateStr) {
  if (!dateStr) return ''
  return dateStr.substring(0, 10)
}
</script>

<style scoped>
.result-content { padding: 16px; text-align: center; }
.risk-level { font-size: 18px; margin-bottom: 8px; font-weight: bold; }
.level-low { color: #07c160; }
.level-mid { color: #ff976a; }
.level-high { color: #ee0a24; }
.risk-score { font-size: 16px; color: #666; margin-bottom: 8px; }
.risk-advice { font-size: 14px; color: #333; text-align: left; line-height: 1.6; white-space: pre-wrap; }
.history-section { padding: 0 16px 30px; }
</style>
