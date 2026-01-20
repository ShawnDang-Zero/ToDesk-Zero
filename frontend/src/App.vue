<!--
  智能待办事项管理系统主应用组件
  
  @author todoapp
  @version 1.0.0
  @since 2024-01-19
-->
<template>
  <div id="app" class="todo-app">
    <!-- 调试信息 -->
    <div class="debug-info">
      <p>系统状态: 正常运行</p>
      <p>当前时间: {{ new Date().toLocaleString() }}</p>
      <p>后端连接: {{ backendConnected ? '已连接' : '未连接' }}</p>
    </div>

    <!-- 应用头部 -->
    <AppHeader 
      @toggle-search="handleToggleSearch"
      @show-add-task="handleShowAddTask"
    />
    
    <!-- 主要内容区域 -->
    <div class="app-main">
      <div class="content-area">
        <h2>智能待办事项管理系统</h2>
        
        <!-- 统计概览 -->
        <div class="stats-overview">
          <div class="stat-card" @click="currentView = 'all'">
            <div class="stat-number">{{ statistics.totalTasks }}</div>
            <div class="stat-label">总任务</div>
          </div>
          <div class="stat-card" @click="currentView = 'today'">
            <div class="stat-number">{{ statistics.todayTasks }}</div>
            <div class="stat-label">今日任务</div>
          </div>
          <div class="stat-card" @click="currentView = 'overdue'">
            <div class="stat-number">{{ statistics.overdueTasks }}</div>
            <div class="stat-label">过期任务</div>
          </div>
          <div class="stat-card" @click="currentView = 'completed'">
            <div class="stat-number">{{ statistics.completedTasks }}</div>
            <div class="stat-label">已完成</div>
          </div>
        </div>
        
        <!-- 视图切换按钮 -->
        <div class="view-tabs">
          <el-button 
            :type="currentView === 'all' ? 'primary' : ''"
            @click="switchView('all')"
          >
            所有任务 ({{ allTasks.length }})
          </el-button>
          <el-button 
            :type="currentView === 'today' ? 'primary' : ''"
            @click="switchView('today')"
          >
            今日任务 ({{ todayTasks.length }})
          </el-button>
          <el-button 
            :type="currentView === 'overdue' ? 'primary' : ''"
            @click="switchView('overdue')"
          >
            过期任务 ({{ overdueTasks.length }})
          </el-button>
          <el-button 
            :type="currentView === 'completed' ? 'primary' : ''"
            @click="switchView('completed')"
          >
            已完成 ({{ completedTasks.length }})
          </el-button>
        </div>
        
        <!-- 操作按钮 -->
        <div class="action-buttons">
          <el-button type="primary" @click="handleShowAddTask">
            <el-icon><Plus /></el-icon>
            新建任务
          </el-button>
          <el-button @click="handleToggleSearch">
            <el-icon><Search /></el-icon>
            搜索任务
          </el-button>
          <el-button @click="loadAllData">
            <el-icon><Refresh /></el-icon>
            刷新数据
          </el-button>
        </div>
        
        <!-- 任务列表 -->
        <div class="task-section">
          <div class="section-header">
            <h3>{{ getViewTitle() }}</h3>
            <div class="section-actions">
              <el-select v-model="sortBy" @change="sortTasks" placeholder="排序方式">
                <el-option label="按优先级" value="priority" />
                <el-option label="按截止日期" value="dueDate" />
                <el-option label="按创建时间" value="created" />
              </el-select>
            </div>
          </div>
          
          <div v-if="loading" class="loading-area">
            <el-icon class="is-loading"><Loading /></el-icon>
            <p>加载中...</p>
          </div>
          
          <div v-else-if="currentTasks.length === 0" class="empty-area">
            <el-icon class="empty-icon"><DocumentRemove /></el-icon>
            <p>暂无任务</p>
            <el-button type="primary" @click="handleShowAddTask">创建第一个任务</el-button>
          </div>
          
          <div v-else class="task-list">
            <div 
              v-for="task in currentTasks" 
              :key="task.id" 
              class="task-item"
              :class="{
                'task-completed': task.completed,
                'task-overdue': task.isOverdue && !task.completed,
                'task-due-today': task.isDueToday && !task.completed
              }"
            >
              <div class="task-main">
                <el-checkbox 
                  :model-value="task.completed"
                  @change="toggleTask(task)"
                  class="task-checkbox"
                />
                
                <div class="task-content">
                  <div class="task-header">
                    <h4 class="task-title" :class="{ completed: task.completed }">
                      {{ task.title }}
                    </h4>
                    <div class="task-badges">
                      <el-tag 
                        :type="getPriorityType(task.priority)" 
                        size="small"
                      >
                        {{ getPriorityText(task.priority) }}
                      </el-tag>
                      <el-tag 
                        :color="getProjectColor(task.project)"
                        size="small"
                      >
                        {{ getProjectText(task.project) }}
                      </el-tag>
                    </div>
                  </div>
                  
                  <p v-if="task.description" class="task-description">
                    {{ task.description }}
                  </p>
                  
                  <div class="task-meta">
                    <span v-if="task.dueDate" class="task-due">
                      <el-icon><Clock /></el-icon>
                      {{ formatDate(task.dueDate) }}
                    </span>
                    <span class="task-created">
                      <el-icon><Calendar /></el-icon>
                      {{ formatDate(task.createdAt) }}
                    </span>
                    <span v-if="task.repeatType !== 'NONE'" class="task-repeat">
                      <el-icon><Refresh /></el-icon>
                      {{ getRepeatText(task.repeatType) }}
                    </span>
                  </div>
                </div>
              </div>
              
              <div class="task-actions">
                <el-button 
                  type="text" 
                  :icon="Edit" 
                  @click="editTask(task)"
                  title="编辑任务"
                />
                <el-button 
                  type="text" 
                  :icon="Delete" 
                  @click="deleteTask(task)"
                  title="删除任务"
                  class="delete-btn"
                />
                <!-- 已完成任务的特殊操作 -->
                <el-button 
                  v-if="task.completed && task.repeatType !== 'NONE'"
                  type="text" 
                  :icon="Refresh" 
                  @click="createRepeatTask(task)"
                  title="创建重复任务"
                  class="repeat-btn"
                />
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
    
    <!-- 任务编辑模态框 -->
    <el-dialog
      v-model="showTaskModal"
      :title="modalMode === 'create' ? '新建任务' : '编辑任务'"
      width="600px"
    >
      <el-form :model="taskForm" label-width="100px" :rules="formRules" ref="formRef">
        <el-form-item label="任务标题" prop="title">
          <el-input v-model="taskForm.title" placeholder="请输入任务标题" />
        </el-form-item>
        
        <el-form-item label="任务描述">
          <el-input 
            v-model="taskForm.description" 
            type="textarea" 
            placeholder="请输入任务描述（可选）"
            :rows="3"
          />
        </el-form-item>
        
        <el-row :gutter="16">
          <el-col :span="12">
            <el-form-item label="优先级" prop="priority">
              <el-select v-model="taskForm.priority" placeholder="选择优先级">
                <el-option label="高优先级" value="HIGH" />
                <el-option label="中优先级" value="MEDIUM" />
                <el-option label="低优先级" value="LOW" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="项目分类" prop="project">
              <el-select v-model="taskForm.project" placeholder="选择项目">
                <el-option label="收件箱" value="INBOX" />
                <el-option label="工作" value="WORK" />
                <el-option label="个人" value="PERSONAL" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        
        <el-row :gutter="16">
          <el-col :span="12">
            <el-form-item label="截止日期">
              <el-date-picker
                v-model="taskForm.dueDate"
                type="datetime"
                placeholder="选择截止日期"
                format="YYYY-MM-DD HH:mm"
                value-format="YYYY-MM-DD HH:mm:ss"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="重复类型">
              <el-select v-model="taskForm.repeatType" placeholder="选择重复类型">
                <el-option label="不重复" value="NONE" />
                <el-option label="每日" value="DAILY" />
                <el-option label="每周" value="WEEKLY" />
                <el-option label="每月" value="MONTHLY" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      
      <template #footer>
        <el-button @click="showTaskModal = false">取消</el-button>
        <el-button type="primary" @click="saveTask" :loading="saving">
          {{ modalMode === 'create' ? '创建任务' : '保存修改' }}
        </el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Plus, Search, Loading, DocumentRemove, Edit, Delete, Clock, Calendar, Refresh } from '@element-plus/icons-vue'
