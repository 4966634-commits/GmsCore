package com.coui.component.responsiveui.layoutgrid;

import androidx.camera.video.AudioStats;
import com.coui.component.responsiveui.unit.Dp;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J3\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000bJ(\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\r"}, d2 = {"Lcom/coui/component/responsiveui/layoutgrid/AccumulationCalculator;", "Lcom/coui/component/responsiveui/layoutgrid/IColumnsWidthCalculator;", "()V", "calculate", "", "Lcom/coui/component/responsiveui/unit/Dp;", "layoutGridWidth", "margin", "gutter", "columnCount", "", "(Lcom/coui/component/responsiveui/unit/Dp;Lcom/coui/component/responsiveui/unit/Dp;Lcom/coui/component/responsiveui/unit/Dp;I)[Lcom/coui/component/responsiveui/unit/Dp;", "", "coui-support-responsiveui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class AccumulationCalculator implements IColumnsWidthCalculator {
    @Override // com.coui.component.responsiveui.layoutgrid.IColumnsWidthCalculator
    @NotNull
    public Dp[] calculate(@NotNull Dp layoutGridWidth, @NotNull Dp margin, @NotNull Dp gutter, int columnCount) {
        Intrinsics.checkNotNullParameter(layoutGridWidth, "layoutGridWidth");
        Intrinsics.checkNotNullParameter(margin, "margin");
        Intrinsics.checkNotNullParameter(gutter, "gutter");
        Dp[] dpArr = new Dp[columnCount];
        int i = 0;
        for (int i2 = 0; i2 < columnCount; i2++) {
            dpArr[i2] = new Dp(0.0f);
        }
        float f = columnCount - 1;
        if ((gutter.getValue() * f) + (margin.getValue() * 2.0d) <= layoutGridWidth.getValue()) {
            double value = ((layoutGridWidth.getValue() - (margin.getValue() * 2.0d)) - (f * gutter.getValue())) / columnCount;
            int lastIndex = ArraysKt.getLastIndex(dpArr);
            if (lastIndex >= 0) {
                double d = AudioStats.AUDIO_AMPLITUDE_NONE;
                while (true) {
                    int i3 = i + 1;
                    int iRoundToInt = MathKt.roundToInt((i3 * value) - d);
                    dpArr[i] = new Dp(iRoundToInt);
                    d += iRoundToInt;
                    if (i == lastIndex) {
                        break;
                    }
                    i = i3;
                }
            }
        }
        return dpArr;
    }

    @Override // com.coui.component.responsiveui.layoutgrid.IColumnsWidthCalculator
    @NotNull
    public int[] calculate(int layoutGridWidth, int margin, int gutter, int columnCount) {
        int[] iArr = new int[columnCount];
        double d = (columnCount - 1) * gutter;
        double d2 = margin * 2.0d;
        double d3 = layoutGridWidth;
        if (d + d2 <= d3) {
            double d4 = ((d3 - d2) - d) / columnCount;
            int lastIndex = ArraysKt.getLastIndex(iArr);
            if (lastIndex >= 0) {
                double d5 = AudioStats.AUDIO_AMPLITUDE_NONE;
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    int iRoundToInt = MathKt.roundToInt((i2 * d4) - d5);
                    iArr[i] = iRoundToInt;
                    d5 += iRoundToInt;
                    if (i == lastIndex) {
                        break;
                    }
                    i = i2;
                }
            }
        }
        return iArr;
    }
}
