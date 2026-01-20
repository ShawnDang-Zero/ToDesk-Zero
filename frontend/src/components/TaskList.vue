<!--
  任务列表组件
  
  @author todoapp
  @version 1.0.0
  @since 2024-01-19
-->
<template>
  <div class="task-list-container">
    <!-- 列表头部 -->
    <div class="list-header">
      <h2 class="list-title">{{ getViewTitle() }}</h2>
      <div class="list-actions">
        <el-select
          v-model="sortBy"
          placeholder="排序方式"
          @change="$emit('sort-change', sortBy)"
          class="sort-select"
        >
          <el-option label="按优先级" value="priority" />
          <el-option label="按截止日期" value="dueDate" />
          <el-option label="按创建时间" value="created" />
        </el-select>
      </div>
    </div>

    <!-- 快速添加任务 -->
    <div class="quick-add-section">
      <el-input
        v-model="quickAddText"
        placeholder="快速添加任务，按 Enter 确认..."
        @keyup.enter="handleQuickAdd"
        class="quick-add-input"
        clearable
      >
        <template #suffix>
          <el-button
            v-if="quickAddText.trim()"
            type="text"
            :icon="Plus"
            @click="handleQuickAdd"
            class="quick-add-btn"
          />
        </template>
      </el-input>
    </div>

    <!-- 任务列表 -->
    <div class="task-list" v-loading="loading">
      <!-- 空状态 -->
      <div v-if="!loading && tasks.length === 0" class="empty-state">
        <el-icon class="empty-icon"><DocumentRemove /></el-icon>
        <p class="empty-text">暂无任务</p>
        <p class="empty-description">点击上方输入框或"新建任务"按钮来添加第一个任务</p>
      </div>

      <!-- 任务项 -->
      <transition-group name="task-list" tag="div" class="task-items">
        <div
          v-for="task in tasks"
          :key="task.id"
          class="task-item"
          :class="{
            completed: task.completed,
            overdue: task.isOverdue && !task.completed,
            'due-today': task.isDueToday && !task.completed
          }"
        >
          <!-- 任务主体 -->
          <div class="task-main" @click="$emit('task-edit', task)">
            <!-- 完成状态 -->
            <el-checkbox
              :model-value="task.completed"
              @change="$emit('task-toggle', task)"
              @click.stop
              class="task-checkbox"
            />

            <!-- 任务内容 -->
            <div class="task-content">
              <div class="task-header">
                <h3 class="task-title" :class="{ completed: task.completed }">
                  {{ task.title }}
                </h3>
                <div class="task-meta">
                  <!-- 优先级标识 -->
                  <span
                    class="priority-indicator"
                    :class="`priority-${task.priority.toLowerCase()}`"
                  ></span>
                  
                  <!-- 项目标识 -->
                  <span
                    class="project-badge"
                    :class="`project-${task.project.toLowerCase()}`"
                  >
                    {{ getProjectName(task.project) }}
                  </span>
                </div>
              </div>

              <!-- 任务描述 -->
              <p v-if="task.description" class="task-description">
                {{ task.description }}
              </p>

              <!-- 任务信息 -->
              <div class="task-info">
                <!-- 截止日期 -->
                <span v-if="task.dueDate" class="task-due-date">
                  <el-icon><Clock /></el-icon>
                  {{ formatDueDate(task.dueDate) }}
                </span>

                <!-- 重复类型 -->
                <span v-if="task.repeatType !== 'NONE'" class="task-repeat">
                  <el-icon><Refresh /></el-icon>
                  {{ getRepeatText(task.repeatType) }}
                </span>

                <!-- 创建时间 -->
                <span class="task-created">
                  <el-icon><Calendar /></el-icon>
                  {{ formatCreatedDate(task.createdAt) }}
                </span>
              </div>
            </div>
          </div>

          <!-- 任务操作 -->
          <div class="task-actions">
            <el-tooltip content="编辑任务" placement="top">
              <el-button
                type="text"
                :icon="Edit"
                @click.stop="$emit('task-edit', task)"
                class="action-btn"
              />
            </el-tooltip>
            
            <el-tooltip content="删除任务" placement="top">
              <el-button
                type="text"
                :icon="Delete"
                @click.stop="$emit('task-delete', task)"
                class="action-btn delete-btn"
              />
            </el-tooltip>

            <!-- 重复任务按钮 -->
            <el-tooltip
              v-if="task.repeatType !== 'NONE' && task.completed"
              content="创建下一个重复任务"
              placement="top"
            >
              <el-button
                type="text"
                :icon="Refresh"
                @click.stop="$emit('task-repeat', task)"
                class="action-btn"
              />
            </el-tooltip>
          </div>
        </div>
      </transition-group>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'
