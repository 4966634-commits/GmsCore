package com.heytap.health.core.widget.charts.listener;

import android.graphics.Matrix;
import android.view.MotionEvent;
import androidx.lifecycle.LifecycleOwner;
import com.github.mikephil.charting.charts.BarLineChartBase;
import com.github.mikephil.charting.data.BarLineScatterCandleBubbleData;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.interfaces.datasets.IBarLineScatterCandleBubbleDataSet;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.listener.OnChartGestureListener;
import com.heytap.health.core.widget.charts.LineCandleCombinedChart;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.i55;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;

/* loaded from: classes10.dex */
public class HeartRateChartTouchListener extends HealthBarChartTouchListener {
    private final String TAG;
    private int timeUnit;
    private final LocalDateTime yearBorderDateTime;

    public HeartRateChartTouchListener(LifecycleOwner lifecycleOwner, BarLineChartBase<? extends BarLineScatterCandleBubbleData<? extends IBarLineScatterCandleBubbleDataSet<? extends Entry>>> barLineChartBase, Matrix matrix, float f, int i) {
        super(lifecycleOwner, barLineChartBase, matrix, f);
        this.TAG = "HeartRateChartTouchListener";
        this.timeUnit = 0;
        this.yearBorderDateTime = LocalDateTime.ofInstant(Instant.ofEpochMilli(SlicePageUtil.CHART_DETAILS_START_TIME), ZoneId.systemDefault());
        this.timeUnit = i;
        this.slowIsAdjustStopPosition = true;
        setDuration(250L);
    }

    private long calculateTime(LocalDate localDate) {
        int i = this.timeUnit;
        if (i == 0) {
            localDate = this.scrollDirection == 1 ? localDate.with(TemporalAdjusters.previous(DayOfWeek.MONDAY)) : localDate.with(TemporalAdjusters.next(DayOfWeek.MONDAY));
        } else if (i == 1) {
            localDate = this.scrollDirection == 1 ? localDate.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli() == localDate.with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli() ? localDate.minusDays(1L).with(TemporalAdjusters.firstDayOfMonth()) : localDate.with(TemporalAdjusters.firstDayOfMonth()) : localDate.plusMonths(1L).with(TemporalAdjusters.firstDayOfMonth());
        }
        return localDate.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    private int getMotoIndexFromYearChar(long j) {
        LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(j), ZoneId.systemDefault()).toLocalDate();
        return monthDiff(this.yearBorderDateTime, (this.scrollDirection == 1 ? j == localDate.with(TemporalAdjusters.firstDayOfYear()).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() ? localDate.minusYears(1L).with(TemporalAdjusters.firstDayOfYear()) : localDate.with(TemporalAdjusters.firstDayOfYear()) : localDate.plusYears(1L).with(TemporalAdjusters.firstDayOfYear())).atStartOfDay());
    }

    private int monthDiff(LocalDateTime localDateTime, LocalDateTime localDateTime2) {
        int monthValue = localDateTime.getMonthValue();
        return ((localDateTime2.getYear() - localDateTime.getYear()) * 12) + (localDateTime2.getMonthValue() - monthValue);
    }

