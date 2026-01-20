<!--
  应用头部组件
  
  @author todoapp
  @version 1.0.0
  @since 2024-01-19
-->
<template>
  <header class="app-header">
    <div class="header-left">
      <h1 class="app-title">
        <el-icon class="title-icon"><Calendar /></el-icon>
        智能待办
      </h1>
    </div>
    
    <div class="header-right">
      <el-tooltip content="搜索 (Ctrl+K)" placement="bottom">
        <el-button 
          type="text" 
          :icon="Search" 
          @click="$emit('toggle-search')"
          class="header-btn"
        />
      </el-tooltip>
      
      <el-tooltip content="新建任务 (N)" placement="bottom">
        <el-button 
          type="primary" 
          :icon="Plus" 
          @click="$emit('show-add-task')"
          class="header-btn"
        >
          新建任务
        </el-button>
      </el-tooltip>
    </div>
  </header>
</template>

<script setup>
import { Calendar, Search, Plus } from '@element-plus/icons-vue'

// 定义事件
defineEmits(['toggle-search', 'show-add-task'])
</script>

<style scoped>
.app-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  height: var(--todo-header-height);
  padding: 0 24px;
  background-color: var(--el-bg-color);
  border-bottom: 1px solid var(--el-border-color-lighter);
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.05);
}

.header-left {
  display: flex;
  align-items: center;
}

.app-title {
  display: flex;
  align-items: center;
  margin: 0;
  font-size: 20px;
  font-weight: 600;
  color: var(--el-text-color-primary);
}

.title-icon {
  margin-right: 8px;
  color: var(--el-color-primary);
}

.header-right {
  display: flex;
  align-items: center;
  gap: 12px;
}

.header-btn {
  border-radius: var(--todo-border-radius);
}

@media (max-width: 768px) {
  .app-header {
    padding: 0 16px;
  }
  
  .app-title {
    font-size: 18px;
  }
  
  .header-btn span {
    display: none;
  }
}
</style>