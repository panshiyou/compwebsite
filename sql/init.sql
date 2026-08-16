-- ============================================
-- 科技公司官网数据库初始化脚本
-- 数据库名: tech_company_website
-- 兼容 MySQL 5.1
-- ============================================

CREATE DATABASE IF NOT EXISTS `tech_company_website` DEFAULT CHARACTER SET utf8;
USE `tech_company_website`;

-- 1. 管理员表
DROP TABLE IF EXISTS `sys_admin`;
CREATE TABLE `sys_admin` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `username` varchar(50) NOT NULL,
  `password` varchar(100) NOT NULL,
  `nickname` varchar(50) DEFAULT NULL,
  `status` tinyint DEFAULT 1,
  `create_time` datetime,
  `update_time` datetime,
  PRIMARY KEY (`id`),
  UNIQUE KEY `username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- 2. 轮播图表
DROP TABLE IF EXISTS `cms_banner`;
CREATE TABLE `cms_banner` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `title` varchar(100) NOT NULL,
  `image` varchar(255) NOT NULL,
  `link` varchar(255) DEFAULT NULL,
  `sort` int DEFAULT 0,
  `status` tinyint DEFAULT 1,
  `create_time` datetime,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- 3. 分类表
DROP TABLE IF EXISTS `cms_category`;
CREATE TABLE `cms_category` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `name` varchar(50) NOT NULL,
  `sort` int DEFAULT 0,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- 4. 文章表
DROP TABLE IF EXISTS `cms_article`;
CREATE TABLE `cms_article` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `title` varchar(200) NOT NULL,
  `category_id` bigint NOT NULL,
  `summary` varchar(500) DEFAULT NULL,
  `cover` varchar(255) DEFAULT NULL,
  `content` longtext NOT NULL,
  `author` varchar(50) DEFAULT '管理员',
  `click` int DEFAULT 0,
  `sort` int DEFAULT 0,
  `status` tinyint DEFAULT 1,
  `create_time` datetime,
  `update_time` datetime,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- 5. 产品表
DROP TABLE IF EXISTS `cms_product`;
CREATE TABLE `cms_product` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `name` varchar(100) NOT NULL,
  `cover` varchar(255) DEFAULT NULL,
  `content` longtext NOT NULL,
  `sort` int DEFAULT 0,
  `status` tinyint DEFAULT 1,
  `create_time` datetime,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- 6. 案例表
DROP TABLE IF EXISTS `cms_case`;
CREATE TABLE `cms_case` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `title` varchar(100) NOT NULL,
  `cover` varchar(255) NOT NULL,
  `content` longtext NOT NULL,
  `sort` int DEFAULT 0,
  `status` tinyint DEFAULT 1,
  `create_time` datetime,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- 7. 团队表
DROP TABLE IF EXISTS `cms_team`;
CREATE TABLE `cms_team` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `name` varchar(50) NOT NULL,
  `post` varchar(50) DEFAULT NULL,
  `avatar` varchar(255) NOT NULL,
  `intro` varchar(500) DEFAULT NULL,
  `sort` int DEFAULT 0,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- 8. 配置表
DROP TABLE IF EXISTS `sys_config`;
CREATE TABLE `sys_config` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `config_key` varchar(100) NOT NULL,
  `config_value` longtext,
  `config_name` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `config_key` (`config_key`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- 9. 留言表
DROP TABLE IF EXISTS `cms_message`;
CREATE TABLE `cms_message` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `name` varchar(50) NOT NULL,
  `phone` varchar(20) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL,
  `content` varchar(1000) NOT NULL,
  `read_status` tinyint DEFAULT 0,
  `create_time` datetime,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- 10. 文件表
DROP TABLE IF EXISTS `sys_file`;
CREATE TABLE `sys_file` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `original_name` varchar(255) DEFAULT NULL,
  `file_url` varchar(255) NOT NULL,
  `file_size` bigint DEFAULT 0,
  `create_time` datetime,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ============================================
-- 测试数据
-- ============================================

-- 管理员（密码: 123456, BCrypt加密）
INSERT INTO `sys_admin` (`username`, `password`, `nickname`, `status`, `create_time`) VALUES
('admin','$2a$10$JwoGethZJTITdguDqOOAAO2SIB.k32IRm7otQ0QyQgNiDdP.8QER.','超级管理员',1,NOW());

-- 轮播图
INSERT INTO `cms_banner` (`title`, `image`, `link`, `sort`, `status`, `create_time`) VALUES
('智慧数字化解决方案','/upload/banner1.jpg','/solution',1,1,NOW()),
('人工智能赋能企业升级','/upload/banner2.jpg','/product',2,1,NOW()),
('大数据云计算服务','/upload/banner3.jpg','/case',3,1,NOW());

-- 分类
INSERT INTO `cms_category` (`name`, `sort`) VALUES
('公司动态',1),
('行业资讯',2),
('技术干货',3);

-- 文章
INSERT INTO `cms_article` (`title`, `category_id`, `summary`, `cover`, `content`, `author`, `click`, `sort`, `status`, `create_time`) VALUES
('我司新一代AI算力平台正式上线',1,'公司重磅推出自研AI算力服务，助力企业智能化转型','/upload/article1.jpg','<h3>一、项目介绍</h3><p>我司基于自主研发架构，打造新一代人工智能算力平台，支持大模型训练、推理、数据分析全流程服务。</p><h3>二、核心优势</h3><ul><li>高并发、低延迟算力调度</li><li>国产化硬件适配</li><li>7×24小时运维服务</li></ul>','市场部',128,1,1,NOW()),
('2026年大数据行业发展趋势解读',2,'深度分析大数据、云计算、人工智能行业未来3年发展方向','/upload/article2.jpg','<p>随着数字经济高速发展，大数据技术已成为企业核心竞争力，本文从技术、市场、政策三个维度深度解析行业趋势。</p>','技术部',205,2,1,NOW()),
('微服务架构最佳实践指南',3,'分享企业级微服务架构落地经验，适配中大型科技项目','/upload/article3.jpg','<p>微服务架构可有效拆分业务模块，提升系统可扩展性，本文包含SpringCloud、Docker、K8s实战方案。</p>','研发部',96,3,1,NOW()),
('未发布草稿：2026产品规划',1,'内部规划，暂不对外展示','/upload/article4.jpg','<p>2026年重点研发方向：AI大模型、物联网平台、工业软件系统</p>','产品部',0,4,0,NOW());

-- 产品
INSERT INTO `cms_product` (`name`, `cover`, `content`, `sort`, `status`, `create_time`) VALUES
('AI智能算力平台','/upload/product1.jpg','<h3>产品介绍</h3><p>面向政企、互联网、制造行业的通用AI算力底座，支持私有化部署、公有云租赁两种模式。</p><h3>应用场景</h3><p>大模型训练、智能安防、工业质检、智慧政务</p>',1,1,NOW()),
('大数据分析系统','/upload/product2.jpg','<p>一站式数据采集、清洗、存储、分析、可视化平台，支持PB级海量数据处理，适配政务、金融、零售行业。</p>',2,1,NOW()),
('物联网智慧管控平台','/upload/product3.jpg','<p>实现设备联网、数据监控、远程控制、告警推送，适用于园区、工厂、智慧城市项目。</p>',3,1,NOW());

-- 案例
INSERT INTO `cms_case` (`title`, `cover`, `content`, `sort`, `status`, `create_time`) VALUES
('某市智慧政务大数据平台项目','/upload/case1.jpg','<h3>项目背景</h3><p>为市级政务单位打造一体化数据共享平台，打通各部门数据壁垒，提升政务办事效率。</p><h3>项目成果</h3><p>实现32个部门数据互通，办事效率提升65%，获市级数字化示范项目。</p>',1,1,NOW()),
('某制造企业工业AI质检系统','/upload/case2.jpg','<p>基于机器视觉技术，实现生产线产品全自动质检，替代人工检测，准确率达99.8%。</p>',2,1,NOW()),
('园区智慧安防管控系统','/upload/case3.jpg','<p>融合视频监控、人脸识别、入侵告警、车辆管理，打造全智能化安防园区。</p>',3,1,NOW());

-- 团队
INSERT INTO `cms_team` (`name`, `post`, `avatar`, `intro`, `sort`) VALUES
('张明','创始人/CEO','/upload/team1.jpg','15年数字化行业经验，深耕政企科技项目落地',1),
('李华','技术总监','/upload/team2.jpg','大数据、人工智能架构专家，10年研发管理经验',2),
('王芳','市场总监','/upload/team3.jpg','政企项目营销、渠道拓展负责人',3);

-- 系统配置
INSERT INTO `sys_config` (`config_key`, `config_value`, `config_name`) VALUES
('company_name','建前博（郑州）信息科技有限公司','公司全称'),
('company_intro','专注于人工智能、大数据、云计算、物联网领域，为政企客户提供数字化整体解决方案，集研发、实施、运维于一体的高新技术企业。','公司简介'),
('contact_phone','0396-88886666','联系电话'),
('contact_email','service@zhilianyunke.com','联系邮箱'),
('contact_address','河南省驻马店市高新区智慧产业园A座','公司地址'),
('copyright','©2026 智联云科科技有限公司 版权所有','底部版权信息');

-- 留言
INSERT INTO `cms_message` (`name`, `phone`, `email`, `content`, `read_status`, `create_time`) VALUES
('刘先生','13800138000','liu@test.com','咨询智慧政务大数据项目，希望获取方案报价',0,NOW()),
('陈女士','13900139000','chen@test.com','想了解AI算力平台私有化部署模式，预约技术对接',1,NOW());

-- 文件记录
INSERT INTO `sys_file` (`original_name`, `file_url`, `file_size`, `create_time`) VALUES
('公司介绍.pdf','/upload/file/company_intro.pdf',204800,NOW()),
('解决方案手册.docx','/upload/file/solution.docx',356000,NOW());
