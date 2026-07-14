-- ============================================================
-- 糖尿病防治健康管理 App · 数据库初始化脚本
-- 数据库：MySQL 8.0
-- 字符集：utf8mb4 · 排序：utf8mb4_unicode_ci
-- ============================================================

CREATE DATABASE IF NOT EXISTS diabetes_care
    DEFAULT CHARACTER SET utf8mb4
    DEFAULT COLLATE utf8mb4_unicode_ci;

USE diabetes_care;

-- ============================================================
-- 1. 用户表
-- 说明：存储注册用户的基本信息，包含第一次录入的身体指标
-- ============================================================
CREATE TABLE users (
    id              BIGINT          AUTO_INCREMENT  PRIMARY KEY         COMMENT '用户ID',
    username        VARCHAR(50)     NOT NULL        UNIQUE              COMMENT '用户名',
    password        VARCHAR(255)    NOT NULL                            COMMENT '登录密码（加密存储）',
    nickname        VARCHAR(50)                                         COMMENT '昵称',
    avatar          VARCHAR(500)                                        COMMENT '头像URL',
    phone           VARCHAR(20)                                         COMMENT '手机号',
    age             INT                                                 COMMENT '年龄',
    height          DECIMAL(5, 2)                                       COMMENT '身高（cm）',
    weight          DECIMAL(5, 2)                                       COMMENT '体重（kg）',
    dietary_habits  VARCHAR(255)                                        COMMENT '饮食习惯描述',
    fasting_blood_sugar DECIMAL(4, 2)                                   COMMENT '早餐餐前空腹血糖值（mmol/L）',
    blood_pressure_systolic  INT                                        COMMENT '收缩压（mmHg）',
    blood_pressure_diastolic INT                                        COMMENT '舒张压（mmHg）',
    is_active       TINYINT(1)      NOT NULL        DEFAULT 1           COMMENT '是否启用：0-禁用，1-启用',
    created_at      DATETIME        NOT NULL        DEFAULT CURRENT_TIMESTAMP COMMENT '注册时间',
    updated_at      DATETIME        NOT NULL        DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_username (username),
    INDEX idx_created_at (created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户表';


-- ============================================================
-- 2. 用户生活习惯表
-- 说明：存储用户在定制生活方案时补充录入的生活习惯信息
-- 与 users 表为一对一关系
-- ============================================================
CREATE TABLE user_lifestyles (
    id                  BIGINT      AUTO_INCREMENT  PRIMARY KEY         COMMENT '记录ID',
    user_id             BIGINT      NOT NULL                            COMMENT '用户ID',
    sleep_habit         VARCHAR(50)                                     COMMENT '作息习惯：早睡早起/晚睡早起/晚睡晚起',
    taste_preference    VARCHAR(50)                                     COMMENT '口味偏好：偏咸/偏甜/其他',
    work_type           VARCHAR(50)                                     COMMENT '工作类型：脑力劳动者/体力劳动者/其他',
    work_description    VARCHAR(500)                                    COMMENT '工作情况补充说明',
    created_at          DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP  COMMENT '创建时间',
    updated_at          DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    CONSTRAINT fk_lifestyle_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    UNIQUE KEY uk_user_lifestyle (user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户生活习惯表';


-- ============================================================
-- 3. 健康生活方案表
-- 说明：存储 AI 为用户生成的个性化生活方案（饮食/运动/作息）
-- 与 users 表为一对多关系（用户可多次重新生成方案）
-- ============================================================
CREATE TABLE health_plans (
    id              BIGINT      AUTO_INCREMENT  PRIMARY KEY             COMMENT '方案ID',
    user_id         BIGINT      NOT NULL                                COMMENT '用户ID',
    diet_plan       TEXT                                                COMMENT '饮食管理方案',
    exercise_plan   TEXT                                                COMMENT '运动管理方案',
    sleep_plan      TEXT                                                COMMENT '作息管理方案',
    ai_advice       TEXT                                                COMMENT 'AI 综合建议',
    is_active       TINYINT(1)  NOT NULL DEFAULT 1                      COMMENT '是否当前生效：0-否，1-是',
    version         INT         NOT NULL DEFAULT 1                      COMMENT '方案版本号',
    created_at      DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP      COMMENT '创建时间',
    updated_at      DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    CONSTRAINT fk_plan_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_user_active (user_id, is_active),
    INDEX idx_created_at (created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='健康生活方案表';


-- ============================================================
-- 4. 打卡记录表
-- 说明：存储用户每日的运动与饮食打卡记录
-- 与 users 表为一对多关系
-- ============================================================
CREATE TABLE check_in_records (
    id                  BIGINT      AUTO_INCREMENT  PRIMARY KEY         COMMENT '记录ID',
    user_id             BIGINT      NOT NULL                            COMMENT '用户ID',
    check_in_date       DATE        NOT NULL                            COMMENT '打卡日期',
    meals_description   TEXT                                            COMMENT '今天吃了什么',
    exercise_description TEXT                                           COMMENT '有什么运动',
    sleep_at            TIME                                            COMMENT '晚上就寝时间',
    wake_at             TIME                                            COMMENT '早晨起床时间',
    created_at          DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP  COMMENT '创建时间',
    CONSTRAINT fk_checkin_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    UNIQUE KEY uk_user_date (user_id, check_in_date),
    INDEX idx_checkin_date (check_in_date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='打卡记录表';


-- ============================================================
-- 5. AI 医师表
-- 说明：预置的 AI 医生角色信息，包含角色设定和对话风格
-- 首页固定显示三位医师
-- ============================================================
CREATE TABLE ai_doctors (
    id              BIGINT      AUTO_INCREMENT  PRIMARY KEY             COMMENT '医师ID',
    name            VARCHAR(50) NOT NULL                                COMMENT '医师姓名',
    title           VARCHAR(100)                                        COMMENT '职称/头衔',
    specialty       VARCHAR(200)                                        COMMENT '专长领域',
    introduction    TEXT                                                COMMENT '医师自我介绍',
    avatar          VARCHAR(500)                                        COMMENT '头像URL',
    personality     VARCHAR(100)                                        COMMENT '对话风格描述',
    sort_order      INT         NOT NULL DEFAULT 0                      COMMENT '排序号',
    is_active       TINYINT(1)  NOT NULL DEFAULT 1                      COMMENT '是否启用：0-禁用，1-启用',
    created_at      DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP      COMMENT '创建时间',
    updated_at      DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_sort (sort_order)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='AI医师表';

-- 插入三位默认医师
INSERT INTO ai_doctors (name, title, specialty, introduction, personality, avatar, sort_order) VALUES
('赵晓峰', '副主任医师',
 '内分泌科',
 '您好，我是赵晓峰医师，拥有多年的内分泌科临床经验。在糖尿病、甲状腺疾病等内分泌代谢性疾病的诊治方面积累了丰富的经验。很高兴能为您提供专业的健康咨询和糖尿病防治指导。',
 '专业严谨、耐心细致',
 'https://api.dicebear.com/7.x/avataaars/svg?seed=doctor-zhao', 1),

('孙亚琴', '主治医师',
 '糖尿病防治',
 '您好，我是孙亚琴医生。多年来我专注于糖尿病的预防与治疗，在饮食调控、运动干预和血糖管理方面有独到的见解和方法。希望通过我的专业知识和经验，帮助您更好地管理健康。',
 '温和亲切、通俗易懂',
 'https://api.dicebear.com/7.x/avataaars/svg?seed=doctor-sun', 2),

('周伟', '主任医师',
 '内分泌疾病诊断',
 '您好，我是周伟医师，拥有丰富的内分泌疾病诊断经验。尤其擅长糖尿病早期筛查与并发症防治。我将以严谨的态度和丰富的临床经验，为您提供科学、全面的健康管理建议。',
 '权威自信、直击要点',
 'https://api.dicebear.com/7.x/avataaars/svg?seed=doctor-zhou', 3);


-- ============================================================
-- 6. 聊天会话表
-- 说明：用户与 AI 医师或 AI 助手的对话会话
-- ============================================================
CREATE TABLE chat_sessions (
    id              BIGINT      AUTO_INCREMENT  PRIMARY KEY             COMMENT '会话ID',
    user_id         BIGINT      NOT NULL                                COMMENT '用户ID',
    doctor_id       BIGINT                                              COMMENT '医师ID（NULL 表示通用 AI 助手）',
    session_name    VARCHAR(200)                                        COMMENT '会话名称',
    session_type    VARCHAR(20) NOT NULL DEFAULT 'doctor'               COMMENT '会话类型：doctor-医师咨询，assistant-AI助手',
    created_at      DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP      COMMENT '创建时间',
    updated_at      DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    CONSTRAINT fk_session_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    CONSTRAINT fk_session_doctor FOREIGN KEY (doctor_id) REFERENCES ai_doctors(id) ON DELETE SET NULL,
    INDEX idx_user_sessions (user_id, updated_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='聊天会话表';


-- ============================================================
-- 7. 聊天消息表
-- 说明：存储每一条对话消息内容
-- ============================================================
CREATE TABLE chat_messages (
    id              BIGINT      AUTO_INCREMENT  PRIMARY KEY             COMMENT '消息ID',
    session_id      BIGINT      NOT NULL                                COMMENT '会话ID',
    user_id         BIGINT      NOT NULL                                COMMENT '用户ID',
    role            VARCHAR(20) NOT NULL                                COMMENT '角色：user-用户，assistant-AI，system-系统',
    content         TEXT        NOT NULL                                COMMENT '消息内容',
    created_at      DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP      COMMENT '发送时间',
    CONSTRAINT fk_message_session FOREIGN KEY (session_id) REFERENCES chat_sessions(id) ON DELETE CASCADE,
    CONSTRAINT fk_message_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_session_messages (session_id, created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='聊天消息表';


-- ============================================================
-- 8. 轮播图表
-- 说明：首页轮播展示的健康管理信息图片
-- ============================================================
CREATE TABLE banners (
    id              BIGINT      AUTO_INCREMENT  PRIMARY KEY             COMMENT '轮播图ID',
    title           VARCHAR(200)                                        COMMENT '标题',
    image_url       VARCHAR(500) NOT NULL                               COMMENT '图片URL',
    link_url        VARCHAR(500)                                        COMMENT '点击跳转链接',
    sort_order      INT         NOT NULL DEFAULT 0                      COMMENT '排序号',
    is_active       TINYINT(1)  NOT NULL DEFAULT 1                      COMMENT '是否启用：0-禁用，1-启用',
    created_at      DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP      COMMENT '创建时间',
    updated_at      DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_sort_active (sort_order, is_active)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='轮播图表';


-- ============================================================
-- 9. 健康资讯表
-- 说明：存储 AI 爬取或人工发布的健康科普文章
-- ============================================================
CREATE TABLE health_articles (
    id              BIGINT      AUTO_INCREMENT  PRIMARY KEY             COMMENT '文章ID',
    title           VARCHAR(200) NOT NULL                               COMMENT '文章标题',
    summary         VARCHAR(500)                                        COMMENT '文章摘要',
    cover_image     VARCHAR(500)                                        COMMENT '封面图片URL',
    content         TEXT                                                COMMENT '文章正文',
    source_url      VARCHAR(500)                                        COMMENT '原文链接',
    source_name     VARCHAR(100)                                        COMMENT '来源名称',
    tags            VARCHAR(255)                                        COMMENT '标签（多个用逗号分隔）',
    status          TINYINT     NOT NULL DEFAULT 0                      COMMENT '状态：0-草稿，1-已发布',
    is_crawled      TINYINT(1)  NOT NULL DEFAULT 0                      COMMENT '是否AI爬取：0-否，1-是',
    published_at    DATETIME                                            COMMENT '发布时间',
    created_at      DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP      COMMENT '创建时间',
    updated_at      DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_status_published (status, published_at),
    INDEX idx_created_at (created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='健康资讯表';


-- ============================================================
-- 10. 文章收藏表
-- 说明：用户收藏的健康资讯记录
-- ============================================================
CREATE TABLE article_favorites (
    id              BIGINT      AUTO_INCREMENT  PRIMARY KEY             COMMENT '收藏ID',
    user_id         BIGINT      NOT NULL                                COMMENT '用户ID',
    article_id      BIGINT      NOT NULL                                COMMENT '文章ID',
    created_at      DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP      COMMENT '收藏时间',
    CONSTRAINT fk_fav_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    CONSTRAINT fk_fav_article FOREIGN KEY (article_id) REFERENCES health_articles(id) ON DELETE CASCADE,
    UNIQUE KEY uk_user_article (user_id, article_id),
    INDEX idx_user_fav (user_id, created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='文章收藏表';


-- ============================================================
-- 11. 糖尿病风险评估表
-- 说明：存储用户的糖尿病风险评估记录及AI给出的风险等级和建议
-- ============================================================
CREATE TABLE diabetes_risk_assessments (
    id              BIGINT      AUTO_INCREMENT  PRIMARY KEY             COMMENT '评估ID',
    user_id         BIGINT      NOT NULL                                COMMENT '用户ID',
    assessment_data JSON                                                COMMENT '评估输入信息（JSON格式）',
    risk_level      VARCHAR(20)                                         COMMENT '风险等级：低风险/中风险/高风险',
    risk_score      DECIMAL(5, 2)                                       COMMENT '风险评分（0-100）',
    ai_suggestion   TEXT                                                COMMENT 'AI 建议',
    created_at      DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP      COMMENT '评估时间',
    CONSTRAINT fk_risk_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    INDEX idx_user_risk (user_id, created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='糖尿病风险评估表';


-- ============================================================
-- 12. 定时任务日志表（可选）
-- 说明：记录定时抓取资讯的任务执行日志，用于监控和排障
-- ============================================================
CREATE TABLE scheduled_task_logs (
    id              BIGINT      AUTO_INCREMENT  PRIMARY KEY             COMMENT '日志ID',
    task_name       VARCHAR(100) NOT NULL                               COMMENT '任务名称',
    status          VARCHAR(20)  NOT NULL                               COMMENT '执行状态：SUCCESS/FAILED',
    message         TEXT                                                COMMENT '执行信息',
    started_at      DATETIME                                            COMMENT '开始时间',
    finished_at     DATETIME                                            COMMENT '结束时间',
    created_at      DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP      COMMENT '记录时间',
    INDEX idx_task_status (task_name, status),
    INDEX idx_started_at (started_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='定时任务日志表';
