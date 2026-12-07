package com.oplus.aiunit.vision;

import android.text.format.DateFormat;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0013\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0018\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/vv8;", "", "<init>", "()V", "", "millis", "", "pattern", "c", "(JLjava/lang/String;)Ljava/lang/String;", "", "b", "(J)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(J)J", "Ljava/time/ZoneId;", "Ljava/time/ZoneId;", "getDEFAULT_ZONE_ID", "()Ljava/time/ZoneId;", "DEFAULT_ZONE_ID", "Ljava/time/LocalDate;", "Ljava/time/LocalDate;", "getHEALTH_MIN_DATE", "()Ljava/time/LocalDate;", "HEALTH_MIN_DATE", "health_base_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class vv8 {

    @NotNull
    public static final vv8 a = new vv8();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final ZoneId DEFAULT_ZONE_ID;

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

    public final long a(long millis) {
        Instant instantOfEpochMilli = Instant.ofEpochMilli(millis);
        ZoneId zoneId = DEFAULT_ZONE_ID;
        return LocalDateTime.ofInstant(instantOfEpochMilli, zoneId).toLocalDate().plusMonths(1L).with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay().atZone(zoneId).toInstant().toEpochMilli() - 1;
    }

    public final boolean b(long millis) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(millis), DEFAULT_ZONE_ID).getDayOfMonth() == 1;
    }

    @NotNull
    public final String c(long millis, @NotNull String pattern) {
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        return DateFormat.format(DateFormat.getBestDateTimePattern(Locale.getDefault(), pattern), millis).toString();
    }
}
