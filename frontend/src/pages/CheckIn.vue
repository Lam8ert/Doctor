<template>
  <div class="checkin-page">
    <van-nav-bar title="健康打卡" left-arrow @click-left="$router.back()" />
    <van-form @submit="onSubmit">
      <van-cell-group title="今日打卡">
        <van-field v-model="form.meals" label="今天吃了什么" type="textarea" rows="2" placeholder="记录三餐饮食内容" />
        <van-field v-model="form.exercise" label="有什么运动" type="textarea" rows="2" placeholder="记录运动类型和时长" />
        <van-field v-model="form.sleepAt" label="晚上几点睡" placeholder="如 23:00" />
        <van-field v-model="form.wakeAt" label="早晨几点起" placeholder="如 07:00" />
      </van-cell-group>
      <div style="margin: 16px;">
        <van-button round block type="primary" native-type="submit">提交打卡</van-button>
      </div>
    </van-form>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { showToast } from 'vant'

const form = ref({ meals: '', exercise: '', sleepAt: '', wakeAt: '' })

function onSubmit() {
  showToast('打卡成功！')
}
</script>
