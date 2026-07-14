<template>
  <div
    class="avatar-circle"
    :style="{
      width: size + 'px',
      height: size + 'px',
      backgroundColor: bgColor,
      fontSize: Math.round(size * 0.42) + 'px',
      lineHeight: size + 'px'
    }"
  >
    {{ initial }}
  </div>
</template>

<script setup>
import { computed } from 'vue'

const props = defineProps({
  name: { type: String, default: '?' },
  size: { type: Number, default: 64 },
  src: { type: String, default: '' }
})

// 8 种预设配色
const COLORS = [
  '#1989fa', '#07c160', '#ff976a', '#ee0a24',
  '#7232dd', '#07c1e8', '#f7b731', '#6467ef'
]

function getColorIndex(name) {
  let hash = 0
  for (let i = 0; i < name.length; i++) {
    hash = name.charCodeAt(i) + ((hash << 5) - hash)
  }
  return Math.abs(hash) % COLORS.length
}

function getInitial(name) {
  if (!name || name === '?') return '?'
  if (/[\u4e00-\u9fa5]/.test(name)) return name.charAt(0)
  return name.charAt(0).toUpperCase()
}

const bgColor = computed(() => COLORS[getColorIndex(props.name || props.src)])
const initial = computed(() => getInitial(props.name))
</script>

<style scoped>
.avatar-circle {
  display: inline-block;
  border-radius: 50%;
  color: #fff;
  font-weight: bold;
  text-align: center;
  font-family: Arial, sans-serif;
  flex-shrink: 0;
  user-select: none;
}
</style>
