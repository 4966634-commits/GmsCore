package com.heytap.health.step.detail.listener;

import android.graphics.Matrix;
import android.view.MotionEvent;
import androidx.lifecycle.LifecycleOwner;
import com.github.mikephil.charting.charts.BarLineChartBase;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarLineScatterCandleBubbleData;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.interfaces.datasets.IBarDataSet;
import com.github.mikephil.charting.interfaces.datasets.IBarLineScatterCandleBubbleDataSet;
import com.heytap.health.core.widget.charts.HealthBarChart;
import com.heytap.health.core.widget.charts.HealthTimeXBarChart;
import com.heytap.health.core.widget.charts.data.HealthSingleBarEntry;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener;
import com.heytap.health.core.widget.charts.listener.HealthChartInterceptListener;
import com.heytap.health.step.detail.bean.StepChartType;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.i55;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjuster;
import java.time.temporal.TemporalAdjusters;

/* loaded from: classes11.dex */
public class SportBarChartTouchListener extends HealthBarChartTouchListener {
    public StepChartType i;
    public HealthTimeXBarChart j;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[StepChartType.values().length];
            a = iArr;
            try {
                iArr[StepChartType.DAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[StepChartType.WEEK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[StepChartType.MONTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[StepChartType.YEAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public SportBarChartTouchListener(LifecycleOwner lifecycleOwner, BarLineChartBase<? extends BarLineScatterCandleBubbleData<? extends IBarLineScatterCandleBubbleDataSet<? extends Entry>>> barLineChartBase, Matrix matrix, float f, StepChartType stepChartType) {
        this(lifecycleOwner, barLineChartBase, matrix, f, stepChartType, false);
    }

    private LocalDate a(LocalDate localDate) {
        return localDate.minusDays(localDate.getDayOfWeek().getValue() - 1);
    }

    private boolean b() {
        return this.scrollDirection == 0;
    }

    private float c() {
        LocalDateTime lowestVisiableDate = this.j.getLowestVisiableDate();
        return this.j.date2XAxisOffset(b() ? lowestVisiableDate.plusDays(1L).toLocalDate().atStartOfDay() : lowestVisiableDate.toLocalDate().atStartOfDay());
    }

    private long calculateTime(LocalDate localDate, boolean z) {
        if (z) {
            StepChartType stepChartType = this.i;
            if (stepChartType == StepChartType.WEEK) {
                localDate = this.scrollDirection == 1 ? localDate.with((TemporalAdjuster) DayOfWeek.MONDAY) : localDate.plusDays(7L).with((TemporalAdjuster) DayOfWeek.MONDAY);
            } else if (stepChartType == StepChartType.MONTH) {
                localDate = this.scrollDirection == 1 ? localDate.with(TemporalAdjusters.firstDayOfMonth()) : localDate.plusMonths(1L).with(TemporalAdjusters.firstDayOfMonth());
            } else if (stepChartType == StepChartType.YEAR) {
                localDate = this.scrollDirection == 1 ? localDate.with(TemporalAdjusters.firstDayOfYear()) : localDate.plusYears(1L).with(TemporalAdjusters.firstDayOfYear());
            }
        }
        return localDate.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    private float d() {
        LocalDateTime lowestVisiableDate = this.j.getLowestVisiableDate();
        return this.j.date2XAxisOffset(b() ? lowestVisiableDate.toLocalDate().plusMonths(1L).withDayOfMonth(1).atStartOfDay() : lowestVisiableDate.toLocalDate().withDayOfMonth(1).atStartOfDay());
    }

    private float e() {
        LocalDate localDateA = a(this.j.getLowestVisiableDate().toLocalDate());
        return this.j.date2XAxisOffset(b() ? localDateA.plusDays(7L).atStartOfDay() : localDateA.atStartOfDay());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private float f() {
        try {
            int monthValue = LocalDateTime.ofInstant(Instant.ofEpochMilli(((TimeStampedData) ((HealthSingleBarEntry) ((IBarDataSet) ((BarData) this.j.getData()).getDataSetByIndex(0)).getEntryForIndex((int) this.j.getLowestVisibleX())).getData()).getTimestamp()), ZoneId.systemDefault()).toLocalDate().getMonthValue() - 1;
            return (Math.max(0, b() ? r0 + (12 - monthValue) : r0 - monthValue) - (this.j.getBarWidth() / 2.0f)) - this.j.getExtraXAxisSpace();
        } catch (Exception e) {
            f2b.c("SportBarChartTouchListener", e.getMessage());
            return this.j.getLowestVisibleX();
        }
    }

    private boolean isTomorrowPoint(Highlight highlight) {
        int x = (int) highlight.getX();
        return x == ((int) ((BarLineChartBase) this.mChart).getHighestVisibleX()) && x % 24 == 0;
    }

    @Override // com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener
    public float getAdjustStopPosition() {
        StepChartType stepChartType = this.i;
        if (stepChartType == StepChartType.DAY) {
            return getScrollPage();
        }
        if (stepChartType == StepChartType.YEAR) {
            HealthBarChart healthBarChart = (HealthBarChart) this.mChart;
            return (Math.round((healthBarChart.getLowestVisibleX() + (healthBarChart.getBarWidth() / 2.0f)) + healthBarChart.getExtraXAxisSpace()) - (healthBarChart.getBarWidth() / 2.0f)) - healthBarChart.getExtraXAxisSpace();
        }
        T t = this.mChart;
        if (!(t instanceof HealthTimeXBarChart)) {
            return (int) ((BarLineChartBase) t).getLowestVisibleX();
        }
        HealthTimeXBarChart healthTimeXBarChart = (HealthTimeXBarChart) t;
        long jRound = (long) (Math.round(((BarLineChartBase) t).getLowestVisibleX() + healthTimeXBarChart.getXAxisOffset() + healthTimeXBarChart.getBarWidth()) * healthTimeXBarChart.getXAxisTimeUnit().getUnit());
        f2b.o("SportBarChartTouchListener", "other curTime" + i55.a(jRound, "yyyy-MM-dd HH:mm:ss"));
        long jCalculateTime = calculateTime(LocalDateTime.ofInstant(Instant.ofEpochMilli(jRound), ZoneId.systemDefault()).toLocalDate(), false);
        f2b.o("SportBarChartTouchListener", "endTime" + i55.a(jCalculateTime, "yyyy-MM-dd HH:mm:ss"));
        return (float) (((healthTimeXBarChart.getXAxisTimeUnit().timeStampToUnitDouble(jCalculateTime) - (healthTimeXBarChart.getBarWidth() / 2.0f)) - healthTimeXBarChart.getExtraXAxisSpace()) - healthTimeXBarChart.getXAxisOffset());
    }

    @Override // com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener
    public float getScrollPage() {
        int i = a.a[this.i.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? ((BarLineChartBase) this.mChart).getLowestVisibleX() : f() : d() : e() : c();
    }

    @Override // com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener, com.github.mikephil.charting.listener.ChartTouchListener
    public void performHighlight(Highlight highlight, MotionEvent motionEvent) {
        if (highlight != null && this.i == StepChartType.DAY && isTomorrowPoint(highlight)) {
            return;
        }
        super.performHighlight(highlight, motionEvent);
    }

    public SportBarChartTouchListener(LifecycleOwner lifecycleOwner, BarLineChartBase<? extends BarLineScatterCandleBubbleData<? extends IBarLineScatterCandleBubbleDataSet<? extends Entry>>> barLineChartBase, Matrix matrix, float f, StepChartType stepChartType, HealthChartInterceptListener healthChartInterceptListener) {
        super(lifecycleOwner, barLineChartBase, matrix, f, healthChartInterceptListener);
        this.slowIsAdjustStopPosition = true;
        this.i = stepChartType;
        this.j = (HealthTimeXBarChart) barLineChartBase;
        this.forbidSlowSlide = false;
    }

    public SportBarChartTouchListener(LifecycleOwner lifecycleOwner, BarLineChartBase<? extends BarLineScatterCandleBubbleData<? extends IBarLineScatterCandleBubbleDataSet<? extends Entry>>> barLineChartBase, Matrix matrix, float f, StepChartType stepChartType, boolean z) {
        super(lifecycleOwner, barLineChartBase, matrix, f);
        this.slowIsAdjustStopPosition = true;
        this.i = stepChartType;
        this.j = (HealthTimeXBarChart) barLineChartBase;
        this.forbidSlowSlide = z;
    }
}
