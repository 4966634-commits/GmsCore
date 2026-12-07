package com.heytap.health.sleep.week.card;

import android.text.format.DateFormat;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.heytap.health.base.R$string;
import com.heytap.health.core.widget.charts.SleepBarChart;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.ChartScrollState;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.sleep.disturb.viewmodel.DisturbWeekViewModel;
import com.heytap.health.sleep.listener.SleepHistoryChartTouchListener;
import com.heytap.health.sleep.model.SleepSameViewModel;
import com.heytap.health.sleep.snore.week.viewmodel.SnoreWeekViewModel;
import com.heytap.health.sleep.view.SleepCustBarChart;
import com.heytap.health.sleep.week.SleepHistoryWeekFragment;
import com.heytap.health.sleep.week.viewmodel.SleepWeekViewModel;
import com.oplus.aiunit.vision.a7j;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.j55;
import com.oplus.aiunit.vision.kwi;
import com.oplus.aiunit.vision.lxi;
import com.oplus.aiunit.vision.ofj;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.qfj;
import com.oplus.aiunit.vision.vgp;
import com.oplus.aiunit.vision.wv8;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjuster;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 22\u00020\u0001:\u00013B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\nJ\u000f\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\nJ\u001f\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020.0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00064"}, d2 = {"Lcom/heytap/health/sleep/week/card/a;", "Lcom/heytap/health/sleep/week/card/SleepBaseViewPageCard;", "Lcom/heytap/health/sleep/week/SleepHistoryWeekFragment;", "mFragment", "", "chartCardPosition", "<init>", "(Lcom/heytap/health/sleep/week/SleepHistoryWeekFragment;I)V", "", "w0", "()V", "N", "Ljava/time/LocalDate;", "date", ExifInterface.GPS_DIRECTION_TRUE, "(Ljava/time/LocalDate;)V", "", "startAni", "v", "(Z)V", "t0", "s0", "", "startTime", "endTime", "y0", "(JJ)V", "R", "Lcom/heytap/health/sleep/week/SleepHistoryWeekFragment;", "Lcom/heytap/health/sleep/week/viewmodel/SleepWeekViewModel;", ExifInterface.LONGITUDE_WEST, "Lcom/heytap/health/sleep/week/viewmodel/SleepWeekViewModel;", "viewModel", "Lcom/heytap/health/sleep/snore/week/viewmodel/SnoreWeekViewModel;", "X", "Lcom/heytap/health/sleep/snore/week/viewmodel/SnoreWeekViewModel;", "snoreWeekViewModel", "Lcom/heytap/health/sleep/disturb/viewmodel/DisturbWeekViewModel;", "Y", "Lcom/heytap/health/sleep/disturb/viewmodel/DisturbWeekViewModel;", "disturbWeekViewModel", "Lcom/heytap/health/sleep/model/SleepSameViewModel;", "Z", "Lcom/heytap/health/sleep/model/SleepSameViewModel;", "sameViewModel", "Landroidx/lifecycle/Observer;", "Lcom/oplus/aiunit/vision/lxi;", "d0", "Landroidx/lifecycle/Observer;", "sleepDataComparedBeanObserver", "e0", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class a extends SleepBaseViewPageCard {
    public static final int f0 = 8;

    /* renamed from: R, reason: from kotlin metadata */
    @NotNull
    public final SleepHistoryWeekFragment mFragment;

    /* renamed from: W, reason: from kotlin metadata */
    public SleepWeekViewModel viewModel;

    /* renamed from: X, reason: from kotlin metadata */
    public SnoreWeekViewModel snoreWeekViewModel;

    /* renamed from: Y, reason: from kotlin metadata */
    public DisturbWeekViewModel disturbWeekViewModel;

    /* renamed from: Z, reason: from kotlin metadata */
    public SleepSameViewModel sameViewModel;

    /* renamed from: d0, reason: from kotlin metadata */
    @NotNull
    public final Observer<lxi> sleepDataComparedBeanObserver;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/sleep/week/card/a$b", "Lcom/heytap/health/core/widget/charts/listener/SimpleChartGestureListener;", "Lcom/heytap/health/core/widget/charts/data/ChartScrollState;", "state", "", "onScrollStateChanged", "(Lcom/heytap/health/core/widget/charts/data/ChartScrollState;)V", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends SimpleChartGestureListener {
        public b() {
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener
        public void onScrollStateChanged(ChartScrollState state) {
            Intrinsics.checkNotNullParameter(state, "state");
            if (!a.this.getIsNotData() && state == ChartScrollState.IDLE) {
                ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
                long lowestVisibleValueX = (long) ((a.this.w().getLowestVisibleValueX() + a.this.w().getBarWidth() + a.this.w().getExtraXAxisSpace()) * a.this.w().getXAxisTimeUnit().getUnit());
                long highestVisibleValueX = (long) (a.this.w().getHighestVisibleValueX() * a.this.w().getXAxisTimeUnit().getUnit());
                long epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(lowestVisibleValueX), zoneIdSystemDefault).toLocalDate().atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
                long epochMilli2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(highestVisibleValueX), zoneIdSystemDefault).toLocalDate().atStartOfDay().plusDays(1L).atZone(zoneIdSystemDefault).toInstant().toEpochMilli() - 1000;
                f2b.o("SleepWeekChartCard", "chart gesture startTime: " + ((Object) DateFormat.format("yyyy/MM/dd HH:mm:ss", epochMilli)) + ",endTime: " + ((Object) DateFormat.format("yyyy/MM/dd HH:mm:ss", epochMilli2)));
                if (a.this.getChartLowestVisibleTime() == epochMilli && a.this.getChartHighestVisibleTime() == epochMilli2) {
                    return;
                }
                a.this.Z(epochMilli);
                a.this.Y(epochMilli2);
                a aVar = a.this;
                wv8 wv8Var = wv8.a;
                aVar.c0(wv8Var.o(epochMilli));
                a.this.b0(wv8Var.n(epochMilli));
                a.this.w().h(epochMilli, epochMilli2, false);
                a.this.o0();
                a.this.v(false);
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public c(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull SleepHistoryWeekFragment mFragment, int i) {
        super(mFragment, i);
        Intrinsics.checkNotNullParameter(mFragment, "mFragment");
        this.mFragment = mFragment;
        this.sleepDataComparedBeanObserver = new Observer() { // from class: com.oplus.aiunit.vision.zfj
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                com.heytap.health.sleep.week.card.a.A0(this.i, (lxi) obj);
            }
        };
    }

    public static final void A0(a aVar, lxi sleepDataComparedBean) {
        ofj afterSleepTimeData;
        ofj afterSleepTimeData2;
        Intrinsics.checkNotNullParameter(sleepDataComparedBean, "sleepDataComparedBean");
        qfj sleepTimeComparedBean = sleepDataComparedBean.getSleepTimeComparedBean();
        int totalSleepAverageTime = (sleepTimeComparedBean == null || (afterSleepTimeData2 = sleepTimeComparedBean.getAfterSleepTimeData()) == null) ? 0 : afterSleepTimeData2.getTotalSleepAverageTime();
        if (totalSleepAverageTime > 0) {
            aVar.L().setVisibility(0);
            aVar.K().setVisibility(8);
            aVar.L().setText(j55.d(totalSleepAverageTime, 34.0f, 0, true, 0));
        } else {
            aVar.L().setVisibility(8);
            aVar.K().setVisibility(0);
        }
        qfj sleepTimeComparedBean2 = sleepDataComparedBean.getSleepTimeComparedBean();
        if (((sleepTimeComparedBean2 == null || (afterSleepTimeData = sleepTimeComparedBean2.getAfterSleepTimeData()) == null) ? 0 : afterSleepTimeData.getTotalRemSleepAverageTime()) > 0) {
            aVar.G().setVisibility(0);
        } else {
            aVar.G().setVisibility(8);
        }
    }

    public static final String u0(a aVar, int i, double d) {
        long unit = (long) (d * aVar.w().getXAxisTimeUnit().getUnit());
        return op9.b(unit, System.currentTimeMillis()) ? aVar.mFragment.getString(R$string.lib_base_chart_today) : vgp.e(unit);
    }

    private final void w0() {
        SleepWeekViewModel sleepWeekViewModel;
        FragmentActivity fragmentActivityRequireActivity = this.mFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.viewModel = (SleepWeekViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(SleepWeekViewModel.class);
        FragmentActivity fragmentActivityRequireActivity2 = this.mFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
        this.snoreWeekViewModel = (SnoreWeekViewModel) new ViewModelProvider(fragmentActivityRequireActivity2).get(SnoreWeekViewModel.class);
        FragmentActivity fragmentActivityRequireActivity3 = this.mFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
        this.disturbWeekViewModel = (DisturbWeekViewModel) new ViewModelProvider(fragmentActivityRequireActivity3).get(DisturbWeekViewModel.class);
        FragmentActivity fragmentActivityRequireActivity4 = this.mFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity4, "requireActivity(...)");
        this.sameViewModel = (SleepSameViewModel) new ViewModelProvider(fragmentActivityRequireActivity4).get(SleepSameViewModel.class);
        SleepWeekViewModel sleepWeekViewModel2 = this.viewModel;
        if (sleepWeekViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sleepWeekViewModel2 = null;
        }
        sleepWeekViewModel2.w().observe(this.mFragment.requireActivity(), new c(new Function1() { // from class: com.oplus.aiunit.vision.bgj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return com.heytap.health.sleep.week.card.a.x0(this.i, (kwi) obj);
            }
        }));
        SleepWeekViewModel sleepWeekViewModel3 = this.viewModel;
        if (sleepWeekViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sleepWeekViewModel3 = null;
        }
        sleepWeekViewModel3.x().observe(this.mFragment.requireActivity(), this.sleepDataComparedBeanObserver);
        SleepWeekViewModel sleepWeekViewModel4 = this.viewModel;
        if (sleepWeekViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sleepWeekViewModel = null;
        } else {
            sleepWeekViewModel = sleepWeekViewModel4;
        }
        sleepWeekViewModel.u(SlicePageUtil.CHART_DETAILS_SLEEP_START_TIME, wv8.a.n(System.currentTimeMillis()), 0);
    }

    public static final Unit x0(a aVar, kwi kwiVar) {
        long jI = aVar.I() > 0 ? aVar.I() : kwiVar.getChartLowestVisibleTime();
        long chartHighestVisibleTime = aVar.I() > 0 ? 604799000 + jI : kwiVar.getChartHighestVisibleTime();
        aVar.i0(kwiVar);
        aVar.X(kwiVar.getChartStartTime());
        aVar.W(kwiVar.getChartEndTime());
        wv8 wv8Var = wv8.a;
        aVar.c0(wv8Var.o(jI));
        aVar.b0(wv8Var.n(jI));
        aVar.Z(jI);
        aVar.Y(chartHighestVisibleTime);
        aVar.h0(kwiVar.getIsShowNullChart());
        SleepCustBarChart sleepCustBarChartW = aVar.w();
        sleepCustBarChartW.setExtraXAxisSpace((1 - sleepCustBarChartW.getBarWidth()) / 2);
        sleepCustBarChartW.setTimeXAxisMinimum(aVar.w().getXAxisTimeUnit().timeStampToUnitDouble(kwiVar.getChartStartTime()));
        sleepCustBarChartW.setTimeXAxisMaximum(aVar.w().getXAxisTimeUnit().timeStampToUnitDouble(kwiVar.getChartEndTime()));
        sleepCustBarChartW.setVisibleXRange(6.0f, 6.0f);
        aVar.w().moveToDataX((aVar.w().getXAxisTimeUnit().timeStampToUnitDouble(jI) - sleepCustBarChartW.getExtraXAxisSpace()) - (sleepCustBarChartW.getBarWidth() / r7));
        sleepCustBarChartW.setChartData(kwiVar.e());
        sleepCustBarChartW.setVisibility(0);
        BaseYAxisRenderer.LinePosition linePosition = BaseYAxisRenderer.LinePosition.CUSTOM_DP;
        sleepCustBarChartW.setGridLineEndPos(linePosition, 16.0f);
        sleepCustBarChartW.setGridLineStartPos(linePosition, 16.0f);
        sleepCustBarChartW.setGridLinePos(new float[]{UIUtil.dip(sleepCustBarChartW.getContext(), 16.0f), oth.e(sleepCustBarChartW.getContext()) - UIUtil.dip(sleepCustBarChartW.getContext(), 36.0f)});
        sleepCustBarChartW.h(aVar.getChartLowestVisibleTime(), aVar.getChartHighestVisibleTime(), false);
        aVar.H().setVisibility(8);
        aVar.v(true);
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.sleep.week.card.SleepBaseViewPageCard
    public void N() {
        CommonMarkerView commonMarkerView = new CommonMarkerView(w().getContext(), new a7j(w().getContext()));
        commonMarkerView.setChartView(w());
        a0(new SleepHistoryChartTouchListener(this.mFragment.getActivity(), w(), w().getViewPortHandler().getMatrixTouch(), 3.0f, 0));
        SleepCustBarChart sleepCustBarChartW = w();
        sleepCustBarChartW.initLifecycle(this.mFragment);
        sleepCustBarChartW.setOnTouchListener((ChartTouchListener) D());
        sleepCustBarChartW.setStyle(SleepBarChart.Style.WEEK);
        sleepCustBarChartW.setXAxisTimeUnit(TimeUnit.DAY);
        sleepCustBarChartW.setBarWidth(0.43f);
        sleepCustBarChartW.setXAxisLabelCount(7);
        sleepCustBarChartW.setRadius(2.0f);
        sleepCustBarChartW.getXAxis().setGranularity(1.0f);
        sleepCustBarChartW.setMarker(commonMarkerView);
        sleepCustBarChartW.getAxisRight().setYOffset(10.0f);
        sleepCustBarChartW.getXAxis().setYOffset(8.0f);
        sleepCustBarChartW.customOffsetsEnabled(true, false, true, true);
        sleepCustBarChartW.setOffsets(16.0f, 0.0f, 36.0f, 30.0f);
        sleepCustBarChartW.setVisibility(4);
        sleepCustBarChartW.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.agj
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return com.heytap.health.sleep.week.card.a.u0(this.a, i, d);
            }
        });
        w().setOnChartGestureListener(new b());
        w0();
    }

    @Override // com.heytap.health.sleep.week.card.SleepBaseViewPageCard
    public void T(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        Z(date.with((TemporalAdjuster) DayOfWeek.MONDAY).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli());
        Y(LocalDateTime.ofInstant(Instant.ofEpochMilli(getChartLowestVisibleTime()), zoneIdSystemDefault).toLocalDate().atStartOfDay().plusDays(7L).atZone(zoneIdSystemDefault).toInstant().toEpochMilli() - 1000);
        w().moveToDataX((w().getXAxisTimeUnit().timeStampToUnitDouble(getChartLowestVisibleTime()) - w().getExtraXAxisSpace()) - (w().getBarWidth() / 2));
        w().h(getChartLowestVisibleTime(), getChartHighestVisibleTime(), false);
        wv8 wv8Var = wv8.a;
        f2b.o("SleepWeekChartCard", "onClickDateCallBack:Lowest:" + wv8Var.x(getChartLowestVisibleTime(), "yyyy/MM/dd HH:mm:ss") + "Highest:" + wv8Var.x(getChartHighestVisibleTime(), "yyyy/MM/dd HH:mm:ss"));
        v(true);
    }

    public void s0() {
        Lifecycle lifecycle;
        FragmentActivity activity = this.mFragment.getActivity();
        if (((activity == null || (lifecycle = activity.getLifecycle()) == null) ? null : lifecycle.getState()) != Lifecycle.State.RESUMED) {
            return;
        }
        w().animateWaveY(7);
    }

    public final void t0() {
        if (getIsNeedCalibrationChart()) {
            g0(false);
            ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
            long epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli((long) ((w().getLowestVisibleValueX() + w().getBarWidth() + w().getExtraXAxisSpace()) * w().getXAxisTimeUnit().getUnit())), zoneIdSystemDefault).toLocalDate().atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
            if (epochMilli != getChartLowestVisibleTime()) {
                f2b.o("SleepWeekChartCard", "calibrationChartVisibleRange :" + getChartLowestVisibleTime() + ", :" + epochMilli);
                w().moveToDataX((w().getXAxisTimeUnit().timeStampToUnitDouble(getChartLowestVisibleTime()) - ((double) w().getExtraXAxisSpace())) - ((double) (w().getBarWidth() / ((float) 2))));
                w().h(getChartLowestVisibleTime(), getChartHighestVisibleTime(), false);
                w().highlightValue(null);
                w().j = -1;
                o0();
            }
        }
    }

    @Override // com.heytap.health.sleep.week.card.SleepBaseViewPageCard
    public void v(boolean startAni) {
        SleepWeekViewModel sleepWeekViewModel;
        if (getSleepChartDataBean() != null) {
            y0(getChartLowestVisibleTime(), getChartHighestVisibleTime());
            SleepWeekViewModel sleepWeekViewModel2 = this.viewModel;
            DisturbWeekViewModel disturbWeekViewModel = null;
            if (sleepWeekViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                sleepWeekViewModel = null;
            } else {
                sleepWeekViewModel = sleepWeekViewModel2;
            }
            long chartLowestVisibleTime = getChartLowestVisibleTime();
            long chartHighestVisibleTime = getChartHighestVisibleTime();
            kwi sleepChartDataBean = getSleepChartDataBean();
            Intrinsics.checkNotNull(sleepChartDataBean);
            sleepWeekViewModel.t(chartLowestVisibleTime, chartHighestVisibleTime, sleepChartDataBean.f());
            SleepWeekViewModel sleepWeekViewModel3 = this.viewModel;
            if (sleepWeekViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                sleepWeekViewModel3 = null;
            }
            sleepWeekViewModel3.v(getChartLowestVisibleTime(), getChartHighestVisibleTime());
            SnoreWeekViewModel snoreWeekViewModel = this.snoreWeekViewModel;
            if (snoreWeekViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("snoreWeekViewModel");
                snoreWeekViewModel = null;
            }
            snoreWeekViewModel.t(getChartLowestVisibleTime(), getChartHighestVisibleTime());
            DisturbWeekViewModel disturbWeekViewModel2 = this.disturbWeekViewModel;
            if (disturbWeekViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disturbWeekViewModel");
            } else {
                disturbWeekViewModel = disturbWeekViewModel2;
            }
            disturbWeekViewModel.K(getChartLowestVisibleTime(), getChartHighestVisibleTime());
        }
        if (startAni) {
            w().animateWaveY(7);
        }
    }

    public final void y0(long startTime, long endTime) {
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        if (LocalDateTime.ofInstant(Instant.ofEpochMilli(startTime), zoneIdSystemDefault).toLocalDate().getYear() == LocalDateTime.ofInstant(Instant.ofEpochMilli(System.currentTimeMillis()), zoneIdSystemDefault).toLocalDate().getYear()) {
            wv8 wv8Var = wv8.a;
            d0(startTime, endTime, wv8Var.x(startTime, "MMM-dd") + "-" + wv8Var.x(endTime, "MMM-dd"));
            return;
        }
        wv8 wv8Var2 = wv8.a;
        d0(startTime, endTime, wv8Var2.x(startTime, "yyy-MMM-dd") + "-" + wv8Var2.x(endTime, "yyy-MMM-dd"));
    }
}
