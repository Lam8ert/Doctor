<template>
  <div class="risk-assessment-page">
    <van-nav-bar title="糖尿病风险评估" left-arrow @click-left="$router.back()" />
    <van-form @submit="onSubmit">
      <van-cell-group title="请输入您的信息">
        <van-field v-model="form.age" label="年龄" placeholder="请输入年龄" />
        <van-field v-model="form.height" label="身高(cm)" placeholder="请输入身高" />
        <van-field v-model="form.weight" label="体重(kg)" placeholder="请输入体重" />
        <van-field v-model="form.bloodSugar" label="空腹血糖(mmol/L)" placeholder="请输入空腹血糖值" />
        <van-field v-model="form.bloodPressure" label="血压(mmHg)" placeholder="如 120/80" />
      </van-cell-group>
      <div style="margin: 16px;">
        <van-button round block type="primary" native-type="submit">开始评估</van-button>
      </div>
    </van-form>

    <!-- 评估结果 -->
    <van-dialog v-model:show="showResult" title="评估结果" show-cancel-button>
      <div class="result-content">
        <div class="risk-level">风险等级：<span :class="'level-' + result.level">{{ result.levelText }}</span></div>
        <div class="risk-score">风险评分：{{ result.score }} 分</div>
        <div class="risk-advice">{{ result.advice }}</div>
      </div>
    </van-dialog>
  </div>
</template>

<script setup>
import { ref } from 'vue'

const form = ref({ age: '', height: '', weight: '', bloodSugar: '', bloodPressure: '' })
const showResult = ref(false)
const result = ref({ level: 'low', levelText: '低风险', score: 15, advice: '您目前糖尿病风险较低，请继续保持良好的生活习惯。' })

function onSubmit() {
  // TODO: 调用 AI 评估接口
  showResult.value = true
}
</script>

<style scoped>
.result-content { padding: 16px; text-align: center; }
.risk-level { font-size: 18px; margin-bottom: 8px; }
.level-low { color: #07c160; }
.level-mid { color: #ff976a; }
.level-high { color: #ee0a24; }
.risk-score { font-size: 16px; color: #666; margin-bottom: 8px; }
.risk-advice { font-size: 14px; color: #333; text-align: left; line-height: 1.6; }
</style>
