package com.practice.week3.FileClearUtil;

import java.io.File;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;

public class fileUtil {
    public static void main(String[] args) {
        // 1. 指向logs文件
        File logsDir = new File("logs");

        // 2. 检查文件夹是否存在
        if (!logsDir.exists() || !logsDir.isDirectory()) {
            System.out.println("日志目录不存在：" + logsDir.getAbsolutePath());
            return;
        }

        // 3. 获取所有 .log 文件
        File[] logFiles = logsDir.listFiles((dir, name) -> name.endsWith(".log"));
        if (logFiles == null || logFiles.length == 0) {
            System.out.println("没有找到任何.log文件。");
            return;
        }

        // 4. 计算7天前的日期
        LocalDate sevenDaysAgo = LocalDate.now().minusDays(7);
        boolean hasExpired = false;
        System.out.println("=== 过期日志文件（超过7天未修改）===");
        for (File file : logFiles) {
            // 获取文件最后修改时间（毫秒）
            long lastModifiedMillis = file.lastModified();
            // 转换为LocalDate
            LocalDate modifiedDate = Instant.ofEpochMilli(lastModifiedMillis).atZone(ZoneId.systemDefault()).toLocalDate();

            // 判断是否早于7天前
            if (modifiedDate.isBefore(sevenDaysAgo)) {
                System.out.println("文件 " + file.getName() + "（最后修改：" + modifiedDate + "）");
                hasExpired = true;
            }
        }
        if (!hasExpired) {
            System.out.println("所有日志文件均未过期，继续保持！");
        }
    }
}
