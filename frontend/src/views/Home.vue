<!--
  首页视图组件
  
  @author todoapp
  @version 1.0.0
  @since 2024-01-19
-->
<template>
  <div class="home-view">
    <div class="welcome-section">
      <h1>欢迎使用智能待办事项管理系统</h1>
      <p>高效管理您的任务，提升工作效率</p>
      
      <div class="feature-cards">
        <el-card class="feature-card">
          <template #header>
            <div class="card-header">
              <el-icon><Calendar /></el-icon>
              <span>任务管理</span>
            </div>
          </template>
          <p>创建、编辑和管理您的待办任务</p>
        </el-card>
        
        <el-card class="feature-card">
          <template #header>
            <div class="card-header">
              <el-icon><Clock /></el-icon>
              <span>截止提醒</span>
            </div>
          </template>
          <p>设置截止日期，及时完成重要任务</p>
        </el-card>
        
        <el-card class="feature-card">
          <template #header>
            <div class="card-header">
              <el-icon><Star /></el-icon>
              <span>优先级管理</span>
            </div>
          </template>
          <p>按优先级排序，专注最重要的事情</p>
        </el-card>
      </div>
    </div>
  </div>
</template>

<script setup>
import { Calendar, Clock, Star } from '@element-plus/icons-vue'
</script>

<style scoped>
.home-view {
  padding: 40px 24px;
  max-width: 1200px;
  margin: 0 auto;
}

.welcome-section {
  text-align: center;
}

.welcome-section h1 {
  font-size: 32px;
  color: var(--el-text-color-primary);
  margin-bottom: 16px;
}

.welcome-section p {
  font-size: 18px;
  color: var(--el-text-color-secondary);
  margin-bottom: 40px;
}

.feature-cards {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 24px;
  margin-top: 40px;
}

.feature-card {
  text-align: left;
}

.card-header {
  display: flex;
  align-items: center;
  gap: 8px;
  font-weight: 600;
}

.card-header .el-icon {
  color: var(--el-color-primary);
}

@media (max-width: 768px) {
  .home-view {
    padding: 20px 16px;
  }
  
  .welcome-section h1 {
    font-size: 24px;
  }
  
  .welcome-section p {
    font-size: 16px;
  }
  
  .feature-cards {
    grid-template-columns: 1fr;
  }
}
</style>