    @Override // com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener
    public float getAdjustStopPosition() {
        T t = this.mChart;
        if (!(t instanceof LineCandleCombinedChart)) {
            return 0.0f;
        }
        LineCandleCombinedChart lineCandleCombinedChart = (LineCandleCombinedChart) t;
        if (this.timeUnit == 2) {
            return Math.round((float) ((lineCandleCombinedChart.getLowestVisibleValueX() + (lineCandleCombinedChart.getBarWidth() / 2.0f)) + lineCandleCombinedChart.getExtraXAxisSpace())) - ((lineCandleCombinedChart.getBarWidth() / 2.0f) + lineCandleCombinedChart.getExtraXAxisSpace());
        }
        long lowestVisibleX = (long) ((((BarLineChartBase) t).getLowestVisibleX() + (lineCandleCombinedChart.getBarWidth() / 2.0f) + ((LineCandleCombinedChart) this.mChart).getXStart() + lineCandleCombinedChart.getExtraXAxisSpace()) * lineCandleCombinedChart.getXAxisTimeUnit().getUnit());
        f2b.o("HeartRateChartTouchListener", "getAdjustStopPosition other curTime" + i55.a(lowestVisibleX, "yyyy-MM-dd HH:mm:ss"));
        long epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(lowestVisibleX), ZoneId.systemDefault()).toLocalDate().atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        f2b.o("HeartRateChartTouchListener", "getAdjustStopPosition endTime" + i55.a(epochMilli, "yyyy-MM-dd HH:mm:ss"));
        return (float) ((lineCandleCombinedChart.getXAxisTimeUnit().timeStampToUnitDouble(epochMilli) - ((LineCandleCombinedChart) this.mChart).getXStart()) - ((lineCandleCombinedChart.getBarWidth() / 2.0f) + lineCandleCombinedChart.getExtraXAxisSpace()));
    }

    @Override // com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener
    public float getScrollPage() {
        T t = this.mChart;
        if (!(t instanceof LineCandleCombinedChart)) {
            return 0.0f;
        }
        LineCandleCombinedChart lineCandleCombinedChart = (LineCandleCombinedChart) t;
        if (this.timeUnit == 2) {
            return (getMotoIndexFromYearChar(this.yearBorderDateTime.plusMonths(Math.round((float) ((lineCandleCombinedChart.getLowestVisibleValueX() + (lineCandleCombinedChart.getBarWidth() / 2.0f)) + lineCandleCombinedChart.getExtraXAxisSpace()))).toLocalDate().atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli()) - (lineCandleCombinedChart.getBarWidth() / 2.0f)) - lineCandleCombinedChart.getExtraXAxisSpace();
        }
        long jRound = (long) (Math.round(((BarLineChartBase) t).getLowestVisibleX() + lineCandleCombinedChart.getXStart() + (lineCandleCombinedChart.getBarWidth() / 2.0f) + lineCandleCombinedChart.getExtraXAxisSpace()) * lineCandleCombinedChart.getXAxisTimeUnit().getUnit());
        f2b.o("HeartRateChartTouchListener", "getScrollPage other curTime" + i55.a(jRound, "yyyy-MM-dd HH:mm:ss"));
        long jCalculateTime = calculateTime(LocalDateTime.ofInstant(Instant.ofEpochMilli(jRound), ZoneId.systemDefault()).toLocalDate());
        f2b.o("HeartRateChartTouchListener", "getScrollPage endTime" + i55.a(jCalculateTime, "yyyy-MM-dd HH:mm:ss"));
        return (float) ((lineCandleCombinedChart.getXAxisTimeUnit().timeStampToUnitDouble(jCalculateTime) - lineCandleCombinedChart.getXStart()) - ((lineCandleCombinedChart.getBarWidth() / 2.0f) + lineCandleCombinedChart.getExtraXAxisSpace()));
    }

    @Override // com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        f2b.o("HealthBarChartTouchListener", "onSingleTapUp");
        this.mLastGesture = ChartTouchListener.ChartGesture.SINGLE_TAP;
        if (!((BarLineChartBase) this.mChart).isHighlightPerTapEnabled()) {
            return false;
        }
        performHighlight(((BarLineChartBase) this.mChart).getHighlightByTouchPoint(motionEvent.getX(), motionEvent.getY()), motionEvent);
        OnChartGestureListener onChartGestureListener = ((BarLineChartBase) this.mChart).getOnChartGestureListener();
        if (onChartGestureListener == null) {
            return true;
        }
        onChartGestureListener.onChartSingleTapped(motionEvent);
        return true;
    }

    public void scrollToNextPage(boolean z) {
        if (z) {
            this.scrollDirection = 0;
        } else {
            this.scrollDirection = 1;
        }
        scrollToNextPage(this.duration);
    }
}
