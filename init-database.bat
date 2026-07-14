@echo off
chcp 65001 >nul
title 糖尿病健康管理 - 数据库初始化
echo ============================================
echo  初始化数据库
echo ============================================
echo.

set /p MYSQL_ROOT_PWD="请输入 MySQL root 密码: "

echo [信息] 正在执行数据库初始化脚本...
echo.

mysql -u root -p%MYSQL_ROOT_PWD% < "%~dp0database\diabetes_care_schema.sql"

if %ERRORLEVEL% neq 0 (
    echo [错误] 数据库初始化失败
    echo 请检查：
    echo   1. MySQL 服务是否已启动
    echo   2. root 密码是否正确
    echo   3. MySQL 是否能从命令行访问
) else (
    echo [成功] 数据库初始化完成！
    echo.
    echo 数据库名：diabetes_care
    echo 包含 12 张表：
    echo   - users              用户表
    echo   - user_lifestyles    生活习惯表
    echo   - health_plans       健康方案表
    echo   - check_in_records   打卡记录表
    echo   - ai_doctors         AI 医师表（已预置 3 位医师）
    echo   - chat_sessions      会话表
    echo   - chat_messages      消息表
    echo   - banners            轮播图表
    echo   - health_articles    健康资讯表
    echo   - article_favorites  收藏表
    echo   - diabetes_risk_assessments  风险评估表
    echo   - scheduled_task_logs        任务日志表
)

pause
