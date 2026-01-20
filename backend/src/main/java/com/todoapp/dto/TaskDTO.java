package com.todoapp.dto;

import com.todoapp.entity.Task;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonFormat;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * 任务数据传输对象
 * 用于前后端数据交互
 * 
 * @author todoapp
 * @version 1.0.0
 * @since 2024-01-19
 */
@Data
public class TaskDTO {
    
    /**
     * 任务ID
     */
    private Long id;
    
    /**
     * 任务标题
     */
    @NotBlank(message = "任务标题不能为空")
    @Size(max = 255, message = "任务标题长度不能超过255个字符")
    private String title;
    
    /**
     * 任务描述
     */
    @Size(max = 2000, message = "任务描述长度不能超过2000个字符")
    private String description;
    
    /**
     * 任务优先级
     */
    @NotNull(message = "优先级不能为空")
    private Task.Priority priority;
    
    /**
     * 项目分类
     */
    @NotNull(message = "项目分类不能为空")
    private Task.Project project;
    
    /**
     * 重复类型
     */
    private Task.RepeatType repeatType;
    
    /**
     * 是否已完成
     */
    private Boolean completed;
    
    /**
     * 截止日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime dueDate;
    
    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime createdAt;
    
    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime updatedAt;
    
    /**
     * 完成时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime completedAt;
    
    /**
     * 是否过期（计算字段）
     */
    private Boolean isOverdue;
    
    /**
     * 是否今日到期（计算字段）
     */
    private Boolean isDueToday;
    
    /**
     * 默认构造函数
     */
    public TaskDTO() {
        // 设置默认值
        this.priority = Task.Priority.MEDIUM;
        this.project = Task.Project.INBOX;
        this.repeatType = Task.RepeatType.NONE;
        this.completed = Boolean.FALSE;
    }
    
    /**
     * 从实体对象构造DTO
     * 
     * @param task 任务实体对象
     */
    public TaskDTO(Task task) {
        if (task == null) {
            throw new IllegalArgumentException("任务实体对象不能为空");
        }
        
        this.id = task.getId();
        this.title = task.getTitle();
        this.description = task.getDescription();
        this.priority = task.getPriority();
        this.project = task.getProject();
        this.repeatType = task.getRepeatType();
        this.completed = task.getCompleted();
        this.dueDate = task.getDueDate();
        this.createdAt = task.getCreatedAt();
        this.updatedAt = task.getUpdatedAt();
        this.completedAt = task.getCompletedAt();
        
        // 设置计算字段
        this.isOverdue = task.isOverdue();
        this.isDueToday = task.isDueToday();
    }
    
    /**
     * 转换为实体对象
     * 
     * @return 任务实体对象
     */
    public Task toEntity() {
        Task task = new Task();
        task.setId(this.id);
        task.setTitle(this.title);
        task.setDescription(this.description);
        task.setPriority(this.priority != null ? this.priority : Task.Priority.MEDIUM);
        task.setProject(this.project != null ? this.project : Task.Project.INBOX);
        task.setRepeatType(this.repeatType != null ? this.repeatType : Task.RepeatType.NONE);
        task.setCompleted(this.completed != null ? this.completed : Boolean.FALSE);
        task.setDueDate(this.dueDate);
        return task;
    }
    
    /**
     * 更新实体对象
     * 
     * @param task 要更新的任务实体对象
     */
    public void updateEntity(Task task) {
        if (task == null) {
            throw new IllegalArgumentException("任务实体对象不能为空");
        }
        
        if (this.title != null) {
            task.setTitle(this.title);
        }
        if (this.description != null) {
            task.setDescription(this.description);
        }
        if (this.priority != null) {
            task.setPriority(this.priority);
        }
        if (this.project != null) {
            task.setProject(this.project);
        }
        if (this.repeatType != null) {
            task.setRepeatType(this.repeatType);
        }
        if (this.completed != null) {
            task.setCompleted(this.completed);
        }
        if (this.dueDate != null) {
            task.setDueDate(this.dueDate);
        }
    }
}