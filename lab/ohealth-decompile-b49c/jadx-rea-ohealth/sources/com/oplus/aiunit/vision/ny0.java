package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/ny0;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ny0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    public static final LocalDate b;
    public static final long c;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000e\u001a\u00020\u0004*\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0010\u001a\u00020\u0004*\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0013¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/ny0$a;", "", "<init>", "()V", "", "timestamp", "Ljava/time/LocalDate;", "e", "(J)Ljava/time/LocalDate;", "Ljava/time/LocalDateTime;", "f", "(J)Ljava/time/LocalDateTime;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/time/LocalDate;", "g", "(Ljava/time/LocalDate;)J", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/time/LocalDateTime;)J", "b", "()J", "DEFAULT_MIN_DATE", "Ljava/time/LocalDate;", "c", "DEFAULT_MIN_DATE_TIME", "J", "d", "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.ny0$a, reason: from kotlin metadata */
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

        public final long b() {
            return LocalDateTime.now().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        }

        @NotNull
        public final LocalDate c() {
            return ny0.b;
        }

        public final long d() {
            return ny0.c;
        }

        @NotNull
        public final LocalDate e(long timestamp) {
            LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault()).toLocalDate();
            Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
            return localDate;
        }

        @NotNull
        public final LocalDateTime f(long timestamp) {
            LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault());
            Intrinsics.checkNotNullExpressionValue(localDateTimeOfInstant, "ofInstant(...)");
            return localDateTimeOfInstant;
        }

        public final long g(@NotNull LocalDate localDate) {
            Intrinsics.checkNotNullParameter(localDate, "<this>");
            return localDate.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
        }

        public final long h(@NotNull LocalDateTime localDateTime) {
            Intrinsics.checkNotNullParameter(localDateTime, "<this>");
            return localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        }

        public Companion() {
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        LocalDate localDateOf = LocalDate.of(2019, 1, 1);
        Intrinsics.checkNotNullExpressionValue(localDateOf, "of(...)");
        b = localDateOf;
        c = companion.g(localDateOf);
    }
}
