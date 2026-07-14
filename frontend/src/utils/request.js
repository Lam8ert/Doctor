import axios from 'axios'
import { showToast } from 'vant'

const request = axios.create({
  baseURL: '/api',
  timeout: 15000,
  headers: {
    'Content-Type': 'application/json'
  }
})

// 请求拦截器
request.interceptors.request.use(
  config => {
    const token = localStorage.getItem('token')
    if (token) {
      config.headers.Authorization = `Bearer ${token}`
    }
    return config
  },
  error => Promise.reject(error)
)

// 响应拦截器：解包 Result<T> 统一格式
request.interceptors.response.use(
  response => {
    const res = response.data
    // 后端返回 Result<T>：{ code, message, data }
    if (res.code !== undefined) {
      if (res.code === 200 || res.code === 201) {
        return res.data !== undefined ? res.data : res
      }
      // 业务错误
      showToast(res.message || '请求失败')
      return Promise.reject(new Error(res.message || '请求失败'))
    }
    // 非标准格式，直接返回
    return res
  },
  error => {
    const status = error.response?.status
    if (status === 401) {
      localStorage.removeItem('token')
      window.location.href = '/#/login'
      showToast('登录已过期，请重新登录')
    } else if (status === 500) {
      showToast('服务器异常，请稍后再试')
    } else if (error.code === 'ECONNABORTED') {
      showToast('请求超时，请检查网络')
    } else {
      const msg = error.response?.data?.message || error.message || '网络异常'
      showToast(msg)
    }
    return Promise.reject(error)
  }
)

export default request
