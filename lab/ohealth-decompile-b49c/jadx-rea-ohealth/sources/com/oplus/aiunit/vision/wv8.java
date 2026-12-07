package com.oplus.aiunit.vision;

import android.text.format.DateFormat;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjuster;
import java.time.temporal.TemporalAdjusters;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0013J\u001d\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u000e¢\u0006\u0004\b\u0018\u0010\u0011J\u0015\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\nJ\u0015\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u0013J\u0015\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u0013J\u001d\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020 ¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u00020\u00062\u0006\u0010#\u001a\u00020&¢\u0006\u0004\b'\u0010(J\u001d\u0010+\u001a\u00020 2\u0006\u0010)\u001a\u00020&2\u0006\u0010*\u001a\u00020&¢\u0006\u0004\b+\u0010,J\u0015\u0010.\u001a\u00020&2\u0006\u0010-\u001a\u00020\u0006¢\u0006\u0004\b.\u0010/J\u0015\u00100\u001a\u00020&2\u0006\u0010-\u001a\u00020\u0006¢\u0006\u0004\b0\u0010/J\u0015\u00101\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u0006¢\u0006\u0004\b1\u0010\u0013J\u0015\u00102\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u0006¢\u0006\u0004\b2\u0010\u0013J\u0015\u00103\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u0006¢\u0006\u0004\b3\u0010\u0013J\u0015\u00104\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u0006¢\u0006\u0004\b4\u0010\u0013J\u001d\u00106\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u00105\u001a\u00020\u0006¢\u0006\u0004\b6\u0010\u001fJ\u001d\u00108\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u00107\u001a\u00020\u0006¢\u0006\u0004\b8\u0010\u001fR\"\u0010?\u001a\u0002098\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u0017\u0010C\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b;\u0010@\u001a\u0004\bA\u0010B¨\u0006D"}, d2 = {"Lcom/oplus/aiunit/vision/wv8;", "", "<init>", "()V", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "", "millis", "", "w", "(J)Z", "Ljava/time/DayOfWeek;", "g", "(J)Ljava/time/DayOfWeek;", "", "datePattern", "q", "(JLjava/lang/String;)Ljava/lang/String;", "o", "(J)J", "n", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "pattern", "x", "v", CmcdData.STREAM_TYPE_LIVE, "k", "startMillis", "endMillis", CmcdData.OBJECT_TYPE_MANIFEST, "(JJ)J", "", "d", "(J)I", "date", "f", "(I)J", "Ljava/time/LocalDate;", TtmlNode.TAG_P, "(Ljava/time/LocalDate;)J", "startDate", "endDate", "e", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)I", "timestamp", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(J)Ljava/time/LocalDate;", "j", CmcdData.STREAMING_FORMAT_SS, "r", "u", "t", "minusDays", "y", "minusMonths", "z", "Ljava/time/ZoneId;", "Ljava/time/ZoneId;", "c", "()Ljava/time/ZoneId;", "setDEFAULT_ZONE_ID", "(Ljava/time/ZoneId;)V", "DEFAULT_ZONE_ID", "Ljava/time/LocalDate;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/time/LocalDate;", "HEALTH_MIN_DATE", "health_base_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class wv8 {

    @NotNull
    public static final wv8 a = new wv8();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static ZoneId DEFAULT_ZONE_ID;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final LocalDate HEALTH_MIN_DATE;
    public static final int d;

    static {
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        Intrinsics.checkNotNullExpressionValue(zoneIdSystemDefault, "systemDefault(...)");
        DEFAULT_ZONE_ID = zoneIdSystemDefault;
        LocalDate localDateOf = LocalDate.of(2019, 1, 1);
        Intrinsics.checkNotNullExpressionValue(localDateOf, "of(...)");
        HEALTH_MIN_DATE = localDateOf;
        d = 8;
    }

    public final void A() {
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        Intrinsics.checkNotNullExpressionValue(zoneIdSystemDefault, "systemDefault(...)");
        DEFAULT_ZONE_ID = zoneIdSystemDefault;
    }

    public final long a(long millis) {
        return LocalDateTime.of(LocalDateTime.ofInstant(Instant.ofEpochMilli(millis), ZoneId.systemDefault()).toLocalDate(), LocalTime.MAX).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    public final long b(long millis) {
        return LocalDateTime.of(LocalDateTime.ofInstant(Instant.ofEpochMilli(millis), ZoneId.systemDefault()).toLocalDate(), LocalTime.MIN).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    @NotNull
    public final ZoneId c() {
        return DEFAULT_ZONE_ID;
    }

    public final int d(long millis) {
        try {
            String str = LocalDateTime.ofInstant(Instant.ofEpochMilli(millis), ZoneId.systemDefault()).format(DateTimeFormatter.ofPattern("yyyyMMdd"));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return Integer.parseInt(str);
        } catch (Exception e) {
            f2b.o("HealthDateUtils", "parseString2Int e:" + e.getMessage());
            return -1;
        }
    }

    public final int e(@NotNull LocalDate startDate, @NotNull LocalDate endDate) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        return (((endDate.getYear() - startDate.getYear()) * 12) + endDate.getMonthValue()) - startDate.getMonthValue();
    }

    public final long f(int date) {
        if (date < 10000000 || date > 100000000) {
            return 0L;
        }
        return LocalDateTime.of(LocalDate.of(date / 10000, (date % 10000) / 100, date % 100), LocalTime.MIN).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    @NotNull
    public final DayOfWeek g(long millis) {
        DayOfWeek dayOfWeek = LocalDateTime.ofInstant(Instant.ofEpochMilli(millis), ZoneId.systemDefault()).toLocalDate().getDayOfWeek();
        Intrinsics.checkNotNullExpressionValue(dayOfWeek, "getDayOfWeek(...)");
        return dayOfWeek;
    }

    @NotNull
    public final LocalDate h() {
        return HEALTH_MIN_DATE;
    }

    @NotNull
    public final LocalDate i(long timestamp) {
        LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault()).toLocalDate();
        Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
        return localDate;
    }

    @NotNull
    public final LocalDate j(long timestamp) {
        LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), DEFAULT_ZONE_ID).toLocalDate();
        Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
        return localDate;
    }

    public final long k(long millis) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(millis), ZoneId.systemDefault()).toLocalDate().plusMonths(1L).with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1;
    }

    public final long l(long millis) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(millis), ZoneId.systemDefault()).toLocalDate().with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    public final long m(long startMillis, long endMillis) {
        return Math.abs(LocalDateTime.ofInstant(Instant.ofEpochMilli(startMillis), ZoneId.systemDefault()).toLocalDate().toEpochDay() - LocalDateTime.ofInstant(Instant.ofEpochMilli(endMillis), ZoneId.systemDefault()).toLocalDate().toEpochDay());
    }

    public final long n(long millis) {
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(millis), ZoneId.systemDefault());
        return (localDateTimeOfInstant.getHour() >= 20 ? LocalDateTime.of(localDateTimeOfInstant.toLocalDate(), LocalTime.MIN).plusDays(1L).withHour(20).withMinute(0).withSecond(0).withNano(0) : LocalDateTime.of(localDateTimeOfInstant.toLocalDate(), LocalTime.MIN).withHour(20).withMinute(0).withSecond(0).withNano(0)).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    public final long o(long millis) {
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(millis), ZoneId.systemDefault());
        return (localDateTimeOfInstant.getHour() >= 20 ? LocalDateTime.of(localDateTimeOfInstant.toLocalDate(), LocalTime.MIN).withHour(20).withMinute(0).withSecond(0).withNano(0) : LocalDateTime.of(localDateTimeOfInstant.toLocalDate().minusDays(1L), LocalTime.MIN).withHour(20).withMinute(0).withSecond(0).withNano(0)).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    public final long p(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return date.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    @NotNull
    public final String q(long millis, @NotNull String datePattern) {
        Intrinsics.checkNotNullParameter(datePattern, "datePattern");
        String str = LocalDateTime.ofInstant(Instant.ofEpochMilli(millis), ZoneId.systemDefault()).format(DateTimeFormatter.ofPattern(datePattern));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final long r(long timestamp) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault()).toLocalDate().plusWeeks(1L).with((TemporalAdjuster) DayOfWeek.MONDAY).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1;
    }

    public final long s(long timestamp) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault()).toLocalDate().with((TemporalAdjuster) DayOfWeek.MONDAY).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    public final long t(long timestamp) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault()).toLocalDate().plusYears(1L).with(TemporalAdjusters.firstDayOfYear()).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1;
    }

    public final long u(long timestamp) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault()).toLocalDate().with(TemporalAdjusters.firstDayOfYear()).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    public final boolean v(long millis) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(millis), ZoneId.systemDefault()).getDayOfMonth() == 1;
    }

    public final boolean w(long millis) {
        DayOfWeek dayOfWeekG = g(millis);
        return dayOfWeekG == DayOfWeek.SATURDAY || dayOfWeekG == DayOfWeek.SUNDAY;
    }

    @NotNull
    public final String x(long millis, @NotNull String pattern) {
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        return DateFormat.format(DateFormat.getBestDateTimePattern(Locale.getDefault(), pattern), millis).toString();
    }

    public final long y(long millis, long minusDays) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(millis), ZoneId.systemDefault()).minusDays(minusDays).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    public final long z(long millis, long minusMonths) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(millis), ZoneId.systemDefault()).minusMonths(minusMonths).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }
}
