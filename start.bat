@echo off
chcp 65001 >nul
echo ========================================
echo 智能待办事项管理系统启动脚本
echo ========================================
echo.

echo 正在检查Java环境...
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo [错误] 未找到Java环境，请先安装JDK 1.8
    pause
    exit /b 1
)

echo 正在检查Maven环境...
mvn -version >nul 2>&1
if %errorlevel% neq 0 (
    echo [错误] 未找到Maven环境，请先安装Maven
    pause
    exit /b 1
)

echo 正在检查Node.js环境...
node -v >nul 2>&1
if %errorlevel% neq 0 (
    echo [错误] 未找到Node.js环境，请先安装Node.js
    pause
    exit /b 1
)

echo.
echo 请选择启动模式：
echo 1. 启动后端服务 (Spring Boot)
echo 2. 启动前端服务 (Vue.js)
echo 3. 同时启动前后端服务
echo 4. 退出
echo.
set /p choice=请输入选择 (1-4): 

if "%choice%"=="1" goto backend
if "%choice%"=="2" goto frontend
if "%choice%"=="3" goto both
if "%choice%"=="4" goto exit
echo 无效选择，请重新运行脚本
pause
exit /b 1

:backend
echo.
echo ========================================
echo 启动后端服务...
echo ========================================
cd backend
echo 正在编译项目...
call mvn clean compile
if %errorlevel% neq 0 (
    echo [错误] 项目编译失败
    pause
    exit /b 1
)
echo 正在启动Spring Boot应用...
call mvn spring-boot:run
goto end

:frontend
echo.
echo ========================================
echo 启动前端服务...
echo ========================================
cd frontend
if not exist node_modules (
    echo 正在安装依赖...
    call npm install
    if %errorlevel% neq 0 (
        echo [错误] 依赖安装失败
        pause
        exit /b 1
    )
)
echo 正在启动开发服务器...
call npm run dev
goto end

:both
echo.
echo ========================================
echo 同时启动前后端服务...
echo ========================================
echo 正在启动后端服务...
start "后端服务" cmd /c "cd backend && mvn spring-boot:run"
timeout /t 3 >nul
echo 正在启动前端服务...
cd frontend
if not exist node_modules (
    echo 正在安装依赖...
    call npm install
    if %errorlevel% neq 0 (
        echo [错误] 依赖安装失败
        pause
        exit /b 1
    )
)
call npm run dev
goto end

:exit
echo 退出脚本
exit /b 0

:end
echo.
echo 服务已启动完成！
pause