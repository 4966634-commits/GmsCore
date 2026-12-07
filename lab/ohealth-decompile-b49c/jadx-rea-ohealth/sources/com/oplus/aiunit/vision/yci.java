package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/yci;", "", "<init>", "()V", "", "startedAt", "now", "", "b", "(Ljava/lang/Long;J)I", "progress", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class yci {

    @NotNull
    public static final yci a = new yci();

    public static /* synthetic */ int c(yci yciVar, Long l, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = System.currentTimeMillis();
        }
        return yciVar.b(l, j);
    }

    public final boolean a(int progress) {
        return progress >= 75;
    }

    public final int b(@Nullable Long startedAt, long now) {
        if (startedAt == null || startedAt.longValue() <= 0) {
            return 0;
        }
        return RangesKt.coerceIn((int) ((RangesKt.coerceAtLeast(now - startedAt.longValue(), 0L) * 75) / 120000), 0, 75);
    }
}
