package com.oplus.aiunit.vision;

import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes8.dex */
public class h55 {
    public static final DateTimeFormatter a = DateTimeFormatter.ofPattern("yyyyMMdd");

    public static long a(int i) {
        if (i < 10000000 || i > 100000000) {
            return 0L;
        }
        return LocalDateTime.of(LocalDate.of(i / 10000, (i % 10000) / 100, i % 100), LocalTime.MIN).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    public static long b() {
        return LocalDateTime.of(LocalDate.now(), LocalTime.MIN).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    public static String c(LocalDateTime localDateTime, String str) {
        if (localDateTime == null) {
            localDateTime = LocalDateTime.now();
        }
        return DateTimeFormatter.ofPattern(str, Locale.ENGLISH).format(localDateTime);
    }

    public static String d(Date date, String str) {
        if (date == null) {
            return null;
        }
        return new SimpleDateFormat(str, Locale.ENGLISH).format(date);
    }

    public static long e(long j) {
        Instant instantOfEpochMilli = Instant.ofEpochMilli(j);
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        return LocalDateTime.of(LocalDateTime.ofInstant(instantOfEpochMilli, zoneIdSystemDefault).toLocalDate(), LocalTime.MIN).withHour(20).plusDays(1L).atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
    }

    public static long f(long j) {
        Instant instantOfEpochMilli = Instant.ofEpochMilli(j);
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        return LocalDateTime.of(LocalDateTime.ofInstant(instantOfEpochMilli, zoneIdSystemDefault).toLocalDate(), LocalTime.MIN).withHour(20).minusDays(1L).atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
    }

    public static String g(String str) {
        return c(LocalDateTime.now(), str);
    }

    public static long h(long j) {
        return j - (j % 60000);
    }

    public static int i(long j) {
        LocalDateTime localDateTimeJ = j(j);
        return (localDateTimeJ.getYear() * 10000) + (localDateTimeJ.getMonthValue() * 100) + localDateTimeJ.getDayOfMonth();
    }

    public static LocalDateTime j(long j) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(j), ZoneId.systemDefault());
    }

    public static int k(long j) {
        return x(LocalDateTime.ofInstant(Instant.ofEpochMilli(j), ZoneId.systemDefault()).format(a));
    }

    public static long l(long j) {
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        return LocalDateTime.of(LocalDateTime.ofInstant(Instant.ofEpochMilli(j), zoneIdSystemDefault).toLocalDate(), LocalTime.MAX).atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
    }

    public static int m(long j) {
        return x(ZonedDateTime.ofInstant(Instant.ofEpochMilli(j), ZoneId.systemDefault()).toLocalDate().plusDays(1L).format(a));
    }

    public static int n(long j) {
        return x(ZonedDateTime.ofInstant(Instant.ofEpochMilli(j), ZoneId.systemDefault()).toLocalDate().minusDays(1L).format(a));
    }

    public static long o(long j) {
        Instant instantOfEpochMilli = Instant.ofEpochMilli(j);
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        return LocalDateTime.of(LocalDateTime.ofInstant(instantOfEpochMilli, zoneIdSystemDefault).toLocalDate(), LocalTime.MIN).minusDays(1L).atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
    }

    public static long p(long j) {
        long jU = u(j);
        return j < jU ? jU - 1 : e(j) - 1;
    }

    public static long q(long j) {
        long jU = u(j);
        return j >= jU ? jU : f(j);
    }

    public static long r(long j) {
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        return LocalDateTime.of(LocalDateTime.ofInstant(Instant.ofEpochMilli(j), zoneIdSystemDefault).toLocalDate(), LocalTime.MIN).atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
    }

    public static String s(String str) {
        if (str != null && !str.isEmpty()) {
            return str;
        }
        return new SimpleDateFormat("Z").format(Calendar.getInstance().getTime());
    }

    public static String t(long j, String str) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(j), ZoneId.systemDefault()).format(DateTimeFormatter.ofPattern(str));
    }

    public static long u(long j) {
        Instant instantOfEpochMilli = Instant.ofEpochMilli(j);
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        return LocalDateTime.of(LocalDateTime.ofInstant(instantOfEpochMilli, zoneIdSystemDefault).toLocalDate(), LocalTime.MIN).withHour(20).atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
    }

    public static long v() {
        return (ZonedDateTime.now().getHour() * 60) + ZonedDateTime.now().getMinute() + 1;
    }

    public static String w(long j) {
        return new SimpleDateFormat("yyyyMMddHHmm", Locale.CHINA).format(new Date(j));
    }

    public static int x(String str) {
        try {
            return Integer.parseInt(str);
        } catch (Exception e) {
            km8.b("DateUtil", "parseString2Int e = " + e.getMessage());
            return -1;
        }
    }

    public static long y(long j) {
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        return LocalDateTime.parse(LocalDateTime.ofInstant(Instant.ofEpochSecond(j), zoneIdSystemDefault).format(DateTimeFormatter.ofPattern("yyyyMMdd HH:mm")), DateTimeFormatter.ofPattern("yyyyMMdd HH:mm")).atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
    }
}
