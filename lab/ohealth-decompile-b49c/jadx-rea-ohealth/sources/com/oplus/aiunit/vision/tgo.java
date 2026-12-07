package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.view.ViewCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/tgo;", "", "<init>", "()V", "", "argb", "", "currentSlotInside", "", "dim", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(IZF)I", "ringAlpha", "b", "d", "(IF)I", "c", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class tgo {

    @NotNull
    public static final tgo a = new tgo();

    public final int a(int argb, boolean currentSlotInside, float dim) {
        if (((argb >>> 24) & 255) == 0) {
            return 0;
        }
        return currentSlotInside ? argb : c(argb, dim);
    }

    public final int b(int argb, boolean currentSlotInside, float ringAlpha) {
        if (currentSlotInside) {
            return 0;
        }
        int i = (argb >>> 24) & 255;
        float fCoerceIn = RangesKt.coerceIn(ringAlpha, 0.0f, 1.0f);
        return i == 0 ? RangesKt.coerceIn(MathKt.roundToInt(fCoerceIn * 255.0f), 0, 255) << 24 : d(argb, fCoerceIn);
    }

    public final int c(int argb, float dim) {
        float fCoerceIn = RangesKt.coerceIn(dim, 0.0f, 1.0f);
        return RangesKt.coerceIn(MathKt.roundToInt((argb & 255) * fCoerceIn), 0, 255) | (((argb >>> 24) & 255) << 24) | (RangesKt.coerceIn(MathKt.roundToInt(((argb >>> 16) & 255) * fCoerceIn), 0, 255) << 16) | (RangesKt.coerceIn(MathKt.roundToInt(((argb >>> 8) & 255) * fCoerceIn), 0, 255) << 8);
    }

    public final int d(int argb, float dim) {
        return (c(argb, dim) & ViewCompat.MEASURED_SIZE_MASK) | ViewCompat.MEASURED_STATE_MASK;
    }
}
