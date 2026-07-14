/**
 * 头像生成工具
 * 纯前端生成 SVG 头像，无需任何外部 API
 */

// 预置颜色方案
const COLORS = [
  { bg: '#1989fa', fg: '#fff' },  // 蓝
  { bg: '#07c160', fg: '#fff' },  // 绿
  { bg: '#ff976a', fg: '#fff' },  // 橙
  { bg: '#ee0a24', fg: '#fff' },  // 红
  { bg: '#7232dd', fg: '#fff' },  // 紫
  { bg: '#07c1e8', fg: '#fff' },  // 青
  { bg: '#f7b731', fg: '#fff' },  // 黄
  { bg: '#6467ef', fg: '#fff' },  // 靛
]

/**
 * 根据名字生成颜色索引
 */
function getColorIndex(name) {
  let hash = 0
  for (let i = 0; i < name.length; i++) {
    hash = name.charCodeAt(i) + ((hash << 5) - hash)
  }
  return Math.abs(hash) % COLORS.length
}

/**
 * 提取名字中的字符用于显示（取第一个字或首字母）
 */
function getInitial(name) {
  if (!name) return '?'
  // 中文名取第一个字
  if (/[\u4e00-\u9fa5]/.test(name)) {
    return name.charAt(0)
  }
  // 英文名取首字母大写
  return name.charAt(0).toUpperCase()
}

/**
 * 生成 SVG 头像的 data URI
 * @param {string} name - 名字
 * @param {number} size - 尺寸（默认 64）
 * @returns {string} data:image/svg+xml;base64,...
 */
export function generateAvatar(name, size = 64) {
  const initial = getInitial(name)
  const color = COLORS[getColorIndex(name)]
  const half = size / 2
  const fontSize = Math.round(size * 0.45)

  const svg = `<svg xmlns="http://www.w3.org/2000/svg" width="${size}" height="${size}" viewBox="0 0 ${size} ${size}">
    <circle cx="${half}" cy="${half}" r="${half}" fill="${color.bg}" />
    <text x="${half}" y="${half}" text-anchor="middle" dominant-baseline="central"
          font-size="${fontSize}" font-weight="bold" font-family="Arial,sans-serif" fill="${color.fg}">${initial}</text>
  </svg>`

  // 编码为 base64
  const base64 = btoa(unescape(encodeURIComponent(svg)))
  return `data:image/svg+xml;base64,${base64}`
}

/**
 * 获取头像 URL（优先返回外部 URL，失败则用生成的 SVG）
 * @param {string} name - 名字
 * @param {string} externalUrl - 外部头像 URL（可选）
 * @param {number} size - 尺寸
 * @returns {string} 头像 URL
 */
export function getAvatar(name, externalUrl, size = 64) {
  if (externalUrl) return externalUrl
  return generateAvatar(name, size)
}
