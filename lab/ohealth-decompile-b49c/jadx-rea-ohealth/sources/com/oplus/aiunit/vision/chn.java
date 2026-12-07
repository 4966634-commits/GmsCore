package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0010J5\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/chn;", "", "<init>", "()V", "", "durationMs", "stepMs", "", "c", "(JJ)I", "segmentCount", "segmentWidthPx", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(II)I", "viewportWidthPx", "b", "(I)I", "scrollPx", "d", "(IIIJJ)J", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class chn {

    @NotNull
    public static final chn a = new chn();

    public final int a(int segmentCount, int segmentWidthPx) {
        if (segmentCount <= 0 || segmentWidthPx <= 0) {
            return 0;
        }
        return segmentCount * segmentWidthPx;
    }

    public final int b(int viewportWidthPx) {
        return RangesKt.coerceAtLeast(viewportWidthPx / 2, 0);
    }

    public final int c(long durationMs, long stepMs) {
        if (durationMs <= 0 || stepMs <= 0) {
            return 0;
        }
        return RangesKt.coerceAtLeast((int) Math.ceil(durationMs / stepMs), 1);
    }

    public final long d(int scrollPx, int viewportWidthPx, int segmentWidthPx, long durationMs, long stepMs) {
        if (durationMs <= 0 || viewportWidthPx <= 0 || segmentWidthPx <= 0) {
            return 0L;
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(a(c(durationMs, stepMs), segmentWidthPx), 1);
        return RangesKt.coerceIn(MathKt.roundToInt((RangesKt.coerceIn((scrollPx + (viewportWidthPx / 2)) - b(viewportWidthPx), 0, iCoerceAtLeast) / iCoerceAtLeast) * durationMs), 0L, durationMs);
    }
}