import AppHeader from '@/components/AppHeader.vue'
import { taskApi } from '@/api/task'

// 响应式数据
const loading = ref(false)
const saving = ref(false)
const showTaskModal = ref(false)
const modalMode = ref('create') // 'create' | 'edit'
const currentView = ref('all') // 'all' | 'today' | 'overdue' | 'completed'
const sortBy = ref('priority')
const backendConnected = ref(false)
const formRef = ref(null)

// 任务数据
const allTasks = ref([])
const todayTasks = ref([])
const overdueTasks = ref([])
const completedTasks = ref([])

// 任务表单数据
const taskForm = reactive({
  id: null,
  title: '',
  description: '',
  priority: 'MEDIUM',
  project: 'INBOX',
  dueDate: null,
  repeatType: 'NONE'
})

// 表单验证规则
const formRules = {
  title: [
    { required: true, message: '请输入任务标题', trigger: 'blur' }
  ],
  priority: [
    { required: true, message: '请选择优先级', trigger: 'change' }
  ],
  project: [
    { required: true, message: '请选择项目分类', trigger: 'change' }
  ]
}

// 统计数据
const statistics = reactive({
  totalTasks: 0,
  completedTasks: 0,
  todayTasks: 0,
  overdueTasks: 0,
  inboxTasks: 0,
  workTasks: 0,
  personalTasks: 0
})

