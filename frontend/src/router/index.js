/**
 * 路由配置
 * 
 * @author todoapp
 * @version 1.0.0
 * @since 2024-01-19
 */

import { createRouter, createWebHistory } from 'vue-router'

/**
 * 路由配置数组
 */
const routes = [
  {
    path: '/',
    name: 'Home',
    component: () => import('@/views/Home.vue'),
    meta: {
      title: '智能待办事项管理系统'
    }
  }
]

/**
 * 创建路由实例
 */
const router = createRouter({
  history: createWebHistory(),
  routes,
  scrollBehavior(to, from, savedPosition) {
    // 路由切换时的滚动行为
    if (savedPosition) {
      return savedPosition
    } else {
      return { top: 0 }
    }
  }
})

/**
 * 全局前置守卫
 */
router.beforeEach((to, from, next) => {
  // 设置页面标题
  if (to.meta.title) {
    document.title = to.meta.title
  }
  
  next()
})

/**
 * 全局后置钩子
 */
router.afterEach((to, from) => {
  // 路由切换完成后的处理
  console.log(`路由从 ${from.path} 切换到 ${to.path}`)
})

export default router