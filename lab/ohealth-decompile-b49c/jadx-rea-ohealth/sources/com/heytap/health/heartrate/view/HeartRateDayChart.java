package com.heytap.health.heartrate.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.data.CombinedData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.heytap.health.core.widget.charts.LineCandleCombinedChart;
import com.heytap.health.core.widget.charts.animator.CustomChartAnimator;
import com.heytap.health.core.widget.charts.data.LineCandleCombinedData;
import com.heytap.health.core.widget.charts.listener.HealthBarLineChartClashTouchListener;
import com.heytap.health.core.widget.charts.utils.AnimatorUtil;
import com.oplus.aiunit.vision.f2b;

/* loaded from: classes10.dex */
public class HeartRateDayChart extends LineCandleCombinedChart {
    public HeartRateDayChart(Context context) {
        super(context);
    }

    @Override // com.heytap.health.core.widget.charts.ControllableOffsetCombinedChart
    public void animateWaveY() {
        if (!(getAnimator() instanceof CustomChartAnimator)) {
            animateY(AnimatorUtil.getDetailAnimateDur());
            return;
        }
        int visibleEntryCount = AnimatorUtil.getVisibleEntryCount(this, !this.lineMode ? 1 : 0, Float.valueOf(getLowestVisibleX()), Float.valueOf(getHighestVisibleX()), Boolean.TRUE);
        ((CustomChartAnimator) getAnimator()).animateWaveY(AnimatorUtil.getDetailAnimateDur(), visibleEntryCount);
        f2b.c("HeartRateDayChart", "animateWaveY visibleCount is " + visibleEntryCount + "   " + this);
    }

    public void c(int i, int i2) {
        int i3 = i - 40;
        int i4 = i3 / 10;
        if (i3 % 10 != 0) {
            i3 = (i4 + 1) * 10;
        }
        setYAxisRightValues(new float[]{Math.max(i3, 0), (r7 + r6) / 2, ((i2 / 10) + 4) * 10});
    }

    public void d(int i, Drawable drawable) {
        if (getData() instanceof LineCandleCombinedData) {
            LineCandleCombinedData lineCandleCombinedData = (LineCandleCombinedData) getData();
            LineDataSet lineDataSet = lineCandleCombinedData.getLineDataSet();
            lineDataSet.setColor(i);
            lineDataSet.setFillDrawable(drawable);
            setData((CombinedData) lineCandleCombinedData);
        }
    }

    @Override // com.heytap.health.core.widget.charts.LineCandleCombinedChart, com.heytap.health.core.widget.charts.ControllableOffsetCombinedChart, com.github.mikephil.charting.charts.CombinedChart, com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart
    public void init() {
        super.init();
        setOnTouchListener((ChartTouchListener) new HealthBarLineChartClashTouchListener(this, this.mViewPortHandler.getMatrixTouch(), 3.0f));
    }

    public void reset() {
        f2b.c("HeartRateDayChart", "reset  " + this);
        ChartAnimator chartAnimator = this.mAnimator;
        if (chartAnimator instanceof CustomChartAnimator) {
            ((CustomChartAnimator) chartAnimator).resetChartYAxisToZeroState();
        }
    }

    public HeartRateDayChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public HeartRateDayChart(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.heytap.health.core.widget.charts.ControllableOffsetCombinedChart
    public void animateWaveY(@Nullable Float f, @Nullable Float f2) {
        if (getAnimator() instanceof CustomChartAnimator) {
            ((CustomChartAnimator) getAnimator()).animateWaveY(AnimatorUtil.getDetailAnimateDur(), AnimatorUtil.getVisibleEntryCount(this, !this.lineMode ? 1 : 0, f, f2, Boolean.TRUE));
        } else {
            animateY(AnimatorUtil.getDetailAnimateDur());
        }
    }
}
