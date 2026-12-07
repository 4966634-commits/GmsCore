package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0001\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/gm8;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class gm8 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    public static final LocalDate b;
    public static final long c;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000e\u001a\u00020\u0004*\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0011J\u0015\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u000bR\u0017\u0010\u0018\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\rR\u0017\u0010\u001b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/vision/gm8$a;", "", "<init>", "()V", "", "timestamp", "Ljava/time/LocalDate;", "g", "(J)Ljava/time/LocalDate;", "Ljava/time/LocalDateTime;", CmcdData.STREAMING_FORMAT_HLS, "(J)Ljava/time/LocalDateTime;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/time/LocalDate;", "k", "(Ljava/time/LocalDate;)J", "b", "(J)J", "c", "d", "localDateTime", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/time/LocalDateTime;)J", "j", "DEFAULT_MIN_DATE", "Ljava/time/LocalDate;", "e", "DEFAULT_MIN_DATE_TIME", "J", "f", "()J", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.gm8$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final LocalDate a() {
            LocalDate localDate = LocalDateTime.now().toLocalDate();
            Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
            return localDate;
        }

        public final long b(long timestamp) {
            LocalDateTime localDateTimeWith = j(timestamp).with(TemporalAdjusters.firstDayOfMonth());
            Intrinsics.checkNotNullExpressionValue(localDateTimeWith, "with(...)");
            return i(localDateTimeWith);
        }

        public final long c(long timestamp) {
            LocalDateTime localDateTimeWith = j(timestamp).with(TemporalAdjusters.firstDayOfNextYear());
            Intrinsics.checkNotNullExpressionValue(localDateTimeWith, "with(...)");
            return i(localDateTimeWith) - 1000;
        }

        public final long d(long timestamp) {
            LocalDateTime localDateTimeWith = j(timestamp).with(TemporalAdjusters.firstDayOfYear());
            Intrinsics.checkNotNullExpressionValue(localDateTimeWith, "with(...)");
            return i(localDateTimeWith);
        }

        @NotNull
        public final LocalDate e() {
            return gm8.b;
        }

        public final long f() {
            return gm8.c;
        }

        @NotNull
        public final LocalDate g(long timestamp) {
            LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault()).toLocalDate();
            Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
            return localDate;
        }

        @NotNull
        public final LocalDateTime h(long timestamp) {
            LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault());
            Intrinsics.checkNotNullExpressionValue(localDateTimeOfInstant, "ofInstant(...)");
            return localDateTimeOfInstant;
        }

        public final long i(@NotNull LocalDateTime localDateTime) {
            Intrinsics.checkNotNullParameter(localDateTime, "localDateTime");
            return localDateTime.toLocalDate().atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
        }

        @NotNull
        public final LocalDateTime j(long timestamp) {
            LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault());
            Intrinsics.checkNotNullExpressionValue(localDateTimeOfInstant, "ofInstant(...)");
            return localDateTimeOfInstant;
        }

        public final long k(@NotNull LocalDate localDate) {
            Intrinsics.checkNotNullParameter(localDate, "<this>");
            return localDate.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
        }

        public Companion() {
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        LocalDate localDateOf = LocalDate.of(2023, 1, 1);
        Intrinsics.checkNotNullExpressionValue(localDateOf, "of(...)");
        b = localDateOf;
        c = companion.k(localDateOf);
    }
}
