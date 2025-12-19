/*
 * 上海大学全域数智化宣传思想文化平台 - 核心数据库初始化
 * 包含模块：理论学习、融媒体、舆情防控、接诉即办
 * 版本：2025年版 (SHU-DB-V1.0)
 */

CREATE DATABASE IF NOT EXISTS shu_digital_platform CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE shu_digital_platform;

-- ---------------------------------------------------------
-- 1. 理论学习中心 (模块一) [cite: 29]
-- ---------------------------------------------------------
CREATE TABLE `study_learning_record` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `unit_id` VARCHAR(50) NOT NULL COMMENT '二级单位ID',
    `theme` VARCHAR(255) NOT NULL COMMENT '学习主题',
    `study_date` DATETIME NOT NULL COMMENT '学习时间',
    `participants` TEXT COMMENT '参与人员名单',
    `raw_content` LONGTEXT COMMENT '原始会议记录/语音转写',
    `ai_summary_html` LONGTEXT COMMENT 'AI生成的带标红纪要',
    `risk_level` ENUM('SAFE', 'WARN', 'DANGER') DEFAULT 'SAFE' COMMENT 'AI扫描风险等级',
    `status` TINYINT DEFAULT 0 COMMENT '状态: 0-待审, 1-已备案',
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_unit (`unit_id`),
    INDEX idx_date (`study_date`)
) ENGINE=InnoDB COMMENT='理论学习电子台账表';

-- ---------------------------------------------------------
-- 2. 融媒体中心 (模块二) [cite: 35]
-- ---------------------------------------------------------
CREATE TABLE `cms_media_content` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `title` VARCHAR(255) NOT NULL COMMENT '稿件标题',
    `author_id` BIGINT NOT NULL COMMENT '记者/通讯员ID',
    `content_body` LONGTEXT COMMENT '稿件内容(支持富文本)',
    `ai_gen_flag` TINYINT DEFAULT 0 COMMENT '是否由AI辅助生成: 1-是',
    `cover_image` VARCHAR(500) COMMENT '封面图URL',
    `status` VARCHAR(20) DEFAULT 'DRAFT' COMMENT 'DRAFT-草稿, AUDIT-审核中, PUBLISHED-已发布',
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    `updated_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB COMMENT='融媒体内容素材库';

CREATE TABLE `cms_distribution_log` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `content_id` BIGINT NOT NULL COMMENT '关联内容ID',
    `platform` ENUM('WECHAT', 'WEIBO', 'DOUYIN', 'WEB') NOT NULL COMMENT '发布平台',
    `publish_url` VARCHAR(500) COMMENT '外链URL',
    `read_count` INT DEFAULT 0 COMMENT '阅读/点赞等传播量',
    `publish_time` DATETIME,
    FOREIGN KEY (`content_id`) REFERENCES `cms_media_content`(`id`)
) ENGINE=InnoDB COMMENT='多平台分发监测表';

-- ---------------------------------------------------------
-- 3. 舆情防控与接诉即办 (模块三) [cite: 41]
-- ---------------------------------------------------------
CREATE TABLE `yq_opinion_ticket` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `source_url` VARCHAR(500) COMMENT '原始帖文链接',
    `content_snippet` TEXT COMMENT '舆情正文摘要',
    `risk_level` ENUM('RED', 'YELLOW', 'BLUE') NOT NULL COMMENT '红/黄/蓝预警分级',
    `assigned_dept` VARCHAR(100) COMMENT 'AI匹配的责任部门',
    `status` ENUM('PENDING', 'PROCESSING', 'COMPLETED') DEFAULT 'PENDING' COMMENT '处置状态',
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    `deadline` DATETIME NOT NULL COMMENT 'SLA响应截止时间',
    `feedback_content` TEXT COMMENT '部门处置结果',
    `satisfaction_score` TINYINT COMMENT '满意度评分(1-5)',
    INDEX idx_status (`status`),
    INDEX idx_deadline (`deadline`)
) ENGINE=InnoDB COMMENT='舆情工单与接诉即办表';

-- ---------------------------------------------------------
-- 4. 校史工程中心 (模块四 - 基础史料) [cite: 47]
-- ---------------------------------------------------------
CREATE TABLE `history_archive` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `title` VARCHAR(255) NOT NULL COMMENT '史料名称',
    `category` VARCHAR(50) COMMENT '分类：照片、文件、音视频',
    `ocr_text` LONGTEXT COMMENT 'AI识别的文本内容',
    `is_restored` TINYINT DEFAULT 0 COMMENT '是否已进行AI修复',
    `file_path` VARCHAR(500) NOT NULL COMMENT '存储路径',
    `access_level` TINYINT DEFAULT 0 COMMENT '访问权限等级',
    `created_at` TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB COMMENT='校史数字资源库';