<template>
  <div class="login-page">
    <div class="login-header">
      <div class="app-icon">🩺</div>
      <h1 class="app-title">糖尿病健康管理</h1>
      <p class="app-desc">科学管理 · 智能呵护</p>
    </div>

    <!-- 登录表单 -->
    <van-form v-if="!isRegister" @submit="handleLogin">
      <van-cell-group inset>
        <van-field
          v-model="form.username"
          label="用户名"
          placeholder="请输入用户名"
          :rules="[{ required: true, message: '请输入用户名' }]"
        />
        <van-field
          v-model="form.password"
          type="password"
          label="密码"
          placeholder="请输入密码"
          :rules="[{ required: true, message: '请输入密码' }]"
        />
      </van-cell-group>
      <div style="margin: 16px">
        <van-button round block type="primary" native-type="submit" :loading="loading">
          登录
        </van-button>
      </div>
      <div class="switch-link">
        还没有账号？
        <span class="link" @click="isRegister = true">立即注册</span>
      </div>
    </van-form>

    <!-- 注册表单 -->
    <van-form v-else @submit="handleRegister">
      <van-cell-group inset>
        <van-field
          v-model="form.username"
          label="用户名"
          placeholder="字母、数字或下划线，3-50位"
          :rules="[
            { required: true, message: '请输入用户名' },
            { pattern: /^[a-zA-Z0-9_]+$/, message: '只能包含字母、数字和下划线' },
            { validator: v => v.length >= 3 || '至少3个字符' }
          ]"
        />
        <van-field
          v-model="form.password"
          type="password"
          label="密码"
          placeholder="至少6位密码"
          :rules="[
            { required: true, message: '请输入密码' },
            { validator: v => v.length >= 6 || '密码至少6位' }
          ]"
        />
        <van-field v-model="form.nickname" label="昵称" placeholder="选填" />
        <van-field v-model="form.age" label="年龄" placeholder="选填" type="number" />
        <van-field v-model="form.height" label="身高(cm)" placeholder="选填" type="number" />
        <van-field v-model="form.weight" label="体重(kg)" placeholder="选填" type="number" />
        <van-field v-model="form.fastingBloodSugar" label="空腹血糖(mmol/L)" placeholder="选填" type="number" />
        <van-field v-model="form.dietaryHabits" label="饮食习惯" placeholder="选填，如：少油少盐" />
      </van-cell-group>
      <div style="margin: 16px">
        <van-button round block type="primary" native-type="submit" :loading="loading">
          注册
        </van-button>
      </div>
      <div class="switch-link">
        已有账号？
        <span class="link" @click="isRegister = false">返回登录</span>
      </div>
    </van-form>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { showToast } from 'vant'
import { useUserStore } from '@/store'

const router = useRouter()
const userStore = useUserStore()

const isRegister = ref(false)
const loading = ref(false)
const form = ref({
  username: '',
  password: '',
  nickname: '',
  age: '',
  height: '',
  weight: '',
  fastingBloodSugar: '',
  dietaryHabits: ''
})

async function handleLogin() {
  loading.value = true
  try {
    await userStore.login({
      username: form.value.username,
      password: form.value.password
    })
    showToast('登录成功')
    router.push('/')
  } catch (e) {
    // toast 已在拦截器中处理
  } finally {
    loading.value = false
  }
}

async function handleRegister() {
  loading.value = true
  try {
    const data = {
      username: form.value.username,
      password: form.value.password,
      nickname: form.value.nickname || undefined,
      age: form.value.age ? Number(form.value.age) : undefined,
      height: form.value.height ? Number(form.value.height) : undefined,
      weight: form.value.weight ? Number(form.value.weight) : undefined,
      fastingBloodSugar: form.value.fastingBloodSugar ? Number(form.value.fastingBloodSugar) : undefined,
      dietaryHabits: form.value.dietaryHabits || undefined
    }
    await userStore.register(data)
    showToast('注册成功')
    router.push('/')
  } catch (e) {
    // toast 已在拦截器中处理
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.login-page {
  min-height: 100vh;
  background: #f7f8fa;
  padding-top: 60px;
}
.login-header {
  text-align: center;
  padding: 30px 16px 40px;
}
.app-icon {
  font-size: 64px;
  margin-bottom: 12px;
}
.app-title {
  font-size: 26px;
  font-weight: bold;
  color: #333;
  margin-bottom: 8px;
}
.app-desc {
  font-size: 14px;
  color: #999;
}
.switch-link {
  text-align: center;
  font-size: 14px;
  color: #666;
  padding-bottom: 30px;
}
.link {
  color: #1989fa;
  cursor: pointer;
}
</style>