// 计算属性
const currentTasks = computed(() => {
  switch (currentView.value) {
    case 'today':
      return todayTasks.value
    case 'overdue':
      return overdueTasks.value
    case 'completed':
      return completedTasks.value
    case 'all':
    default:
      return allTasks.value
  }
})

// 方法
const getViewTitle = () => {
  const titles = {
    all: '所有任务',
    today: '今日任务',
    overdue: '过期任务',
    completed: '已完成任务'
  }
  return titles[currentView.value] || '任务列表'
}

const getPriorityType = (priority) => {
  const types = {
    HIGH: 'danger',
    MEDIUM: 'warning',
    LOW: 'success'
  }
  return types[priority] || ''
}

const getPriorityText = (priority) => {
  const texts = {
    HIGH: '高',
    MEDIUM: '中',
    LOW: '低'
  }
  return texts[priority] || priority
}

const getProjectColor = (project) => {
  const colors = {
    INBOX: '#409eff',
    WORK: '#9c27b0',
    PERSONAL: '#00bcd4'
  }
  return colors[project] || '#909399'
}

const getProjectText = (project) => {
  const texts = {
    INBOX: '收件箱',
    WORK: '工作',
    PERSONAL: '个人'
  }
  return texts[project] || project
}

const getRepeatText = (repeatType) => {
  const texts = {
    NONE: '不重复',
    DAILY: '每日',
    WEEKLY: '每周',
    MONTHLY: '每月'
  }
  return texts[repeatType] || repeatType
}

const formatDate = (dateStr) => {
  if (!dateStr) return ''
  const date = new Date(dateStr)
  const now = new Date()
  
  // 如果是今天
  if (date.toDateString() === now.toDateString()) {
    return `今天 ${date.toLocaleTimeString('zh-CN', { hour: '2-digit', minute: '2-digit' })}`
  }
  
  // 如果是明天
  const tomorrow = new Date(now)
  tomorrow.setDate(tomorrow.getDate() + 1)
  if (date.toDateString() === tomorrow.toDateString()) {
    return `明天 ${date.toLocaleTimeString('zh-CN', { hour: '2-digit', minute: '2-digit' })}`
  }
  
  // 如果是昨天
  const yesterday = new Date(now)
  yesterday.setDate(yesterday.getDate() - 1)
  if (date.toDateString() === yesterday.toDateString()) {
    return `昨天 ${date.toLocaleTimeString('zh-CN', { hour: '2-digit', minute: '2-digit' })}`
  }
  
  // 其他日期
  return date.toLocaleString('zh-CN', { 
    month: '2-digit', 
    day: '2-digit', 
    hour: '2-digit', 
    minute: '2-digit' 
  })
}

// 事件处理函数
const handleToggleSearch = () => {
  ElMessage.info('搜索功能开发中...')
}

const handleShowAddTask = () => {
  resetForm()
  modalMode.value = 'create'
  showTaskModal.value = true
}

const switchView = (view) => {
  currentView.value = view
}

const resetForm = () => {
  taskForm.id = null
  taskForm.title = ''
  taskForm.description = ''
  taskForm.priority = 'MEDIUM'
  taskForm.project = 'INBOX'
  taskForm.dueDate = null
  taskForm.repeatType = 'NONE'
}

