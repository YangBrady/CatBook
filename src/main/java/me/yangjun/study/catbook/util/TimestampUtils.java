package me.yangjun.study.catbook.util;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class TimestampUtils {
    public static String convert(Long timestamp) {
        timestamp = Objects.isNull(timestamp) ? System.currentTimeMillis() : timestamp;
        // long timestampMillis = System.currentTimeMillis(); // 示例：当前时间的毫秒戳

        // 1. 转换为 Instant
        Instant instant = Instant.ofEpochMilli(timestamp);

        // 2. 使用系统默认时区转换为 ZonedDateTime
        // ZonedDateTime zonedDateTime = instant.atZone(ZoneId.systemDefault());
        ZonedDateTime zonedDateTime = instant.atZone(ZoneId.of("Asia/Shanghai"));

        // 3. 格式化为 ISO 风格（例如 2025-03-15T10:30:45+08:00）
        // String isoFormat = zonedDateTime.toString();

        // 4. 使用自定义格式（例如 yyyy-MM-dd HH:mm:ss）
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return zonedDateTime.format(formatter);
    }

    public static String current() {
        return convert(null);
    }
}
