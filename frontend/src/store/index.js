import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import request from '@/utils/request'

export const useUserStore = defineStore('user', () => {
  const token = ref(localStorage.getItem('token') || '')
  const userInfo = ref(null)

  const isLoggedIn = computed(() => !!token.value)

  async function login(credentials) {
    const res = await request.post('/auth/login', credentials)
    token.value = res.token
    localStorage.setItem('token', res.token)
    userInfo.value = res.user
    return res
  }

  async function logout() {
    token.value = ''
    userInfo.value = null
    localStorage.removeItem('token')
  }

  async function fetchUserInfo() {
    const res = await request.get('/user/info')
    userInfo.value = res
    return res
  }

  return { token, userInfo, isLoggedIn, login, logout, fetchUserInfo }
})
