-- 博物馆管理系统数据库备份
-- 备份时间: 2025-10-25 23:32:52
-- 备份表数量: 1
-- 备份文件路径: D:\wenbo-cloud-museum-master\wenbo-cloud-museum-master/backup\backup_20251025_233252.sql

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
(7, 'backup_20251025_011239.sql', 1289, '数据库备份', 1, '2025-10-25T01:12:40', '2025-10-25T01:12:40', '/backup/backup_20251025_011239.sql'),
(8, 'backup_20251025_220630.sql', 1436, '数据库备份', 1, '2025-10-25T22:06:30', '2025-10-25T22:06:30', '/backup/backup_20251025_220630.sql'),
(9, 'backup_20251025_233252.sql', NULL, '数据库备份', 0, '2025-10-25T23:32:52', NULL, '/backup/backup_20251025_233252.sql');


-- 表 backup_record 备份完成

-- ==============================================
-- 所有表备份完成！
-- ==============================================
