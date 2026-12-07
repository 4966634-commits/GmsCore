package com.heytap.health.stress.util;

import android.graphics.Matrix;
import androidx.lifecycle.LifecycleOwner;
import com.github.mikephil.charting.charts.BarLineChartBase;
import com.github.mikephil.charting.data.BarLineScatterCandleBubbleData;
import com.github.mikephil.charting.data.CandleData;
import com.github.mikephil.charting.data.CandleEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.interfaces.datasets.IBarLineScatterCandleBubbleDataSet;
import com.heytap.health.core.widget.charts.HeartRateBarChart;
import com.heytap.health.core.widget.charts.data.HealthCandleDataSet;
import com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener;
import com.oplus.aiunit.vision.eil;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.rnl;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjuster;
import java.time.temporal.TemporalAdjusters;

/* loaded from: classes11.dex */
public class StressChartTouchListener extends HealthBarChartTouchListener {
    public final int i;

    public StressChartTouchListener(LifecycleOwner lifecycleOwner, BarLineChartBase<? extends BarLineScatterCandleBubbleData<? extends IBarLineScatterCandleBubbleDataSet<? extends Entry>>> barLineChartBase, Matrix matrix, float f, int i) {
        super(lifecycleOwner, barLineChartBase, matrix, f);
        this.i = i;
        this.slowIsAdjustStopPosition = true;
    }

    private long calculateTime(LocalDate localDate, boolean z) {
        if (z) {
            int i = this.i;
            if (i == 0) {
                localDate = this.scrollDirection == 1 ? localDate.with((TemporalAdjuster) DayOfWeek.MONDAY) : localDate.plusDays(7L).with((TemporalAdjuster) DayOfWeek.MONDAY);
            } else if (i == 1) {
                localDate = this.scrollDirection == 1 ? localDate.with(TemporalAdjusters.firstDayOfMonth()) : localDate.plusMonths(1L).with(TemporalAdjusters.firstDayOfMonth());
            } else if (i == 2) {
                localDate = this.scrollDirection == 1 ? localDate.with(TemporalAdjusters.firstDayOfYear()) : localDate.plusYears(1L).with(TemporalAdjusters.firstDayOfYear());
            }
        }
        return localDate.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    private int getMotoIndexFromYearChar(long j) {
        LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(j), ZoneId.systemDefault()).toLocalDate();
        return monthDiff(localDate.atStartOfDay(), (this.scrollDirection == 1 ? localDate.with(TemporalAdjusters.firstDayOfYear()) : localDate.plusYears(1L).with(TemporalAdjusters.firstDayOfYear())).atStartOfDay());
    }

    private int monthDiff(LocalDateTime localDateTime, LocalDateTime localDateTime2) {
        int monthValue = localDateTime.getMonthValue();
        return ((localDateTime2.getYear() - localDateTime.getYear()) * 12) + (localDateTime2.getMonthValue() - monthValue);
    }

    @Override // com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener
    public float getAdjustStopPosition() {
        T t = this.mChart;
        if (!(t instanceof HeartRateBarChart)) {
            return 0.0f;
        }
        HeartRateBarChart heartRateBarChart = (HeartRateBarChart) t;
        if (this.i == 2) {
            return Math.round((float) (heartRateBarChart.getLowestVisibleValueX() + heartRateBarChart.getBarWidth())) - (heartRateBarChart.getBarWidth() / 2.0f);
        }
        long lowestVisibleX = (long) ((((BarLineChartBase) t).getLowestVisibleX() + heartRateBarChart.getXAxisOffset() + heartRateBarChart.getBarWidth()) * heartRateBarChart.getXAxisTimeUnit().getUnit());
        rnl.a("StressChartTouchListener", "other curTime" + i55.a(lowestVisibleX, "yyyy-MM-dd HH:mm:ss"));
        long jCalculateTime = calculateTime(LocalDateTime.ofInstant(Instant.ofEpochMilli(lowestVisibleX), ZoneId.systemDefault()).toLocalDate(), false);
        rnl.a("StressChartTouchListener", "endTime" + i55.a(jCalculateTime, "yyyy-MM-dd HH:mm:ss"));
        return (float) ((heartRateBarChart.getXAxisTimeUnit().timeStampToUnitDouble(jCalculateTime) - (heartRateBarChart.getBarWidth() / 2.0f)) - heartRateBarChart.getXAxisOffset());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener
    public float getScrollPage() {
        T t = this.mChart;
        if (!(t instanceof HeartRateBarChart)) {
            return 0.0f;
        }
        HeartRateBarChart heartRateBarChart = (HeartRateBarChart) t;
        if (this.i != 2) {
            long lowestVisibleX = (long) ((((BarLineChartBase) t).getLowestVisibleX() + heartRateBarChart.getXAxisOffset() + heartRateBarChart.getBarWidth()) * heartRateBarChart.getXAxisTimeUnit().getUnit());
            rnl.a("StressChartTouchListener", "other curTime" + i55.a(lowestVisibleX, "yyyy-MM-dd HH:mm:ss"));
            long jCalculateTime = calculateTime(LocalDateTime.ofInstant(Instant.ofEpochMilli(lowestVisibleX), ZoneId.systemDefault()).toLocalDate(), true);
            rnl.a("StressChartTouchListener", "endTime" + i55.a(jCalculateTime, "yyyy-MM-dd HH:mm:ss"));
            return (float) ((heartRateBarChart.getXAxisTimeUnit().timeStampToUnitDouble(jCalculateTime) - (heartRateBarChart.getBarWidth() / 2.0f)) - heartRateBarChart.getXAxisOffset());
        }
        int iRound = Math.round((float) (heartRateBarChart.getLowestVisibleValueX() + heartRateBarChart.getBarWidth()));
        for (T t2 : ((CandleData) heartRateBarChart.getData()).getDataSets()) {
            if (t2 instanceof HealthCandleDataSet) {
                HealthCandleDataSet healthCandleDataSet = (HealthCandleDataSet) t2;
                if (((CandleEntry) healthCandleDataSet.getEntryForIndex(iRound)) != null) {
                    long timestamp = ((eil) ((CandleEntry) healthCandleDataSet.getEntryForIndex(iRound)).getData()).getTimestamp();
                    rnl.a("StressChartTouchListener", "year curTime" + i55.a(timestamp, "yyyy-MM-dd HH:mm:ss"));
                    int motoIndexFromYearChar = getMotoIndexFromYearChar(timestamp);
                    rnl.a("StressChartTouchListener", "offx" + motoIndexFromYearChar);
                    iRound += motoIndexFromYearChar;
                }
            }
        }
        return iRound - (heartRateBarChart.getBarWidth() / 2.0f);
    }
}
