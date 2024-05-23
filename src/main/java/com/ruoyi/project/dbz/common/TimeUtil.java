package com.ruoyi.project.dbz.common;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class TimeUtil {
  /**
   * 将时间戳转换为格式化的日期时间字符串
   * @param timestamp 时间戳，以毫秒为单位
   * @return 格式化的日期时间字符串
   */
  public static String convertTimestampToDateTime(long timestamp) {
    // 将时间戳转换为 Instant 对象
    Instant instant = Instant.ofEpochMilli(timestamp);

    // 将 Instant 对象转换为 ZonedDateTime 对象，使用系统默认时区
    ZonedDateTime dateTime = instant.atZone(ZoneId.systemDefault());

    // 定义日期时间格式
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    // 格式化日期时间
    return dateTime.format(formatter);
  }

  public static void main(String[] args) {
    // 示例时间戳
    long timestamp = 1715683448369L;

    // 调用函数进行转换
    String formattedDateTime = convertTimestampToDateTime(timestamp);

    // 输出结果
    System.out.println(formattedDateTime);
  }
}
