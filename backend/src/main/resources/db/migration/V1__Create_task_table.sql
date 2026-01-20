-- 创建待办事项数据库
CREATE DATABASE IF NOT EXISTS `todo_db` 
DEFAULT CHARACTER SET utf8mb4 
DEFAULT COLLATE utf8mb4_unicode_ci;

USE `todo_db`;

-- 创建任务表
CREATE TABLE IF NOT EXISTS `t_task` (
    `id` BIGINT AUTO_INCREMENT COMMENT '任务主键ID',
    `title` VARCHAR(255) NOT NULL COMMENT '任务标题',
    `description` TEXT COMMENT '任务描述',
    `priority` VARCHAR(20) NOT NULL DEFAULT 'MEDIUM' COMMENT '任务优先级',
    `project` VARCHAR(20) NOT NULL DEFAULT 'INBOX' COMMENT '项目分类',
    `repeat_type` VARCHAR(20) NOT NULL DEFAULT 'NONE' COMMENT '重复类型',
    `completed` TINYINT(1) NOT NULL DEFAULT 0 COMMENT '是否已完成',
    `due_date` DATETIME COMMENT '截止日期',
    `created_at` DATETIME NOT NULL COMMENT '创建时间',
    `updated_at` DATETIME COMMENT '更新时间',
    `completed_at` DATETIME COMMENT '完成时间',
    PRIMARY KEY (`id`),
    INDEX `idx_project_completed` (`project`, `completed`),
    INDEX `idx_due_date` (`due_date`),
    INDEX `idx_created_at` (`created_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='任务表';

-- 插入示例数据
INSERT INTO `t_task` (`title`, `description`, `priority`, `project`, `repeat_type`, `completed`, `due_date`, `created_at`, `updated_at`) VALUES
('完成项目文档', '编写项目的技术文档和用户手册', 'HIGH', 'WORK', 'NONE', 0, '2024-01-20 18:00:00', NOW(), NOW()),
('学习Spring Boot', '深入学习Spring Boot框架的高级特性', 'MEDIUM', 'PERSONAL', 'NONE', 0, '2024-01-25 20:00:00', NOW(), NOW()),
('每日晨跑', '保持身体健康，每天早上跑步30分钟', 'LOW', 'PERSONAL', 'DAILY', 0, '2024-01-20 07:00:00', NOW(), NOW()),
('团队会议', '参加每周的团队例会，讨论项目进展', 'MEDIUM', 'WORK', 'WEEKLY', 0, '2024-01-22 10:00:00', NOW(), NOW()),
('购买生活用品', '去超市购买本周所需的生活用品', 'LOW', 'INBOX', 'NONE', 1, '2024-01-19 15:00:00', NOW(), NOW());