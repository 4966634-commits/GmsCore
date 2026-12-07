package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/dei;", "", "<init>", "()V", "", "detailVisible", "", "detailStep", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZI)J", "", "b", "[J", "DETAIL_STEPS_MS", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class dei {

    @NotNull
    public static final dei a = new dei();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final long[] DETAIL_STEPS_MS = {1000, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, 5000, 10000, 20000};
    public static final int c = 8;

    public final long a(boolean detailVisible, int detailStep) {
        if (!detailVisible) {
            return 20000L;
        }
        long[] jArr = DETAIL_STEPS_MS;
        return jArr[RangesKt.coerceIn(detailStep, 0, ArraysKt.getLastIndex(jArr))];
    }
}
