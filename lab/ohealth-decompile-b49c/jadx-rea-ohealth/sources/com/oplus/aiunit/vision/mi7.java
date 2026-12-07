package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/mi7;", "", "<init>", "()V", "", "data", "dataLow", "dataHigh", "", "wasOptimal", "hysteresis", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(FFFLjava/lang/Boolean;F)Z", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class mi7 {

    @NotNull
    public static final mi7 a = new mi7();

    public static /* synthetic */ boolean b(mi7 mi7Var, float f, float f2, float f3, Boolean bool, float f4, int i, Object obj) {
        if ((i & 16) != 0) {
            f4 = 2.0f;
        }
        return mi7Var.a(f, f2, f3, bool, f4);
    }

    public final boolean a(float data, float dataLow, float dataHigh, @Nullable Boolean wasOptimal, float hysteresis) {
        float fMin = Math.min(dataLow, dataHigh);
        float fMax = Math.max(dataLow, dataHigh);
        float fCoerceAtLeast = RangesKt.coerceAtLeast(hysteresis, 0.0f);
        if (Intrinsics.areEqual(wasOptimal, Boolean.TRUE)) {
            return data >= fMin - fCoerceAtLeast && data <= fMax + fCoerceAtLeast;
        }
        if (Intrinsics.areEqual(wasOptimal, Boolean.FALSE)) {
            return fMin <= data && data <= fMax;
        }
        if (wasOptimal == null) {
            return fMin <= data && data <= fMax;
        }
        throw new NoWhenBranchMatchedException();
    }
}
