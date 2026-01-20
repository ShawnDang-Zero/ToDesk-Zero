# 数据库配置说明

## 📁 文件说明

- `create_database.sql` - 完整的数据库创建脚本（包含视图、存储过程等）
- `simple_create_table.sql` - 简化版建表语句（仅包含基本表结构）

## 🚀 快速开始

### 方式一：使用完整脚本（推荐）

```bash
# 登录MySQL
mysql -u root -p

# 执行完整脚本
source /path/to/create_database.sql
```

### 方式二：使用简化脚本

```bash
# 登录MySQL
mysql -u root -p

# 执行简化脚本
source /path/to/simple_create_table.sql
```

### 方式三：手动执行

```sql
-- 1. 创建数据库
CREATE DATABASE todo_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 2. 使用数据库
USE todo_db;

-- 3. 复制粘贴建表语句执行
```

## 📊 表结构说明

### t_task 表字段

| 字段名 | 类型 | 说明 | 约束 |
|--------|------|------|------|
| id | BIGINT | 主键ID | AUTO_INCREMENT |
| title | VARCHAR(255) | 任务标题 | NOT NULL |
| description | TEXT | 任务描述 | 可为空 |
| priority | VARCHAR(20) | 优先级 | LOW/MEDIUM/HIGH |
| project | VARCHAR(20) | 项目分类 | INBOX/WORK/PERSONAL |
| repeat_type | VARCHAR(20) | 重复类型 | NONE/DAILY/WEEKLY/MONTHLY |
| completed | TINYINT(1) | 是否完成 | 0-未完成，1-已完成 |
| due_date | DATETIME | 截止日期 | 可为空 |
| created_at | DATETIME | 创建时间 | 自动设置 |
| updated_at | DATETIME | 更新时间 | 自动更新 |
| completed_at | DATETIME | 完成时间 | 可为空 |

### 索引说明

- `PRIMARY KEY (id)` - 主键索引
- `idx_project_completed` - 项目和完成状态组合索引
- `idx_due_date` - 截止日期索引
- `idx_created_at` - 创建时间索引

## 🔧 配置应用连接

修改 `backend/src/main/resources/application.yml`：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/todo_db?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai
    username: your_username
    password: your_password
    driver-class-name: com.mysql.cj.jdbc.Driver
```

## 📈 示例数据

脚本会自动插入以下类型的示例数据：

- ✅ 高优先级工作任务
- 📚 个人学习任务  
- 🏃 每日重复任务
- 👥 每周重复任务
- ✔️ 已完成任务
- ⏰ 今日到期任务
- ⚠️ 过期任务
- 📋 长期规划任务

## 🔍 常用查询

```sql
-- 查看所有任务
SELECT * FROM t_task ORDER BY created_at DESC;

-- 查看今日任务
SELECT * FROM t_task 
WHERE DATE(due_date) = CURDATE() AND completed = 0;

-- 查看过期任务
SELECT * FROM t_task 
WHERE due_date < NOW() AND completed = 0;

-- 按项目统计
SELECT project, COUNT(*) as count 
FROM t_task 
WHERE completed = 0 
GROUP BY project;

-- 按优先级统计
SELECT priority, COUNT(*) as count 
FROM t_task 
WHERE completed = 0 
GROUP BY priority;
```

## 🛠️ 维护操作

```sql
-- 清空所有数据
TRUNCATE TABLE t_task;

-- 重置自增ID
ALTER TABLE t_task AUTO_INCREMENT = 1000;

-- 删除表
DROP TABLE IF EXISTS t_task;

-- 删除数据库
DROP DATABASE IF EXISTS todo_db;
```

## ⚠️ 注意事项

1. **字符集**：确保使用 `utf8mb4` 字符集以支持emoji等特殊字符
2. **时区**：建议设置 `serverTimezone=Asia/Shanghai`
3. **索引**：根据实际查询需求调整索引策略
4. **备份**：定期备份数据库数据
5. **权限**：生产环境请使用专门的数据库用户，不要使用root用户