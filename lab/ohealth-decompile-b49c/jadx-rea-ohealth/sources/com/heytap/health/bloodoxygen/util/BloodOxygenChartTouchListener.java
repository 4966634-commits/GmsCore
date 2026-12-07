package com.heytap.health.bloodoxygen.util;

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
import com.heytap.health.core.widget.charts.data.HealthCandleEntry;
import com.heytap.health.core.widget.charts.data.HeartRateData;
import com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.oy0;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjuster;
import java.time.temporal.TemporalAdjusters;

/* loaded from: classes8.dex */
public class BloodOxygenChartTouchListener extends HealthBarChartTouchListener {
    public final String i;
    public final int j;

    public BloodOxygenChartTouchListener(LifecycleOwner lifecycleOwner, BarLineChartBase<? extends BarLineScatterCandleBubbleData<? extends IBarLineScatterCandleBubbleDataSet<? extends Entry>>> barLineChartBase, Matrix matrix, float f, int i) {
        super(lifecycleOwner, barLineChartBase, matrix, f);
        this.i = "BloodOxygenChartTouchListener";
        this.j = i;
        this.slowIsAdjustStopPosition = true;
        setDuration(250L);
    }

    public final long calculateTime(LocalDate localDate, boolean z) {
        if (z) {
            int i = this.j;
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

    @Override // com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener
    public float getAdjustStopPosition() {
        T t = this.mChart;
        if (!(t instanceof HeartRateBarChart)) {
            return 0.0f;
        }
        HeartRateBarChart heartRateBarChart = (HeartRateBarChart) t;
        if (this.j == 2) {
            return Math.round((float) (heartRateBarChart.getLowestVisibleValueX() + heartRateBarChart.getBarWidth())) - (heartRateBarChart.getBarWidth() / 2.0f);
        }
        long lowestVisibleX = (long) ((((BarLineChartBase) t).getLowestVisibleX() + heartRateBarChart.getXAxisOffset() + heartRateBarChart.getBarWidth()) * heartRateBarChart.getXAxisTimeUnit().getUnit());
        oy0.a("BloodOxygenChartTouchListener", "other curTime" + i55.a(lowestVisibleX, "yyyy-MM-dd HH:mm:ss"));
        long jCalculateTime = calculateTime(LocalDateTime.ofInstant(Instant.ofEpochMilli(lowestVisibleX), ZoneId.systemDefault()).toLocalDate(), false);
        oy0.a("BloodOxygenChartTouchListener", "endTime" + i55.a(jCalculateTime, "yyyy-MM-dd HH:mm:ss"));
        return (float) ((heartRateBarChart.getXAxisTimeUnit().timeStampToUnitDouble(jCalculateTime) - (heartRateBarChart.getBarWidth() / 2.0f)) - heartRateBarChart.getXAxisOffset());
    }

    public final int getMotoIndexFromYearChar(long j) {
        LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(j), ZoneId.systemDefault()).toLocalDate();
        return monthDiff(localDate.atStartOfDay(), (this.scrollDirection == 1 ? localDate.with(TemporalAdjusters.firstDayOfYear()) : localDate.plusYears(1L).with(TemporalAdjusters.firstDayOfYear())).atStartOfDay());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener
    public float getScrollPage() {
        T t = this.mChart;
        if (!(t instanceof HeartRateBarChart)) {
            return 0.0f;
        }
        HeartRateBarChart heartRateBarChart = (HeartRateBarChart) t;
        if (this.j != 2) {
            long lowestVisibleX = (long) ((((BarLineChartBase) t).getLowestVisibleX() + heartRateBarChart.getXAxisOffset() + heartRateBarChart.getBarWidth()) * heartRateBarChart.getXAxisTimeUnit().getUnit());
            oy0.a("BloodOxygenChartTouchListener", "other curTime" + i55.a(lowestVisibleX, "yyyy-MM-dd HH:mm:ss"));
            long jCalculateTime = calculateTime(LocalDateTime.ofInstant(Instant.ofEpochMilli(lowestVisibleX), ZoneId.systemDefault()).toLocalDate(), true);
            oy0.a("BloodOxygenChartTouchListener", "endTime" + i55.a(jCalculateTime, "yyyy-MM-dd HH:mm:ss"));
            return (float) ((heartRateBarChart.getXAxisTimeUnit().timeStampToUnitDouble(jCalculateTime) - (heartRateBarChart.getBarWidth() / 2.0f)) - heartRateBarChart.getXAxisOffset());
        }
        int iRound = Math.round((float) (heartRateBarChart.getLowestVisibleValueX() + heartRateBarChart.getBarWidth()));
        for (T t2 : ((CandleData) heartRateBarChart.getData()).getDataSets()) {
            if (t2 instanceof HealthCandleDataSet) {
                HealthCandleDataSet healthCandleDataSet = (HealthCandleDataSet) t2;
                if (((CandleEntry) healthCandleDataSet.getEntryForIndex(iRound)) instanceof HealthCandleEntry) {
                    long timestamp = ((HeartRateData) ((HealthCandleEntry) healthCandleDataSet.getEntryForIndex(iRound)).getData()).getTimestamp();
                    oy0.a("BloodOxygenChartTouchListener", "year curTime" + i55.a(timestamp, "yyyy-MM-dd HH:mm:ss"));
                    int motoIndexFromYearChar = getMotoIndexFromYearChar(timestamp);
                    oy0.a("BloodOxygenChartTouchListener", "offx" + motoIndexFromYearChar);
                    iRound += motoIndexFromYearChar;
                }
            }
        }
        return iRound - (heartRateBarChart.getBarWidth() / 2.0f);
    }

    public final int monthDiff(LocalDateTime localDateTime, LocalDateTime localDateTime2) {
        int monthValue = localDateTime.getMonthValue();
        return ((localDateTime2.getYear() - localDateTime.getYear()) * 12) + (localDateTime2.getMonthValue() - monthValue);
    }
}
