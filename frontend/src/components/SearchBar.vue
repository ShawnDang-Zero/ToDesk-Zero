<!--
  搜索栏组件
  
  @author todoapp
  @version 1.0.0
  @since 2024-01-19
-->
<template>
  <div class="search-bar" :class="{ visible: visible }">
    <div class="search-container">
      <el-input
        ref="searchInputRef"
        v-model="searchText"
        placeholder="搜索任务、项目或日期..."
        @input="handleSearch"
        @keyup.enter="handleEnter"
        @keyup.esc="handleEscape"
        class="search-input"
        clearable
      >
        <template #prefix>
          <el-icon><Search /></el-icon>
        </template>
        <template #suffix>
          <el-button
            type="text"
            :icon="Close"
            @click="handleClose"
            class="close-btn"
          />
        </template>
      </el-input>
      
      <!-- 搜索建议 -->
      <div v-if="showSuggestions && suggestions.length > 0" class="search-suggestions">
        <div class="suggestion-group">
          <div class="suggestion-title">搜索建议</div>
          <div
            v-for="(suggestion, index) in suggestions"
            :key="index"
            class="suggestion-item"
            @click="handleSuggestionClick(suggestion)"
          >
            <el-icon class="suggestion-icon">
              <component :is="suggestion.icon" />
            </el-icon>
            <span class="suggestion-text">{{ suggestion.text }}</span>
            <span class="suggestion-type">{{ suggestion.type }}</span>
          </div>
        </div>
      </div>
      
      <!-- 快捷键提示 -->
      <div class="search-tips">
        <span class="tip-item">
          <kbd>Enter</kbd> 搜索
        </span>
        <span class="tip-item">
          <kbd>Esc</kbd> 关闭
        </span>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, watch, nextTick } from 'vue'
import { Search, Close, Calendar, Briefcase, User, Inbox } from '@element-plus/icons-vue'

// 定义属性
const props = defineProps({
  visible: {
    type: Boolean,
    default: false
  }
})

// 定义事件
const emit = defineEmits(['search', 'close'])

// 响应式数据
const searchInputRef = ref(null)
const searchText = ref('')
const showSuggestions = ref(false)

// 搜索建议数据
const allSuggestions = [
  { text: '今日任务', type: '视图', icon: 'Calendar', query: 'today' },
  { text: '过期任务', type: '视图', icon: 'Calendar', query: 'overdue' },
  { text: '高优先级', type: '优先级', icon: 'Calendar', query: 'priority:high' },
  { text: '中优先级', type: '优先级', icon: 'Calendar', query: 'priority:medium' },
  { text: '低优先级', type: '优先级', icon: 'Calendar', query: 'priority:low' },
  { text: '工作项目', type: '项目', icon: 'Briefcase', query: 'project:work' },
  { text: '个人项目', type: '项目', icon: 'User', query: 'project:personal' },
  { text: '收件箱', type: '项目', icon: 'Inbox', query: 'project:inbox' },
  { text: '已完成', type: '状态', icon: 'Calendar', query: 'completed:true' },
  { text: '未完成', type: '状态', icon: 'Calendar', query: 'completed:false' }
]

// 计算属性
const suggestions = computed(() => {
  if (!searchText.value.trim()) {
    return allSuggestions.slice(0, 6) // 显示前6个建议
  }
  
  const query = searchText.value.toLowerCase()
  return allSuggestions.filter(suggestion =>
    suggestion.text.toLowerCase().includes(query) ||
    suggestion.type.toLowerCase().includes(query)
  ).slice(0, 8)
})

// 监听器
watch(() => props.visible, (newVisible) => {
  if (newVisible) {
    nextTick(() => {
      searchInputRef.value?.focus()
      showSuggestions.value = true
    })
  } else {
    searchText.value = ''
    showSuggestions.value = false
  }
})

watch(searchText, (newText) => {
  showSuggestions.value = newText.length > 0 || props.visible
})

// 方法
const handleSearch = () => {
  emit('search', searchText.value)
}

