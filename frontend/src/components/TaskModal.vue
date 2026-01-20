<!--
  任务编辑模态框组件
  
  @author todoapp
  @version 1.0.0
  @since 2024-01-19
-->
<template>
  <el-dialog
    v-model="dialogVisible"
    :title="modalTitle"
    width="600px"
    :before-close="handleClose"
    class="task-modal"
  >
    <el-form
      ref="formRef"
      :model="formData"
      :rules="formRules"
      label-width="100px"
      @submit.prevent="handleSubmit"
    >
      <!-- 任务标题 -->
      <el-form-item label="任务标题" prop="title">
        <el-input
          v-model="formData.title"
          placeholder="请输入任务标题"
          maxlength="255"
          show-word-limit
          clearable
        />
      </el-form-item>

      <!-- 任务描述 -->
      <el-form-item label="任务描述" prop="description">
        <el-input
          v-model="formData.description"
          type="textarea"
          placeholder="请输入任务描述（可选）"
          :rows="3"
          maxlength="2000"
          show-word-limit
          resize="vertical"
        />
      </el-form-item>

      <!-- 优先级和项目 -->
      <el-row :gutter="16">
        <el-col :span="12">
          <el-form-item label="优先级" prop="priority">
            <el-select v-model="formData.priority" placeholder="选择优先级" style="width: 100%">
              <el-option
                v-for="option in priorityOptions"
                :key="option.value"
                :label="option.label"
                :value="option.value"
              >
                <div class="priority-option">
                  <span
                    class="priority-indicator"
                    :class="`priority-${option.value.toLowerCase()}`"
                  ></span>
                  {{ option.label }}
                </div>
              </el-option>
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="项目分类" prop="project">
            <el-select v-model="formData.project" placeholder="选择项目" style="width: 100%">
              <el-option
                v-for="option in projectOptions"
                :key="option.value"
                :label="option.label"
                :value="option.value"
              >
                <div class="project-option">
                  <el-icon class="project-icon">
                    <component :is="option.icon" />
                  </el-icon>
                  {{ option.label }}
                </div>
              </el-option>
            </el-select>
          </el-form-item>
        </el-col>
      </el-row>

      <!-- 截止日期和重复类型 -->
      <el-row :gutter="16">
        <el-col :span="12">
          <el-form-item label="截止日期" prop="dueDate">
            <el-date-picker
              v-model="formData.dueDate"
              type="datetime"
              placeholder="选择截止日期（可选）"
              format="YYYY-MM-DD HH:mm"
              value-format="YYYY-MM-DD HH:mm:ss"
              style="width: 100%"
              clearable
            />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="重复类型" prop="repeatType">
            <el-select v-model="formData.repeatType" placeholder="选择重复类型" style="width: 100%">
              <el-option
                v-for="option in repeatOptions"
                :key="option.value"
                :label="option.label"
                :value="option.value"
              />
            </el-select>
          </el-form-item>
        </el-col>
      </el-row>

      <!-- 完成状态（仅编辑模式显示） -->
      <el-form-item v-if="mode === 'edit'" label="完成状态">
        <el-switch
          v-model="formData.completed"
          active-text="已完成"
          inactive-text="未完成"
        />
      </el-form-item>
    </el-form>

    <template #footer>
      <div class="dialog-footer">
        <el-button @click="handleClose">取消</el-button>
        <el-button
          type="primary"
          @click="handleSubmit"
          :loading="saving"
          :disabled="!formData.title.trim()"
        >
          {{ mode === 'create' ? '创建任务' : '保存修改' }}
        </el-button>
      </div>
    </template>
  </el-dialog>
</template>

<script setup>
import { ref, reactive, computed, watch } from 'vue'
import { ElMessage } from 'element-plus'
import { Inbox, Briefcase, User } from '@element-plus/icons-vue'

// 定义属性
const props = defineProps({
  visible: {
    type: Boolean,
    default: false
  },
  task: {
    type: Object,
    default: null
  },
  mode: {
    type: String,
    default: 'create', // 'create' | 'edit'
    validator: (value) => ['create', 'edit'].includes(value)
  }
})

// 定义事件
const emit = defineEmits(['update:visible', 'save'])

// 响应式数据
const formRef = ref(null)
const saving = ref(false)

// 表单数据
const formData = reactive({
  title: '',
  description: '',
  priority: 'MEDIUM',
  project: 'INBOX',
  dueDate: null,
  repeatType: 'NONE',
  completed: false
})

