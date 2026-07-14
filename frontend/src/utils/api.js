/**
 * 统一 API 接口层
 * 所有后端接口集中管理，页面直接调用
 */
import request from './request'

// ─── 认证模块 ─────────────────────────────────
export const authApi = {
  login: (data) => request.post('/auth/login', data),
  register: (data) => request.post('/user/register', data),
}

// ─── 用户模块 ─────────────────────────────────
export const userApi = {
  getInfo: () => request.get('/user/info'),
  updateInfo: (data) => request.put('/user/info', data),
}

// ─── 轮播图 ───────────────────────────────────
export const bannerApi = {
  list: () => request.get('/banners'),
}

// ─── AI 医师 ──────────────────────────────────
export const doctorApi = {
  list: () => request.get('/doctors'),
  getById: (id) => request.get(`/doctors/${id}`),
}

// ─── 对话模块 ─────────────────────────────────
export const chatApi = {
  createSession: (data) => request.post('/chat/sessions', data),
  listSessions: (type) => request.get('/chat/sessions', { params: { type } }),
  getMessages: (sessionId) => request.get(`/chat/sessions/${sessionId}/messages`),
  sendMessage: (sessionId, data) => request.post(`/chat/sessions/${sessionId}/messages`, data),
}

// ─── 健康资讯 ─────────────────────────────────
export const articleApi = {
  list: (params) => request.get('/articles', { params }),
  getById: (id) => request.get(`/articles/${id}`),
  favorite: (id) => request.post(`/articles/${id}/favorite`),
  unfavorite: (id) => request.delete(`/articles/${id}/favorite`),
  checkFavorite: (id) => request.get(`/articles/${id}/favorite/status`),
}

// ─── 收藏 ─────────────────────────────────────
export const favoriteApi = {
  list: (params) => request.get('/favorites', { params }),
}

// ─── 健康打卡 ─────────────────────────────────
export const checkInApi = {
  submit: (data) => request.post('/check-in', data),
  getToday: () => request.get('/check-in/today'),
  getHistory: (params) => request.get('/check-in/history', { params }),
  getStats: () => request.get('/check-in/stats'),
}

// ─── 风险评估 ─────────────────────────────────
export const riskApi = {
  assess: (data) => request.post('/risk/assess', data),
  getHistory: () => request.get('/risk/history'),
}

// ─── 生活方案 ─────────────────────────────────
export const planApi = {
  generate: () => request.post('/plans/generate'),
  getActive: () => request.get('/plans/active'),
}

// ─── 生活习惯 ─────────────────────────────────
export const lifestyleApi = {
  saveOrUpdate: (data) => request.put('/lifestyles', data),
  get: () => request.get('/lifestyles'),
}

// ─── 健康趋势 ─────────────────────────────────
export const trendApi = {
  get: (params) => request.get('/health-trends', { params }),
}