const handleEnter = () => {
  if (searchText.value.trim()) {
    emit('search', searchText.value)
    showSuggestions.value = false
  }
}

const handleEscape = () => {
  handleClose()
}

const handleClose = () => {
  emit('close')
}

const handleSuggestionClick = (suggestion) => {
  searchText.value = suggestion.query
  emit('search', suggestion.query)
  showSuggestions.value = false
}
</script>

<style scoped>
.search-bar {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  z-index: 1000;
  background-color: rgba(0, 0, 0, 0.5);
  backdrop-filter: blur(4px);
  opacity: 0;
  visibility: hidden;
  transition: all 0.3s ease;
}

.search-bar.visible {
  opacity: 1;
  visibility: visible;
}

.search-container {
  max-width: 600px;
  margin: 80px auto 0;
  padding: 0 24px;
  position: relative;
}

.search-input {
  font-size: 18px;
}

.search-input :deep(.el-input__wrapper) {
  padding: 16px 20px;
  border-radius: 12px;
  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.2);
  border: 2px solid transparent;
  background-color: var(--el-bg-color);
}

.search-input :deep(.el-input__wrapper):hover,
.search-input :deep(.el-input__wrapper.is-focus) {
  border-color: var(--el-color-primary);
}

.search-input :deep(.el-input__inner) {
  font-size: 18px;
  color: var(--el-text-color-primary);
}

.search-input :deep(.el-input__prefix) {
  color: var(--el-text-color-secondary);
}

.close-btn {
  color: var(--el-text-color-secondary);
  padding: 4px;
}

.close-btn:hover {
  color: var(--el-text-color-primary);
}

.search-suggestions {
  position: absolute;
  top: 100%;
  left: 0;
  right: 0;
  margin-top: 8px;
  background-color: var(--el-bg-color);
  border-radius: 12px;
  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.2);
  border: 1px solid var(--el-border-color-lighter);
  overflow: hidden;
  z-index: 1001;
}

.suggestion-group {
  padding: 12px 0;
}

.suggestion-title {
  padding: 8px 20px;
  font-size: 12px;
  font-weight: 600;
  color: var(--el-text-color-secondary);
  text-transform: uppercase;
  letter-spacing: 0.5px;
}

.suggestion-item {
  display: flex;
  align-items: center;
  padding: 12px 20px;
  cursor: pointer;
  transition: background-color 0.2s ease;
}

.suggestion-item:hover {
  background-color: var(--el-fill-color-light);
}

.suggestion-icon {
  margin-right: 12px;
  color: var(--el-text-color-secondary);
}

.suggestion-text {
  flex: 1;
  font-size: 14px;
  color: var(--el-text-color-primary);
}

.suggestion-type {
  font-size: 12px;
  color: var(--el-text-color-secondary);
  background-color: var(--el-fill-color);
  padding: 2px 8px;
  border-radius: 4px;
}

.search-tips {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 24px;
  margin-top: 16px;
  padding: 12px;
  font-size: 12px;
  color: var(--el-text-color-secondary);
}

.tip-item {
  display: flex;
  align-items: center;
  gap: 8px;
}

kbd {
  display: inline-block;
  padding: 2px 6px;
  font-size: 11px;
  line-height: 1;
  color: var(--el-text-color-secondary);
  background-color: var(--el-fill-color);
  border: 1px solid var(--el-border-color);
  border-radius: 4px;
  font-family: 'Monaco', 'Menlo', 'Ubuntu Mono', monospace;
}

@media (max-width: 768px) {
  .search-container {
    margin-top: 60px;
    padding: 0 16px;
  }
  
  .search-input {
    font-size: 16px;
  }
  
  .search-input :deep(.el-input__wrapper) {
    padding: 12px 16px;
  }
  
  .search-input :deep(.el-input__inner) {
    font-size: 16px;
  }
  
  .search-tips {
    gap: 16px;
    margin-top: 12px;
  }
}
</style>