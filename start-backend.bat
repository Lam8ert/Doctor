@echo off
chcp 65001 >nul
title 糖尿病健康管理 - 后端服务
echo ============================================
echo  糖尿病防治健康管理 App
echo  后端启动脚本
echo ============================================
echo.

REM 检查 Java
where java >nul 2>nul
if %ERRORLEVEL% neq 0 (
    echo [错误] 未找到 Java，请安装 JDK 17+
    echo 下载地址：https://adoptium.net/
    pause
    exit /b 1
)

echo [信息] Java 版本：
java -version 2>&1
echo.

REM 检查 MySQL
echo [信息] 请确保 MySQL 8.0 已启动
echo [信息] 请确保数据库 diabetes_care 已创建
echo.

REM 启动后端
echo [信息] 正在启动后端服务（首次启动可能较慢，需下载依赖）...
echo.
cd /d "%~dp0backend"

REM 使用 Maven Wrapper 启动
call mvnw spring-boot:run

if %ERRORLEVEL% neq 0 (
    echo.
    echo [错误] 后端启动失败
    echo 请尝试：
    echo   1. 确保网络连接正常
    echo   2. 运行：mvnw -U clean compile
    echo   3. 检查 application.yml 中数据库配置
    pause
)

pause