const editTask = (task) => {
  taskForm.id = task.id
  taskForm.title = task.title
  taskForm.description = task.description || ''
  taskForm.priority = task.priority
  taskForm.project = task.project
  taskForm.dueDate = task.dueDate
  taskForm.repeatType = task.repeatType
  
  modalMode.value = 'edit'
  showTaskModal.value = true
}

const saveTask = async () => {
  if (!formRef.value) return
  
  try {
    await formRef.value.validate()
    saving.value = true
    
    const taskData = {
      title: taskForm.title.trim(),
      description: taskForm.description.trim() || null,
      priority: taskForm.priority,
      project: taskForm.project,
      dueDate: taskForm.dueDate,
      repeatType: taskForm.repeatType,
      completed: false
    }
    
    if (modalMode.value === 'create') {
      await taskApi.createTask(taskData)
      ElMessage.success('任务创建成功！')
    } else {
      await taskApi.updateTask(taskForm.id, taskData)
      ElMessage.success('任务更新成功！')
    }
    
    showTaskModal.value = false
    await loadAllData()
    
  } catch (error) {
    console.error('保存任务失败:', error)
    ElMessage.error('保存失败，请重试')
  } finally {
    saving.value = false
  }
}

const toggleTask = async (task) => {
  try {
    await taskApi.toggleTask(task.id)
    ElMessage.success(task.completed ? '任务已标记为未完成' : '任务已完成')
    await loadAllData()
  } catch (error) {
    console.error('切换任务状态失败:', error)
    ElMessage.error('操作失败，请重试')
  }
}

const deleteTask = async (task) => {
  try {
    await ElMessageBox.confirm(
      `确定要删除任务"${task.title}"吗？`,
      '确认删除',
      {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }
    )
    
    await taskApi.deleteTask(task.id)
    ElMessage.success('任务删除成功')
    await loadAllData()
    
  } catch (error) {
    if (error !== 'cancel') {
      console.error('删除任务失败:', error)
      ElMessage.error('删除失败，请重试')
    }
  }
}

const createRepeatTask = async (task) => {
  try {
    await ElMessageBox.confirm(
      `确定要为任务"${task.title}"创建下一个重复任务吗？`,
      '创建重复任务',
      {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'info'
      }
    )
    
    await taskApi.createRepeatTask(task.id)
    ElMessage.success('重复任务创建成功')
    await loadAllData()
    
  } catch (error) {
    if (error !== 'cancel') {
      console.error('创建重复任务失败:', error)
      ElMessage.error('创建重复任务失败，请重试')
    }
  }
}

const sortTasks = () => {
  // 对当前任务列表进行排序
  const sortFn = (a, b) => {
    switch (sortBy.value) {
      case 'priority':
        const priorityOrder = { HIGH: 3, MEDIUM: 2, LOW: 1 }
        return priorityOrder[b.priority] - priorityOrder[a.priority]
      case 'dueDate':
        if (!a.dueDate && !b.dueDate) return 0
        if (!a.dueDate) return 1
        if (!b.dueDate) return -1
        return new Date(a.dueDate) - new Date(b.dueDate)
      case 'created':
      default:
        return new Date(b.createdAt) - new Date(a.createdAt)
    }
  }
  
  allTasks.value.sort(sortFn)
  todayTasks.value.sort(sortFn)
  overdueTasks.value.sort(sortFn)
  completedTasks.value.sort(sortFn)
}

// 数据加载函数
const loadAllData = async () => {
  try {
    loading.value = true
    
    // 并行加载所有数据
    const [allResponse, todayResponse, overdueResponse, completedResponse, statsResponse] = await Promise.all([
      taskApi.getAllTasks(sortBy.value),
      taskApi.getTodayTasks(),
      taskApi.getOverdueTasks(),
      taskApi.getCompletedTasks(),
      taskApi.getStatistics()
    ])
    
    allTasks.value = allResponse.data || []
    todayTasks.value = todayResponse.data || []
    overdueTasks.value = overdueResponse.data || []
    completedTasks.value = completedResponse.data || []
    Object.assign(statistics, statsResponse.data || {})
    
    backendConnected.value = true
    console.log('数据加载成功:', {
      allTasks: allTasks.value.length,
      todayTasks: todayTasks.value.length,
      overdueTasks: overdueTasks.value.length,
      completedTasks: completedTasks.value.length,
      statistics: statistics
    })
    
  } catch (error) {
    console.error('加载数据失败:', error)
    backendConnected.value = false
    ElMessage.error('加载数据失败，请检查网络连接')
  } finally {
    loading.value = false
  }
}

