package com.heytap.health.sleep.month;

import android.text.format.DateFormat;
import android.view.MotionEvent;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.heytap.health.core.widget.charts.SleepBarChart;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.ChartScrollState;
import com.heytap.health.core.widget.charts.data.SleepBarData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.healthbase.util.HealthFrgType;
import com.heytap.health.sleep.SleepHistoryBaseFragment;
import com.heytap.health.sleep.listener.SleepHistoryChartTouchListener;
import com.heytap.health.sleep.model.SleepSameViewModel;
import com.heytap.health.sleep.month.SleepHistoryMonthFragment;
import com.heytap.health.sleep.month.viewmodel.SleepMonthViewModel;
import com.heytap.health.sleep.view.SleepCustBarChart;
import com.heytap.health.sleep.week.card.SleepQualityCard;
import com.oplus.aiunit.vision.a7j;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.j55;
import com.oplus.aiunit.vision.kwi;
import com.oplus.aiunit.vision.ofj;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.ss8;
import com.oplus.aiunit.vision.ufj;
import com.oplus.aiunit.vision.wv8;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 /2\u00020\u0001:\u00010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0003J'\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0003J\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u0003R\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020+0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u00061"}, d2 = {"Lcom/heytap/health/sleep/month/SleepHistoryMonthFragment;", "Lcom/heytap/health/sleep/SleepHistoryBaseFragment;", "<init>", "()V", "Landroid/view/MotionEvent;", "motionEvent", "", "B2", "(Landroid/view/MotionEvent;)V", "", "naturalMonth", "w2", "(Z)V", "t2", "", "startTime", "endTime", "E2", "(JJZ)V", "S0", "", "Lcom/oplus/aiunit/vision/ss8;", "A0", "()Ljava/util/List;", "initData", "Ljava/time/LocalDate;", "date", "e1", "(Ljava/time/LocalDate;)V", "t0", "Lcom/heytap/health/sleep/week/card/SleepQualityCard;", "Q", "Lcom/heytap/health/sleep/week/card/SleepQualityCard;", "sleepQualityCard", "Lcom/heytap/health/sleep/month/viewmodel/SleepMonthViewModel;", "R", "Lcom/heytap/health/sleep/month/viewmodel/SleepMonthViewModel;", "viewModel", "Lcom/heytap/health/sleep/model/SleepSameViewModel;", ExifInterface.LONGITUDE_WEST, "Lcom/heytap/health/sleep/model/SleepSameViewModel;", "sameViewModel", "Landroidx/lifecycle/Observer;", "Lcom/oplus/aiunit/vision/ufj;", "X", "Landroidx/lifecycle/Observer;", "sleepTimeMonthBeanObserver", "Y", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SleepHistoryMonthFragment extends SleepHistoryBaseFragment {
    public static final int Z = 8;

    /* renamed from: Q, reason: from kotlin metadata */
    public SleepQualityCard sleepQualityCard;

    /* renamed from: R, reason: from kotlin metadata */
    public SleepMonthViewModel viewModel;

    /* renamed from: W, reason: from kotlin metadata */
    public SleepSameViewModel sameViewModel;

    /* renamed from: X, reason: from kotlin metadata */
    @NotNull
    public final Observer<ufj> sleepTimeMonthBeanObserver = new Observer() { // from class: com.oplus.aiunit.vision.g5j
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            SleepHistoryMonthFragment.G2(this.i, (ufj) obj);
        }
    };

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"com/heytap/health/sleep/month/SleepHistoryMonthFragment$b", "Lcom/heytap/health/core/widget/charts/listener/SimpleChartGestureListener;", "Lcom/heytap/health/core/widget/charts/data/ChartScrollState;", "state", "", "onScrollStateChanged", "(Lcom/heytap/health/core/widget/charts/data/ChartScrollState;)V", "Landroid/view/MotionEvent;", "motionEvent", "onChartSingleTapped", "(Landroid/view/MotionEvent;)V", "onChartLongPressed", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends SimpleChartGestureListener {
        public b() {
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener, com.github.mikephil.charting.listener.OnChartGestureListener
        public void onChartLongPressed(MotionEvent motionEvent) {
            super.onChartLongPressed(motionEvent);
            if (motionEvent != null) {
                SleepHistoryMonthFragment.this.B2(motionEvent);
            }
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener, com.github.mikephil.charting.listener.OnChartGestureListener
        public void onChartSingleTapped(MotionEvent motionEvent) {
            super.onChartSingleTapped(motionEvent);
            if (motionEvent != null) {
                SleepHistoryMonthFragment.this.B2(motionEvent);
            }
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener
        public void onScrollStateChanged(ChartScrollState state) {
            boolean z;
            Intrinsics.checkNotNullParameter(state, "state");
            if (!SleepHistoryMonthFragment.this.getIsNotData() && state == ChartScrollState.IDLE) {
                ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
                long lowestVisibleValueX = (long) ((SleepHistoryMonthFragment.this.u0().getLowestVisibleValueX() + SleepHistoryMonthFragment.this.u0().getBarWidth() + SleepHistoryMonthFragment.this.u0().getExtraXAxisSpace()) * SleepHistoryMonthFragment.this.u0().getXAxisTimeUnit().getUnit());
                long highestVisibleValueX = (long) (SleepHistoryMonthFragment.this.u0().getHighestVisibleValueX() * SleepHistoryMonthFragment.this.u0().getXAxisTimeUnit().getUnit());
                long epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(lowestVisibleValueX), zoneIdSystemDefault).toLocalDate().atStartOfDay().atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
                long epochMilli2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(highestVisibleValueX), zoneIdSystemDefault).toLocalDate().atStartOfDay().plusDays(1L).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1000;
                f2b.o("SleepHistoryMonthFragment", "chart gesture startTime: " + ((Object) DateFormat.format("yyyy/MM/dd HH:mm:ss", epochMilli)) + ",endTime: " + ((Object) DateFormat.format("yyyy/MM/dd HH:mm:ss", epochMilli2)));
                wv8 wv8Var = wv8.a;
                if (wv8Var.v(epochMilli)) {
                    epochMilli2 = wv8Var.k(epochMilli);
                    z = true;
                } else {
                    z = false;
                }
                if (epochMilli == SleepHistoryMonthFragment.this.getChartLowestVisibleTime() && epochMilli2 == SleepHistoryMonthFragment.this.getChartHighestVisibleTime()) {
                    return;
                }
                SleepHistoryMonthFragment.this.o1(epochMilli);
                SleepHistoryMonthFragment.this.n1(epochMilli2);
                SleepHistoryMonthFragment.this.u0().h(SleepHistoryMonthFragment.this.getChartLowestVisibleTime(), SleepHistoryMonthFragment.this.getChartHighestVisibleTime(), false);
                SleepHistoryMonthFragment.this.N1();
                SleepHistoryMonthFragment.this.w2(z);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void B2(MotionEvent motionEvent) {
        LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(getChartLowestVisibleTime()), ZoneId.systemDefault()).toLocalDate();
        if (u0().isLastBarNotEnabled() && localDate != null && localDate.getDayOfMonth() == 1 && u0().getData() != 0) {
            Entry entryForHighlight = ((BarData) u0().getData()).getEntryForHighlight(u0().getHighlightByTouchPoint(motionEvent.getX(), motionEvent.getY()));
            if (entryForHighlight instanceof BarEntry) {
                BarEntry barEntry = (BarEntry) entryForHighlight;
                if (barEntry.getData() != null) {
                    Object data = barEntry.getData();
                    Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.SleepBarData");
                    if (LocalDateTime.ofInstant(Instant.ofEpochMilli(((SleepBarData) data).getTimestamp()), ZoneId.systemDefault()).toLocalDate().getMonthValue() != localDate.getMonthValue()) {
                        u0().setHighlightPerTapEnabled(false);
                        return;
                    }
                }
            }
        }
        u0().setHighlightPerTapEnabled(true);
        u0().setHighlightPerDragEnabled(false);
    }

    private final void E2(long startTime, long endTime, boolean naturalMonth) {
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        if (naturalMonth) {
            r1(startTime, LocalDateTime.ofInstant(Instant.ofEpochMilli(startTime), zoneIdSystemDefault).toLocalDate().plusDays(31L).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli() - 1, wv8.a.x(startTime, "yyyMMM"));
            return;
        }
        if (LocalDateTime.ofInstant(Instant.ofEpochMilli(startTime), zoneIdSystemDefault).toLocalDate().getYear() == LocalDateTime.ofInstant(Instant.ofEpochMilli(System.currentTimeMillis()), zoneIdSystemDefault).toLocalDate().getYear()) {
            wv8 wv8Var = wv8.a;
            r1(startTime, endTime, wv8Var.x(startTime, "MMM-dd") + "-" + wv8Var.x(endTime, "MMM-dd"));
            return;
        }
        wv8 wv8Var2 = wv8.a;
        r1(startTime, endTime, wv8Var2.x(startTime, "yyy-MMM-dd") + "-" + wv8Var2.x(endTime, "yyy-MMM-dd"));
    }

    public static final void G2(SleepHistoryMonthFragment sleepHistoryMonthFragment, ufj sleepTimeMonthBean) {
        Intrinsics.checkNotNullParameter(sleepTimeMonthBean, "sleepTimeMonthBean");
        ofj curSleepTimeData = sleepTimeMonthBean.getCurSleepTimeData();
        int totalSleepAverageTime = curSleepTimeData != null ? curSleepTimeData.getTotalSleepAverageTime() : 0;
        if (totalSleepAverageTime > 0) {
            sleepHistoryMonthFragment.Q0().setVisibility(0);
            sleepHistoryMonthFragment.P0().setVisibility(8);
            sleepHistoryMonthFragment.Q0().setText(j55.d(totalSleepAverageTime, 34.0f, 0, true, 0));
        } else {
            sleepHistoryMonthFragment.Q0().setVisibility(8);
            sleepHistoryMonthFragment.P0().setVisibility(0);
        }
        ofj curSleepTimeData2 = sleepTimeMonthBean.getCurSleepTimeData();
        if ((curSleepTimeData2 != null ? curSleepTimeData2.getTotalRemSleepAverageTime() : 0) > 0) {
            sleepHistoryMonthFragment.G0().setVisibility(0);
        } else {
            sleepHistoryMonthFragment.G0().setVisibility(8);
        }
        SleepQualityCard sleepQualityCard = sleepHistoryMonthFragment.sleepQualityCard;
        if (sleepQualityCard == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sleepQualityCard");
            sleepQualityCard = null;
        }
        sleepQualityCard.u(sleepTimeMonthBean.getCurSleepTimeData());
    }

    private final void t2() {
        u0().animateWaveY(31);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w2(boolean naturalMonth) {
        E2(getChartLowestVisibleTime(), getChartHighestVisibleTime(), naturalMonth);
        SleepMonthViewModel sleepMonthViewModel = this.viewModel;
        if (sleepMonthViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sleepMonthViewModel = null;
        }
        long chartLowestVisibleTime = getChartLowestVisibleTime();
        long chartHighestVisibleTime = getChartHighestVisibleTime();
        kwi sleepChartDataBean = getSleepChartDataBean();
        Intrinsics.checkNotNull(sleepChartDataBean);
        sleepMonthViewModel.p(chartLowestVisibleTime, chartHighestVisibleTime, sleepChartDataBean.f());
    }

    public static final String x2(SleepHistoryMonthFragment sleepHistoryMonthFragment, int i, double d) {
        return wv8.a.q((long) (d * sleepHistoryMonthFragment.u0().getXAxisTimeUnit().getUnit()), "d");
    }

    public static final Unit z2(SleepHistoryMonthFragment sleepHistoryMonthFragment, kwi kwiVar) {
        boolean z;
        sleepHistoryMonthFragment.o1(sleepHistoryMonthFragment.I0() > 0 ? sleepHistoryMonthFragment.I0() : kwiVar.getChartLowestVisibleTime());
        sleepHistoryMonthFragment.z1(kwiVar);
        sleepHistoryMonthFragment.k1(kwiVar.getChartStartTime());
        sleepHistoryMonthFragment.j1(kwiVar.getChartEndTime());
        sleepHistoryMonthFragment.u1(kwiVar.getIsShowNullChart());
        sleepHistoryMonthFragment.H0().setVisibility(8);
        wv8 wv8Var = wv8.a;
        if (wv8Var.v(sleepHistoryMonthFragment.getChartLowestVisibleTime())) {
            sleepHistoryMonthFragment.n1(wv8Var.k(sleepHistoryMonthFragment.getChartLowestVisibleTime()));
            z = true;
        } else {
            sleepHistoryMonthFragment.n1(kwiVar.getChartHighestVisibleTime());
            z = false;
        }
        SleepCustBarChart sleepCustBarChartU0 = sleepHistoryMonthFragment.u0();
        sleepCustBarChartU0.setExtraXAxisSpace((1 - sleepCustBarChartU0.getBarWidth()) / 2);
        sleepCustBarChartU0.setTimeXAxisMinimum(sleepHistoryMonthFragment.u0().getXAxisTimeUnit().timeStampToUnitDouble(kwiVar.getChartStartTime()));
        sleepCustBarChartU0.setTimeXAxisMaximum(sleepHistoryMonthFragment.u0().getXAxisTimeUnit().timeStampToUnitDouble(kwiVar.getChartEndTime()));
        sleepCustBarChartU0.setVisibleXRange(30.0f, 30.0f);
        sleepHistoryMonthFragment.u0().moveToDataX((sleepHistoryMonthFragment.u0().getXAxisTimeUnit().timeStampToUnitDouble(sleepHistoryMonthFragment.getChartLowestVisibleTime()) - sleepCustBarChartU0.getExtraXAxisSpace()) - (sleepCustBarChartU0.getBarWidth() / r6));
        sleepCustBarChartU0.setChartData(kwiVar.e());
        sleepCustBarChartU0.setVisibility(0);
        BaseYAxisRenderer.LinePosition linePosition = BaseYAxisRenderer.LinePosition.CUSTOM_DP;
        sleepCustBarChartU0.setGridLineEndPos(linePosition, 16.0f);
        sleepCustBarChartU0.setGridLineStartPos(linePosition, 16.0f);
        sleepCustBarChartU0.setGridLinePos(new float[]{UIUtil.dip(sleepCustBarChartU0.getContext(), 16.0f), oth.e(sleepCustBarChartU0.getContext()) - UIUtil.dip(sleepCustBarChartU0.getContext(), 36.0f)});
        sleepCustBarChartU0.h(sleepHistoryMonthFragment.getChartLowestVisibleTime(), sleepHistoryMonthFragment.getChartHighestVisibleTime(), false);
        sleepHistoryMonthFragment.t2();
        sleepHistoryMonthFragment.w2(z);
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.sleep.SleepHistoryBaseFragment
    @NotNull
    public List<ss8> A0() {
        this.sleepQualityCard = new SleepQualityCard(this, HealthFrgType.MONTH);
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
        CommonMarkerView commonMarkerView = new CommonMarkerView(u0().getContext(), new a7j(u0().getContext()));
        commonMarkerView.setChartView(u0());
        q1(new SleepHistoryChartTouchListener(getActivity(), u0(), u0().getViewPortHandler().getMatrixTouch(), 3.0f, 1));
        SleepCustBarChart sleepCustBarChartU0 = u0();
        sleepCustBarChartU0.initLifecycle(this);
        sleepCustBarChartU0.setOnTouchListener((ChartTouchListener) F0());
        sleepCustBarChartU0.setStyle(SleepBarChart.Style.MONTH);
        sleepCustBarChartU0.setXAxisTimeUnit(TimeUnit.DAY);
        sleepCustBarChartU0.setBarWidth(0.5f, sleepCustBarChartU0.getContext());
        sleepCustBarChartU0.setRadius(2.0f);
        sleepCustBarChartU0.getXAxis().setLabelCount(11, true);
        sleepCustBarChartU0.setForceGranularity(true);
        sleepCustBarChartU0.getXAxis().setGranularity(3.0f);
        sleepCustBarChartU0.enableFormatXLabelFromLowX();
        sleepCustBarChartU0.setLstBarNotEnabled(true, -7829368);
        sleepCustBarChartU0.setMarker(commonMarkerView);
        sleepCustBarChartU0.getAxisRight().setYOffset(10.0f);
        sleepCustBarChartU0.getXAxis().setYOffset(8.0f);
        sleepCustBarChartU0.customOffsetsEnabled(true, false, true, true);
        sleepCustBarChartU0.setOffsets(16.0f, 0.0f, 36.0f, 30.0f);
        sleepCustBarChartU0.setVisibility(4);
        sleepCustBarChartU0.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.i5j
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return SleepHistoryMonthFragment.x2(this.a, i, d);
            }
        });
        u0().setOnChartGestureListener(new b());
    }

    @Override // com.heytap.health.sleep.SleepHistoryBaseFragment
    public void e1(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        o1(date.with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli());
        n1(date.plusMonths(1L).with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay().atZone(zoneIdSystemDefault).toInstant().toEpochMilli() - 1);
        u0().moveToDataX((u0().getXAxisTimeUnit().timeStampToUnitDouble(getChartLowestVisibleTime()) - u0().getExtraXAxisSpace()) - (u0().getBarWidth() / 2));
        u0().h(getChartLowestVisibleTime(), getChartHighestVisibleTime(), false);
        wv8 wv8Var = wv8.a;
        f2b.o("SleepHistoryMonthFragment", "onClickDateCallBack:Lowest:" + wv8Var.x(getChartLowestVisibleTime(), "yyyy/MM/dd HH:mm:ss") + "Highest:" + wv8Var.x(getChartHighestVisibleTime(), "yyyy/MM/dd HH:mm:ss"));
        t2();
        w2(wv8Var.v(getChartLowestVisibleTime()));
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        SleepMonthViewModel sleepMonthViewModel;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.viewModel = (SleepMonthViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(SleepMonthViewModel.class);
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
        this.sameViewModel = (SleepSameViewModel) new ViewModelProvider(fragmentActivityRequireActivity2).get(SleepSameViewModel.class);
        SleepMonthViewModel sleepMonthViewModel2 = this.viewModel;
        if (sleepMonthViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sleepMonthViewModel2 = null;
        }
        sleepMonthViewModel2.t().observe(requireActivity(), new c(new Function1() { // from class: com.oplus.aiunit.vision.h5j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepHistoryMonthFragment.z2(this.i, (kwi) obj);
            }
        }));
        SleepMonthViewModel sleepMonthViewModel3 = this.viewModel;
        if (sleepMonthViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sleepMonthViewModel3 = null;
        }
        sleepMonthViewModel3.u().observe(requireActivity(), this.sleepTimeMonthBeanObserver);
        SleepMonthViewModel sleepMonthViewModel4 = this.viewModel;
        if (sleepMonthViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sleepMonthViewModel = null;
        } else {
            sleepMonthViewModel = sleepMonthViewModel4;
        }
        sleepMonthViewModel.s(SlicePageUtil.CHART_DETAILS_SLEEP_START_TIME, wv8.a.n(System.currentTimeMillis()), 0, null);
    }

    @Override // com.heytap.health.sleep.SleepHistoryBaseFragment
    public void t0() {
        Lifecycle lifecycle;
        FragmentActivity activity = getActivity();
        if (((activity == null || (lifecycle = activity.getLifecycle()) == null) ? null : lifecycle.getState()) != Lifecycle.State.RESUMED) {
            return;
        }
        u0().animateWaveY(31);
    }
}
