package com.heytap.health.core.widget.charts.listener;

import android.graphics.Matrix;
import android.view.MotionEvent;
import androidx.lifecycle.LifecycleOwner;
import com.github.mikephil.charting.charts.BarLineChartBase;
import com.github.mikephil.charting.data.BarLineScatterCandleBubbleData;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.interfaces.datasets.IBarLineScatterCandleBubbleDataSet;
import com.heytap.health.core.widget.charts.LineCandleCombinedChart;
import com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

/* loaded from: classes10.dex */
public class LineCandleCombinedChartTouchListener extends HealthBarChartTouchListener {
    private static String TAG = "LineCandleCombinedChartTouchListener";
    private HealthBarChartTouchListener.OnXChangeListener listener;

    public LineCandleCombinedChartTouchListener(LifecycleOwner lifecycleOwner, BarLineChartBase<? extends BarLineScatterCandleBubbleData<? extends IBarLineScatterCandleBubbleDataSet<? extends Entry>>> barLineChartBase, Matrix matrix, float f) {
        super(lifecycleOwner, barLineChartBase, matrix, f);
    }

    private float getStopXValue() {
        long epochMilli;
        long epochMilli2;
        T t = this.mChart;
        if (!(t instanceof LineCandleCombinedChart)) {
            return 0.0f;
        }
        LineCandleCombinedChart lineCandleCombinedChart = (LineCandleCombinedChart) t;
        long lowestVisibleX = (long) ((((BarLineChartBase) t).getLowestVisibleX() + lineCandleCombinedChart.getXStart() + (lineCandleCombinedChart.getBarWidth() / 2.0f)) * lineCandleCombinedChart.getXAxisTimeUnit().getUnit());
        if (this.scrollDirection == 1) {
            LocalDateTime localDateTimeAtStartOfDay = LocalDateTime.ofInstant(Instant.ofEpochMilli(lowestVisibleX), ZoneId.systemDefault()).toLocalDate().atStartOfDay();
            epochMilli = localDateTimeAtStartOfDay.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
            epochMilli2 = localDateTimeAtStartOfDay.plusDays(1L).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        } else {
            LocalDateTime localDateTimePlusDays = LocalDateTime.ofInstant(Instant.ofEpochMilli(lowestVisibleX), ZoneId.systemDefault()).toLocalDate().atStartOfDay().plusDays(1L);
            epochMilli = localDateTimePlusDays.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
            epochMilli2 = localDateTimePlusDays.plusDays(1L).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        }
        HealthBarChartTouchListener.OnXChangeListener onXChangeListener = this.listener;
        if (onXChangeListener != null) {
            onXChangeListener.onChange(epochMilli, epochMilli2);
        }
        float barWidth = lineCandleCombinedChart.getBarWidth();
        if (barWidth > 0.0f) {
            barWidth /= 2.0f;
        }
        return (float) ((lineCandleCombinedChart.getXAxisTimeUnit().timeStampToUnitDouble(epochMilli) - barWidth) - lineCandleCombinedChart.getXStart());
    }

    private boolean isTomorrowPoint(Highlight highlight) {
        int x = (int) highlight.getX();
        return Math.abs(x - ((int) ((BarLineChartBase) this.mChart).getHighestVisibleX())) < 20 && x % 1440 == 0;
    }

    @Override // com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener
    public void adjustStopPosition(long j) {
        super.adjustStopPosition(j);
    }

    @Override // com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener
    public void computeScroll() {
        super.computeScroll();
    }

    @Override // com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener
    public float getAdjustStopPosition() {
        return getStopXValue();
    }

    @Override // com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener
    public float getScrollPage() {
        return getStopXValue();
    }

    @Override // com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener, com.github.mikephil.charting.listener.ChartTouchListener
    public void performHighlight(Highlight highlight, MotionEvent motionEvent) {
        if (highlight == null || !isTomorrowPoint(highlight)) {
            super.performHighlight(highlight, motionEvent);
        }
    }

    public LineCandleCombinedChartTouchListener(LifecycleOwner lifecycleOwner, BarLineChartBase<? extends BarLineScatterCandleBubbleData<? extends IBarLineScatterCandleBubbleDataSet<? extends Entry>>> barLineChartBase, Matrix matrix, float f, boolean z, HealthBarChartTouchListener.OnXChangeListener onXChangeListener) {
        super(lifecycleOwner, barLineChartBase, matrix, f);
        this.forbidSlowSlide = z;
        this.listener = onXChangeListener;
    }
}
