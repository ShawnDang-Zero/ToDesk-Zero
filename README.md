# 智能待办事项管理系统

一个功能完整的智能待办事项管理系统，采用前后端分离架构，支持任务管理、项目分类、优先级设置、重复任务等功能。

## 🚀 项目特性

### 核心功能
- ✅ **快速任务录入** - 支持键盘快捷键驱动，输入后按 Enter 即可确认添加任务
- 🎯 **优先级管理** - 支持高/中/低三级优先级设置，带颜色标识
- 📅 **截止日期** - 可设定任务截止日期，自动显示今日到期任务
- 📂 **项目分类** - 支持将任务归类到不同项目（收件箱、工作、个人等）
- 🌟 **智能今日视图** - 自动筛选并突出显示当天到期的任务

### 高级功能
- 🔄 **重复任务** - 支持每日、每周、每月等重复任务设置
- ⚠️ **过期提醒** - 过期任务自动高亮标记（红色边框）
- ✨ **完成动画** - 完成任务显示删除线效果及过渡动画
- 🔍 **全局搜索** - 支持按关键词、项目、日期等条件快速筛选（Ctrl+K）
- 📱 **响应式设计** - 完美适配桌面端和移动设备

### 用户体验
- 🎨 **简洁直观的界面设计**
- 🎭 **流畅的操作动画效果**
- 💬 **Toast 消息通知反馈**
- 💾 **数据本地持久化存储**
- ⌨️ **键盘快捷键支持**（N 新建任务，Ctrl+K 搜索等）

## 🛠️ 技术栈

### 后端技术
- **Java 1.8** - 编程语言
- **Spring Boot 2.7.18** - 应用框架
- **Spring Data JPA** - 数据访问层
- **MySQL 8.0** - 数据库
- **Maven** - 项目管理工具
- **Lombok** - 代码简化工具

### 前端技术
- **Vue.js 3** - 前端框架
- **Element Plus** - UI组件库
- **Vite** - 构建工具
- **Axios** - HTTP客户端
- **Pinia** - 状态管理
- **Vue Router** - 路由管理

## 📁 项目结构

```
todo-system/
├── backend/                 # Spring Boot 后端
│   ├── src/main/java/
│   │   └── com/todoapp/
│   │       ├── entity/      # 实体类
│   │       ├── dto/         # 数据传输对象
│   │       ├── repository/  # 数据访问层
│   │       ├── service/     # 业务逻辑层
│   │       ├── controller/  # 控制器层
│   │       ├── config/      # 配置类
│   │       └── common/      # 公共类
│   ├── src/main/resources/
│   │   ├── application.yml  # 应用配置
│   │   └── db/migration/    # 数据库脚本
│   └── pom.xml             # Maven配置
├── frontend/               # Vue.js 前端
│   ├── src/
│   │   ├── components/     # 组件
│   │   ├── views/          # 页面
│   │   ├── api/            # API接口
│   │   ├── composables/    # 组合式函数
│   │   ├── router/         # 路由配置
│   │   └── styles/         # 样式文件
│   ├── public/             # 静态资源
│   ├── package.json        # 依赖配置
│   └── vite.config.js      # Vite配置
├── start.bat              # Windows启动脚本
├── start.sh               # Linux/macOS启动脚本
└── README.md              # 项目说明
```

## 🚀 快速开始

### 环境要求
- **JDK 1.8+**
- **Maven 3.6+**
- **Node.js 16+**
- **MySQL 8.0+**

### 数据库配置

1. 创建MySQL数据库：
```sql
CREATE DATABASE todo_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

2. 修改后端配置文件 `backend/src/main/resources/application.yml`：
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/todo_db?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai
    username: your_username
    password: your_password
```

### 启动方式

#### 方式一：使用启动脚本（推荐）

**Windows系统：**
```bash
# 双击运行或在命令行执行
start.bat
```

**Linux/macOS系统：**
```bash
# 给脚本执行权限
chmod +x start.sh
# 运行脚本
./start.sh
```

#### 方式二：手动启动

**启动后端：**
```bash
cd backend
mvn clean compile
mvn spring-boot:run
```

**启动前端：**
```bash
cd frontend
npm install
npm run dev
```

### 访问应用

- **前端地址：** http://localhost:3000
- **后端API：** http://localhost:8080/api

## ⌨️ 键盘快捷键

| 快捷键 | 功能 |
|--------|------|
| `N` | 新建任务 |
| `Ctrl+K` | 打开搜索 |
| `Esc` | 关闭弹窗/搜索 |
| `T` | 切换到今日视图 |
| `A` | 切换到所有任务 |
| `O` | 切换到过期任务 |
| `1` | 切换到收件箱 |
| `2` | 切换到工作项目 |
| `3` | 切换到个人项目 |

## 📊 API接口文档

### 任务管理接口

| 方法 | 路径 | 描述 |
|------|------|------|
| POST | `/api/tasks` | 创建任务 |
| GET | `/api/tasks/{id}` | 获取任务详情 |
| PUT | `/api/tasks/{id}` | 更新任务 |
| DELETE | `/api/tasks/{id}` | 删除任务 |
| PATCH | `/api/tasks/{id}/toggle` | 切换完成状态 |
| GET | `/api/tasks` | 获取所有任务 |
| GET | `/api/tasks/today` | 获取今日任务 |
| GET | `/api/tasks/overdue` | 获取过期任务 |
| GET | `/api/tasks/project/{project}` | 按项目获取任务 |
| GET | `/api/tasks/search` | 搜索任务 |
| GET | `/api/tasks/statistics` | 获取统计信息 |

## 🎨 界面预览

系统采用现代化的Material Design设计风格，支持浅色和深色主题切换，界面简洁美观，操作流畅自然。

## 🔧 开发规范

### 后端开发规范
- 遵循阿里巴巴Java开发手册
- 使用详细的JavaDoc注释
- 统一的异常处理和响应格式
- RESTful API设计原则

### 前端开发规范
- Vue.js 3 Composition API
- ESLint + Prettier 代码格式化
- 组件化开发
- 响应式设计原则

## 📝 更新日志

### v1.0.0 (2024-01-19)
- ✨ 初始版本发布
- ✅ 完成基础任务管理功能
- ✅ 实现项目分类和优先级
- ✅ 添加重复任务支持
- ✅ 完成响应式界面设计
- ✅ 集成键盘快捷键

## 🤝 贡献指南

欢迎提交Issue和Pull Request来帮助改进项目！

## 📄 许可证

本项目采用 MIT 许可证 - 查看 [LICENSE](LICENSE) 文件了解详情。

## 👨‍💻 作者

- **todoapp** - 初始开发

## 🙏 致谢

感谢所有为这个项目做出贡献的开发者！