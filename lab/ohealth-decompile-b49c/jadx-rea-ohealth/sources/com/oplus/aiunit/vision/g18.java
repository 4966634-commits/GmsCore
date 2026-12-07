package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ%\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJA\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00142\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016J9\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00142\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/g18;", "", "<init>", "()V", "", "value", "min", "max", "", "c", "(III)F", "ratio", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(FII)I", "dataX", "dataY", "Lcom/oplus/aiunit/vision/rz7;", "current", "desktop", "dataOffsetY", "Lkotlin/Pair;", "d", "(IILcom/oplus/aiunit/vision/rz7;Lcom/oplus/aiunit/vision/rz7;I)Lkotlin/Pair;", "ratioX", "ratioY", "b", "(FFLcom/oplus/aiunit/vision/rz7;I)Lkotlin/Pair;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class g18 {

    @NotNull
    public static final g18 a = new g18();

    public final int a(float ratio, int min, int max) {
        return (int) (min + (RangesKt.coerceIn(ratio, 0.0f, 1.0f) * RangesKt.coerceAtLeast(max - min, 0)));
    }

    @NotNull
    public final Pair<Integer, Integer> b(float ratioX, float ratioY, @NotNull FloatWindowDragClampRanges current, int dataOffsetY) {
        Intrinsics.checkNotNullParameter(current, "current");
        IntRange intRangeA = current.a(dataOffsetY);
        return TuplesKt.to(Integer.valueOf(a(ratioX, current.getMinDataX(), current.getMaxDataX())), Integer.valueOf(a(ratioY, intRangeA.getFirst(), intRangeA.getLast())));
    }

    public final float c(int value, int min, int max) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(max - min, 0);
        if (iCoerceAtLeast == 0) {
            return 0.0f;
        }
        return RangesKt.coerceIn((value - min) / iCoerceAtLeast, 0.0f, 1.0f);
    }

    @NotNull
    public final Pair<Float, Float> d(int dataX, int dataY, @NotNull FloatWindowDragClampRanges current, @NotNull FloatWindowDragClampRanges desktop, int dataOffsetY) {
        Intrinsics.checkNotNullParameter(current, "current");
        Intrinsics.checkNotNullParameter(desktop, "desktop");
        IntRange intRangeA = current.a(dataOffsetY);
        return TuplesKt.to(Float.valueOf(c(dataX, current.getMinDataX(), current.getMaxDataX())), Float.valueOf(c(dataY, intRangeA.getFirst(), intRangeA.getLast())));
    }
}
