<template>
  <div class="ai-assistant-page">
    <van-nav-bar title="AI 助手" />

    <div class="chat-messages" ref="messageList">
      <div v-for="msg in messages" :key="msg.id" :class="['message', msg.role]">
        <div class="message-bubble">{{ msg.content }}</div>
      </div>
      <div v-if="loading" class="message assistant">
        <div class="message-bubble">
          <van-loading type="ball" size="18" />
        </div>
      </div>
    </div>

    <div class="chat-input">
      <van-field
        v-model="inputText"
        placeholder="输入您的健康问题..."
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
import { useRouter } from 'vue-router'
import { showToast } from 'vant'
import { chatApi } from '@/utils/api'
import { useUserStore } from '@/store'

const router = useRouter()
const userStore = useUserStore()

const inputText = ref('')
const messageList = ref(null)
const messages = ref([])
const sessionId = ref(null)
const loading = ref(false)

onMounted(async () => {
  if (!userStore.isLoggedIn) {
    showToast('请先登录')
    router.push('/login')
    return
  }

  // 获取或创建 AI 助手会话
  try {
    let sessions = await chatApi.listSessions('assistant')
    if (Array.isArray(sessions) && sessions.length > 0) {
      sessionId.value = sessions[0].id
      const msgs = await chatApi.getMessages(sessionId.value)
      messages.value = Array.isArray(msgs) ? msgs : []
      await scrollToBottom()
      return
    }
  } catch { /* 忽略 */ }

  // 无会话时的问候
  messages.value.push({
    id: Date.now(),
    role: 'assistant',
    content: '您好！我是您的AI健康助手，可以为您提供糖尿病预防、健康管理、营养饮食、运动健身等方面的建议。有什么可以帮助您的吗？'
  })

  // 尝试创建会话
  try {
    const session = await chatApi.createSession({ sessionType: 'assistant', sessionName: 'AI 助手对话' })
    sessionId.value = session.id
  } catch { /* 离线模式也可使用 */ }
})

async function sendMessage() {
  if (!inputText.value.trim()) return

  if (!userStore.isLoggedIn) {
    showToast('请先登录')
    router.push('/login')
    return
  }

  const content = inputText.value
  inputText.value = ''

  messages.value.push({ id: Date.now(), role: 'user', content })
  await scrollToBottom()

  if (!sessionId.value) {
    messages.value.push({ id: Date.now(), role: 'assistant', content: '请先创建会话后重试。' })
    return
  }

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
      content: '抱歉，AI 服务暂时不可用，请稍后再试。'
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
.message { margin-bottom: 16px; display: flex; }
.message.user { justify-content: flex-end; }
.message-bubble { max-width: 80%; padding: 10px 14px; border-radius: 12px; line-height: 1.5; word-break: break-word; }
.message.assistant .message-bubble { background: #f5f5f5; }
.message.user .message-bubble { background: #1989fa; color: white; }
.chat-input { position: fixed; bottom: 0; left: 0; right: 0; display: flex; padding: 8px; background: white; border-top: 1px solid #f0f0f0; z-index: 10; }
</style>
