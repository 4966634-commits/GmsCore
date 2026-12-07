package com.heytap.health.heartrate.ui;

import android.view.View;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.ChartScrollState;
import com.heytap.health.core.widget.charts.data.HeartRateCandleEntry;
import com.heytap.health.core.widget.charts.data.TimeStampedCandleEntry;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener;
import com.heytap.health.healthbase.util.HealthFrgType;
import com.heytap.health.heartrate.ui.HeartRateHistoryYearFragment;
import com.heytap.health.heartrate.utils.ChartTimeUnit;
import com.heytap.health.heartrate.viewmodel.HeartRateCardViewModel;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.u79;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0019\u0010\u0017J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000eH\u0016¢\u0006\u0004\b!\u0010 J\u001f\u0010#\u001a\u00020\"2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u001aH\u0016¢\u0006\u0004\b%\u0010\u001cJ\u001f\u0010&\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020\u001a2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b(\u0010)R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020+0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/heytap/health/heartrate/ui/HeartRateHistoryYearFragment;", "Lcom/heytap/health/heartrate/ui/HeartRateNonDayBaseFragment;", "<init>", "()V", "", "r4", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "z2", "Lcom/heytap/health/heartrate/viewmodel/HeartRateCardViewModel;", "w0", "()Lcom/heytap/health/heartrate/viewmodel/HeartRateCardViewModel;", "", "startTime", "endTime", "", "skip", "z1", "(JJZ)V", "timestamp", "A0", "(J)J", "W0", "i1", "", "y0", "()I", "curStartTime", "curEndTime", "T2", "(JJ)J", "S2", "", "v3", "(JJ)Ljava/lang/String;", "V0", "C4", "(JJ)V", "m4", "(JJ)I", "Landroidx/lifecycle/Observer;", "Lcom/oplus/aiunit/vision/u79;", "o0", "Landroidx/lifecycle/Observer;", "mObserverDetailData", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HeartRateHistoryYearFragment extends HeartRateNonDayBaseFragment {

    /* renamed from: o0, reason: from kotlin metadata */
    @NotNull
    public final Observer<u79> mObserverDetailData = new Observer() { // from class: com.oplus.aiunit.vision.u69
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            HeartRateHistoryYearFragment.z4(this.i, (u79) obj);
        }
    };

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/heartrate/ui/HeartRateHistoryYearFragment$a", "Lcom/heytap/health/core/widget/charts/listener/SimpleChartGestureListener;", "Lcom/heytap/health/core/widget/charts/data/ChartScrollState;", "state", "", "onScrollStateChanged", "(Lcom/heytap/health/core/widget/charts/data/ChartScrollState;)V", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends SimpleChartGestureListener {
        public a() {
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener
        public void onScrollStateChanged(ChartScrollState state) {
            Intrinsics.checkNotNullParameter(state, "state");
            if (state == ChartScrollState.IDLE && !HeartRateHistoryYearFragment.this.getIsNotData()) {
                long epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(HeartRateHistoryYearFragment.this.getMBorderStartTime()), ZoneId.systemDefault()).plusMonths(MathKt.roundToInt(HeartRateHistoryYearFragment.this.c3().getLowestVisibleValueX() + (HeartRateHistoryYearFragment.this.c3().getBarWidth() / 2) + HeartRateHistoryYearFragment.this.c3().getExtraXAxisSpace())).toLocalDate().with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
                long epochMilli2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(epochMilli), ZoneId.systemDefault()).plusYears(1L).toLocalDate().atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1000;
                if (HeartRateHistoryYearFragment.this.getMLastStartTime() == epochMilli && HeartRateHistoryYearFragment.this.getMLastEndTime() == epochMilli2) {
                    return;
                }
                HeartRateHistoryYearFragment heartRateHistoryYearFragment = HeartRateHistoryYearFragment.this;
                heartRateHistoryYearFragment.A1(epochMilli < heartRateHistoryYearFragment.getMLastStartTime());
                HeartRateHistoryYearFragment.this.z1(epochMilli, epochMilli2, false);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/health/heartrate/ui/HeartRateHistoryYearFragment$b", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends MarkerViewValueFormatter {
        public b() {
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getContentLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            if (!(entry instanceof HeartRateCandleEntry) || !HeartRateHistoryYearFragment.this.c3().isCandleMode()) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(HeartRateHistoryYearFragment.this.a3(), Arrays.copyOf(new Object[]{Integer.valueOf((int) entry.getY())}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            }
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            HeartRateCandleEntry heartRateCandleEntry = (HeartRateCandleEntry) entry;
            String str2 = String.format(HeartRateHistoryYearFragment.this.Y2(), Arrays.copyOf(new Object[]{Integer.valueOf((int) heartRateCandleEntry.getLow()), Integer.valueOf((int) heartRateCandleEntry.getHigh())}, 2));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getTitleLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            if (entry.getData() instanceof TimeStampedData) {
                Object data = entry.getData();
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
                String strD = op9.d(((TimeStampedData) data).getTimestamp(), "yyyMMM");
                Intrinsics.checkNotNullExpressionValue(strD, "localeDateFormat(...)");
                return strD;
            }
            if (!(entry.getData() instanceof TimeStampedCandleEntry)) {
                return "";
            }
            Object data2 = entry.getData();
            Intrinsics.checkNotNull(data2, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedCandleEntry");
            String strD2 = op9.d(((TimeStampedCandleEntry) data2).getTimestamp(), "yyyMMM");
            Intrinsics.checkNotNullExpressionValue(strD2, "localeDateFormat(...)");
            return strD2;
        }
    }

    private final void r4() {
        CommonMarkerView commonMarkerView = new CommonMarkerView(c3().getContext(), new b());
        c3().setMarker(commonMarkerView);
        commonMarkerView.setChartView(c3());
        c3().setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.s69
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return HeartRateHistoryYearFragment.w4(this.a, i, d);
            }
        });
        c3().setXAxisLabelCount(12, true);
        c3().getXAxis().setGranularity(1.0f);
        c3().setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.t69
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return HeartRateHistoryYearFragment.x4(i, d);
            }
        });
        c3().setOnChartGestureListener(new a());
        c3().setOnlyDrawLine(false, true);
    }

    public static final String w4(HeartRateHistoryYearFragment heartRateHistoryYearFragment, int i, double d) {
        LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(heartRateHistoryYearFragment.getMStartTime()), ZoneId.systemDefault()).plusMonths(MathKt.roundToInt(d)).toLocalDate();
        return i == 0 ? op9.d(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli(), "MMM") : c3d.h(localDate.getMonthValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String x4(int i, double d) {
        return c3d.h((int) d);
    }

    public static final void z4(HeartRateHistoryYearFragment heartRateHistoryYearFragment, u79 heartRateChartDataBean) {
        Intrinsics.checkNotNullParameter(heartRateChartDataBean, "heartRateChartDataBean");
        heartRateHistoryYearFragment.h4(heartRateChartDataBean.h());
        heartRateHistoryYearFragment.R1(heartRateChartDataBean.b());
        heartRateHistoryYearFragment.C4(heartRateHistoryYearFragment.getMLastStartTime(), heartRateHistoryYearFragment.getMLastEndTime());
        heartRateHistoryYearFragment.c3().setBarWidth(0.5f);
        float f = 2;
        heartRateHistoryYearFragment.c3().setExtraXAxisSpace((1 - heartRateHistoryYearFragment.c3().getBarWidth()) / f);
        heartRateHistoryYearFragment.c3().getXAxis().setAxisMinimum((0 - (heartRateHistoryYearFragment.c3().getBarWidth() / f)) - heartRateHistoryYearFragment.c3().getExtraXAxisSpace());
        heartRateHistoryYearFragment.c3().getXAxis().setAxisMaximum(heartRateHistoryYearFragment.m4(heartRateHistoryYearFragment.getMBorderStartTime(), heartRateHistoryYearFragment.getMEndTime()) + (heartRateHistoryYearFragment.c3().getBarWidth() / f) + heartRateHistoryYearFragment.c3().getExtraXAxisSpace());
        heartRateHistoryYearFragment.c3().setVisibleXRange(11.0f, 11.0f);
        heartRateHistoryYearFragment.c3().setYearEntryData(CollectionsKt.emptyList(), heartRateChartDataBean.f(), heartRateHistoryYearFragment.getMBorderStartTime());
        if (!heartRateHistoryYearFragment.getMSelected()) {
            heartRateHistoryYearFragment.P3();
        }
        heartRateHistoryYearFragment.M3(heartRateHistoryYearFragment.m4(heartRateHistoryYearFragment.getMBorderStartTime(), heartRateHistoryYearFragment.getMLastStartTime()) + (heartRateHistoryYearFragment.c3().getBarWidth() / f) + heartRateHistoryYearFragment.c3().getExtraXAxisSpace());
        heartRateHistoryYearFragment.m3().s(heartRateChartDataBean, heartRateHistoryYearFragment.y0());
        heartRateHistoryYearFragment.q3().s(heartRateChartDataBean, heartRateHistoryYearFragment.y0());
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment
    public long A0(long timestamp) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault()).with(TemporalAdjusters.firstDayOfNextYear()).toLocalDate().atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1000;
    }

    public final void C4(long startTime, long endTime) {
        N1(v3(startTime, endTime), startTime > getMBorderStartTime(), endTime < getMEndTime());
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateNonDayBaseFragment
    public long S2(long curStartTime, long curEndTime) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(curStartTime), ZoneId.systemDefault()).toLocalDate().atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1000;
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateNonDayBaseFragment
    public long T2(long curStartTime, long curEndTime) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(curStartTime), ZoneId.systemDefault()).minusYears(1L).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment
    public int V0() {
        return 4;
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment
    public long W0(long timestamp) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault()).with(TemporalAdjusters.firstDayOfYear()).toLocalDate().atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment
    public long i1(long timestamp) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault()).toLocalDate().with(TemporalAdjusters.firstDayOfYear()).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateNonDayBaseFragment, com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment, com.heytap.health.base.base.BaseFragment
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.initView(view);
        b3().setHealthFrgType(HealthFrgType.YEAR);
        r4();
    }

    public final int m4(long startTime, long endTime) {
        LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(startTime), ZoneId.systemDefault()).toLocalDate();
        LocalDate localDate2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(endTime), ZoneId.systemDefault()).toLocalDate();
        return (((localDate2.getYear() - localDate.getYear()) * 12) + localDate2.getMonthValue()) - localDate.getMonthValue();
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateNonDayBaseFragment
    @NotNull
    public String v3(long startTime, long endTime) {
        if (LocalDateTime.ofInstant(Instant.ofEpochMilli(startTime), ZoneId.systemDefault()).toLocalDate().getYear() == LocalDateTime.ofInstant(Instant.ofEpochMilli(endTime), ZoneId.systemDefault()).toLocalDate().getYear()) {
            String strD = op9.d(startTime, "yyy");
            Intrinsics.checkNotNull(strD);
            return strD;
        }
        return op9.d(startTime, "yyyMMM") + "-" + op9.d(endTime, "yyyMMM");
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment
    @NotNull
    public HeartRateCardViewModel w0() {
        return (HeartRateCardViewModel) ViewModelProviders.of(this).get(HeartRateCardViewModel.class);
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment
    public int y0() {
        return ChartTimeUnit.YEAR.getTimeUnit();
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment
    public void z1(long startTime, long endTime, boolean skip) {
        c3().highlightValue((Highlight) null, true);
        m2(startTime);
        h2(endTime);
        if (getMFirstHighestYValueCount() >= 2) {
            if (c3().getHighestYValueInCandle() >= c3().getLowestYValueInCandle()) {
                c3().c((int) c3().getLowestYValueInCandle(), (int) c3().getHighestYValueInCandle());
            } else {
                c3().setYAxisRightValues(new float[]{40.0f, 80.0f, 120.0f});
            }
        }
        C4(getMLastStartTime(), getMLastEndTime());
        U0().D(startTime, endTime).observe(this, h3());
        b3().e(startTime, endTime);
        if (skip) {
            c3().moveToDataX((m4(getMBorderStartTime(), getMLastStartTime()) - (c3().getBarWidth() / 2)) - c3().getExtraXAxisSpace());
            c3().animateWaveY(Float.valueOf((float) (((m4(getMBorderStartTime(), startTime) - c3().getXStart()) - (c3().getBarWidth() / r1)) - c3().getExtraXAxisSpace())), Float.valueOf((float) ((m4(getMBorderStartTime(), endTime) - c3().getXStart()) + (c3().getBarWidth() / r1) + c3().getExtraXAxisSpace())));
        }
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment
    public void z2() {
        m2(getMDefaultShowStartTime());
        h2(getMDefaultShowEndTime());
        U0().F().observe(this, this.mObserverDetailData);
        U0().C(getMStartTime(), getMEndTime(), 6, getMDefaultEmptyChartStartTime(), HealthFrgType.YEAR);
        U0().D(getMLastStartTime(), getMLastEndTime()).observe(this, h3());
        b3().e(getMLastStartTime(), getMLastEndTime());
        C4(getMLastStartTime(), getMLastEndTime());
    }
}
