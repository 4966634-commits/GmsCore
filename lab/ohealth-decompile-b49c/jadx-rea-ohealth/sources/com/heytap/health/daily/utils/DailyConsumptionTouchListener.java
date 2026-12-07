package com.heytap.health.daily.utils;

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
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.i55;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjuster;
import java.time.temporal.TemporalAdjusters;

/* loaded from: classes10.dex */
public class DailyConsumptionTouchListener extends HealthBarChartTouchListener {
    public final ScrollMode i;
    public final HealthTimeXBarChart j;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ScrollMode.values().length];
            a = iArr;
            try {
                iArr[ScrollMode.DAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ScrollMode.WEEK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ScrollMode.MONTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ScrollMode.YEAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public DailyConsumptionTouchListener(LifecycleOwner lifecycleOwner, BarLineChartBase<? extends BarLineScatterCandleBubbleData<? extends IBarLineScatterCandleBubbleDataSet<? extends Entry>>> barLineChartBase, Matrix matrix, float f, ScrollMode scrollMode) {
        this(lifecycleOwner, barLineChartBase, matrix, f, scrollMode, false);
    }

    private long calculateTime(LocalDate localDate, boolean z) {
        if (z) {
            ScrollMode scrollMode = this.i;
            if (scrollMode == ScrollMode.WEEK) {
                localDate = this.scrollDirection == 1 ? localDate.with((TemporalAdjuster) DayOfWeek.MONDAY) : localDate.plusDays(7L).with((TemporalAdjuster) DayOfWeek.MONDAY);
            } else if (scrollMode == ScrollMode.MONTH) {
                localDate = this.scrollDirection == 1 ? localDate.with(TemporalAdjusters.firstDayOfMonth()) : localDate.plusMonths(1L).with(TemporalAdjusters.firstDayOfMonth());
            } else if (scrollMode == ScrollMode.YEAR) {
                localDate = this.scrollDirection == 1 ? localDate.with(TemporalAdjusters.firstDayOfYear()) : localDate.plusYears(1L).with(TemporalAdjusters.firstDayOfYear());
            }
        }
        return localDate.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    public final LocalDate a(LocalDate localDate) {
        return localDate.minusDays(localDate.getDayOfWeek().getValue() - 1);
    }

    public final boolean b() {
        return this.scrollDirection == 0;
    }

    public final float c() {
        LocalDateTime lowestVisiableDate = this.j.getLowestVisiableDate();
        return this.j.date2XAxisOffset(b() ? lowestVisiableDate.plusDays(1L).toLocalDate().atStartOfDay() : lowestVisiableDate.toLocalDate().atStartOfDay());
    }

    public final float d() {
        LocalDateTime lowestVisiableDate = this.j.getLowestVisiableDate();
        return this.j.date2XAxisOffset(b() ? lowestVisiableDate.toLocalDate().plusMonths(1L).withDayOfMonth(1).atStartOfDay() : lowestVisiableDate.toLocalDate().withDayOfMonth(1).atStartOfDay());
    }

    public final float e() {
        LocalDate localDateA = a(this.j.getLowestVisiableDate().toLocalDate());
        return this.j.date2XAxisOffset(b() ? localDateA.plusDays(7L).atStartOfDay() : localDateA.atStartOfDay());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final float f() {
        try {
            int monthValue = LocalDateTime.ofInstant(Instant.ofEpochMilli(((TimeStampedData) ((HealthSingleBarEntry) ((IBarDataSet) ((BarData) this.j.getData()).getDataSetByIndex(0)).getEntryForIndex((int) this.j.getLowestVisibleX())).getData()).getTimestamp()), ZoneId.systemDefault()).toLocalDate().getMonthValue() - 1;
            return Math.max(0, b() ? r0 + (12 - monthValue) : r0 - monthValue) - (this.j.getBarWidth() / 2.0f);
        } catch (Exception unused) {
            return this.j.getLowestVisibleX();
        }
    }

    @Override // com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener
    public float getAdjustStopPosition() {
        ScrollMode scrollMode = this.i;
        if (scrollMode == ScrollMode.DAY) {
            return getScrollPage();
        }
        if (scrollMode == ScrollMode.YEAR) {
            return Math.round(r7.getLowestVisibleX() + r7.getBarWidth()) - (((HealthBarChart) this.mChart).getBarWidth() / 2.0f);
        }
        T t = this.mChart;
        if (!(t instanceof HealthTimeXBarChart)) {
            return 0.0f;
        }
        HealthTimeXBarChart healthTimeXBarChart = (HealthTimeXBarChart) t;
        long lowestVisibleX = (long) ((((BarLineChartBase) t).getLowestVisibleX() + healthTimeXBarChart.getXAxisOffset() + healthTimeXBarChart.getBarWidth()) * healthTimeXBarChart.getXAxisTimeUnit().getUnit());
        f2b.o("DailyConsumptionTouchListener", "other curTime" + i55.a(lowestVisibleX, "yyyy-MM-dd HH:mm:ss"));
        long jCalculateTime = calculateTime(LocalDateTime.ofInstant(Instant.ofEpochMilli(lowestVisibleX), ZoneId.systemDefault()).toLocalDate(), false);
        f2b.o("DailyConsumptionTouchListener", "endTime" + i55.a(jCalculateTime, "yyyy-MM-dd HH:mm:ss"));
        return (float) ((healthTimeXBarChart.getXAxisTimeUnit().timeStampToUnitDouble(jCalculateTime) - (healthTimeXBarChart.getBarWidth() / 2.0f)) - healthTimeXBarChart.getXAxisOffset());
    }

    @Override // com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener
    public float getScrollPage() {
        int i = a.a[this.i.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? ((BarLineChartBase) this.mChart).getLowestVisibleX() : f() : d() : e() : c();
    }

    public final boolean isTomorrowPoint(Highlight highlight) {
        int x = (int) highlight.getX();
        return x == ((int) ((BarLineChartBase) this.mChart).getHighestVisibleX()) && x % 24 == 0;
    }

    @Override // com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener, com.github.mikephil.charting.listener.ChartTouchListener
    public void performHighlight(Highlight highlight, MotionEvent motionEvent) {
        if (highlight != null && this.i == ScrollMode.DAY && isTomorrowPoint(highlight)) {
            return;
        }
        super.performHighlight(highlight, motionEvent);
    }

    public DailyConsumptionTouchListener(LifecycleOwner lifecycleOwner, BarLineChartBase<? extends BarLineScatterCandleBubbleData<? extends IBarLineScatterCandleBubbleDataSet<? extends Entry>>> barLineChartBase, Matrix matrix, float f, ScrollMode scrollMode, boolean z) {
        super(lifecycleOwner, barLineChartBase, matrix, f);
        this.slowIsAdjustStopPosition = true;
        this.i = scrollMode;
        this.j = (HealthTimeXBarChart) barLineChartBase;
        this.forbidSlowSlide = z;
    }
}
