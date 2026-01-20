#!/bin/bash

# 智能待办事项管理系统启动脚本
# 支持Linux和macOS系统

echo "========================================"
echo "智能待办事项管理系统启动脚本"
echo "========================================"
echo

# 检查Java环境
echo "正在检查Java环境..."
if ! command -v java &> /dev/null; then
    echo "[错误] 未找到Java环境，请先安装JDK 1.8"
    exit 1
fi

# 检查Maven环境
echo "正在检查Maven环境..."
if ! command -v mvn &> /dev/null; then
    echo "[错误] 未找到Maven环境，请先安装Maven"
    exit 1
fi

# 检查Node.js环境
echo "正在检查Node.js环境..."
if ! command -v node &> /dev/null; then
    echo "[错误] 未找到Node.js环境，请先安装Node.js"
    exit 1
fi

echo
echo "请选择启动模式："
echo "1. 启动后端服务 (Spring Boot)"
echo "2. 启动前端服务 (Vue.js)"
echo "3. 同时启动前后端服务"
echo "4. 退出"
echo
read -p "请输入选择 (1-4): " choice

case $choice in
    1)
        echo
        echo "========================================"
        echo "启动后端服务..."
        echo "========================================"
        cd backend
        echo "正在编译项目..."
        mvn clean compile
        if [ $? -ne 0 ]; then
            echo "[错误] 项目编译失败"
            exit 1
        fi
        echo "正在启动Spring Boot应用..."
        mvn spring-boot:run
        ;;
    2)
        echo
        echo "========================================"
        echo "启动前端服务..."
        echo "========================================"
        cd frontend
        if [ ! -d "node_modules" ]; then
            echo "正在安装依赖..."
            npm install
            if [ $? -ne 0 ]; then
                echo "[错误] 依赖安装失败"
                exit 1
            fi
        fi
        echo "正在启动开发服务器..."
        npm run dev
        ;;
    3)
        echo
        echo "========================================"
        echo "同时启动前后端服务..."
        echo "========================================"
        echo "正在启动后端服务..."
        
        # 启动后端服务（后台运行）
        cd backend
        mvn clean compile
        if [ $? -ne 0 ]; then
            echo "[错误] 后端项目编译失败"
            exit 1
        fi
        
        # 使用nohup在后台启动后端
        nohup mvn spring-boot:run > backend.log 2>&1 &
        backend_pid=$!
        echo "后端服务已启动，PID: $backend_pid"
        
        # 等待后端启动
        sleep 5
        
        # 启动前端服务
        cd ../frontend
        if [ ! -d "node_modules" ]; then
            echo "正在安装前端依赖..."
            npm install
            if [ $? -ne 0 ]; then
                echo "[错误] 前端依赖安装失败"
                kill $backend_pid
                exit 1
            fi
        fi
        echo "正在启动前端开发服务器..."
        npm run dev
        
        # 当前端服务停止时，也停止后端服务
        echo "正在停止后端服务..."
        kill $backend_pid
        ;;
    4)
        echo "退出脚本"
        exit 0
        ;;
    *)
        echo "无效选择，请重新运行脚本"
        exit 1
        ;;
esac

echo
echo "服务已启动完成！"