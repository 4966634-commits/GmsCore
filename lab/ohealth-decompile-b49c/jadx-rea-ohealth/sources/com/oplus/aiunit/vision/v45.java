package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\u001bJ\u001d\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u0015J\u0015\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b \u0010\u001f¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/v45;", "", "<init>", "()V", "Ljava/time/LocalDate;", "date", "Ljava/time/ZoneId;", "zoneId", "", "j", "(Ljava/time/LocalDate;Ljava/time/ZoneId;)J", "time", "g", "(JLjava/time/ZoneId;)Ljava/time/LocalDate;", "Ljava/time/LocalDateTime;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(JLjava/time/ZoneId;)Ljava/time/LocalDateTime;", "startDate", "endDate", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/time/LocalDate;Ljava/time/LocalDate;)I", "", "k", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/LocalDate;)Z", "startTime", "d", "(J)J", "c", "b", "e", "(Ljava/time/LocalDate;)Ljava/time/LocalDate;", "f", "menstrual_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class v45 {

    @NotNull
    public static final v45 a = new v45();

    @JvmStatic
    @NotNull
    public static final LocalDate g(long time, @NotNull ZoneId zoneId) {
        Intrinsics.checkNotNullParameter(zoneId, "zoneId");
        LocalDate localDate = a.i(time, zoneId).toLocalDate();
        Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
        return localDate;
    }

    public static /* synthetic */ LocalDate h(long j, ZoneId zoneId, int i, Object obj) {
        if ((i & 2) != 0) {
            zoneId = y45.O();
            Intrinsics.checkNotNullExpressionValue(zoneId, "zeroZoneId(...)");
        }
        return g(j, zoneId);
    }

    @JvmStatic
    public static final long j(@NotNull LocalDate date, @NotNull ZoneId zoneId) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(zoneId, "zoneId");
        return RangesKt.coerceAtLeast(date.atStartOfDay().atZone(zoneId).toInstant().toEpochMilli(), 0L);
    }

    public final int a(@NotNull LocalDate startDate, @NotNull LocalDate endDate) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        return ((int) RangesKt.coerceAtLeast(endDate.toEpochDay() - startDate.toEpochDay(), 0L)) + 1;
    }

    public final int b(@NotNull LocalDate startDate, @NotNull LocalDate endDate) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        return (((endDate.getYear() - startDate.getYear()) * 12) + endDate.getMonthValue()) - startDate.getMonthValue();
    }

    public final long c(long startTime) {
        return h(startTime, null, 2, null).atTime(23, 59, 59).atZone(y45.O()).toInstant().toEpochMilli();
    }

    public final long d(long startTime) {
        return h(startTime, null, 2, null).atStartOfDay().atZone(y45.O()).toInstant().toEpochMilli();
    }

    @NotNull
    public final LocalDate e(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        LocalDate localDateWith = date.with(TemporalAdjusters.firstDayOfMonth());
        Intrinsics.checkNotNullExpressionValue(localDateWith, "with(...)");
        return localDateWith;
    }

    @NotNull
    public final LocalDate f(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        LocalDate localDateWith = date.with(TemporalAdjusters.lastDayOfMonth());
        Intrinsics.checkNotNullExpressionValue(localDateWith, "with(...)");
        return localDateWith;
    }

    @NotNull
    public final LocalDateTime i(long time, @NotNull ZoneId zoneId) {
        Intrinsics.checkNotNullParameter(zoneId, "zoneId");
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(time), zoneId);
        Intrinsics.checkNotNullExpressionValue(localDateTimeOfInstant, "ofInstant(...)");
        return localDateTimeOfInstant;
    }

    public final boolean k(@NotNull LocalDate startDate, @NotNull LocalDate endDate, @NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(date, "date");
        if (Intrinsics.areEqual(startDate, date) || Intrinsics.areEqual(endDate, date)) {
            return true;
        }
        return date.isAfter(startDate) && date.isBefore(endDate);
    }
}
