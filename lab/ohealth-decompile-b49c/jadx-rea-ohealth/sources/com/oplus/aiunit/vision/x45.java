package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0000*\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\u0007\u001a\u00020\u0006*\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0011\u0010\t\u001a\u00020\u0001*\u00020\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Ljava/time/LocalDate;", "", "b", "(Ljava/time/LocalDate;)J", "c", "(J)Ljava/time/LocalDate;", "Ljava/time/LocalDateTime;", "d", "(J)Ljava/time/LocalDateTime;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(J)J", "cervical_vertebra_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class x45 {
    public static final long a(long j) {
        return b(t45.INSTANCE.c(j));
    }

    public static final long b(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<this>");
        return localDate.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    @NotNull
    public static final LocalDate c(long j) {
        return t45.INSTANCE.c(j);
    }

    @NotNull
    public static final LocalDateTime d(long j) {
        return t45.INSTANCE.d(j);
    }
}
