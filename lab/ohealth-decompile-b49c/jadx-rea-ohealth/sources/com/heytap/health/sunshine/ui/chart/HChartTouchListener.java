package com.heytap.health.sunshine.ui.chart;

import android.graphics.Matrix;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.LifecycleOwner;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.github.mikephil.charting.charts.BarLineChartBase;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.BarLineScatterCandleBubbleData;
import com.github.mikephil.charting.data.CombinedData;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.interfaces.datasets.IBarLineScatterCandleBubbleDataSet;
import com.github.mikephil.charting.listener.OnChartGestureListener;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.core.widget.charts.data.ChartScrollState;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener;
import com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.xtl;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjuster;
import java.time.temporal.TemporalAdjusters;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0007\u0018\u0000 F2\u00020\u0001:\u0001-BW\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012 \u0010\b\u001a\u001c\u0012\u0016\b\u0001\u0012\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00060\u0005\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u000bH\u0014¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000bH\u0014¢\u0006\u0004\b#\u0010\"J\u0015\u0010\u0015\u001a\u00020%2\u0006\u0010$\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010&J\u000f\u0010'\u001a\u00020\u0014H\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010+\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020)2\u0006\u0010*\u001a\u00020\u000bH\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020)H\u0002¢\u0006\u0004\b-\u0010.R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\"\u00106\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u0010\"\"\u0004\b4\u00105R\"\u0010<\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00100\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010A\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010(\"\u0004\b@\u0010&R\"\u0010E\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010>\u001a\u0004\bC\u0010(\"\u0004\bD\u0010&¨\u0006G"}, d2 = {"Lcom/heytap/health/sunshine/ui/chart/HChartTouchListener;", "Lcom/heytap/health/core/widget/charts/listener/HealthBarChartTouchListener;", "Landroidx/lifecycle/LifecycleOwner;", "owner", "Lcom/github/mikephil/charting/charts/BarLineChartBase;", "Lcom/github/mikephil/charting/data/BarLineScatterCandleBubbleData;", "Lcom/github/mikephil/charting/interfaces/datasets/IBarLineScatterCandleBubbleDataSet;", "Lcom/github/mikephil/charting/data/Entry;", "chart", "Landroid/graphics/Matrix;", "touchMatrix", "", "dragTriggerDistance", "", "timeUnit", "minY", "<init>", "(Landroidx/lifecycle/LifecycleOwner;Lcom/github/mikephil/charting/charts/BarLineChartBase;Landroid/graphics/Matrix;FII)V", "Ljava/time/LocalDate;", "localDate", "", "scrollToNextPage", "", "calculateTime", "(Ljava/time/LocalDate;Z)J", "curTime", "getMotoIndexFromYearChar", "(J)I", "Ljava/time/LocalDateTime;", "dt1", "dt2", "monthDiff", "(Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)I", "getScrollPage", "()F", "getAdjustStopPosition", TtmlNode.LEFT, "", "(Z)V", "c", "()Z", "Lcom/heytap/health/sunshine/ui/chart/BaseChart;", TypedValues.AttributesType.S_TARGET, CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/health/sunshine/ui/chart/BaseChart;F)F", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/sunshine/ui/chart/BaseChart;)F", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "I", "j", UserInfo.SEX_FEMALE, "getLowX", "g", "(F)V", "lowX", "k", "b", "()I", "f", "(I)V", "Index", CmcdData.STREAM_TYPE_LIVE, "Z", "getCanScrollPrevious", "e", "canScrollPrevious", CmcdData.OBJECT_TYPE_MANIFEST, "getCanScrollNext", "d", "canScrollNext", "n", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class HChartTouchListener extends HealthBarChartTouchListener {
    public static final int o = 8;

    /* renamed from: i, reason: from kotlin metadata */
    public final int timeUnit;

    /* renamed from: j, reason: from kotlin metadata */
    public float lowX;

    /* renamed from: k, reason: from kotlin metadata */
    public int Index;

    /* renamed from: l, reason: from kotlin metadata */
    public boolean canScrollPrevious;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean canScrollNext;

    public /* synthetic */ HChartTouchListener(LifecycleOwner lifecycleOwner, BarLineChartBase barLineChartBase, Matrix matrix, float f, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(lifecycleOwner, barLineChartBase, matrix, f, i, (i3 & 32) != 0 ? -9 : i2);
    }

    private final long calculateTime(LocalDate localDate, boolean scrollToNextPage) {
        LocalDate localDateWith;
        if (scrollToNextPage) {
            int i = this.timeUnit;
            if (i == 0) {
                if (this.scrollDirection == this.SCROLL_DIRECTION_RIGHT) {
                    long epochMilli = localDate.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
                    DayOfWeek dayOfWeek = DayOfWeek.MONDAY;
                    localDateWith = epochMilli == localDate.with((TemporalAdjuster) dayOfWeek).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() ? localDate.minusDays(7L).with((TemporalAdjuster) dayOfWeek) : localDate.with((TemporalAdjuster) dayOfWeek);
                } else {
                    localDateWith = localDate.plusDays(7L).with((TemporalAdjuster) DayOfWeek.MONDAY);
                }
                localDate = localDateWith;
                Intrinsics.checkNotNull(localDate);
            } else if (i == 1) {
                localDate = this.scrollDirection == this.SCROLL_DIRECTION_RIGHT ? localDate.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() == localDate.with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() ? localDate.minusMonths(1L).with(TemporalAdjusters.firstDayOfMonth()) : localDate.with(TemporalAdjusters.firstDayOfMonth()) : localDate.plusMonths(1L).with(TemporalAdjusters.firstDayOfMonth());
                Intrinsics.checkNotNull(localDate);
            } else if (i == 2) {
                localDate = this.scrollDirection == this.SCROLL_DIRECTION_RIGHT ? localDate.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() == localDate.with(TemporalAdjusters.firstDayOfYear()).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() ? localDate.minusYears(1L).with(TemporalAdjusters.firstDayOfYear()) : localDate.with(TemporalAdjusters.firstDayOfYear()) : localDate.plusYears(1L).with(TemporalAdjusters.firstDayOfYear());
                Intrinsics.checkNotNull(localDate);
            }
        }
        return localDate.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    private final int getMotoIndexFromYearChar(long curTime) {
        LocalDate localDateWith;
        LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(curTime), ZoneId.systemDefault()).toLocalDate();
        if (this.scrollDirection == this.SCROLL_DIRECTION_RIGHT) {
            int year = localDate.getYear();
            int monthValue = localDate.getMonthValue();
            LocalDate localDate2 = localDate.with(TemporalAdjusters.firstDayOfYear()).atStartOfDay().toLocalDate();
            localDateWith = (year == localDate2.getYear() && monthValue == localDate2.getMonthValue()) ? localDate.minusYears(1L).with(TemporalAdjusters.firstDayOfYear()) : localDate.with(TemporalAdjusters.firstDayOfYear());
            Intrinsics.checkNotNull(localDateWith);
        } else {
            localDateWith = localDate.plusYears(1L).with(TemporalAdjusters.firstDayOfYear());
            Intrinsics.checkNotNull(localDateWith);
        }
        LocalDateTime localDateTimeAtStartOfDay = localDate.atStartOfDay();
        Intrinsics.checkNotNullExpressionValue(localDateTimeAtStartOfDay, "atStartOfDay(...)");
        LocalDateTime localDateTimeAtStartOfDay2 = localDateWith.atStartOfDay();
        Intrinsics.checkNotNullExpressionValue(localDateTimeAtStartOfDay2, "atStartOfDay(...)");
        return monthDiff(localDateTimeAtStartOfDay, localDateTimeAtStartOfDay2);
    }

    private final int monthDiff(LocalDateTime dt1, LocalDateTime dt2) {
        int monthValue = dt1.getMonthValue();
        return ((dt2.getYear() - dt1.getYear()) * 12) + (dt2.getMonthValue() - monthValue);
    }

    public final float a(BaseChart chart) {
        return h(chart, ((float) Math.rint(chart.getLowestVisibleX() + chart.getExtraXAxisSpace())) - chart.getExtraXAxisSpace());
    }

    /* renamed from: b, reason: from getter */
    public final int getIndex() {
        return this.Index;
    }

    public final boolean c() {
        int i = this.scrollDirection;
        if (i != this.SCROLL_DIRECTION_RIGHT || this.canScrollPrevious) {
            return i == this.SCROLL_DIRECTION_LEFT && !this.canScrollNext;
        }
        return true;
    }

    public final void d(boolean z) {
        this.canScrollNext = z;
    }

    public final void e(boolean z) {
        this.canScrollPrevious = z;
    }

    public final void f(int i) {
        this.Index = i;
    }

    public final void g(float f) {
        this.lowX = f;
    }

    @Override // com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener
    public float getAdjustStopPosition() {
        T t = this.mChart;
        BaseChart baseChart = t instanceof BaseChart ? (BaseChart) t : null;
        if (baseChart == null) {
            return 0.0f;
        }
        stopDeceleration();
        float fA = a(baseChart);
        OnChartGestureListener onChartGestureListener = baseChart.getOnChartGestureListener();
        SimpleChartGestureListener simpleChartGestureListener = onChartGestureListener instanceof SimpleChartGestureListener ? (SimpleChartGestureListener) onChartGestureListener : null;
        if (simpleChartGestureListener != null) {
            simpleChartGestureListener.onScrollStateChanged(ChartScrollState.IDLE);
        }
        return fA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.health.core.widget.charts.listener.HealthBarChartTouchListener
    public float getScrollPage() {
        stopDeceleration();
        T t = this.mChart;
        if (!(t instanceof BaseChart)) {
            return 0.0f;
        }
        Intrinsics.checkNotNull(t, "null cannot be cast to non-null type com.heytap.health.sunshine.ui.chart.BaseChart");
        BaseChart baseChart = (BaseChart) t;
        if (c()) {
            f2b.o("HChartTouchListener", "getScrollPage blocked, direction=" + this.scrollDirection);
            return a(baseChart);
        }
        if (this.timeUnit != 2) {
            LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli((long) ((((float) Math.ceil(((BarLineChartBase) this.mChart).getLowestVisibleX())) + baseChart.getXStart() + baseChart.getExtraXAxisSpace()) * baseChart.getXAxisTimeUnit().getUnit())), ZoneId.systemDefault()).toLocalDate();
            Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
            return h(baseChart, (float) ((baseChart.getXAxisTimeUnit().timeStampToUnitDouble(calculateTime(localDate, true)) - baseChart.getExtraXAxisSpace()) - baseChart.getXStart()));
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast((int) (baseChart.getLowestVisibleX() + baseChart.getExtraXAxisSpace()), 0);
        for (T t2 : ((CombinedData) baseChart.getData()).getDataSets()) {
            if (t2 instanceof BarDataSet) {
                BarDataSet barDataSet = (BarDataSet) t2;
                if (barDataSet.getEntryCount() == 0) {
                    return 0.0f;
                }
                iCoerceAtLeast = RangesKt.coerceAtMost(iCoerceAtLeast, barDataSet.getEntryCount() - 1);
                if (((BarEntry) barDataSet.getEntryForIndex(iCoerceAtLeast)) != null) {
                    Object data = ((BarEntry) barDataSet.getEntryForIndex(iCoerceAtLeast)).getData();
                    Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
                    int motoIndexFromYearChar = getMotoIndexFromYearChar(((TimeStampedData) data).getTimestamp());
                    f2b.o("HChartTouchListener", "offX:" + motoIndexFromYearChar);
                    iCoerceAtLeast += motoIndexFromYearChar;
                }
            }
        }
        return h(baseChart, iCoerceAtLeast - baseChart.getExtraXAxisSpace());
    }

    public final float h(BaseChart chart, float target) {
        this.lowX = xtl.a.b(target, chart.getXChartMin(), chart.getXChartMax(), chart.getVisibleXRange());
        this.Index = RangesKt.coerceAtLeast((int) Math.rint(r6 + chart.getExtraXAxisSpace()), 0);
        return this.lowX;
    }

    public final void scrollToNextPage(boolean left) {
        if (!left || this.canScrollNext) {
            if (left || this.canScrollPrevious) {
                this.scrollDirection = left ? this.SCROLL_DIRECTION_LEFT : this.SCROLL_DIRECTION_RIGHT;
                scrollToNextPage(this.duration);
            }
        }
    }

    public HChartTouchListener(@Nullable LifecycleOwner lifecycleOwner, @Nullable BarLineChartBase<? extends BarLineScatterCandleBubbleData<? extends IBarLineScatterCandleBubbleDataSet<? extends Entry>>> barLineChartBase, @Nullable Matrix matrix, float f, int i, int i2) {
        super(lifecycleOwner, barLineChartBase, matrix, f, i2);
        this.timeUnit = i;
        this.lowX = -0.5f;
        this.canScrollPrevious = true;
        this.canScrollNext = true;
    }
}
