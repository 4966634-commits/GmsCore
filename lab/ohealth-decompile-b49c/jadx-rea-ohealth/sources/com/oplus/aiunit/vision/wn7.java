package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjuster;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;

/* loaded from: classes2.dex */
public class wn7 {
    public static final ThreadLocal<SimpleDateFormat> i = new a();
    public int a;
    public int b;
    public int c;
    public int d;
    public long e = 0;
    public long g = 0;
    public volatile boolean h = false;
    public long f = System.currentTimeMillis();

    public class a extends ThreadLocal<SimpleDateFormat> {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy_MM_dd_HH", Locale.getDefault());
        }
    }

    public static String a(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            String strE = e(str);
            sb.append(strE);
            if (!strE.endsWith("_")) {
                sb.append("_");
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            sb.append(e(str2));
            sb.append("_");
        }
        if (!TextUtils.isEmpty(str3)) {
            sb.append(e(str3));
            sb.append("_");
        }
        return sb.toString();
    }

    public static String c(String str) {
        return "opluslog_" + str + "_" + UUID.randomUUID() + ".zip";
    }

    public static String e(String str) {
        return TextUtils.isEmpty(str) ? str : str.replace(".", "_").replace(":", "_");
    }

    public String b(String str, long j) throws IOException {
        String strU = ll0.u(ll0.b());
        String strJ = ll0.j(ll0.b());
        StringBuilder sb = new StringBuilder();
        sb.append(a(str, strU, strJ));
        SimpleDateFormat simpleDateFormat = i.get();
        synchronized (simpleDateFormat) {
            sb.append(simpleDateFormat.format(new Date(j)));
            sb.append(".dog3");
        }
        Charset charset = StandardCharsets.UTF_8;
        if (!charset.newEncoder().canEncode(sb.toString())) {
            sb = new StringBuilder(new String(sb.toString().getBytes(), charset));
        }
        if (!sb.toString().endsWith(".dog3")) {
            int iLastIndexOf = sb.toString().lastIndexOf(".");
            if (iLastIndexOf > 0) {
                sb = new StringBuilder(sb.substring(0, iLastIndexOf));
            }
            sb.append(".dog3");
        }
        File file = new File(sb.toString());
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                Log.e("FileStrategy", "" + e.toString());
            }
        }
        return sb.toString();
    }

    public final long d() {
        try {
            LocalDateTime localDateTimeNow = LocalDateTime.now(ZoneId.systemDefault());
            Duration durationBetween = Duration.between(localDateTimeNow, localDateTimeNow.getHour() < 23 ? localDateTimeNow.with((TemporalAdjuster) LocalTime.of(localDateTimeNow.getHour() + 1, 0, 0)) : localDateTimeNow.with((TemporalAdjuster) LocalTime.of(0, 0, 0)).plusDays(1L));
            return ((durationBetween.toMinutes() * 60) + (durationBetween.getSeconds() % 60)) * 1000;
        } catch (Exception e) {
            Log.e("FileStrategy", "nextHour: ", e);
            return 0L;
        }
    }

    public boolean f() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!this.h) {
            long j = this.g;
            if (jCurrentTimeMillis >= j && jCurrentTimeMillis - j < 60000) {
                return false;
            }
        }
        if (this.h) {
            this.h = false;
            this.g = jCurrentTimeMillis;
            return true;
        }
        long j2 = this.f;
        if (jCurrentTimeMillis > j2) {
            long j3 = this.e;
            if (j3 > 0 && jCurrentTimeMillis - j2 < j3) {
                return false;
            }
        }
        this.f = jCurrentTimeMillis;
        this.e = d();
        this.g = jCurrentTimeMillis;
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(jCurrentTimeMillis), ZoneId.systemDefault());
        int year = localDateTimeOfInstant.getYear();
        int monthValue = localDateTimeOfInstant.getMonthValue();
        int dayOfMonth = localDateTimeOfInstant.getDayOfMonth();
        int hour = localDateTimeOfInstant.getHour();
        if (this.a == year && this.b == monthValue && this.c == dayOfMonth && this.d == hour) {
            return false;
        }
        this.a = year;
        this.b = monthValue;
        this.c = dayOfMonth;
        this.d = hour;
        return true;
    }
}
