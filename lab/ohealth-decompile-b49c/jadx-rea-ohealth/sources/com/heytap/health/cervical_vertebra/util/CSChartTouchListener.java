package com.heytap.health.cervical_vertebra.util;

import android.graphics.Matrix;
import android.view.MotionEvent;
import androidx.lifecycle.LifecycleOwner;
import com.github.mikephil.charting.charts.BarLineChartBase;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.BarLineScatterCandleBubbleData;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.interfaces.datasets.IBarLineScatterCandleBubbleDataSet;
import com.heytap.health.cervical_vertebra.bean.CSData;
import com.heytap.health.core.widget.charts.HealthTimeXBarChart;
import com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.i55;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjuster;
import java.time.temporal.TemporalAdjusters;

/* loaded from: classes8.dex */
public class CSChartTouchListener extends HealthBarChartTouchListener {
    public final String i;
    public int j;

    public CSChartTouchListener(LifecycleOwner lifecycleOwner, BarLineChartBase<? extends BarLineScatterCandleBubbleData<? extends IBarLineScatterCandleBubbleDataSet<? extends Entry>>> barLineChartBase, Matrix matrix, float f, int i) {
        super(lifecycleOwner, barLineChartBase, matrix, f);
        this.i = "CSChartTouchListener";
        this.j = i;
        this.slowIsAdjustStopPosition = true;
    }

    private long calculateTime(LocalDate localDate, boolean z) {
        if (z) {
            int i = this.j;
            if (i != 0) {
                if (i == 1) {
                    localDate = this.scrollDirection == 1 ? localDate.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() == localDate.with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() ? localDate.minusMonths(1L).with(TemporalAdjusters.firstDayOfMonth()) : localDate.with(TemporalAdjusters.firstDayOfMonth()) : localDate.plusMonths(1L).with(TemporalAdjusters.firstDayOfMonth());
                } else if (i == 2) {
                    localDate = this.scrollDirection == 1 ? localDate.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() == localDate.with(TemporalAdjusters.firstDayOfYear()).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() ? localDate.minusYears(1L).with(TemporalAdjusters.firstDayOfYear()) : localDate.with(TemporalAdjusters.firstDayOfYear()) : localDate.plusYears(1L).with(TemporalAdjusters.firstDayOfYear());
                }
            } else if (this.scrollDirection == 1) {
                long epochMilli = localDate.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
                DayOfWeek dayOfWeek = DayOfWeek.MONDAY;
                localDate = epochMilli == localDate.with((TemporalAdjuster) dayOfWeek).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() ? localDate.minusDays(7L).with((TemporalAdjuster) dayOfWeek) : localDate.with((TemporalAdjuster) dayOfWeek);
            } else {
                localDate = localDate.plusDays(7L).with((TemporalAdjuster) DayOfWeek.MONDAY);
            }
        }
        return localDate.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    private int getMotoIndexFromYearChar(long j) {
        LocalDate localDateWith;
        LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(j), ZoneId.systemDefault()).toLocalDate();
        if (this.scrollDirection == 1) {
            int year = localDate.getYear();
            int monthValue = localDate.getMonthValue();
            LocalDate localDate2 = localDate.with(TemporalAdjusters.firstDayOfYear()).atStartOfDay().toLocalDate();
            localDateWith = (year == localDate2.getYear() && monthValue == localDate2.getMonthValue()) ? localDate.minusYears(1L).with(TemporalAdjusters.firstDayOfYear()) : localDate.with(TemporalAdjusters.firstDayOfYear());
        } else {
            localDateWith = localDate.plusYears(1L).with(TemporalAdjusters.firstDayOfYear());
        }
        return monthDiff(localDate.atStartOfDay(), localDateWith.atStartOfDay());
    }

    private int monthDiff(LocalDateTime localDateTime, LocalDateTime localDateTime2) {
        int monthValue = localDateTime.getMonthValue();
        return ((localDateTime2.getYear() - localDateTime.getYear()) * 12) + (localDateTime2.getMonthValue() - monthValue);
    }

    @Override // com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener
    public boolean filterPerformHighlight(Highlight highlight) {
        return highlight.getY() <= 0.0f;
    }

