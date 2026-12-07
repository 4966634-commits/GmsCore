package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/t3e;", "", "<init>", "()V", "", "sourceWidth", "sourceHeight", "Lkotlin/Pair;", "b", "(II)Lkotlin/Pair;", "value", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)I", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class t3e {

    @NotNull
    public static final t3e a = new t3e();

    public final int a(int value) {
        return RangesKt.coerceAtLeast(value & (-2), 2);
    }

    @NotNull
    public final Pair<Integer, Integer> b(int sourceWidth, int sourceHeight) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(sourceWidth, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(sourceHeight, 1);
        int iMin = Math.min(iCoerceAtLeast, iCoerceAtLeast2);
        int iMax = Math.max(iCoerceAtLeast, iCoerceAtLeast2);
        if (iMin <= 720 && iMax <= 1280) {
            return TuplesKt.to(Integer.valueOf(a(iCoerceAtLeast)), Integer.valueOf(a(iCoerceAtLeast2)));
        }
        float fMin = Math.min(720.0f / iMin, 1280.0f / iMax);
        return TuplesKt.to(Integer.valueOf(a(RangesKt.coerceAtLeast(MathKt.roundToInt(iCoerceAtLeast * fMin), 2))), Integer.valueOf(a(RangesKt.coerceAtLeast(MathKt.roundToInt(iCoerceAtLeast2 * fMin), 2))));
    }
}
