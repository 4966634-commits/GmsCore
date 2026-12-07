package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\n\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ%\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/n08;", "", "<init>", "()V", "", "zoneCount", "activeIndex", "", "inZoneFraction", "c", "(IIF)F", "frac", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(FII)F", "progress", "b", "(FI)I", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class n08 {

    @NotNull
    public static final n08 a = new n08();

    public final float a(float frac, int activeIndex, int zoneCount) {
        float fCoerceIn = RangesKt.coerceIn(frac, 0.0f, 1.0f);
        if (zoneCount <= 0) {
            return 0.0f;
        }
        if (activeIndex < zoneCount - 1 && fCoerceIn >= 1.0f) {
            return 0.999f;
        }
        return fCoerceIn;
    }

    public final int b(float progress, int zoneCount) {
        if (zoneCount <= 0) {
            return 0;
        }
        return RangesKt.coerceIn((int) (RangesKt.coerceIn(progress, 0.0f, 0.9999f) * zoneCount), 0, zoneCount - 1);
    }

    public final float c(int zoneCount, int activeIndex, float inZoneFraction) {
        if (zoneCount <= 0) {
            return 0.0f;
        }
        int iCoerceIn = RangesKt.coerceIn(activeIndex, 0, zoneCount - 1);
        return RangesKt.coerceIn((iCoerceIn + a(inZoneFraction, iCoerceIn, zoneCount)) / zoneCount, 0.0f, 1.0f);
    }
}
