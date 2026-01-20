-- ========================================
-- 智能待办事项管理系统 - 简化建表语句
-- 适用于MySQL 8.0+ / 5.7+
-- 
-- @author todoapp
-- @version 1.0.0
-- @since 2024-01-19
-- ========================================

-- 创建数据库（如果不存在）
CREATE DATABASE IF NOT EXISTS `todo_db` 
    DEFAULT CHARACTER SET utf8mb4 
    DEFAULT COLLATE utf8mb4_unicode_ci;

-- 使用数据库
USE `todo_db`;

-- 创建任务表
CREATE TABLE IF NOT EXISTS `t_task` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '任务主键ID',
    `title` VARCHAR(255) NOT NULL COMMENT '任务标题',
    `description` TEXT COMMENT '任务描述',
    `priority` VARCHAR(20) NOT NULL DEFAULT 'MEDIUM' COMMENT '优先级：LOW/MEDIUM/HIGH',
    `project` VARCHAR(20) NOT NULL DEFAULT 'INBOX' COMMENT '项目：INBOX/WORK/PERSONAL',
    `repeat_type` VARCHAR(20) NOT NULL DEFAULT 'NONE' COMMENT '重复：NONE/DAILY/WEEKLY/MONTHLY',
    `completed` TINYINT(1) NOT NULL DEFAULT 0 COMMENT '是否完成：0-否，1-是',
    `due_date` DATETIME NULL COMMENT '截止日期',
    `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_at` DATETIME NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `completed_at` DATETIME NULL COMMENT '完成时间',
    
    PRIMARY KEY (`id`),
    INDEX `idx_project_completed` (`project`, `completed`),
    INDEX `idx_due_date` (`due_date`),
    INDEX `idx_created_at` (`created_at`)
    
) ENGINE=InnoDB 
  DEFAULT CHARSET=utf8mb4 
  COLLATE=utf8mb4_unicode_ci 
  COMMENT='任务表';

-- 插入示例数据
INSERT INTO `t_task` (`title`, `description`, `priority`, `project`, `repeat_type`, `completed`, `due_date`) VALUES
('完成项目文档', '编写项目技术文档和用户手册', 'HIGH', 'WORK', 'NONE', 0, DATE_ADD(NOW(), INTERVAL 2 DAY)),
('学习Spring Boot', '深入学习Spring Boot框架高级特性', 'MEDIUM', 'PERSONAL', 'NONE', 0, DATE_ADD(NOW(), INTERVAL 7 DAY)),
('每日晨跑', '保持身体健康，每天早上跑步30分钟', 'LOW', 'PERSONAL', 'DAILY', 0, DATE_ADD(CURDATE(), INTERVAL 1 DAY) + INTERVAL 7 HOUR),
('团队会议', '参加每周团队例会，讨论项目进展', 'MEDIUM', 'WORK', 'WEEKLY', 0, DATE_ADD(NOW(), INTERVAL 3 DAY)),
('购买生活用品', '去超市购买本周所需的生活用品', 'LOW', 'INBOX', 'NONE', 1, DATE_SUB(NOW(), INTERVAL 1 DAY));

-- 查看创建结果
SELECT '表创建成功，示例数据已插入' AS message, COUNT(*) AS task_count FROM `t_task`;