// 组件挂载时的初始化
onMounted(async () => {
  console.log('App组件已挂载')
  ElMessage.success('系统初始化完成')
  await loadAllData()
})
</script>

<style scoped>
.todo-app {
  min-height: 100vh;
  background-color: var(--el-bg-color-page, #f5f5f5);
}

.debug-info {
  background-color: #e3f2fd;
  border: 1px solid #2196f3;
  border-radius: 4px;
  padding: 8px 16px;
  margin: 16px;
  font-size: 12px;
  color: #1976d2;
}

.debug-info p {
  margin: 2px 0;
}

.app-main {
  padding: 20px;
}

.content-area {
  max-width: 1200px;
  margin: 0 auto;
  background: white;
  border-radius: 8px;
  padding: 24px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}

.content-area h2 {
  color: #333;
  margin-bottom: 24px;
  text-align: center;
}

.stats-overview {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 16px;
  margin-bottom: 24px;
}

.stat-card {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  padding: 20px;
  border-radius: 8px;
  text-align: center;
  cursor: pointer;
  transition: transform 0.2s ease;
}

.stat-card:hover {
  transform: translateY(-2px);
}

.stat-number {
  font-size: 32px;
  font-weight: bold;
  margin-bottom: 8px;
}

.stat-label {
  font-size: 14px;
  opacity: 0.9;
}

.view-tabs {
  display: flex;
  justify-content: center;
  gap: 12px;
  margin-bottom: 24px;
}

.action-buttons {
  display: flex;
  justify-content: center;
  gap: 16px;
  margin-bottom: 32px;
}

.task-section {
  margin-top: 24px;
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 16px;
  padding-bottom: 8px;
  border-bottom: 2px solid #eee;
}

.section-header h3 {
  color: #333;
  margin: 0;
}

.loading-area, .empty-area {
  text-align: center;
  padding: 40px;
  color: #666;
}

.empty-icon {
  font-size: 48px;
  margin-bottom: 16px;
  opacity: 0.5;
}

.task-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.task-item {
  display: flex;
  align-items: flex-start;
  justify-content: space-between;
  padding: 16px;
  background: #fafafa;
  border: 1px solid #eee;
  border-radius: 8px;
  transition: all 0.2s ease;
}

.task-item:hover {
  border-color: #409eff;
  box-shadow: 0 2px 8px rgba(64, 158, 255, 0.2);
}

.task-item.task-completed {
  opacity: 0.8;
  background: #f0f9ff;
  border-left: 4px solid #10b981;
}

.task-item.task-overdue {
  border-left: 4px solid #f56c6c;
}

.task-item.task-due-today {
  border-left: 4px solid #e6a23c;
}

.task-main {
  display: flex;
  align-items: flex-start;
  flex: 1;
  gap: 12px;
}

.task-content {
  flex: 1;
}

.task-header {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  margin-bottom: 8px;
}

.task-title {
  margin: 0;
  font-size: 16px;
  font-weight: 500;
  color: #333;
}

.task-title.completed {
  text-decoration: line-through;
  color: #999;
}

.task-badges {
  display: flex;
  gap: 8px;
}

.task-description {
  margin: 8px 0;
  color: #666;
  font-size: 14px;
  line-height: 1.4;
}

.task-meta {
  display: flex;
  gap: 16px;
  font-size: 12px;
  color: #999;
  margin-top: 8px;
}

.task-meta span {
  display: flex;
  align-items: center;
  gap: 4px;
}

.task-actions {
  display: flex;
  gap: 4px;
}

.delete-btn:hover {
  color: #f56c6c;
}

.repeat-btn:hover {
  color: #67c23a;
}

@media (max-width: 768px) {
  .app-main {
    padding: 12px;
  }
  
  .content-area {
    padding: 16px;
  }
  
  .stats-overview {
    grid-template-columns: repeat(2, 1fr);
  }
  
  .view-tabs, .action-buttons {
    flex-wrap: wrap;
  }
  
  .section-header {
    flex-direction: column;
    align-items: flex-start;
    gap: 12px;
  }
  
  .task-item {
    flex-direction: column;
    gap: 12px;
  }
  
  .task-actions {
    align-self: flex-end;
  }
}
</style>