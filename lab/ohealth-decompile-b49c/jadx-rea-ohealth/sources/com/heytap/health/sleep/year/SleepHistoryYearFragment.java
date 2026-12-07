package com.heytap.health.sleep.year;

import android.text.format.DateFormat;
import androidx.camera.video.AudioStats;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.heytap.health.core.widget.charts.SleepBarChart;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.ChartScrollState;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.healthbase.util.HealthFrgType;
import com.heytap.health.sleep.SleepHistoryBaseFragment;
import com.heytap.health.sleep.listener.SleepHistoryChartTouchListener;
import com.heytap.health.sleep.model.SleepSameViewModel;
import com.heytap.health.sleep.view.SleepCustBarChart;
import com.heytap.health.sleep.week.card.SleepQualityCard;
import com.heytap.health.sleep.year.SleepHistoryYearFragment;
import com.heytap.health.sleep.year.viewmodel.SleepYearViewModel;
import com.oplus.aiunit.vision.a7j;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.j55;
import com.oplus.aiunit.vision.kwi;
import com.oplus.aiunit.vision.ofj;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.ss8;
import com.oplus.aiunit.vision.ufj;
import com.oplus.aiunit.vision.wv8;
import com.oplus.aiunit.vision.z45;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0003R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006,"}, d2 = {"Lcom/heytap/health/sleep/year/SleepHistoryYearFragment;", "Lcom/heytap/health/sleep/SleepHistoryBaseFragment;", "<init>", "()V", "", "startAni", "", "t2", "(Z)V", "", "startTime", "endTime", "z2", "(JJ)V", "S0", "", "Lcom/oplus/aiunit/vision/ss8;", "A0", "()Ljava/util/List;", "initData", "Ljava/time/LocalDate;", "date", "e1", "(Ljava/time/LocalDate;)V", "t0", "Lcom/heytap/health/sleep/week/card/SleepQualityCard;", "Q", "Lcom/heytap/health/sleep/week/card/SleepQualityCard;", "sleepQualityCard", "Lcom/heytap/health/sleep/year/viewmodel/SleepYearViewModel;", "R", "Lcom/heytap/health/sleep/year/viewmodel/SleepYearViewModel;", "viewModel", "Lcom/heytap/health/sleep/model/SleepSameViewModel;", ExifInterface.LONGITUDE_WEST, "Lcom/heytap/health/sleep/model/SleepSameViewModel;", "sameViewModel", "Landroidx/lifecycle/Observer;", "Lcom/oplus/aiunit/vision/ufj;", "X", "Landroidx/lifecycle/Observer;", "sleepTimeMonthBeanObserver", "Y", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SleepHistoryYearFragment extends SleepHistoryBaseFragment {
    public static final int Z = 8;

    /* renamed from: Q, reason: from kotlin metadata */
    public SleepQualityCard sleepQualityCard;

    /* renamed from: R, reason: from kotlin metadata */
    public SleepYearViewModel viewModel;

    /* renamed from: W, reason: from kotlin metadata */
    public SleepSameViewModel sameViewModel;

    /* renamed from: X, reason: from kotlin metadata */
    @NotNull
    public final Observer<ufj> sleepTimeMonthBeanObserver = new Observer() { // from class: com.oplus.aiunit.vision.t5j
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            SleepHistoryYearFragment.B2(this.i, (ufj) obj);
        }
    };

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/sleep/year/SleepHistoryYearFragment$b", "Lcom/heytap/health/core/widget/charts/listener/SimpleChartGestureListener;", "Lcom/heytap/health/core/widget/charts/data/ChartScrollState;", "state", "", "onScrollStateChanged", "(Lcom/heytap/health/core/widget/charts/data/ChartScrollState;)V", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends SimpleChartGestureListener {
        public final /* synthetic */ ZoneId b;

        public b(ZoneId zoneId) {
            this.b = zoneId;
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener
        public void onScrollStateChanged(ChartScrollState state) {
            Intrinsics.checkNotNullParameter(state, "state");
            if (!SleepHistoryYearFragment.this.getIsNotData() && state == ChartScrollState.IDLE) {
                int iRoundToInt = MathKt.roundToInt((float) (SleepHistoryYearFragment.this.u0().getLowestVisibleValueX() + SleepHistoryYearFragment.this.u0().getBarWidth() + SleepHistoryYearFragment.this.u0().getExtraXAxisSpace()));
                kwi sleepChartDataBean = SleepHistoryYearFragment.this.getSleepChartDataBean();
                Intrinsics.checkNotNull(sleepChartDataBean);
                long epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(sleepChartDataBean.e().get(iRoundToInt).getTimestamp()), this.b).toLocalDate().with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay().atZone(this.b).toInstant().toEpochMilli();
                long epochMilli2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(epochMilli), this.b).plusYears(1L).toLocalDate().atStartOfDay().atZone(this.b).toInstant().toEpochMilli() - 1000;
                f2b.o("SleepHistoryYearFragment", "chart gesture startTime: " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", epochMilli)) + ",endTime: " + ((Object) DateFormat.format("yyyy/MM/dd:HH:mm:ss", epochMilli2)));
                if (SleepHistoryYearFragment.this.getChartLowestVisibleTime() == epochMilli && SleepHistoryYearFragment.this.getChartHighestVisibleTime() == epochMilli2) {
                    return;
                }
                SleepHistoryYearFragment.this.o1(epochMilli);
                SleepHistoryYearFragment.this.n1(epochMilli2);
                SleepHistoryYearFragment.this.u0().h(SleepHistoryYearFragment.this.getChartLowestVisibleTime(), SleepHistoryYearFragment.this.getChartHighestVisibleTime(), false);
                SleepHistoryYearFragment.this.N1();
                SleepHistoryYearFragment.this.t2(false);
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

    public static final void B2(SleepHistoryYearFragment sleepHistoryYearFragment, ufj sleepTimeMonthBean) {
        Intrinsics.checkNotNullParameter(sleepTimeMonthBean, "sleepTimeMonthBean");
        ofj curSleepTimeData = sleepTimeMonthBean.getCurSleepTimeData();
        int totalSleepAverageTime = curSleepTimeData != null ? curSleepTimeData.getTotalSleepAverageTime() : 0;
        if (totalSleepAverageTime > 0) {
            sleepHistoryYearFragment.Q0().setVisibility(0);
            sleepHistoryYearFragment.P0().setVisibility(8);
            sleepHistoryYearFragment.Q0().setText(j55.d(totalSleepAverageTime, 34.0f, 0, true, 0));
        } else {
            sleepHistoryYearFragment.Q0().setVisibility(8);
            sleepHistoryYearFragment.P0().setVisibility(0);
        }
        ofj curSleepTimeData2 = sleepTimeMonthBean.getCurSleepTimeData();
        if ((curSleepTimeData2 != null ? curSleepTimeData2.getTotalRemSleepAverageTime() : 0) > 0) {
            sleepHistoryYearFragment.G0().setVisibility(0);
        } else {
            sleepHistoryYearFragment.G0().setVisibility(8);
        }
        SleepQualityCard sleepQualityCard = sleepHistoryYearFragment.sleepQualityCard;
        if (sleepQualityCard == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sleepQualityCard");
            sleepQualityCard = null;
        }
        sleepQualityCard.u(sleepTimeMonthBean.getCurSleepTimeData());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t2(boolean startAni) {
        z2(getChartLowestVisibleTime(), getChartHighestVisibleTime());
        SleepYearViewModel sleepYearViewModel = this.viewModel;
        if (sleepYearViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sleepYearViewModel = null;
        }
        SleepYearViewModel sleepYearViewModel2 = sleepYearViewModel;
        long chartLowestVisibleTime = getChartLowestVisibleTime();
        long chartHighestVisibleTime = getChartHighestVisibleTime();
        kwi sleepChartDataBean = getSleepChartDataBean();
        Intrinsics.checkNotNull(sleepChartDataBean);
        sleepYearViewModel2.o(chartLowestVisibleTime, chartHighestVisibleTime, sleepChartDataBean.f());
        if (startAni) {
            u0().animateWaveY(12);
        }
    }

    public static final String w2(SleepHistoryYearFragment sleepHistoryYearFragment, ZoneId zoneId, int i, double d) {
        int i2 = (int) d;
        if (i2 < 0) {
            return "";
        }
        kwi sleepChartDataBean = sleepHistoryYearFragment.getSleepChartDataBean();
        Intrinsics.checkNotNull(sleepChartDataBean);
        if (sleepChartDataBean.e().size() <= i2) {
            return "";
        }
        kwi sleepChartDataBean2 = sleepHistoryYearFragment.getSleepChartDataBean();
        Intrinsics.checkNotNull(sleepChartDataBean2);
        long timestamp = sleepChartDataBean2.e().get(i2).getTimestamp();
        return i == 0 ? wv8.a.q(timestamp, "MMM") : c3d.h(LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), zoneId).toLocalDate().getMonthValue());
    }

    public static final Unit x2(SleepHistoryYearFragment sleepHistoryYearFragment, kwi kwiVar) {
        long chartLowestVisibleTime;
        long chartHighestVisibleTime;
        if (sleepHistoryYearFragment.I0() > 0) {
            int size = kwiVar.e().size();
            for (int i = 0; i < size; i++) {
                if (kwiVar.e().get(i).getTimestamp() == sleepHistoryYearFragment.I0()) {
                    kwiVar.i(i);
                }
            }
            chartLowestVisibleTime = sleepHistoryYearFragment.I0();
        } else {
            chartLowestVisibleTime = kwiVar.getChartLowestVisibleTime();
        }
        sleepHistoryYearFragment.o1(chartLowestVisibleTime);
        if (sleepHistoryYearFragment.I0() > 0) {
            LocalDateTime localDateTimeAtStartOfDay = z45.t(sleepHistoryYearFragment.getChartLowestVisibleTime()).plusYears(1L).atStartOfDay();
            Intrinsics.checkNotNullExpressionValue(localDateTimeAtStartOfDay, "atStartOfDay(...)");
            chartHighestVisibleTime = z45.y(localDateTimeAtStartOfDay) - 1000;
        } else {
            chartHighestVisibleTime = kwiVar.getChartHighestVisibleTime();
        }
        sleepHistoryYearFragment.n1(chartHighestVisibleTime);
        sleepHistoryYearFragment.z1(kwiVar);
        sleepHistoryYearFragment.k1(kwiVar.getChartStartTime());
        sleepHistoryYearFragment.j1(kwiVar.getChartEndTime());
        sleepHistoryYearFragment.u1(kwiVar.getIsShowNullChart());
        sleepHistoryYearFragment.H0().setVisibility(8);
        SleepCustBarChart sleepCustBarChartU0 = sleepHistoryYearFragment.u0();
        sleepCustBarChartU0.setExtraXAxisSpace((1 - sleepCustBarChartU0.getBarWidth()) / 2);
        sleepCustBarChartU0.setTimeXAxisMinimum(AudioStats.AUDIO_AMPLITUDE_NONE);
        sleepCustBarChartU0.setTimeXAxisMaximum(kwiVar.e().size() - 1);
        sleepCustBarChartU0.setVisibleXRange(11.0f, 11.0f);
        sleepCustBarChartU0.setVisibility(0);
        BaseYAxisRenderer.LinePosition linePosition = BaseYAxisRenderer.LinePosition.CUSTOM_DP;
        sleepCustBarChartU0.setGridLineEndPos(linePosition, 16.0f);
        sleepCustBarChartU0.setGridLineStartPos(linePosition, 16.0f);
        sleepCustBarChartU0.setGridLinePos(new float[]{UIUtil.dip(sleepCustBarChartU0.getContext(), 16.0f), oth.e(sleepCustBarChartU0.getContext()) - UIUtil.dip(sleepCustBarChartU0.getContext(), 36.0f)});
        sleepCustBarChartU0.moveToDataX(kwiVar.getValidLastDataIndex() - sleepCustBarChartU0.getBarWidth());
        sleepCustBarChartU0.setChartData(kwiVar.e(), false);
        sleepCustBarChartU0.h(sleepHistoryYearFragment.getChartLowestVisibleTime(), sleepHistoryYearFragment.getChartHighestVisibleTime(), false);
        sleepHistoryYearFragment.t2(true);
        return Unit.INSTANCE;
    }

    private final void z2(long startTime, long endTime) {
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        if (LocalDateTime.ofInstant(Instant.ofEpochMilli(startTime), zoneIdSystemDefault).toLocalDate().getYear() == LocalDateTime.ofInstant(Instant.ofEpochMilli(endTime), zoneIdSystemDefault).toLocalDate().getYear()) {
            r1(startTime, endTime, wv8.a.x(startTime, "yyy"));
            return;
        }
        wv8 wv8Var = wv8.a;
        r1(startTime, endTime, wv8Var.x(startTime, "yyyMMM") + "-" + wv8Var.x(endTime, "yyyMMM"));
    }

    @Override // com.heytap.health.sleep.SleepHistoryBaseFragment
    @NotNull
    public List<ss8> A0() {
        this.sleepQualityCard = new SleepQualityCard(this, HealthFrgType.YEAR);
        ArrayList arrayList = new ArrayList();
        SleepQualityCard sleepQualityCard = this.sleepQualityCard;
        SleepQualityCard sleepQualityCard2 = null;
        if (sleepQualityCard == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sleepQualityCard");
            sleepQualityCard = null;
        }
        sleepQualityCard.x(8);
        SleepQualityCard sleepQualityCard3 = this.sleepQualityCard;
        if (sleepQualityCard3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sleepQualityCard");
        } else {
            sleepQualityCard2 = sleepQualityCard3;
        }
        arrayList.add(sleepQualityCard2);
        return arrayList;
    }

    @Override // com.heytap.health.sleep.SleepHistoryBaseFragment
    public void S0() {
        a7j a7jVar = new a7j(u0().getContext());
        a7jVar.b("yyyMMM");
        CommonMarkerView commonMarkerView = new CommonMarkerView(u0().getContext(), a7jVar);
        final ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        commonMarkerView.setChartView(u0());
        q1(new SleepHistoryChartTouchListener(getActivity(), u0(), u0().getViewPortHandler().getMatrixTouch(), 3.0f, 2));
        SleepCustBarChart sleepCustBarChartU0 = u0();
        sleepCustBarChartU0.initLifecycle(this);
        sleepCustBarChartU0.setOnTouchListener((ChartTouchListener) F0());
        sleepCustBarChartU0.setStyle(SleepBarChart.Style.YEAR);
        sleepCustBarChartU0.setBarWidth(0.5f, sleepCustBarChartU0.getContext());
        sleepCustBarChartU0.setRadius(2.0f);
        sleepCustBarChartU0.getXAxis().setLabelCount(12, true);
        sleepCustBarChartU0.setForceGranularity(true);
        sleepCustBarChartU0.getXAxis().setGranularity(1.0f);
        sleepCustBarChartU0.enableFormatXLabelFromLowX();
        sleepCustBarChartU0.setMarker(commonMarkerView);
        sleepCustBarChartU0.getAxisRight().setYOffset(10.0f);
        sleepCustBarChartU0.getXAxis().setYOffset(8.0f);
        sleepCustBarChartU0.customOffsetsEnabled(true, false, true, true);
        sleepCustBarChartU0.setOffsets(16.0f, 0.0f, 36.0f, 30.0f);
        sleepCustBarChartU0.setVisibility(4);
        sleepCustBarChartU0.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.u5j
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return SleepHistoryYearFragment.w2(this.a, zoneIdSystemDefault, i, d);
            }
        });
        u0().setOnChartGestureListener(new b(zoneIdSystemDefault));
    }

    @Override // com.heytap.health.sleep.SleepHistoryBaseFragment
    public void e1(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        o1(date.with(TemporalAdjusters.firstDayOfYear()).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli());
        n1(date.plusYears(1L).with(TemporalAdjusters.firstDayOfYear()).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli() - 1000);
        wv8 wv8Var = wv8.a;
        int iE = wv8Var.e(wv8Var.i(getBorderStartTime()), wv8Var.i(getChartLowestVisibleTime()));
        u0().moveToDataX((iE - u0().getExtraXAxisSpace()) - (u0().getBarWidth() / 2));
        u0().h(getChartLowestVisibleTime(), getChartHighestVisibleTime(), false);
        f2b.o("SleepHistoryYearFragment", "onClickDateCallBack:Lowest:" + wv8Var.x(getChartLowestVisibleTime(), "yyyy/MM/dd HH:mm:ss") + "Highest:" + wv8Var.x(getChartHighestVisibleTime(), "yyyy/MM/dd HH:mm:ss") + "index:" + iE);
        t2(true);
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        SleepYearViewModel sleepYearViewModel;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.viewModel = (SleepYearViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(SleepYearViewModel.class);
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
        this.sameViewModel = (SleepSameViewModel) new ViewModelProvider(fragmentActivityRequireActivity2).get(SleepSameViewModel.class);
        SleepYearViewModel sleepYearViewModel2 = this.viewModel;
        if (sleepYearViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sleepYearViewModel2 = null;
        }
        sleepYearViewModel2.r().observe(requireActivity(), new c(new Function1() { // from class: com.oplus.aiunit.vision.s5j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepHistoryYearFragment.x2(this.i, (kwi) obj);
            }
        }));
        SleepYearViewModel sleepYearViewModel3 = this.viewModel;
        if (sleepYearViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sleepYearViewModel3 = null;
        }
        sleepYearViewModel3.s().observe(requireActivity(), this.sleepTimeMonthBeanObserver);
        SleepYearViewModel sleepYearViewModel4 = this.viewModel;
        if (sleepYearViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sleepYearViewModel = null;
        } else {
            sleepYearViewModel = sleepYearViewModel4;
        }
        sleepYearViewModel.p(SlicePageUtil.CHART_DETAILS_SLEEP_START_TIME, wv8.a.n(System.currentTimeMillis()), 0, null);
    }

    @Override // com.heytap.health.sleep.SleepHistoryBaseFragment
    public void t0() {
        Lifecycle lifecycle;
        FragmentActivity activity = getActivity();
        if (((activity == null || (lifecycle = activity.getLifecycle()) == null) ? null : lifecycle.getState()) != Lifecycle.State.RESUMED) {
            return;
        }
        u0().animateWaveY(12);
    }
}
