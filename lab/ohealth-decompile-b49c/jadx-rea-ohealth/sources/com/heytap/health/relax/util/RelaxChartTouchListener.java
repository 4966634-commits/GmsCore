package com.heytap.health.relax.util;

import android.graphics.Matrix;
import androidx.lifecycle.LifecycleOwner;
import com.github.mikephil.charting.charts.BarLineChartBase;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.BarLineScatterCandleBubbleData;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.interfaces.datasets.IBarLineScatterCandleBubbleDataSet;
import com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener;
import com.heytap.health.relax.bean.RelaxBarData;
import com.heytap.health.relax.view.RelaxBarChart;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.rtg;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjuster;
import java.time.temporal.TemporalAdjusters;

/* loaded from: classes11.dex */
public class RelaxChartTouchListener extends HealthBarChartTouchListener {
    public final int i;

    public RelaxChartTouchListener(LifecycleOwner lifecycleOwner, BarLineChartBase<? extends BarLineScatterCandleBubbleData<? extends IBarLineScatterCandleBubbleDataSet<? extends Entry>>> barLineChartBase, Matrix matrix, float f, int i) {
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
        if (!(t instanceof RelaxBarChart)) {
            return 0.0f;
        }
        RelaxBarChart relaxBarChart = (RelaxBarChart) t;
        if (this.i == 2) {
            return Math.round((float) (relaxBarChart.getLowestVisibleValueX() + relaxBarChart.getBarWidth())) - (relaxBarChart.getBarWidth() / 2.0f);
        }
        long lowestVisibleX = (long) ((((BarLineChartBase) t).getLowestVisibleX() + relaxBarChart.getXAxisOffset() + relaxBarChart.getBarWidth()) * relaxBarChart.getXAxisTimeUnit().getUnit());
        rtg.a("RelaxChartTouchListener", "other curTime" + i55.a(lowestVisibleX, "yyyy-MM-dd HH:mm:ss"));
        long jCalculateTime = calculateTime(LocalDateTime.ofInstant(Instant.ofEpochMilli(lowestVisibleX), ZoneId.systemDefault()).toLocalDate(), false);
        rtg.a("RelaxChartTouchListener", "endTime" + i55.a(jCalculateTime, "yyyy-MM-dd HH:mm:ss"));
        return (float) ((relaxBarChart.getXAxisTimeUnit().timeStampToUnitDouble(jCalculateTime) - (relaxBarChart.getBarWidth() / 2.0f)) - relaxBarChart.getXAxisOffset());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener
    public float getScrollPage() {
        BarEntry barEntry;
        T t = this.mChart;
        if (!(t instanceof RelaxBarChart)) {
            return 0.0f;
        }
        RelaxBarChart relaxBarChart = (RelaxBarChart) t;
        if (this.i != 2) {
            long lowestVisibleX = (long) ((((BarLineChartBase) t).getLowestVisibleX() + relaxBarChart.getXAxisOffset() + relaxBarChart.getBarWidth()) * relaxBarChart.getXAxisTimeUnit().getUnit());
            rtg.a("RelaxChartTouchListener", "other curTime" + i55.a(lowestVisibleX, "yyyy-MM-dd HH:mm:ss"));
            long jCalculateTime = calculateTime(LocalDateTime.ofInstant(Instant.ofEpochMilli(lowestVisibleX), ZoneId.systemDefault()).toLocalDate(), true);
            rtg.a("RelaxChartTouchListener", "endTime" + i55.a(jCalculateTime, "yyyy-MM-dd HH:mm:ss"));
            return (float) ((relaxBarChart.getXAxisTimeUnit().timeStampToUnitDouble(jCalculateTime) - (relaxBarChart.getBarWidth() / 2.0f)) - relaxBarChart.getXAxisOffset());
        }
        int iRound = Math.round((float) (relaxBarChart.getLowestVisibleValueX() + relaxBarChart.getBarWidth()));
        for (T t2 : ((BarData) relaxBarChart.getData()).getDataSets()) {
            if ((t2 instanceof BarDataSet) && (barEntry = (BarEntry) ((BarDataSet) t2).getEntryForIndex(iRound)) != null) {
                long timestamp = ((RelaxBarData) barEntry.getData()).getTimestamp();
                rtg.a("RelaxChartTouchListener", "year curTime" + i55.a(timestamp, "yyyy-MM-dd HH:mm:ss"));
                int motoIndexFromYearChar = getMotoIndexFromYearChar(timestamp);
                rtg.a("RelaxChartTouchListener", "offx" + motoIndexFromYearChar);
                iRound += motoIndexFromYearChar;
            }
        }
        return iRound - (relaxBarChart.getBarWidth() / 2.0f);
    }
}