// 表单验证规则
const formRules = {
  title: [
    { required: true, message: '请输入任务标题', trigger: 'blur' },
    { min: 1, max: 255, message: '标题长度应在1-255个字符之间', trigger: 'blur' }
  ],
  description: [
    { max: 2000, message: '描述长度不能超过2000个字符', trigger: 'blur' }
  ],
  priority: [
    { required: true, message: '请选择优先级', trigger: 'change' }
  ],
  project: [
    { required: true, message: '请选择项目分类', trigger: 'change' }
  ]
}

// 选项数据
const priorityOptions = [
  { label: '高', value: 'HIGH' },
  { label: '中', value: 'MEDIUM' },
  { label: '低', value: 'LOW' }
]

const projectOptions = [
  { label: '收件箱', value: 'INBOX', icon: 'Inbox' },
  { label: '工作', value: 'WORK', icon: 'Briefcase' },
  { label: '个人', value: 'PERSONAL', icon: 'User' }
]

const repeatOptions = [
  { label: '不重复', value: 'NONE' },
  { label: '每日', value: 'DAILY' },
  { label: '每周', value: 'WEEKLY' },
  { label: '每月', value: 'MONTHLY' }
]

// 计算属性
const dialogVisible = computed({
  get: () => props.visible,
  set: (value) => emit('update:visible', value)
})

const modalTitle = computed(() => {
  return props.mode === 'create' ? '新建任务' : '编辑任务'
})

// 监听器
watch(() => props.visible, (newVisible) => {
  if (newVisible) {
    resetForm()
    if (props.mode === 'edit' && props.task) {
      loadTaskData()
    }
  }
})

watch(() => props.task, (newTask) => {
  if (props.visible && props.mode === 'edit' && newTask) {
    loadTaskData()
  }
})

// 方法
const resetForm = () => {
  Object.assign(formData, {
    title: '',
    description: '',
    priority: 'MEDIUM',
    project: 'INBOX',
    dueDate: null,
    repeatType: 'NONE',
    completed: false
  })
  
  // 清除表单验证
  if (formRef.value) {
    formRef.value.clearValidate()
  }
}

const loadTaskData = () => {
  if (props.task) {
    Object.assign(formData, {
      title: props.task.title || '',
      description: props.task.description || '',
      priority: props.task.priority || 'MEDIUM',
      project: props.task.project || 'INBOX',
      dueDate: props.task.dueDate || null,
      repeatType: props.task.repeatType || 'NONE',
      completed: props.task.completed || false
    })
  }
}

const handleClose = () => {
  if (saving.value) {
    return
  }
  emit('update:visible', false)
}

const handleSubmit = async () => {
  if (!formRef.value) return
  
  try {
    // 表单验证
    await formRef.value.validate()
    
    saving.value = true
    
    // 准备提交数据
    const submitData = {
      title: formData.title.trim(),
      description: formData.description.trim() || null,
      priority: formData.priority,
      project: formData.project,
      dueDate: formData.dueDate,
      repeatType: formData.repeatType,
      completed: formData.completed
    }
    
    // 触发保存事件
    emit('save', submitData)
    
  } catch (error) {
    console.error('表单验证失败:', error)
    ElMessage.warning('请检查表单输入')
  } finally {
    saving.value = false
  }
}
</script>

<style scoped>
.task-modal :deep(.el-dialog__header) {
  padding: 24px 24px 16px;
  border-bottom: 1px solid var(--el-border-color-lighter);
}

.task-modal :deep(.el-dialog__body) {
  padding: 24px;
}

.task-modal :deep(.el-dialog__footer) {
  padding: 16px 24px 24px;
  border-top: 1px solid var(--el-border-color-lighter);
}

.priority-option {
  display: flex;
  align-items: center;
  gap: 8px;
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

.project-option {
  display: flex;
  align-items: center;
  gap: 8px;
}

.project-icon {
  font-size: 14px;
  color: var(--el-text-color-secondary);
}

.dialog-footer {
  display: flex;
  justify-content: flex-end;
  gap: 12px;
}

@media (max-width: 768px) {
  .task-modal :deep(.el-dialog) {
    width: 95% !important;
    margin: 5vh auto;
  }
  
  .task-modal :deep(.el-dialog__header),
  .task-modal :deep(.el-dialog__body),
  .task-modal :deep(.el-dialog__footer) {
    padding-left: 16px;
    padding-right: 16px;
  }
}
</style>