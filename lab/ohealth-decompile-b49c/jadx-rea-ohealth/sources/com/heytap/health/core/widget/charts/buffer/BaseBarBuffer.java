package com.heytap.health.core.widget.charts.buffer;

import com.github.mikephil.charting.buffer.BarBuffer;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.interfaces.datasets.IBarDataSet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/core/widget/charts/buffer/BaseBarBuffer;", "Lcom/github/mikephil/charting/buffer/BarBuffer;", "chartMin", "", "size", "", "dataSetCount", "containsStacks", "", "<init>", "(FIIZ)V", "feed", "", "data", "Lcom/github/mikephil/charting/interfaces/datasets/IBarDataSet;", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class BaseBarBuffer extends BarBuffer {
    private final float chartMin;

    public BaseBarBuffer(float f, int i, int i2, boolean z) {
        super(i, i2, z);
        this.chartMin = f;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.github.mikephil.charting.buffer.BarBuffer, com.github.mikephil.charting.buffer.AbstractBuffer
    public void feed(@NotNull IBarDataSet data) {
        float f;
        float fAbs;
        float fAbs2;
        float f2;
        Intrinsics.checkNotNullParameter(data, "data");
        float entryCount = data.getEntryCount() * this.phaseX;
        float f3 = this.mBarWidth / 2.0f;
        for (int i = 0; i < entryCount; i++) {
            BarEntry barEntry = (BarEntry) data.getEntryForIndex(i);
            if (barEntry != null) {
                float x = barEntry.getX();
                float y = barEntry.getY();
                float[] yVals = barEntry.getYVals();
                float f4 = 0.0f;
                if (!this.mContainsStacks || yVals == null) {
                    float f5 = x - f3;
                    float f6 = x + f3;
                    if (this.mInverted) {
                        float f7 = this.chartMin;
                        f = y >= f7 ? y : f7;
                        if (y > f7) {
                            y = f7;
                        }
                    } else {
                        float f8 = this.chartMin;
                        float f9 = y >= f8 ? y : f8;
                        if (y > f8) {
                            y = f8;
                        }
                        float f10 = f9;
                        f = y;
                        y = f10;
                    }
                    if (y > 0.0f) {
                        y *= this.phaseY;
                    } else {
                        f *= this.phaseY;
                    }
                    addBar(f5, y, f6, f);
                } else {
                    float f11 = -barEntry.getNegativeSum();
                    int length = yVals.length;
                    float f12 = 0.0f;
                    int i2 = 0;
                    while (i2 < length) {
                        float f13 = yVals[i2];
                        if (f13 == f4 && (f12 == f4 || f11 == f4)) {
                            fAbs = f13;
                            fAbs2 = f11;
                            f11 = fAbs;
                        } else if (f13 >= f4) {
                            fAbs = f13 + f12;
                            fAbs2 = f11;
                            f11 = f12;
                            f12 = fAbs;
                        } else {
                            fAbs = Math.abs(f13) + f11;
                            fAbs2 = Math.abs(f13) + f11;
                        }
                        float f14 = x - f3;
                        float f15 = x + f3;
                        float f16 = f4;
                        if (this.mInverted) {
                            f2 = f11 >= fAbs ? f11 : fAbs;
                            if (f11 > fAbs) {
                                f11 = fAbs;
                            }
                        } else {
                            float f17 = f11 >= fAbs ? f11 : fAbs;
                            if (f11 > fAbs) {
                                f11 = fAbs;
                            }
                            float f18 = f17;
                            f2 = f11;
                            f11 = f18;
                        }
                        float f19 = this.phaseY;
                        addBar(f14, f11 * f19, f15, f2 * f19);
                        i2++;
                        f11 = fAbs2;
                        f4 = f16;
                    }
                }
            }
        }
        reset();
    }
}
