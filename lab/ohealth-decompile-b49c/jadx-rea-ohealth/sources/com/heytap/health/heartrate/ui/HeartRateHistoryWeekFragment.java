package com.heytap.health.heartrate.ui;

import android.view.View;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.heytap.health.base.R$string;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.ChartScrollState;
import com.heytap.health.core.widget.charts.data.HeartRateCandleEntry;
import com.heytap.health.core.widget.charts.data.TimeStampedCandleEntry;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener;
import com.heytap.health.healthbase.util.HealthFrgType;
import com.heytap.health.heartrate.ui.HeartRateHistoryWeekFragment;
import com.heytap.health.heartrate.utils.ChartTimeUnit;
import com.heytap.health.heartrate.viewmodel.HeartRateCardViewModel;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.u79;
import com.oplus.aiunit.vision.vgp;
import java.time.DayOfWeek;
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
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0006H\u0016¢\u0006\u0004\b$\u0010%J\u001f\u0010&\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0006H\u0016¢\u0006\u0004\b&\u0010%J\u001f\u0010'\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010\u000bJ'\u0010)\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u0012H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u001fH\u0016¢\u0006\u0004\b+\u0010!R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020-0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/heytap/health/heartrate/ui/HeartRateHistoryWeekFragment;", "Lcom/heytap/health/heartrate/ui/HeartRateNonDayBaseFragment;", "<init>", "()V", "", "r4", "", "startTime", "endTime", "", "m4", "(JJ)Ljava/lang/String;", "C4", "(JJ)V", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "", "skip", "z1", "(JJZ)V", "timestamp", "A0", "(J)J", "W0", "i1", "z2", "Lcom/heytap/health/heartrate/viewmodel/HeartRateCardViewModel;", "w0", "()Lcom/heytap/health/heartrate/viewmodel/HeartRateCardViewModel;", "", "y0", "()I", "curStartTime", "curEndTime", "T2", "(JJ)J", "S2", "v3", "isCurrent", "U2", "(JJZ)Ljava/lang/String;", "V0", "Landroidx/lifecycle/Observer;", "Lcom/oplus/aiunit/vision/u79;", "o0", "Landroidx/lifecycle/Observer;", "mObserverDetailData", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HeartRateHistoryWeekFragment extends HeartRateNonDayBaseFragment {

    /* renamed from: o0, reason: from kotlin metadata */
    @NotNull
    public final Observer<u79> mObserverDetailData = new Observer() { // from class: com.oplus.aiunit.vision.p69
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            HeartRateHistoryWeekFragment.z4(this.i, (u79) obj);
        }
    };

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/heartrate/ui/HeartRateHistoryWeekFragment$a", "Lcom/heytap/health/core/widget/charts/listener/SimpleChartGestureListener;", "Lcom/heytap/health/core/widget/charts/data/ChartScrollState;", "state", "", "onScrollStateChanged", "(Lcom/heytap/health/core/widget/charts/data/ChartScrollState;)V", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends SimpleChartGestureListener {
        public a() {
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener
        public void onScrollStateChanged(ChartScrollState state) {
            Intrinsics.checkNotNullParameter(state, "state");
            if (state == ChartScrollState.IDLE && !HeartRateHistoryWeekFragment.this.getIsNotData()) {
                long lowestVisibleValueX = (long) ((HeartRateHistoryWeekFragment.this.c3().getLowestVisibleValueX() + HeartRateHistoryWeekFragment.this.c3().getBarWidth() + HeartRateHistoryWeekFragment.this.c3().getExtraXAxisSpace()) * HeartRateHistoryWeekFragment.this.c3().getXAxisTimeUnit().getUnit());
                long highestVisibleValueX = (long) ((HeartRateHistoryWeekFragment.this.c3().getHighestVisibleValueX() - HeartRateHistoryWeekFragment.this.c3().getExtraXAxisSpace()) * HeartRateHistoryWeekFragment.this.c3().getXAxisTimeUnit().getUnit());
                long epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(lowestVisibleValueX), ZoneId.systemDefault()).toLocalDate().atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
                long epochMilli2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(highestVisibleValueX), ZoneId.systemDefault()).toLocalDate().atStartOfDay().plusDays(1L).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1000;
                if (HeartRateHistoryWeekFragment.this.getMLastStartTime() == epochMilli && HeartRateHistoryWeekFragment.this.getMLastEndTime() == epochMilli2) {
                    return;
                }
                HeartRateHistoryWeekFragment heartRateHistoryWeekFragment = HeartRateHistoryWeekFragment.this;
                heartRateHistoryWeekFragment.A1(epochMilli < heartRateHistoryWeekFragment.getMLastStartTime());
                HeartRateHistoryWeekFragment.this.z1(epochMilli, epochMilli2, false);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/health/heartrate/ui/HeartRateHistoryWeekFragment$b", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends MarkerViewValueFormatter {
        public b() {
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getContentLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            if (!(entry instanceof HeartRateCandleEntry) || !HeartRateHistoryWeekFragment.this.c3().isCandleMode()) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(HeartRateHistoryWeekFragment.this.a3(), Arrays.copyOf(new Object[]{Integer.valueOf((int) entry.getY())}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            }
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            HeartRateCandleEntry heartRateCandleEntry = (HeartRateCandleEntry) entry;
            String str2 = String.format(HeartRateHistoryWeekFragment.this.Y2(), Arrays.copyOf(new Object[]{Integer.valueOf((int) heartRateCandleEntry.getLow()), Integer.valueOf((int) heartRateCandleEntry.getHigh())}, 2));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getTitleLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            if (entry.getData() instanceof TimeStampedData) {
                Object data = entry.getData();
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
                String strD = op9.d(((TimeStampedData) data).getTimestamp(), "yyyMMMd");
                Intrinsics.checkNotNullExpressionValue(strD, "localeDateFormat(...)");
                return strD;
            }
            if (!(entry.getData() instanceof TimeStampedCandleEntry)) {
                return "";
            }
            Object data2 = entry.getData();
            Intrinsics.checkNotNull(data2, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedCandleEntry");
            String strD2 = op9.d(((TimeStampedCandleEntry) data2).getTimestamp(), "yyyMMMd");
            Intrinsics.checkNotNullExpressionValue(strD2, "localeDateFormat(...)");
            return strD2;
        }
    }

    private final void C4(long startTime, long endTime) {
        N1(m4(startTime, endTime), startTime > getMBorderStartTime(), endTime < getMEndTime());
    }

    private final String m4(long startTime, long endTime) {
        String str = LocalDateTime.ofInstant(Instant.ofEpochMilli(startTime), ZoneId.systemDefault()).toLocalDate().getYear() != LocalDate.now(ZoneId.systemDefault()).getYear() ? "yyyMMMd" : "MMMd";
        return op9.d(startTime, str) + "-" + op9.d(endTime, str);
    }

    private final void r4() {
        c3().setXAxisTimeUnit(TimeUnit.DAY);
        CommonMarkerView commonMarkerView = new CommonMarkerView(c3().getContext(), new b());
        c3().setMarker(commonMarkerView);
        commonMarkerView.setChartView(c3());
        c3().setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.q69
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return HeartRateHistoryWeekFragment.w4(this.a, i, d);
            }
        });
        c3().setXAxisLabelCount(7, true);
        c3().getXAxis().setGranularity(1.0f);
        c3().setHighlightPerTapEnabled(true);
        c3().setYAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.r69
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return HeartRateHistoryWeekFragment.x4(i, d);
            }
        });
        c3().setOnChartGestureListener(new a());
        c3().setOnlyDrawLine(false, true);
    }

    public static final String w4(HeartRateHistoryWeekFragment heartRateHistoryWeekFragment, int i, double d) {
        long unit = (long) (d * heartRateHistoryWeekFragment.c3().getXAxisTimeUnit().getUnit());
        return op9.b(unit, System.currentTimeMillis()) ? heartRateHistoryWeekFragment.getString(R$string.lib_base_chart_today) : vgp.e(unit);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String x4(int i, double d) {
        return c3d.h((int) d);
    }

    public static final void z4(HeartRateHistoryWeekFragment heartRateHistoryWeekFragment, u79 heartRateChartDataBean) {
        Intrinsics.checkNotNullParameter(heartRateChartDataBean, "heartRateChartDataBean");
        heartRateHistoryWeekFragment.h4(heartRateChartDataBean.h());
        heartRateHistoryWeekFragment.R1(heartRateChartDataBean.b());
        heartRateHistoryWeekFragment.C4(heartRateHistoryWeekFragment.getMLastStartTime(), heartRateHistoryWeekFragment.getMLastEndTime());
        heartRateHistoryWeekFragment.c3().setBarWidth(0.5f);
        heartRateHistoryWeekFragment.c3().setExtraXAxisSpace((1 - heartRateHistoryWeekFragment.c3().getBarWidth()) / 2);
        heartRateHistoryWeekFragment.c3().setTimeXAxisMinimum(heartRateHistoryWeekFragment.getMBorderStartTime());
        heartRateHistoryWeekFragment.c3().setTimeXAxisMaximum(heartRateHistoryWeekFragment.getMEndTime());
        heartRateHistoryWeekFragment.c3().setVisibleXRange(6.0f, 6.0f);
        heartRateHistoryWeekFragment.c3().setEntryData(CollectionsKt.emptyList(), heartRateChartDataBean.f(), true);
        if (!heartRateHistoryWeekFragment.getMSelected()) {
            heartRateHistoryWeekFragment.P3();
        }
        heartRateHistoryWeekFragment.M3((heartRateHistoryWeekFragment.c3().getXAxisTimeUnit().timeStampToUnitDouble(heartRateHistoryWeekFragment.getMDefaultShowStartTime()) - (heartRateHistoryWeekFragment.c3().getBarWidth() / r3)) - heartRateHistoryWeekFragment.c3().getExtraXAxisSpace());
        heartRateHistoryWeekFragment.m3().s(heartRateChartDataBean, heartRateHistoryWeekFragment.y0());
        heartRateHistoryWeekFragment.q3().s(heartRateChartDataBean, heartRateHistoryWeekFragment.y0());
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment
    public long A0(long timestamp) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault()).toLocalDate().with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY)).atStartOfDay(ZoneId.systemDefault()).plusDays(1L).toInstant().toEpochMilli() - 1000;
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateNonDayBaseFragment
    public long S2(long curStartTime, long curEndTime) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(curStartTime), ZoneId.systemDefault()).toLocalDate().atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1000;
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateNonDayBaseFragment
    public long T2(long curStartTime, long curEndTime) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(curStartTime), ZoneId.systemDefault()).minusDays(7L).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateNonDayBaseFragment
    @NotNull
    public String U2(long startTime, long endTime, boolean isCurrent) {
        LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(startTime), ZoneId.systemDefault()).toLocalDate();
        if (localDate.getDayOfWeek().getValue() != localDate.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)).getDayOfWeek().getValue()) {
            return v3(startTime, endTime);
        }
        if (isCurrent) {
            String string = getString(com.heytap.health.heartrate.R$string.health_heart_rate_current_week);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = getString(com.heytap.health.heartrate.R$string.health_heart_rate_last_week);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment
    public int V0() {
        return 2;
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment
    public long W0(long timestamp) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault()).toLocalDate().with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment
    public long i1(long timestamp) {
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault()).toLocalDate().with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateNonDayBaseFragment, com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment, com.heytap.health.base.base.BaseFragment
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.initView(view);
        b3().setHealthFrgType(HealthFrgType.WEEK);
        r4();
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateNonDayBaseFragment
    @NotNull
    public String v3(long startTime, long endTime) {
        if (LocalDateTime.ofInstant(Instant.ofEpochMilli(startTime), ZoneId.systemDefault()).getYear() != LocalDateTime.ofInstant(Instant.ofEpochMilli(endTime), ZoneId.systemDefault()).getYear()) {
            return op9.d(startTime, "yyyMMMd") + "-" + op9.d(endTime, "yyyMMMd");
        }
        return op9.d(startTime, "MMMd") + "-" + op9.d(endTime, "MMMd");
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment
    @NotNull
    public HeartRateCardViewModel w0() {
        return (HeartRateCardViewModel) ViewModelProviders.of(this).get(HeartRateCardViewModel.class);
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment
    public int y0() {
        return ChartTimeUnit.WEEK.getTimeUnit();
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
        C4(startTime, endTime);
        U0().D(startTime, endTime).observe(this, h3());
        b3().e(startTime, endTime);
        if (skip) {
            float f = 2;
            c3().moveToDataX((c3().getXAxisTimeUnit().timeStampToUnitDouble(getMLastStartTime()) - (c3().getBarWidth() / f)) - c3().getExtraXAxisSpace());
            c3().animateWaveY(Float.valueOf((float) (((c3().getXAxisTimeUnit().timeStampToUnitDouble(startTime) - c3().getxStart()) - (c3().getBarWidth() / f)) - c3().getExtraXAxisSpace())), Float.valueOf((float) ((c3().getXAxisTimeUnit().timeStampToUnitDouble(endTime) - c3().getxStart()) + (c3().getBarWidth() / f) + c3().getExtraXAxisSpace())));
        }
    }

    @Override // com.heytap.health.heartrate.ui.HeartRateHistoryBaseFragment
    public void z2() {
        m2(getMDefaultShowStartTime());
        h2(getMDefaultShowEndTime());
        U0().F().observe(this, this.mObserverDetailData);
        U0().C(getMStartTime(), getMEndTime(), 4, getMDefaultEmptyChartStartTime(), HealthFrgType.WEEK);
        U0().D(getMLastStartTime(), getMLastEndTime()).observe(this, h3());
        b3().e(getMLastStartTime(), getMLastEndTime());
        C4(getMLastStartTime(), getMLastEndTime());
    }
}
