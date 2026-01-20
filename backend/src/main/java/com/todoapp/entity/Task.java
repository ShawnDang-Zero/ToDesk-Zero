package com.todoapp.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.ibatis.type.Alias;

import java.time.LocalDateTime;

/**
 * 任务实体类
 * 
 * @author todoapp
 * @version 1.0.0
 * @since 2024-01-19
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Alias("task")
public class Task {
    
    /**
     * 任务主键ID
     */
    private Long id;
    
    /**
     * 任务标题
     */
    private String title;
    
    /**
     * 任务描述
     */
    private String description;
    
    /**
     * 任务优先级
     */
    private Priority priority = Priority.MEDIUM;
    
    /**
     * 项目分类
     */
    private Project project = Project.INBOX;
    
    /**
     * 重复类型
     */
    private RepeatType repeatType = RepeatType.NONE;
    
    /**
     * 是否已完成
     */
    private Boolean completed = Boolean.FALSE;
    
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
     * 任务优先级枚举
     */
    public enum Priority {
        /**
         * 低优先级
         */
        LOW("低"),
        
        /**
         * 中优先级
         */
        MEDIUM("中"),
        
        /**
         * 高优先级
         */
        HIGH("高");
        
        /**
         * 显示名称
         */
        private final String displayName;
        
        /**
         * 构造函数
         * 
         * @param displayName 显示名称
         */
        Priority(String displayName) {
            this.displayName = displayName;
        }
        
        /**
         * 获取显示名称
         * 
         * @return 显示名称
         */
        public String getDisplayName() {
            return displayName;
        }
    }
    
    /**
     * 项目分类枚举
     */
    public enum Project {
        /**
         * 收件箱
         */
        INBOX("收件箱"),
        
        /**
         * 工作项目
         */
        WORK("工作"),
        
        /**
         * 个人项目
         */
        PERSONAL("个人");
        
        /**
         * 显示名称
         */
        private final String displayName;
        
        /**
         * 构造函数
         * 
         * @param displayName 显示名称
         */
        Project(String displayName) {
            this.displayName = displayName;
        }
        
        /**
         * 获取显示名称
         * 
         * @return 显示名称
         */
        public String getDisplayName() {
            return displayName;
        }
    }
    
    /**
     * 重复类型枚举
     */
    public enum RepeatType {
        /**
         * 不重复
         */
        NONE("不重复"),
        
        /**
         * 每日重复
         */
        DAILY("每日"),
        
        /**
         * 每周重复
         */
        WEEKLY("每周"),
        
        /**
         * 每月重复
         */
        MONTHLY("每月");
        
        /**
         * 显示名称
         */
        private final String displayName;
        
        /**
         * 构造函数
         * 
         * @param displayName 显示名称
         */
        RepeatType(String displayName) {
            this.displayName = displayName;
        }
        
        /**
         * 获取显示名称
         * 
         * @return 显示名称
         */
        public String getDisplayName() {
            return displayName;
        }
    }
    
    /**
     * 判断任务是否已过期
     * 
     * @return true-已过期，false-未过期或无截止日期
     */
    public boolean isOverdue() {
        // 无截止日期或已完成的任务不算过期
        if (this.dueDate == null || Boolean.TRUE.equals(this.completed)) {
            return false;
        }
        return LocalDateTime.now().isAfter(this.dueDate);
    }
    
    /**
     * 判断任务是否今日到期
     * 
     * @return true-今日到期，false-非今日到期或无截止日期
     */
    public boolean isDueToday() {
        // 无截止日期或已完成的任务不算今日到期
        if (this.dueDate == null || Boolean.TRUE.equals(this.completed)) {
            return false;
        }
        LocalDateTime now = LocalDateTime.now();
        return this.dueDate.toLocalDate().equals(now.toLocalDate());
    }
}