import {
  Plus,
  Edit,
  Delete,
  Clock,
  Calendar,
  Refresh,
  DocumentRemove
} from '@element-plus/icons-vue'
import dayjs from 'dayjs'
import relativeTime from 'dayjs/plugin/relativeTime'
import 'dayjs/locale/zh-cn'

// 配置dayjs
dayjs.extend(relativeTime)
dayjs.locale('zh-cn')

// 定义属性
const props = defineProps({
  tasks: {
    type: Array,
    default: () => []
  },
  currentView: {
    type: String,
    default: 'today'
  },
  loading: {
    type: Boolean,
    default: false
  }
})

// 定义事件
defineEmits([
  'task-toggle',
  'task-edit', 
  'task-delete',
  'task-repeat',
  'quick-add',
  'sort-change'
])

// 响应式数据
const quickAddText = ref('')
const sortBy = ref('priority')

// 计算属性
const getViewTitle = () => {
  const titles = {
    today: '今日任务',
    all: '所有任务',
    overdue: '过期任务',
    inbox: '收件箱',
    work: '工作',
    personal: '个人'
  }
  return titles[props.currentView] || '任务列表'
}

// 方法
const handleQuickAdd = () => {
  if (quickAddText.value.trim()) {
    emit('quick-add', quickAddText.value.trim())
    quickAddText.value = ''
  }
}

const getProjectName = (project) => {
  const names = {
    INBOX: '收件箱',
    WORK: '工作',
    PERSONAL: '个人'
  }
  return names[project] || project
}

const getRepeatText = (repeatType) => {
  const texts = {
    DAILY: '每日',
    WEEKLY: '每周',
    MONTHLY: '每月'
  }
  return texts[repeatType] || repeatType
}

const formatDueDate = (dateStr) => {
  const date = dayjs(dateStr)
  const now = dayjs()
  
  if (date.isSame(now, 'day')) {
    return `今天 ${date.format('HH:mm')}`
  } else if (date.isSame(now.add(1, 'day'), 'day')) {
    return `明天 ${date.format('HH:mm')}`
  } else if (date.isSame(now.subtract(1, 'day'), 'day')) {
    return `昨天 ${date.format('HH:mm')}`
  } else if (date.isSame(now, 'year')) {
    return date.format('MM-DD HH:mm')
  } else {
    return date.format('YYYY-MM-DD HH:mm')
  }
}

const formatCreatedDate = (dateStr) => {
  return dayjs(dateStr).fromNow()
}
</script>

<style scoped>
.task-list-container {
  flex: 1;
  padding: 24px;
  overflow-y: auto;
}

.list-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 24px;
}

.list-title {
  margin: 0;
  font-size: 24px;
  font-weight: 600;
  color: var(--el-text-color-primary);
}

.list-actions {
  display: flex;
  align-items: center;
  gap: 12px;
}

.sort-select {
  width: 120px;
}

.quick-add-section {
  margin-bottom: 24px;
}

.quick-add-input {
  border: 2px dashed var(--el-border-color);
  border-radius: var(--todo-border-radius);
}

.quick-add-input:hover,
.quick-add-input:focus-within {
  border-color: var(--el-color-primary);
}

.quick-add-btn {
  color: var(--el-color-primary);
}

.task-list {
  min-height: 200px;
}

.empty-state {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  height: 300px;
  color: var(--el-text-color-secondary);
}

