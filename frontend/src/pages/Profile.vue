<template>
  <div class="profile-page">
    <!-- 用户信息头部 -->
    <div class="user-header">
      <AvatarImage
        :name="userStore.userInfo?.nickname || userStore.userInfo?.username || '用户'"
        :size="70"
        @click="handleAvatarClick"
        style="cursor:pointer"
      />
      <div class="user-name">{{ userStore.userInfo?.nickname || '用户' }}</div>
      <div class="user-subtitle">用户名：{{ userStore.userInfo?.username || '-' }}</div>
    </div>

    <!-- 身体指标概览 -->
    <div class="stats-section" v-if="userStore.userInfo">
      <van-grid :column-num="4" :border="false">
        <van-grid-item>
          <template #text>
            <div class="stat-value">{{ userStore.userInfo.age || '-' }}</div>
            <div class="stat-label">年龄</div>
          </template>
        </van-grid-item>
        <van-grid-item>
          <template #text>
            <div class="stat-value">{{ userStore.userInfo.height || '-' }}</div>
            <div class="stat-label">身高(cm)</div>
          </template>
        </van-grid-item>
        <van-grid-item>
          <template #text>
            <div class="stat-value">{{ userStore.userInfo.weight || '-' }}</div>
            <div class="stat-label">体重(kg)</div>
          </template>
        </van-grid-item>
        <van-grid-item>
          <template #text>
            <div class="stat-value">{{ userStore.userInfo.fastingBloodSugar || userStore.userInfo.fasting_blood_sugar || '-' }}</div>
            <div class="stat-label">血糖(mmol/L)</div>
          </template>
        </van-grid-item>
      </van-grid>
    </div>

    <!-- 功能菜单 -->
    <van-cell-group title="功能服务">
      <van-cell title="编辑个人信息" icon="edit" is-link @click="showEditSheet = true" />
      <van-cell title="糖尿病风险评估" icon="medal-o" is-link to="/risk-assessment" />
      <van-cell title="健康打卡" icon="records" is-link to="/check-in" />
      <van-cell title="我的收藏" icon="star-o" is-link to="/favorites" />
    </van-cell-group>

    <!-- 登出 -->
    <div class="logout-section">
      <van-button round block plain type="danger" @click="handleLogout">退出登录</van-button>
    </div>

    <!-- 编辑个人信息弹出层 -->
    <van-action-sheet v-model:show="showEditSheet" title="编辑个人信息" close-on-click-action>
      <div class="edit-form">
        <van-form @submit="handleUpdate">
          <van-field
            v-model="editForm.nickname"
            label="昵称"
            placeholder="请输入昵称"
          />
          <van-field
            v-model="editForm.age"
            label="年龄"
            placeholder="请输入年龄"
            type="number"
          />
          <van-field
            v-model="editForm.height"
            label="身高(cm)"
            placeholder="请输入身高"
            type="number"
          />
          <van-field
            v-model="editForm.weight"
            label="体重(kg)"
            placeholder="请输入体重"
            type="number"
          />
          <van-field
            v-model="editForm.dietaryHabits"
            label="饮食习惯"
            placeholder="如：少油少盐"
          />
          <div style="margin: 16px">
            <van-button round block type="primary" native-type="submit" :loading="updating">
              保存
            </van-button>
          </div>
        </van-form>
      </div>
    </van-action-sheet>
  </div>
</template>

<script setup>
import { ref, onMounted, watch } from 'vue'
import { useRouter } from 'vue-router'
import { showToast, showConfirmDialog } from 'vant'
import { useUserStore } from '@/store'
import AvatarImage from '@/components/AvatarImage.vue'

const router = useRouter()
const userStore = useUserStore()

const showEditSheet = ref(false)
const updating = ref(false)

const editForm = ref({
  nickname: '',
  age: '',
  height: '',
  weight: '',
  dietaryHabits: ''
})

// 弹出编辑时填充当前数据
watch(showEditSheet, (val) => {
  if (val && userStore.userInfo) {
    const u = userStore.userInfo
    editForm.value = {
      nickname: u.nickname || '',
      age: u.age ? String(u.age) : '',
      height: u.height ? String(u.height) : '',
      weight: u.weight ? String(u.weight) : '',
      dietaryHabits: u.dietaryHabits || u.dietary_habits || ''
    }
  }
})

onMounted(async () => {
  if (!userStore.isLoggedIn) {
    router.push('/login')
    return
  }
  if (!userStore.userInfo) {
    await userStore.fetchUserInfo()
  }
})

async function handleUpdate() {
  updating.value = true
  try {
    const data = {
      nickname: editForm.value.nickname || undefined,
      age: editForm.value.age ? Number(editForm.value.age) : undefined,
      height: editForm.value.height ? Number(editForm.value.height) : undefined,
      weight: editForm.value.weight ? Number(editForm.value.weight) : undefined,
      dietaryHabits: editForm.value.dietaryHabits || undefined
    }
    await userStore.updateUserInfo(data)
    showToast('保存成功')
    showEditSheet.value = false
  } catch (e) {
    showToast(e.message || '保存失败')
  } finally {
    updating.value = false
  }
}

function handleAvatarClick() {
  // 头像上传功能（简化处理）
  showToast('头像上传功能待实现')
}

async function handleLogout() {
  try {
    await showConfirmDialog({ title: '提示', message: '确定退出登录吗？' })
    userStore.logout()
    showToast('已退出')
    router.push('/login')
  } catch { /* 取消操作 */ }
}
</script>

<style scoped>
.user-header { text-align: center; padding: 30px 16px; background: linear-gradient(135deg, #1989fa, #07c160); color: white; }
.user-name { font-size: 20px; font-weight: bold; margin-top: 12px; }
.user-subtitle { font-size: 13px; margin-top: 4px; opacity: 0.8; }
.stats-section { background: white; margin-bottom: 12px; }
.stat-value { font-size: 18px; font-weight: bold; color: #1989fa; }
.stat-label { font-size: 12px; color: #999; margin-top: 2px; }
.logout-section { padding: 30px 16px; }
.edit-form { padding: 16px; }
</style>
