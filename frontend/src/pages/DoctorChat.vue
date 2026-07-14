<template>
  <div class="doctor-chat-page">
    <van-nav-bar :title="doctor.name" left-arrow @click-left="$router.back()" />
    <div class="chat-messages" ref="messageList">
      <div v-for="msg in messages" :key="msg.id" :class="['message', msg.role]">
        <van-image v-if="msg.role==='assistant'" round :src="doctor.avatar" width="36" height="36" class="avatar" />
        <div class="message-bubble">{{ msg.content }}</div>
      </div>
    </div>
    <div class="chat-input">
      <van-field v-model="inputText" placeholder="输入您的健康问题..." :border="false" />
      <van-button type="primary" size="small" @click="sendMessage">发送</van-button>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'

const route = useRoute()
const inputText = ref('')
const messageList = ref(null)

const doctors = {
  1: { name: '赵晓峰', avatar: '', title: '副主任医师', specialty: '内分泌科' },
  2: { name: '孙亚琴', avatar: '', title: '主治医师', specialty: '糖尿病防治' },
  3: { name: '周伟', avatar: '', title: '主任医师', specialty: '内分泌疾病诊断' }
}
const doctor = ref({ name: '', avatar: '' })
const messages = ref([])

onMounted(() => {
  const id = route.params.id
  doctor.value = doctors[id] || { name: '医师', avatar: '' }
  messages.value.push({ id: 1, role: 'assistant', content: `您好，我是${doctor.value.name}${doctor.value.title}，很高兴为您服务。` })
})

async function sendMessage() {
  if (!inputText.value.trim()) return
  messages.value.push({ id: Date.now(), role: 'user', content: inputText.value })
  inputText.value = ''
}
</script>

<style scoped>
.chat-messages { padding: 16px; padding-bottom: 60px; height: calc(100vh - 46px - 50px); overflow-y: auto; }
.message { margin-bottom: 16px; display: flex; align-items: flex-start; gap: 8px; }
.message.user { justify-content: flex-end; }
.message-bubble { max-width: 75%; padding: 10px 14px; border-radius: 12px; }
.message.assistant .message-bubble { background: #f5f5f5; }
.message.user .message-bubble { background: #1989fa; color: white; }
.chat-input { position: fixed; bottom: 0; left: 0; right: 0; display: flex; padding: 8px; background: white; border-top: 1px solid #f0f0f0; }
</style>
