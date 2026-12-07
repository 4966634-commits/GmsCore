package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ3\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000b2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/kcn;", "", "<init>", "()V", "", "requestedWidth", "requestedHeight", "c", "(II)I", "videoWidth", "videoHeight", "Lkotlin/Pair;", "b", "(IIII)Lkotlin/Pair;", "side", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(III)Lkotlin/Pair;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class kcn {

    @NotNull
    public static final kcn a = new kcn();

    public final Pair<Integer, Integer> a(int side, int videoWidth, int videoHeight) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(videoWidth, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(videoHeight, 1);
        if (iCoerceAtLeast >= iCoerceAtLeast2) {
            return TuplesKt.to(Integer.valueOf(RangesKt.coerceAtLeast((int) ((side * iCoerceAtLeast) / iCoerceAtLeast2), 1)), Integer.valueOf(side));
        }
        return TuplesKt.to(Integer.valueOf(side), Integer.valueOf(RangesKt.coerceAtLeast((int) ((side * iCoerceAtLeast2) / iCoerceAtLeast), 1)));
    }

    @NotNull
    public final Pair<Integer, Integer> b(int requestedWidth, int requestedHeight, int videoWidth, int videoHeight) {
        boolean z = requestedWidth > 0;
        boolean z2 = requestedHeight > 0;
        if (!z && !z2) {
            return TuplesKt.to(Integer.valueOf(RangesKt.coerceAtLeast(videoWidth, 1)), Integer.valueOf(RangesKt.coerceAtLeast(videoHeight, 1)));
        }
        if (z && z2) {
            return a(c(requestedWidth, requestedHeight), videoWidth, videoHeight);
        }
        if (z) {
            return TuplesKt.to(Integer.valueOf(requestedWidth), Integer.valueOf(RangesKt.coerceAtLeast((int) ((requestedWidth * videoHeight) / RangesKt.coerceAtLeast(videoWidth, 1)), 1)));
        }
        return TuplesKt.to(Integer.valueOf(RangesKt.coerceAtLeast((int) ((requestedHeight * videoWidth) / RangesKt.coerceAtLeast(videoHeight, 1)), 1)), Integer.valueOf(requestedHeight));
    }

    public final int c(int requestedWidth, int requestedHeight) {
        return RangesKt.coerceAtLeast(Math.max(requestedWidth, requestedHeight), 1);
    }
}
