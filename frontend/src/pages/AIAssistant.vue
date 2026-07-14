<template>
  <div class="ai-assistant-page">
    <div class="chat-messages" ref="messageList">
      <div v-for="msg in messages" :key="msg.id" :class="['message', msg.role]">
        <div class="message-bubble">{{ msg.content }}</div>
      </div>
    </div>
    <div class="chat-input">
      <van-field v-model="inputText" placeholder="输入您的问题..." :border="false" />
      <van-button type="primary" size="small" @click="sendMessage">发送</van-button>
    </div>
  </div>
</template>

<script setup>
import { ref, nextTick } from 'vue'

const inputText = ref('')
const messageList = ref(null)
const messages = ref([
  { id: 1, role: 'assistant', content: '您好！我是您的AI健康助手，有什么可以帮助您的吗？' }
])

async function sendMessage() {
  if (!inputText.value.trim()) return
  messages.value.push({ id: Date.now(), role: 'user', content: inputText.value })
  inputText.value = ''
  await nextTick()
  messageList.value?.scrollTo({ top: messageList.value.scrollHeight, behavior: 'smooth' })
}
</script>

<style scoped>
.chat-messages { padding: 16px; padding-bottom: 60px; height: calc(100vh - 50px); overflow-y: auto; }
.message { margin-bottom: 16px; display: flex; }
.message.user { justify-content: flex-end; }
.message-bubble { max-width: 80%; padding: 10px 14px; border-radius: 12px; }
.message.assistant .message-bubble { background: #f5f5f5; }
.message.user .message-bubble { background: #1989fa; color: white; }
.chat-input { position: fixed; bottom: 0; left: 0; right: 0; display: flex; padding: 8px; background: white; border-top: 1px solid #f0f0f0; }
</style>
