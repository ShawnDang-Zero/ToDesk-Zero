/**
 * 任务相关API接口
 * 
 * @author todoapp
 * @version 1.0.0
 * @since 2024-01-19
 */

import request from './request'

/**
 * 任务API对象
 */
export const taskApi = {
  /**
   * 创建新任务
   * 
   * @param {Object} taskData 任务数据
   * @returns {Promise} 请求Promise
   */
  createTask(taskData) {
    return request({
      url: '/tasks',
      method: 'POST',
      data: taskData
    })
  },

  /**
   * 根据ID获取任务详情
   * 
   * @param {number} id 任务ID
   * @returns {Promise} 请求Promise
   */
  getTaskById(id) {
    return request({
      url: `/tasks/${id}`,
      method: 'GET'
    })
  },

  /**
   * 更新任务信息
   * 
   * @param {number} id 任务ID
   * @param {Object} taskData 任务数据
   * @returns {Promise} 请求Promise
   */
  updateTask(id, taskData) {
    return request({
      url: `/tasks/${id}`,
      method: 'PUT',
      data: taskData
    })
  },

  /**
   * 删除任务
   * 
   * @param {number} id 任务ID
   * @returns {Promise} 请求Promise
   */
  deleteTask(id) {
    return request({
      url: `/tasks/${id}`,
      method: 'DELETE'
    })
  },

  /**
   * 切换任务完成状态
   * 
   * @param {number} id 任务ID
   * @returns {Promise} 请求Promise
   */
  toggleTask(id) {
    return request({
      url: `/tasks/${id}/toggle`,
      method: 'PATCH'
    })
  },

  /**
   * 获取所有任务列表
   * 
   * @param {string} sortBy 排序方式
   * @returns {Promise} 请求Promise
   */
  getAllTasks(sortBy = 'created') {
    return request({
      url: '/tasks',
      method: 'GET',
      params: { sortBy }
    })
  },

  /**
   * 根据项目分类获取任务列表
   * 
   * @param {string} project 项目分类
   * @returns {Promise} 请求Promise
   */
  getTasksByProject(project) {
    return request({
      url: `/tasks/project/${project}`,
      method: 'GET'
    })
  },

  /**
   * 获取今日到期任务列表
   * 
   * @returns {Promise} 请求Promise
   */
  getTodayTasks() {
    return request({
      url: '/tasks/today',
      method: 'GET'
    })
  },

  /**
   * 获取过期任务列表
   * 
   * @returns {Promise} 请求Promise
   */
  getOverdueTasks() {
    return request({
      url: '/tasks/overdue',
      method: 'GET'
    })
  },

  /**
   * 获取已完成任务列表
   * 
   * @returns {Promise} 请求Promise
   */
  getCompletedTasks() {
    return request({
      url: '/tasks/completed',
      method: 'GET'
    })
  },

  /**
   * 搜索任务
   * 
   * @param {string} keyword 搜索关键词
   * @param {string} project 项目分类（可选）
   * @returns {Promise} 请求Promise
   */
  searchTasks(keyword, project = null) {
    const params = { keyword }
    if (project) {
      params.project = project
    }
    
    return request({
      url: '/tasks/search',
      method: 'GET',
      params
    })
  },

  /**
   * 获取任务统计信息
   * 
   * @returns {Promise} 请求Promise
   */
  getStatistics() {
    return request({
      url: '/tasks/statistics',
      method: 'GET'
    })
  },

  /**
   * 创建重复任务
   * 
   * @param {number} id 原任务ID
   * @returns {Promise} 请求Promise
   */
  createRepeatTask(id) {
    return request({
      url: `/tasks/${id}/repeat`,
      method: 'POST'
    })
  }
}