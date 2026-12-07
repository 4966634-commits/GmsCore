package com.heytap.health.hrv.hrv.listener;

import android.graphics.Matrix;
import androidx.lifecycle.LifecycleOwner;
import com.github.mikephil.charting.charts.BarLineChartBase;
import com.github.mikephil.charting.data.BarLineScatterCandleBubbleData;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.interfaces.datasets.IBarLineScatterCandleBubbleDataSet;
import com.heytap.health.core.widget.charts.GluCombineChart;
import com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener;
import com.heytap.health.healthbase.util.HealthFrgType;
import com.heytap.health.hrv.hrv.view.HrvChart;
import com.oplus.aiunit.vision.wv8;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjuster;
import java.time.temporal.TemporalAdjusters;

/* loaded from: classes10.dex */
public class HrvChartTouchListener extends HealthBarChartTouchListener {
    public final String i;
    public final HealthFrgType j;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[HealthFrgType.values().length];
            a = iArr;
            try {
                iArr[HealthFrgType.WEEK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[HealthFrgType.MONTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[HealthFrgType.YEAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public HrvChartTouchListener(LifecycleOwner lifecycleOwner, BarLineChartBase<? extends BarLineScatterCandleBubbleData<? extends IBarLineScatterCandleBubbleDataSet<? extends Entry>>> barLineChartBase, Matrix matrix, float f, HealthFrgType healthFrgType) {
        super(lifecycleOwner, barLineChartBase, matrix, f);
        this.i = "SleepHRChartTouchListener";
        this.j = healthFrgType;
        this.slowIsAdjustStopPosition = true;
        setDuration(250L);
    }

    private long calculateTime(LocalDate localDate, boolean z) {
        if (z) {
            int i = a.a[this.j.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    localDate = this.scrollDirection == 1 ? localDate.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() == localDate.with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() ? localDate.minusMonths(1L).with(TemporalAdjusters.firstDayOfMonth()) : localDate.with(TemporalAdjusters.firstDayOfMonth()) : localDate.plusMonths(1L).with(TemporalAdjusters.firstDayOfMonth());
                } else if (i == 3) {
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

    public float a(boolean z) {
        if (z) {
            this.scrollDirection = 0;
        } else {
            this.scrollDirection = 1;
        }
        return scrollToNextPage(this.duration);
    }

    @Override // com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener
    public float getAdjustStopPosition() {
        float fTimeStampToUnitDouble;
        float extraXAxisSpace;
        T t = this.mChart;
        if (!(t instanceof GluCombineChart)) {
            return 0.0f;
        }
        GluCombineChart gluCombineChart = (GluCombineChart) t;
        if (this.j == HealthFrgType.YEAR) {
            fTimeStampToUnitDouble = Math.round((float) ((gluCombineChart.getLowestVisibleValueX() + gluCombineChart.getBarWidth()) + gluCombineChart.getExtraXAxisSpace())) - (gluCombineChart.getBarWidth() / 2.0f);
            extraXAxisSpace = gluCombineChart.getExtraXAxisSpace();
        } else {
            fTimeStampToUnitDouble = (float) ((gluCombineChart.getXAxisTimeUnit().timeStampToUnitDouble(calculateTime(LocalDateTime.ofInstant(Instant.ofEpochMilli((long) ((((((BarLineChartBase) t).getLowestVisibleX() + gluCombineChart.getXStart()) + gluCombineChart.getBarWidth()) + gluCombineChart.getExtraXAxisSpace()) * gluCombineChart.getXAxisTimeUnit().getUnit())), ZoneId.systemDefault()).toLocalDate(), false)) - (gluCombineChart.getBarWidth() / 2.0f)) - gluCombineChart.getXStart());
            extraXAxisSpace = gluCombineChart.getExtraXAxisSpace();
        }
        return fTimeStampToUnitDouble - extraXAxisSpace;
    }

    @Override // com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener
    public float getScrollPage() {
        float fTimeStampToUnitDouble;
        float extraXAxisSpace;
        T t = this.mChart;
        if (!(t instanceof HrvChart)) {
            return 0.0f;
        }
        HrvChart hrvChart = (HrvChart) t;
        if (this.j == HealthFrgType.YEAR) {
            LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(((HrvChart) t).getChartStartTime()), ZoneId.systemDefault()).toLocalDate();
            LocalDate localDatePlusMonths = localDate.withDayOfMonth(1).plusMonths(Math.round((float) (hrvChart.getLowestVisibleValueX() + (hrvChart.getBarWidth() / 2.0f))));
            LocalDate localDateWithDayOfYear = this.scrollDirection == 1 ? localDatePlusMonths.withDayOfYear(1).isBefore(localDatePlusMonths) ? localDatePlusMonths.withDayOfYear(1) : localDatePlusMonths.withDayOfYear(1).minusYears(1L) : localDatePlusMonths.with(TemporalAdjusters.firstDayOfNextYear());
            if (localDateWithDayOfYear.isBefore(localDate)) {
                localDateWithDayOfYear = localDate;
            }
            LocalDate localDateMinusMonths = LocalDate.now().with(TemporalAdjusters.lastDayOfYear()).withDayOfMonth(1).minusMonths(11L);
            if (localDateWithDayOfYear.isAfter(localDateMinusMonths)) {
                localDateWithDayOfYear = localDateMinusMonths;
            }
            fTimeStampToUnitDouble = wv8.a.e(localDate, localDateWithDayOfYear) - (hrvChart.getBarWidth() / 2.0f);
            extraXAxisSpace = hrvChart.getExtraXAxisSpace();
        } else {
            fTimeStampToUnitDouble = (float) ((hrvChart.getXAxisTimeUnit().timeStampToUnitDouble(calculateTime(LocalDateTime.ofInstant(Instant.ofEpochMilli((long) ((((((BarLineChartBase) t).getLowestVisibleX() + hrvChart.getXStart()) + hrvChart.getBarWidth()) + hrvChart.getExtraXAxisSpace()) * hrvChart.getXAxisTimeUnit().getUnit())), ZoneId.systemDefault()).toLocalDate(), true)) - (hrvChart.getBarWidth() / 2.0f)) - hrvChart.getXStart());
            extraXAxisSpace = hrvChart.getExtraXAxisSpace();
        }
        return fTimeStampToUnitDouble - extraXAxisSpace;
    }
}
