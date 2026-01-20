<!--
  任务管理页面
  
  @author todoapp
  @version 1.0.0
  @since 2024-01-19
-->
<template>
  <div class="tasks-view">
    <!-- 直接显示主应用组件内容 -->
    <div class="tasks-content">
      <!-- 这里可以放置任务相关的内容，但现在我们直接在App.vue中处理 -->
      <div class="placeholder">
        <p>任务管理页面加载中...</p>
      </div>
    </div>
  </div>
</template>

<script setup>
// 这个组件现在主要作为路由占位符
// 实际的任务管理功能都在App.vue中实现
</script>

<style scoped>
.tasks-view {
  width: 100%;
  height: 100vh;
}

.tasks-content {
  display: flex;
  align-items: center;
  justify-content: center;
  height: 100%;
}

.placeholder {
  text-align: center;
  color: var(--el-text-color-secondary);
}
</style>