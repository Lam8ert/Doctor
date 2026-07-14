<template>
  <div class="doctor-chat-page">
    <van-nav-bar :title="doctor.name || '医师'" left-arrow @click-left="$router.back()">
      <template #subtitle>{{ doctor.title }}</template>
    </van-nav-bar>

    <div class="chat-messages" ref="messageList">
      <div v-for="msg in messages" :key="msg.id" :class="['message', msg.role]">
        <AvatarImage v-if="msg.role==='assistant'" :name="doctor.name" :size="36" class="avatar" />
        <div class="message-bubble">{{ msg.content }}</div>
        <AvatarImage v-if="msg.role==='user'" :name="userStore.userInfo?.nickname || userStore.userInfo?.username || '我'" :size="36" class="avatar" />
      </div>
      <div v-if="loading" class="message assistant">
        <AvatarImage :name="doctor.name" :size="36" class="avatar" />
        <div class="message-bubble">
          <van-loading type="ball" size="18" />
        </div>
      </div>
    </div>

    <div class="chat-input">
      <van-field
        v-model="inputText"
        :placeholder="'向' + doctor.name + '提问...'"
        :border="false"
        @keypress.enter="sendMessage"
      />
      <van-button type="primary" size="small" :disabled="!inputText.trim() || loading" @click="sendMessage">
        发送
      </van-button>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, nextTick } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { showToast } from 'vant'
import { doctorApi, chatApi } from '@/utils/api'
import { useUserStore } from '@/store'
import AvatarImage from '@/components/AvatarImage.vue'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()

const inputText = ref('')
const messageList = ref(null)
const doctor = ref({ name: '医师', title: '', avatar: '' })
const messages = ref([])
const sessionId = ref(null)
const loading = ref(false)

onMounted(async () => {
  const id = Number(route.params.id)

  // 检查登录
  if (!userStore.isLoggedIn) {
    showToast('请先登录')
    router.push('/login')
    return
  }

  // 加载医师信息
  try {
    const res = await doctorApi.getById(id)
    doctor.value = res || { name: '医师', title: '', avatar: '' }
  } catch {
    showToast('医师信息加载失败')
  }

  // 创建或获取会话
  try {
    let sessions = await chatApi.listSessions('doctor')
    if (Array.isArray(sessions)) {
      // 查找已有会话
      const existing = sessions.find(s => s.doctorId === id || s.doctor_id === id)
      if (existing) {
        sessionId.value = existing.id
        // 加载历史消息
        const msgs = await chatApi.getMessages(sessionId.value)
        messages.value = Array.isArray(msgs) ? msgs : []
        await scrollToBottom()
        return
      }
    }

    // 创建新会话
    const session = await chatApi.createSession({
      doctorId: id,
      sessionType: 'doctor',
      sessionName: doctor.value.name + '咨询'
    })
    sessionId.value = session.id
    messages.value.push({
      id: Date.now(),
      role: 'assistant',
      content: `您好，我是${doctor.value.name}${doctor.value.title ? '，' + doctor.value.title : ''}，很高兴为您服务。请问有什么健康问题需要咨询吗？`
    })
  } catch {
    messages.value.push({
      id: Date.now(),
      role: 'assistant',
      content: `您好，我是${doctor.value.name}${doctor.value.title ? '，' + doctor.value.title : ''}，很高兴为您服务。`
    })
  }
})

async function sendMessage() {
  if (!inputText.value.trim() || !sessionId.value) return
  const content = inputText.value
  inputText.value = ''

  // 添加用户消息
  messages.value.push({ id: Date.now(), role: 'user', content })
  await scrollToBottom()

  // 请求 AI 回复
  loading.value = true
  try {
    const reply = await chatApi.sendMessage(sessionId.value, { content })
    messages.value.push({
      id: reply.id || Date.now(),
      role: 'assistant',
      content: reply.content
    })
  } catch {
    messages.value.push({
      id: Date.now(),
      role: 'assistant',
      content: '抱歉，我暂时无法回复，请稍后再试。'
    })
  } finally {
    loading.value = false
    await scrollToBottom()
  }
}

async function scrollToBottom() {
  await nextTick()
  if (messageList.value) {
    messageList.value.scrollTo({ top: messageList.value.scrollHeight, behavior: 'smooth' })
  }
}
</script>

<style scoped>
.chat-messages { padding: 16px; padding-bottom: 60px; height: calc(100vh - 46px - 50px); overflow-y: auto; }
.message { margin-bottom: 16px; display: flex; align-items: flex-start; gap: 8px; }
.message.user { justify-content: flex-end; }
.message-bubble { max-width: 75%; padding: 10px 14px; border-radius: 12px; word-break: break-word; line-height: 1.5; }
.message.assistant .message-bubble { background: #f5f5f5; }
.message.user .message-bubble { background: #1989fa; color: white; order: -1; }
.avatar { flex-shrink: 0; }
.chat-input { position: fixed; bottom: 0; left: 0; right: 0; display: flex; padding: 8px; background: white; border-top: 1px solid #f0f0f0; z-index: 10; }
</style>
