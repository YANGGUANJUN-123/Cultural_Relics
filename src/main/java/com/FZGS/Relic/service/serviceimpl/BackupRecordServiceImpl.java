package com.FZGS.Relic.service.serviceimpl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.FZGS.Relic.mapper.BackupRecordMapper;
import com.FZGS.Relic.pojo.BackupRecord;
import com.FZGS.Relic.service.BackupRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.sql.DataSource;
import java.io.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class BackupRecordServiceImpl extends ServiceImpl<BackupRecordMapper, BackupRecord>
        implements BackupRecordService {

    @Autowired
    private DataSource dataSource;

    @Value("${backup.path:/backup}")
    private String backupPath;

    // 可配置需要备份的表（扩展方便）
    private static final String[] BACKUP_TABLES = {"backup_record"};

    // BackupRecordServiceImpl.java
@Override
public void startBackup() {
    // 创建备份记录
    BackupRecord record = new BackupRecord();
    String fileName = "backup_" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")) + ".sql";
    record.setFileName(fileName);
    record.setBackupType("数据库备份");
    record.setStatus(0); // 备份中
    record.setCreateTime(LocalDateTime.now());

    // 确保备份目录存在
    File backupDir = new File(backupPath);
    if (!backupDir.exists()) {
        if (!backupDir.mkdirs()) {
            throw new RuntimeException("无法创建备份目录: " + backupPath);
        }
    }

    if (!backupDir.canWrite()) {
        throw new RuntimeException("备份目录无写入权限: " + backupPath);
    }

    String filePath = backupPath + File.separator + fileName;
    // 保存Web访问路径
    record.setFilePath("/backup/" + fileName);

    // 保存记录
    this.save(record);

    // 执行实际备份逻辑
    try {
        // 执行数据库备份
        boolean success = performDatabaseBackup(filePath);

        if (success) {
            // 更新备份完成状态
            record.setStatus(1); // 成功
            record.setFinishTime(LocalDateTime.now());
            File backupFile = new File(filePath);
            if (backupFile.exists()) {
                record.setFileSize(backupFile.length());
            }
            this.updateById(record);
        } else {
            throw new RuntimeException("备份执行失败");
        }
    } catch (Exception e) {
        record.setStatus(2); // 失败
        record.setFinishTime(LocalDateTime.now());
        this.updateById(record);
        throw new RuntimeException("备份失败", e);
    }
}

    /**
     * 执行数据库备份（统一调用通用备份方式）
     * @param filePath 备份文件路径
     * @return 是否备份成功
     */
    private boolean performDatabaseBackup(String filePath) {
        try {
            return performGenericBackup(filePath);
        } catch (Exception e) {
            log.error("数据库备份异常", e); // 建议添加日志框架（如SLF4J）
            return false;
        }
    }

    /**
     * 通用数据库备份（通过JDBC自动读取表结构和数据，支持多表备份）
     * @param filePath 备份文件路径
     * @return 是否备份成功
     * @throws Exception 备份过程中的异常（向上抛出便于状态更新）
     */
    private boolean performGenericBackup(String filePath) throws Exception {
        // try-with-resources 自动关闭流和数据库连接
        try (FileWriter writer = new FileWriter(filePath);
             BufferedWriter bw = new BufferedWriter(writer);
             Connection conn = dataSource.getConnection()) {

            // 验证数据库连接
            if (conn == null || conn.isClosed()) {
                throw new RuntimeException("无法获取有效数据库连接");
            }

            // 写入备份文件头部信息
            bw.write("-- 博物馆管理系统数据库备份\n");
            bw.write("-- 备份时间: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) + "\n");
            bw.write("-- 备份表数量: " + BACKUP_TABLES.length + "\n");
            bw.write("-- 备份文件路径: " + filePath + "\n\n");

            // 循环备份所有配置的表
            for (String tableName : BACKUP_TABLES) {
                bw.write("-- ==============================================\n");
                bw.write("-- 开始备份表: " + tableName + "\n");
                bw.write("-- ==============================================\n\n");

                // 1. 备份表结构（通过数据库元数据自动生成，避免硬编码）
                backupTableStructure(conn, bw, tableName);

                // 2. 备份表数据（自动读取字段类型，处理特殊字符）
                backupTableData(conn, bw, tableName);

                bw.write("\n-- 表 " + tableName + " 备份完成\n\n");
            }

            bw.write("-- ==============================================\n");
            bw.write("-- 所有表备份完成！\n");
            bw.write("-- ==============================================\n");
            return true;
        }
    }

    /**
     * 备份表结构（自动读取表元数据，生成CREATE TABLE语句）
     * @param conn 数据库连接
     * @param bw 字符输出流
     * @param tableName 表名
     * @throws Exception 读取元数据或写入异常
     */
    private void backupTableStructure(Connection conn, BufferedWriter bw, String tableName) throws Exception {
        // 1. 先写入删除表语句（避免恢复时表已存在）
        bw.write("-- 表结构: " + tableName + "\n");
        bw.write("DROP TABLE IF EXISTS `" + tableName + "`;\n");
        bw.write("CREATE TABLE `" + tableName + "` (\n");

        // 2. 通过数据库元数据获取表结构
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM " + tableName + " WHERE 1=0")) { // WHERE 1=0 只查结构不查数据

            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();

            // 循环生成字段定义
            for (int i = 1; i <= columnCount; i++) {
                String columnName = metaData.getColumnName(i); // 字段名
                String columnType = metaData.getColumnTypeName(i); // 字段类型（如 VARCHAR, INT）
                int columnSize = metaData.getColumnDisplaySize(i); // 字段长度
                boolean isNullable = metaData.isNullable(i) == ResultSetMetaData.columnNullable; // 是否允许为空
                String columnComment = metaData.getColumnLabel(i); // 字段注释（部分数据库可能需要用其他方式获取）

                // 拼接字段定义（适配MySQL语法，可根据数据库类型调整）
                bw.write("  `" + columnName + "` " + columnType);

                // 对需要指定长度的字段添加长度（如 VARCHAR(255)）
                if (columnType.contains("CHAR") || columnType.contains("VARCHAR") || columnType.contains("TEXT")) {
                    bw.write("(" + columnSize + ")");
                }

                // 非空约束
                if (!isNullable) {
                    bw.write(" NOT NULL");
                }

                // 自增约束（仅对主键ID生效，适配MySQL）
                if (columnName.equals("id") && (columnType.equals("INT") || columnType.equals("BIGINT"))) {
                    bw.write(" AUTO_INCREMENT");
                }

                // 字段注释
                if (columnComment != null && !columnComment.isEmpty()) {
                    bw.write(" COMMENT '" + columnComment.replace("'", "\\'") + "'");
                }

                // 最后一个字段不加逗号
                if (i < columnCount) {
                    bw.write(",");
                }
                bw.write("\n");
            }

            // 3. 添加主键约束（假设主键字段名为id，可根据实际情况调整）
            bw.write("  , PRIMARY KEY (`id`)\n");

            // 4. 表引擎和字符集（适配MySQL，可配置化）
            bw.write(") ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='备份记录表';\n\n");
        }
    }

    /**
     * 备份表数据（自动读取所有数据，处理特殊字符和NULL值）
     * @param conn 数据库连接
     * @param bw 字符输出流
     * @param tableName 表名
     * @throws Exception 读取数据或写入异常
     */
    private void backupTableData(Connection conn, BufferedWriter bw, String tableName) throws Exception {
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM " + tableName)) {

            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();

            if (!rs.next()) {
                bw.write("-- 表 " + tableName + " 无数据\n\n");
                return;
            }

            // 写入数据插入语句头部
            bw.write("-- 表数据: " + tableName + "\n");
            bw.write("INSERT INTO `" + tableName + "` VALUES\n");

            // 循环读取数据并生成INSERT语句
            boolean firstRow = true;
            do {
                if (!firstRow) {
                    bw.write(",\n"); // 非第一行前加逗号
                }
                firstRow = false;

                bw.write("(");
                for (int i = 1; i <= columnCount; i++) {
                    Object value = rs.getObject(i);
                    String columnType = metaData.getColumnTypeName(i);

                    // 处理NULL值
                    if (value == null) {
                        bw.write("NULL");
                    }
                    // 处理字符串/日期类型（需要加单引号，转义特殊字符）
                    else if (columnType.contains("CHAR") || columnType.contains("DATE") ||
                            columnType.contains("TIME") || columnType.contains("TIMESTAMP")) {
                        String strValue = value.toString()
                                .replace("'", "\\'") // 转义单引号
                                .replace("\\", "\\\\") // 转义反斜杠
                                .replace("\n", "\\n") // 转义换行符
                                .replace("\r", "\\r") // 转义回车符
                                .replace("\t", "\\t"); // 转义制表符
                        bw.write("'" + strValue + "'");
                    }
                    // 处理数字/布尔类型（直接写入）
                    else {
                        bw.write(value.toString());
                    }

                    // 字段之间加逗号
                    if (i < columnCount) {
                        bw.write(", ");
                    }
                }
                bw.write(")");
            } while (rs.next());

            bw.write(";\n\n");
        }
    }
}