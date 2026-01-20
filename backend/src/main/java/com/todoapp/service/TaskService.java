package com.todoapp.service;

import com.todoapp.dto.TaskDTO;
import com.todoapp.entity.Task;

import java.util.List;

/**
 * 任务服务接口
 * 
 * @author todoapp
 * @version 1.0.0
 * @since 2024-01-19
 */
public interface TaskService {
    
    /**
     * 创建新任务
     * 
     * @param taskDTO 任务数据传输对象
     * @return 创建的任务DTO
     */
    TaskDTO createTask(TaskDTO taskDTO);
    
    /**
     * 根据ID获取任务详情
     * 
     * @param id 任务ID
     * @return 任务DTO
     */
    TaskDTO getTaskById(Long id);
    
    /**
     * 更新任务信息
     * 
     * @param id 任务ID
     * @param taskDTO 任务数据传输对象
     * @return 更新后的任务DTO
     */
    TaskDTO updateTask(Long id, TaskDTO taskDTO);
    
    /**
     * 删除任务
     * 
     * @param id 任务ID
     */
    void deleteTask(Long id);
    
    /**
     * 切换任务完成状态
     * 
     * @param id 任务ID
     * @return 更新后的任务DTO
     */
    TaskDTO toggleTaskCompletion(Long id);
    
    /**
     * 获取所有任务列表
     * 
     * @param sortBy 排序方式（priority/dueDate/created）
     * @return 任务DTO列表
     */
    List<TaskDTO> getAllTasks(String sortBy);
    
    /**
     * 根据项目分类获取任务列表
     * 
     * @param project 项目分类
     * @return 任务DTO列表
     */
    List<TaskDTO> getTasksByProject(Task.Project project);
    
    /**
     * 获取今日到期任务列表
     * 
     * @return 今日到期任务DTO列表
     */
    List<TaskDTO> getTodayTasks();
    
    /**
     * 获取过期任务列表
     * 
     * @return 过期任务DTO列表
     */
    List<TaskDTO> getOverdueTasks();
    
    /**
     * 获取已完成任务列表
     * 
     * @return 已完成任务DTO列表
     */
    List<TaskDTO> getCompletedTasks();
    
    /**
     * 搜索任务
     * 
     * @param keyword 搜索关键词
     * @param project 项目分类（可选）
     * @return 匹配的任务DTO列表
     */
    List<TaskDTO> searchTasks(String keyword, Task.Project project);
    
    /**
     * 获取任务统计信息
     * 
     * @return 任务统计信息
     */
    TaskStatistics getTaskStatistics();
    
    /**
     * 处理重复任务
     * 创建下一个重复任务实例
     * 
     * @param taskId 原任务ID
     * @return 新创建的重复任务DTO
     */
    TaskDTO createRepeatTask(Long taskId);
    
    /**
     * 任务统计信息内部类
     */
    class TaskStatistics {
        private Long totalTasks;
        private Long completedTasks;
        private Long todayTasks;
        private Long overdueTasks;
        private Long inboxTasks;
        private Long workTasks;
        private Long personalTasks;
        
        // 构造函数、getter和setter方法
        public TaskStatistics() {}
        
        public TaskStatistics(Long totalTasks, Long completedTasks, Long todayTasks, Long overdueTasks,
                            Long inboxTasks, Long workTasks, Long personalTasks) {
            this.totalTasks = totalTasks;
            this.completedTasks = completedTasks;
            this.todayTasks = todayTasks;
            this.overdueTasks = overdueTasks;
            this.inboxTasks = inboxTasks;
            this.workTasks = workTasks;
            this.personalTasks = personalTasks;
        }
        
        // Getter和Setter方法
        public Long getTotalTasks() { return totalTasks; }
        public void setTotalTasks(Long totalTasks) { this.totalTasks = totalTasks; }
        
        public Long getCompletedTasks() { return completedTasks; }
        public void setCompletedTasks(Long completedTasks) { this.completedTasks = completedTasks; }
        
        public Long getTodayTasks() { return todayTasks; }
        public void setTodayTasks(Long todayTasks) { this.todayTasks = todayTasks; }
        
        public Long getOverdueTasks() { return overdueTasks; }
        public void setOverdueTasks(Long overdueTasks) { this.overdueTasks = overdueTasks; }
        
        public Long getInboxTasks() { return inboxTasks; }
        public void setInboxTasks(Long inboxTasks) { this.inboxTasks = inboxTasks; }
        
        public Long getWorkTasks() { return workTasks; }
        public void setWorkTasks(Long workTasks) { this.workTasks = workTasks; }
        
        public Long getPersonalTasks() { return personalTasks; }
        public void setPersonalTasks(Long personalTasks) { this.personalTasks = personalTasks; }
    }
}