.empty-icon {
  font-size: 64px;
  margin-bottom: 16px;
  opacity: 0.5;
}

.empty-text {
  font-size: 18px;
  margin: 0 0 8px 0;
}

.empty-description {
  font-size: 14px;
  margin: 0;
  opacity: 0.7;
}

.task-items {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.task-item {
  display: flex;
  align-items: flex-start;
  padding: 16px;
  background-color: var(--el-bg-color);
  border: 1px solid var(--el-border-color-lighter);
  border-radius: var(--todo-border-radius);
  transition: all 0.3s ease;
  cursor: pointer;
}

.task-item:hover {
  border-color: var(--el-color-primary);
  box-shadow: var(--todo-shadow);
  transform: translateY(-2px);
}

.task-item.completed {
  opacity: 0.6;
  background-color: var(--el-fill-color-light);
}

.task-item.overdue {
  border-left: 4px solid var(--status-overdue);
}

.task-item.due-today {
  border-left: 4px solid var(--status-due-today);
}

.task-main {
  display: flex;
  align-items: flex-start;
  flex: 1;
  gap: 12px;
}

.task-checkbox {
  margin-top: 2px;
}

.task-content {
  flex: 1;
  min-width: 0;
}

.task-header {
  display: flex;
  align-items: flex-start;
  justify-content: space-between;
  margin-bottom: 8px;
}

.task-title {
  margin: 0;
  font-size: 16px;
  font-weight: 500;
  color: var(--el-text-color-primary);
  line-height: 1.4;
}

.task-title.completed {
  text-decoration: line-through;
  color: var(--el-text-color-secondary);
}

.task-meta {
  display: flex;
  align-items: center;
  gap: 8px;
  margin-left: 12px;
}

.priority-indicator {
  display: inline-block;
  width: 8px;
  height: 8px;
  border-radius: 50%;
}

.priority-high {
  background-color: var(--priority-high);
}

.priority-medium {
  background-color: var(--priority-medium);
}

.priority-low {
  background-color: var(--priority-low);
}

.project-badge {
  display: inline-flex;
  align-items: center;
  padding: 2px 8px;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 500;
  color: white;
}

.project-inbox {
  background-color: var(--project-inbox);
}

.project-work {
  background-color: var(--project-work);
}

.project-personal {
  background-color: var(--project-personal);
}

.task-description {
  margin: 0 0 12px 0;
  font-size: 14px;
  color: var(--el-text-color-regular);
  line-height: 1.5;
}

.task-info {
  display: flex;
  align-items: center;
  gap: 16px;
  font-size: 12px;
  color: var(--el-text-color-secondary);
}

.task-info span {
  display: flex;
  align-items: center;
  gap: 4px;
}

.task-due-date {
  color: var(--el-color-warning);
}

.task-actions {
  display: flex;
  align-items: center;
  gap: 4px;
  opacity: 0;
  transition: opacity 0.2s ease;
}

.task-item:hover .task-actions {
  opacity: 1;
}

.action-btn {
  padding: 4px;
  border-radius: 4px;
}

.delete-btn:hover {
  color: var(--el-color-danger);
}

/* 动画效果 */
.task-list-enter-active,
.task-list-leave-active {
  transition: all 0.3s ease;
}

.task-list-enter-from {
  opacity: 0;
  transform: translateY(-20px);
}

.task-list-leave-to {
  opacity: 0;
  transform: translateX(100%);
}

@media (max-width: 768px) {
  .task-list-container {
    padding: 16px;
  }
  
  .list-header {
    flex-direction: column;
    align-items: flex-start;
    gap: 16px;
  }
  
  .list-title {
    font-size: 20px;
  }
  
  .task-item {
    padding: 12px;
  }
  
  .task-meta {
    flex-direction: column;
    align-items: flex-start;
    gap: 4px;
  }
  
  .task-info {
    flex-direction: column;
    align-items: flex-start;
    gap: 8px;
  }
  
  .task-actions {
    opacity: 1;
  }
}
</style>