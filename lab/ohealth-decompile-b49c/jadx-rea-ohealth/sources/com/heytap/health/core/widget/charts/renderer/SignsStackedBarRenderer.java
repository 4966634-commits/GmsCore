package com.heytap.health.core.widget.charts.renderer;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.buffer.BarBuffer;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.interfaces.dataprovider.BarDataProvider;
import com.github.mikephil.charting.interfaces.datasets.IBarDataSet;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.health.core.widget.charts.renderer.BaseBarChartRenderer;
import com.heytap.health.core.widget.charts.utils.AnimatorUtil;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 !2\u00020\u0001:\u0001!B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0014J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J \u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0019H\u0014J(\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0019H\u0014J\u0010\u0010 \u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/heytap/health/core/widget/charts/renderer/SignsStackedBarRenderer;", "Lcom/heytap/health/core/widget/charts/renderer/BaseBarChartRenderer;", "chart", "Lcom/github/mikephil/charting/interfaces/dataprovider/BarDataProvider;", "animator", "Lcom/github/mikephil/charting/animation/ChartAnimator;", "viewPortHandler", "Lcom/github/mikephil/charting/utils/ViewPortHandler;", "<init>", "(Lcom/github/mikephil/charting/interfaces/dataprovider/BarDataProvider;Lcom/github/mikephil/charting/animation/ChartAnimator;Lcom/github/mikephil/charting/utils/ViewPortHandler;)V", "yValsLength", "", "path", "Landroid/graphics/Path;", "drawBar", "", "c", "Landroid/graphics/Canvas;", "dataSet", "Lcom/github/mikephil/charting/interfaces/datasets/IBarDataSet;", "buffer", "Lcom/github/mikephil/charting/buffer/BarBuffer;", "isStackBarLast", "", "stackBarIndex", "", "setBarPaintColor", "j", "putDataInBuffer", "trans", "Lcom/github/mikephil/charting/utils/Transformer;", "index", "calYValsLength", "Companion", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class SignsStackedBarRenderer extends BaseBarChartRenderer {

    @NotNull
    private static final String TAG = "SignsStackedBarRenderer";

    @NotNull
    private final Path path;

    @NotNull
    private int[] yValsLength;

    public SignsStackedBarRenderer(@Nullable BarDataProvider barDataProvider, @Nullable ChartAnimator chartAnimator, @Nullable ViewPortHandler viewPortHandler) {
        super(barDataProvider, chartAnimator, viewPortHandler);
        this.yValsLength = new int[0];
        this.path = new Path();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void calYValsLength(IBarDataSet dataSet) {
        this.yValsLength = new int[dataSet.getEntryCount()];
        int entryCount = dataSet.getEntryCount();
        int i = 0;
        while (i < entryCount) {
            float[] yVals = ((BarEntry) dataSet.getEntryForIndex(i)).getYVals();
            int length = yVals != null ? yVals.length : 1;
            int[] iArr = this.yValsLength;
            iArr[i] = (i == 0 ? 0 : iArr[i - 1]) + length;
            i++;
        }
    }

    private final boolean isStackBarLast(int stackBarIndex) {
        return ArraysKt.contains(this.yValsLength, stackBarIndex + 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x013d  */
    @Override // com.heytap.health.core.widget.charts.renderer.BaseBarChartRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void drawBar(@NotNull Canvas c, @NotNull IBarDataSet dataSet, @NotNull BarBuffer buffer) {
        char c2;
        char c3;
        char c4 = 2;
        char c5 = 3;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(dataSet, "dataSet");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        int i = this.mXBounds.min;
        int i2 = i == 0 ? 0 : this.yValsLength[RangesKt.coerceAtLeast(i - 1, 0)] + 1;
        int[] iArr = this.yValsLength;
        int i3 = i2 * 4;
        int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(i3, iArr[RangesKt.coerceAtMost(this.mXBounds.max, iArr.length - 1)] * 4, 4);
        if (i3 <= progressionLastElement) {
            while (true) {
                float[] fArr = buffer.buffer;
                if (i3 <= fArr.length - 4) {
                    int i4 = i3 + 2;
                    if (this.mViewPortHandler.isInBoundsRight(fArr[i4]) && this.mViewPortHandler.isInBoundsLeft(buffer.buffer[i3])) {
                        setBarPaintColor(dataSet, buffer, i3);
                        if (this.barStyle == BaseBarChartRenderer.BarStyle.ROUND && getRadius() != 0.0f && isStackBarLast(i3 / 4)) {
                            this.path.reset();
                            AnimatorUtil.Companion companion = AnimatorUtil.INSTANCE;
                            float phaseY = this.mAnimator.getPhaseY();
                            float[] fArr2 = buffer.buffer;
                            float f = fArr2[i3];
                            int i5 = i3 + 3;
                            c2 = c4;
                            float fCoerceAtMost = RangesKt.coerceAtMost(fArr2[i5] - getMinHeight(), buffer.buffer[i3 + 1]);
                            float[] fArr3 = buffer.buffer;
                            RectF animatedRectFByPhaseY = companion.getAnimatedRectFByPhaseY(phaseY, f, fCoerceAtMost, fArr3[i4], fArr3[i5]);
                            Path path = this.path;
                            float radius = getRadius();
                            float radius2 = getRadius();
                            float radius3 = getRadius();
                            float radius4 = getRadius();
                            c3 = c5;
                            float[] fArr4 = new float[8];
                            fArr4[0] = radius;
                            fArr4[1] = radius2;
                            fArr4[c2] = radius3;
                            fArr4[c3] = radius4;
                            fArr4[4] = 0.0f;
                            fArr4[5] = 0.0f;
                            fArr4[6] = 0.0f;
                            fArr4[7] = 0.0f;
                            path.addRoundRect(animatedRectFByPhaseY, fArr4, Path.Direction.CW);
                            c.drawPath(this.path, this.mRenderPaint);
                        } else {
                            c2 = c4;
                            c3 = c5;
                            AnimatorUtil.Companion companion2 = AnimatorUtil.INSTANCE;
                            float phaseY2 = this.mAnimator.getPhaseY();
                            float[] fArr5 = buffer.buffer;
                            float f2 = fArr5[i3];
                            int i6 = i3 + 3;
                            float fCoerceAtMost2 = RangesKt.coerceAtMost(fArr5[i6] - getMinHeight(), buffer.buffer[i3 + 1]);
                            float[] fArr6 = buffer.buffer;
                            RectF animatedRectFByPhaseY2 = companion2.getAnimatedRectFByPhaseY(phaseY2, f2, fCoerceAtMost2, fArr6[i4], fArr6[i6]);
                            f2b.o(TAG, "rect:" + animatedRectFByPhaseY2 + ",paintcolor:" + this.mRenderPaint.getColor());
                            c.drawRect(animatedRectFByPhaseY2, this.mRenderPaint);
                        }
                    } else {
                        c2 = c4;
                        c3 = c5;
                    }
                    if (i3 == progressionLastElement) {
                        break;
                    }
                    i3 += 4;
                    c5 = c3;
                    c4 = c2;
                }
            }
        }
        f2b.o(TAG, "=== drawEnd ====");
    }

    @Override // com.heytap.health.core.widget.charts.renderer.BaseBarChartRenderer
    public void putDataInBuffer(@NotNull IBarDataSet dataSet, @NotNull BarBuffer buffer, @NotNull Transformer trans, int index) {
        Intrinsics.checkNotNullParameter(dataSet, "dataSet");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        Intrinsics.checkNotNullParameter(trans, "trans");
        calYValsLength(dataSet);
        super.putDataInBuffer(dataSet, buffer, trans, index);
    }

    @Override // com.heytap.health.core.widget.charts.renderer.BaseBarChartRenderer
    public void setBarPaintColor(@NotNull IBarDataSet dataSet, @NotNull BarBuffer buffer, int j) {
        Intrinsics.checkNotNullParameter(dataSet, "dataSet");
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        if (dataSet.getColors().size() >= 1) {
            this.mRenderPaint.setColor(dataSet.getColor(j / 4));
        } else {
            this.mRenderPaint.setColor(dataSet.getColor());
        }
    }
}
