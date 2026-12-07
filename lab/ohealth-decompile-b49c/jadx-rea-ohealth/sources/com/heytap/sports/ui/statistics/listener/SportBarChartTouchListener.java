package com.heytap.sports.ui.statistics.listener;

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
import com.heytap.health.core.widget.charts.HealthTimeXBarChart;
import com.heytap.health.core.widget.charts.data.HealthSingleBarEntry;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener;
import com.heytap.sports.ui.statistics.bean.StepChartType;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;

/* loaded from: classes7.dex */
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
        super(lifecycleOwner, barLineChartBase, matrix, f);
        this.slowIsAdjustStopPosition = true;
        this.i = stepChartType;
        this.j = (HealthTimeXBarChart) barLineChartBase;
    }

    private LocalDate a(LocalDate localDate) {
        return localDate.minusDays(localDate.getDayOfWeek().getValue() - 1);
    }

    private boolean b() {
        return this.scrollDirection == 0;
    }

    private float d() {
        LocalDateTime lowestVisiableDate = this.j.getLowestVisiableDate();
        return this.j.date2XAxisOffset(b() ? lowestVisiableDate.plusDays(1L).toLocalDate().atStartOfDay() : lowestVisiableDate.toLocalDate().atStartOfDay());
    }

    private float e() {
        LocalDateTime lowestVisiableDate = this.j.getLowestVisiableDate();
        return this.j.date2XAxisOffset(b() ? lowestVisiableDate.toLocalDate().plusMonths(1L).withDayOfMonth(1).atStartOfDay() : lowestVisiableDate.toLocalDate().withDayOfMonth(1).atStartOfDay());
    }

    private float f() {
        LocalDate localDateA = a(this.j.getLowestVisiableDate().toLocalDate());
        return this.j.date2XAxisOffset(b() ? localDateA.plusDays(7L).atStartOfDay() : localDateA.atStartOfDay());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private float g() {
        try {
            int monthValue = LocalDateTime.ofInstant(Instant.ofEpochMilli(((TimeStampedData) ((HealthSingleBarEntry) ((IBarDataSet) ((BarData) this.j.getData()).getDataSetByIndex(0)).getEntryForIndex((int) this.j.getLowestVisibleX())).getData()).getTimestamp()), ZoneId.systemDefault()).toLocalDate().getMonthValue() - 1;
            return Math.max(0, b() ? r0 + (12 - monthValue) : r0 - monthValue) - (this.j.getBarWidth() / 2.0f);
        } catch (Exception unused) {
            return this.j.getLowestVisibleX();
        }
    }

    private boolean isTomorrowPoint(Highlight highlight) {
        int x = (int) highlight.getX();
        return x == ((int) ((BarLineChartBase) this.mChart).getHighestVisibleX()) && x % 24 == 0;
    }

    public final float c(int i) {
        return Math.min(((BarLineChartBase) this.mChart).getXAxis().getAxisMaximum(), Math.max(((BarLineChartBase) this.mChart).getXAxis().getAxisMinimum(), i + ((BarLineChartBase) this.mChart).getXAxis().getAxisMinimum()));
    }

    @Override // com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener
    public float getAdjustStopPosition() {
        return this.i == StepChartType.DAY ? getScrollPage() : c(((int) ((BarLineChartBase) this.mChart).getLowestVisibleX()) + 1);
    }

    @Override // com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener
    public float getScrollPage() {
        int i = a.a[this.i.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? ((BarLineChartBase) this.mChart).getLowestVisibleX() : g() : e() : f() : d();
    }

    @Override // com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener, com.github.mikephil.charting.listener.ChartTouchListener
    public void performHighlight(Highlight highlight, MotionEvent motionEvent) {
        if (this.i == StepChartType.DAY && isTomorrowPoint(highlight)) {
            return;
        }
        super.performHighlight(highlight, motionEvent);
    }
}
