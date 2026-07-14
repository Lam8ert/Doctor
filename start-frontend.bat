@echo off
chcp 65001 >nul
title 糖尿病健康管理 - 前端服务
echo ============================================
echo  糖尿病防治健康管理 App
echo  前端启动脚本
echo ============================================
echo.

REM 检查 Node.js
where node >nul 2>nul
if %ERRORLEVEL% neq 0 (
    echo [错误] 未找到 Node.js，请安装 Node.js 18+
    echo 下载地址：https://nodejs.org/
    pause
    exit /b 1
)

echo [信息] Node.js 版本：
node --version
echo.

cd /d "%~dp0frontend"

REM 检查是否已安装依赖
if not exist "node_modules" (
    echo [信息] 首次启动，正在安装前端依赖...
    call npm install
    if %ERRORLEVEL% neq 0 (
        echo [错误] 依赖安装失败，请检查网络连接
        pause
        exit /b 1
    )
    echo [信息] 依赖安装完成！
) else (
    echo [信息] 依赖已安装
)

echo.
echo [信息] 正在启动前端开发服务器...
echo [信息] 访问地址：http://localhost:3000
echo [信息] 后端接口代理至：http://localhost:8080
echo.

call npm run dev

pause
