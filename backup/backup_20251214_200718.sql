-- 博物馆管理系统数据库备份
-- 备份时间: 2025-12-14 20:07:18
-- 备份表数量: 1
-- 备份文件路径: D:\wenbo-cloud-museum-master\wenbo-cloud-museum-master/backup\backup_20251214_200718.sql

-- ==============================================
-- 开始备份表: backup_record
-- ==============================================

-- 表结构: backup_record
DROP TABLE IF EXISTS `backup_record`;
CREATE TABLE `backup_record` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT 'id',
  `file_name` VARCHAR(255) COMMENT 'file_name',
  `file_size` BIGINT COMMENT 'file_size',
  `backup_type` VARCHAR(50) COMMENT 'backup_type',
  `status` INT COMMENT 'status',
  `create_time` DATETIME COMMENT 'create_time',
  `finish_time` DATETIME COMMENT 'finish_time',
  `file_path` VARCHAR(500) COMMENT 'file_path'
  , PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='备份记录表';

-- 表数据: backup_record
INSERT INTO `backup_record` VALUES
(10, 'backup_20251026_000414.sql', 1290, '数据库备份', 1, '2025-10-26T00:04:15', '2025-10-26T00:04:15', '/backup/backup_20251026_000414.sql'),
(11, 'backup_20251026_001022.sql', 1438, '数据库备份', 1, '2025-10-26T00:10:22', '2025-10-26T00:10:22', '/backup/backup_20251026_001022.sql'),
(12, 'backup_20251130_194156.sql', 1586, '数据库备份', 1, '2025-11-30T19:41:56', '2025-11-30T19:41:56', '/backup/backup_20251130_194156.sql'),
(13, 'backup_20251214_200718.sql', NULL, '数据库备份', 0, '2025-12-14T20:07:18', NULL, '/backup/backup_20251214_200718.sql');


-- 表 backup_record 备份完成

-- ==============================================
-- 所有表备份完成！
-- ==============================================
