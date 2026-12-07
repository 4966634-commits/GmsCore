package com.heytap.health.core.widget.charts.listener;

import android.graphics.Matrix;
import androidx.lifecycle.LifecycleOwner;
import com.github.mikephil.charting.charts.BarLineChartBase;
import com.github.mikephil.charting.data.BarLineScatterCandleBubbleData;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.interfaces.datasets.IBarLineScatterCandleBubbleDataSet;
import com.heytap.health.core.widget.charts.SnoreRoundChart;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjuster;
import java.time.temporal.TemporalAdjusters;

/* loaded from: classes10.dex */
public class SnoreRoundChartTouchListener extends HealthBarChartTouchListener {
    private final String TAG;
    private int timeUnit;

    public SnoreRoundChartTouchListener(LifecycleOwner lifecycleOwner, BarLineChartBase<? extends BarLineScatterCandleBubbleData<? extends IBarLineScatterCandleBubbleDataSet<? extends Entry>>> barLineChartBase, Matrix matrix, float f, int i) {
        super(lifecycleOwner, barLineChartBase, matrix, f);
        this.TAG = getClass().getSimpleName();
        this.timeUnit = i;
        this.slowIsAdjustStopPosition = true;
        setDuration(250L);
    }

    private long calculateTime(LocalDate localDate, boolean z) {
        if (z) {
            int i = this.timeUnit;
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

    @Override // com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener
    public float getAdjustStopPosition() {
        T t = this.mChart;
        if (!(t instanceof SnoreRoundChart)) {
            return 0.0f;
        }
        SnoreRoundChart snoreRoundChart = (SnoreRoundChart) t;
        return (float) ((snoreRoundChart.getXAxisTimeUnit().timeStampToUnitDouble(calculateTime(LocalDateTime.ofInstant(Instant.ofEpochMilli((long) (((((BarLineChartBase) t).getLowestVisibleX() + snoreRoundChart.getVisibleXOffset()) + ((SnoreRoundChart) this.mChart).getXStart()) * snoreRoundChart.getXAxisTimeUnit().getUnit())), ZoneId.systemDefault()).toLocalDate(), false)) - ((SnoreRoundChart) this.mChart).getXStart()) - (snoreRoundChart.getVisibleXOffset() / 2.0f));
    }

    @Override // com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener
    public float getScrollPage() {
        T t = this.mChart;
        if (!(t instanceof SnoreRoundChart)) {
            return 0.0f;
        }
        SnoreRoundChart snoreRoundChart = (SnoreRoundChart) t;
        return (float) ((snoreRoundChart.getXAxisTimeUnit().timeStampToUnitDouble(calculateTime(LocalDateTime.ofInstant(Instant.ofEpochMilli((long) (((((BarLineChartBase) t).getLowestVisibleX() + snoreRoundChart.getXStart()) + snoreRoundChart.getVisibleXOffset()) * snoreRoundChart.getXAxisTimeUnit().getUnit())), ZoneId.systemDefault()).toLocalDate(), true)) - snoreRoundChart.getXStart()) - (snoreRoundChart.getVisibleXOffset() / 2.0f));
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
