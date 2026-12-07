package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJG\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/ife;", "", "<init>", "()V", "", "density", "", "navigationBarBottomPx", "b", "(FI)I", "screenWidthPx", "screenHeightPx", "statusBarHeightPx", "dataWidthPx", "dataHeightPx", "Lcom/oplus/aiunit/vision/hfe;", "d", "(IIIFIII)Lcom/oplus/aiunit/vision/hfe;", "Lcom/oplus/aiunit/vision/lfe;", "position", "ranges", "c", "(Lcom/oplus/aiunit/vision/lfe;Lcom/oplus/aiunit/vision/hfe;)Lcom/oplus/aiunit/vision/lfe;", "layoutMinusScreenY", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/hfe;I)Lcom/oplus/aiunit/vision/hfe;", "delta", "screenH", "e", "(II)I", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ife {

    @NotNull
    public static final ife a = new ife();

    @NotNull
    public final PhoneFloatWindowDataClampRanges a(@NotNull PhoneFloatWindowDataClampRanges ranges, int layoutMinusScreenY) {
        Intrinsics.checkNotNullParameter(ranges, "ranges");
        if (layoutMinusScreenY == 0) {
            return ranges;
        }
        int minDataY = ranges.getMinDataY() + layoutMinusScreenY;
        return PhoneFloatWindowDataClampRanges.b(ranges, 0, 0, minDataY, RangesKt.coerceAtLeast(ranges.getMaxDataY() + layoutMinusScreenY, minDataY), 3, null);
    }

    public final int b(float density, int navigationBarBottomPx) {
        int i = (int) (density * 24.0f);
        return navigationBarBottomPx > 0 ? Math.min(navigationBarBottomPx, i) : i;
    }

    @NotNull
    public final PhoneFloatWindowPositionPx c(@NotNull PhoneFloatWindowPositionPx position, @NotNull PhoneFloatWindowDataClampRanges ranges) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(ranges, "ranges");
        return new PhoneFloatWindowPositionPx(RangesKt.coerceIn(position.getX(), ranges.getMinDataX(), ranges.getMaxDataX()), RangesKt.coerceIn(position.getY(), ranges.getMinDataY(), ranges.getMaxDataY()));
    }

    @NotNull
    public final PhoneFloatWindowDataClampRanges d(int screenWidthPx, int screenHeightPx, int statusBarHeightPx, float density, int dataWidthPx, int dataHeightPx, int navigationBarBottomPx) {
        int i = (int) (16 * density);
        int iB = b(density, navigationBarBottomPx);
        int iCoerceAtLeast = RangesKt.coerceAtLeast((screenWidthPx - dataWidthPx) - i, i);
        int iCoerceIn = RangesKt.coerceIn(statusBarHeightPx, 0, screenHeightPx);
        return new PhoneFloatWindowDataClampRanges(i, iCoerceAtLeast, iCoerceIn, RangesKt.coerceAtLeast((screenHeightPx - iB) - dataHeightPx, iCoerceIn));
    }

    public final int e(int delta, int screenH) {
        if (screenH > 0) {
            if (Math.abs(delta) > Math.max(screenH / 3, TypedValues.TransitionType.TYPE_DURATION)) {
                return 0;
            }
        }
        return delta;
    }
}
