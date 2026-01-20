<!--
  侧边栏组件
  
  @author todoapp
  @version 1.0.0
  @since 2024-01-19
-->
<template>
  <aside class="sidebar">
    <!-- 视图导航 -->
    <nav class="nav-section">
      <h3 class="section-title">视图</h3>
      <div class="nav-list">
        <div
          class="nav-item"
          :class="{ active: currentView === 'today' }"
          @click="$emit('view-change', 'today')"
        >
          <el-icon class="nav-icon"><Calendar /></el-icon>
          <span class="nav-text">今日任务</span>
          <el-badge
            v-if="statistics.todayTasks > 0"
            :value="statistics.todayTasks"
            class="nav-badge"
          />
        </div>
        
        <div
          class="nav-item"
          :class="{ active: currentView === 'all' }"
          @click="$emit('view-change', 'all')"
        >
          <el-icon class="nav-icon"><List /></el-icon>
          <span class="nav-text">所有任务</span>
          <el-badge
            v-if="statistics.totalTasks - statistics.completedTasks > 0"
            :value="statistics.totalTasks - statistics.completedTasks"
            class="nav-badge"
          />
        </div>
        
        <div
          class="nav-item"
          :class="{ active: currentView === 'overdue' }"
          @click="$emit('view-change', 'overdue')"
        >
          <el-icon class="nav-icon"><Warning /></el-icon>
          <span class="nav-text">过期任务</span>
          <el-badge
            v-if="statistics.overdueTasks > 0"
            :value="statistics.overdueTasks"
            class="nav-badge"
            type="danger"
          />
        </div>
      </div>
    </nav>

    <!-- 项目分类 -->
    <nav class="nav-section">
      <h3 class="section-title">项目</h3>
      <div class="nav-list">
        <div
          class="nav-item"
          :class="{ active: currentProject === 'inbox' }"
          @click="$emit('project-change', 'inbox')"
        >
          <el-icon class="nav-icon"><Inbox /></el-icon>
          <span class="nav-text">收件箱</span>
          <el-badge
            v-if="statistics.inboxTasks > 0"
            :value="statistics.inboxTasks"
            class="nav-badge"
          />
        </div>
        
        <div
          class="nav-item"
          :class="{ active: currentProject === 'work' }"
          @click="$emit('project-change', 'work')"
        >
          <el-icon class="nav-icon"><Briefcase /></el-icon>
          <span class="nav-text">工作</span>
          <el-badge
            v-if="statistics.workTasks > 0"
            :value="statistics.workTasks"
            class="nav-badge"
          />
        </div>
        
        <div
          class="nav-item"
          :class="{ active: currentProject === 'personal' }"
          @click="$emit('project-change', 'personal')"
        >
          <el-icon class="nav-icon"><User /></el-icon>
          <span class="nav-text">个人</span>
          <el-badge
            v-if="statistics.personalTasks > 0"
            :value="statistics.personalTasks"
            class="nav-badge"
          />
        </div>
      </div>
    </nav>

    <!-- 快捷操作 -->
    <div class="quick-actions">
      <el-button
        type="primary"
        :icon="Plus"
        @click="$emit('show-add-task')"
        class="quick-add-btn"
        block
      >
        新建任务
      </el-button>
    </div>
  </aside>
</template>

<script setup>
import {
  Calendar,
  List,
  Warning,
  Inbox,
  Briefcase,
  User,
  Plus
} from '@element-plus/icons-vue'

// 定义属性
defineProps({
  statistics: {
    type: Object,
    default: () => ({
      totalTasks: 0,
      completedTasks: 0,
      todayTasks: 0,
      overdueTasks: 0,
      inboxTasks: 0,
      workTasks: 0,
      personalTasks: 0
    })
  },
  currentView: {
    type: String,
    default: 'today'
  },
  currentProject: {
    type: String,
    default: 'inbox'
  }
})

// 定义事件
defineEmits(['view-change', 'project-change', 'show-add-task'])
</script>

<style scoped>
.sidebar {
  width: var(--todo-sidebar-width);
  min-height: calc(100vh - var(--todo-header-height));
  background-color: var(--el-bg-color);
  border-right: 1px solid var(--el-border-color-lighter);
  padding: 24px 0;
  overflow-y: auto;
}

.nav-section {
  margin-bottom: 32px;
  padding: 0 24px;
}

.section-title {
  font-size: 14px;
  font-weight: 600;
  color: var(--el-text-color-secondary);
  margin: 0 0 16px 0;
  text-transform: uppercase;
  letter-spacing: 0.5px;
}

.nav-list {
  display: flex;
  flex-direction: column;
  gap: 4px;
}

.nav-item {
  display: flex;
  align-items: center;
  padding: 12px 16px;
  border-radius: var(--todo-border-radius);
  cursor: pointer;
  transition: all 0.2s ease;
  position: relative;
}

.nav-item:hover {
  background-color: var(--el-fill-color-light);
}

.nav-item.active {
  background-color: var(--el-color-primary-light-9);
  color: var(--el-color-primary);
}

.nav-icon {
  margin-right: 12px;
  font-size: 16px;
}

.nav-text {
  flex: 1;
  font-size: 14px;
  font-weight: 500;
}

.nav-badge {
  margin-left: auto;
}

.quick-actions {
  padding: 0 24px;
  margin-top: auto;
}

.quick-add-btn {
  border-radius: var(--todo-border-radius);
  font-weight: 500;
}

@media (max-width: 768px) {
  .sidebar {
    width: 100%;
    min-height: auto;
    border-right: none;
    border-bottom: 1px solid var(--el-border-color-lighter);
    padding: 16px 0;
  }
  
  .nav-section {
    margin-bottom: 24px;
    padding: 0 16px;
  }
  
  .nav-list {
    flex-direction: row;
    gap: 8px;
    overflow-x: auto;
    padding-bottom: 8px;
  }
  
  .nav-item {
    flex-shrink: 0;
    min-width: 120px;
    justify-content: center;
  }
  
  .nav-text {
    font-size: 12px;
  }
  
  .quick-actions {
    padding: 0 16px;
  }
}
</style>