    @Override // com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener
    public float getAdjustStopPosition() {
        float fTimeStampToUnitDouble;
        float extraXAxisSpace;
        T t = this.mChart;
        if (!(t instanceof HealthTimeXBarChart)) {
            return 0.0f;
        }
        HealthTimeXBarChart healthTimeXBarChart = (HealthTimeXBarChart) t;
        if (this.j == 2) {
            fTimeStampToUnitDouble = Math.round((float) ((healthTimeXBarChart.getLowestVisibleValueX() + healthTimeXBarChart.getBarWidth()) + healthTimeXBarChart.getExtraXAxisSpace())) - (healthTimeXBarChart.getBarWidth() / 2.0f);
            extraXAxisSpace = healthTimeXBarChart.getExtraXAxisSpace();
        } else {
            long lowestVisibleX = (long) ((((BarLineChartBase) t).getLowestVisibleX() + healthTimeXBarChart.getXAxisOffset() + healthTimeXBarChart.getBarWidth() + healthTimeXBarChart.getExtraXAxisSpace()) * healthTimeXBarChart.getXAxisTimeUnit().getUnit());
            f2b.o("CSChartTouchListener", "other curTime" + i55.a(lowestVisibleX, "yyyy-MM-dd HH:mm:ss"));
            long jCalculateTime = calculateTime(LocalDateTime.ofInstant(Instant.ofEpochMilli(lowestVisibleX), ZoneId.systemDefault()).toLocalDate(), false);
            f2b.o("CSChartTouchListener", "endTime" + i55.a(jCalculateTime, "yyyy-MM-dd HH:mm:ss"));
            fTimeStampToUnitDouble = (float) ((healthTimeXBarChart.getXAxisTimeUnit().timeStampToUnitDouble(jCalculateTime) - ((double) (healthTimeXBarChart.getBarWidth() / 2.0f))) - healthTimeXBarChart.getXAxisOffset());
            extraXAxisSpace = healthTimeXBarChart.getExtraXAxisSpace();
        }
        return fTimeStampToUnitDouble - extraXAxisSpace;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener
    public float getScrollPage() {
        float fTimeStampToUnitDouble;
        float extraXAxisSpace;
        T t = this.mChart;
        if (!(t instanceof HealthTimeXBarChart)) {
            return 0.0f;
        }
        HealthTimeXBarChart healthTimeXBarChart = (HealthTimeXBarChart) t;
        if (this.j == 2) {
            int iRound = Math.round((float) (healthTimeXBarChart.getLowestVisibleValueX() + healthTimeXBarChart.getBarWidth() + healthTimeXBarChart.getExtraXAxisSpace()));
            for (T t2 : ((BarData) healthTimeXBarChart.getData()).getDataSets()) {
                if (t2 instanceof BarDataSet) {
                    BarDataSet barDataSet = (BarDataSet) t2;
                    if (((BarEntry) barDataSet.getEntryForIndex(iRound)) != null) {
                        long date = ((CSData) ((BarEntry) barDataSet.getEntryForIndex(iRound)).getData()).getDate();
                        f2b.o("CSChartTouchListener", "year curTime" + i55.a(date, "yyyy-MM-dd HH:mm:ss"));
                        int motoIndexFromYearChar = getMotoIndexFromYearChar(date);
                        f2b.o("CSChartTouchListener", "offx" + motoIndexFromYearChar);
                        iRound += motoIndexFromYearChar;
                    }
                }
            }
            fTimeStampToUnitDouble = iRound - (healthTimeXBarChart.getBarWidth() / 2.0f);
            extraXAxisSpace = healthTimeXBarChart.getExtraXAxisSpace();
        } else {
            long lowestVisibleX = (long) ((((BarLineChartBase) t).getLowestVisibleX() + healthTimeXBarChart.getXAxisOffset() + healthTimeXBarChart.getBarWidth() + healthTimeXBarChart.getExtraXAxisSpace()) * healthTimeXBarChart.getXAxisTimeUnit().getUnit());
            f2b.o("CSChartTouchListener", "other curTime" + i55.a(lowestVisibleX, "yyyy-MM-dd HH:mm:ss"));
            long jCalculateTime = calculateTime(LocalDateTime.ofInstant(Instant.ofEpochMilli(lowestVisibleX), ZoneId.systemDefault()).toLocalDate(), true);
            f2b.o("CSChartTouchListener", "endTime" + i55.a(jCalculateTime, "yyyy-MM-dd HH:mm:ss"));
            fTimeStampToUnitDouble = (float) ((healthTimeXBarChart.getXAxisTimeUnit().timeStampToUnitDouble(jCalculateTime) - ((double) (healthTimeXBarChart.getBarWidth() / 2.0f))) - healthTimeXBarChart.getXAxisOffset());
            extraXAxisSpace = healthTimeXBarChart.getExtraXAxisSpace();
        }
        return fTimeStampToUnitDouble - extraXAxisSpace;
    }

    @Override // com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener, com.github.mikephil.charting.listener.ChartTouchListener
    public void performHighlight(Highlight highlight, MotionEvent motionEvent) {
        if (highlight == null) {
            return;
        }
        if (highlight.getY() > 0.0f) {
            super.performHighlight(highlight, motionEvent);
        } else {
            ((BarLineChartBase) this.mChart).highlightValue((Highlight) null, true);
            this.mLastHighlighted = null;
        }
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
