package cn.lee.utils.date;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Date;

public class DateUtils {
    /**
     * jdk8 LocalDateTime 转 java.util.Date
     * 默认使用 Asia/Shanghai 时区
     *
     * @param localDateTime
     * @return
     */
    public Date toDate(LocalDateTime localDateTime) {
        return toDate(localDateTime, ZoneId.of("Asia/Shanghai"));
    }

    /**
     * jdk8 LocalDateTime 转 java.util.Date
     * 根据传入的时区
     *
     * @param localDateTime
     * @return
     */
    public Date toDate(LocalDateTime localDateTime, ZoneId zoneId) {
        final ZonedDateTime zonedDateTime = localDateTime.atZone(zoneId);
        final Instant instant = zonedDateTime.toInstant();
        return Date.from(instant);
    }

    /**
     * java.util.Date 转 jdk8 LocalDateTime
     * 默认使用 Asia/Shanghai 时区
     *
     * @param date
     * @return
     */
    public LocalDateTime toLocalDateTime(Date date) {
        return toLocalDateTime(date, ZoneId.of("Asia/Shanghai"));
    }

    /**
     * java.util.Date 转 jdk8 LocalDateTime
     * 根据传入的时区
     *
     * @param date
     * @return
     */
    public LocalDateTime toLocalDateTime(Date date, ZoneId zoneId) {
        final Instant instant = date.toInstant();
        return LocalDateTime.ofInstant(instant, zoneId);
    }
}
