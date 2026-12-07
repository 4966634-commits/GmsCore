package com.heytap.health.step.detail.ui.stephistory2.fragment;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.interfaces.datasets.IBarDataSet;
import com.github.mikephil.charting.utils.MPPointD;
import com.heytap.health.base.R$string;
import com.heytap.health.core.widget.charts.HealthTimeXBarChart;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.step.R$id;
import com.heytap.health.step.detail.bean.StepChartType;
import com.heytap.health.step.detail.ui.stephistory2.datamanager.a;
import com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView;
import com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailMonthFrag;
import com.heytap.health.step.detail.ui.stephistory2.view.StepRecycleAttrHelper;
import com.oplus.aiunit.vision.RelativeDateRange;
import com.oplus.aiunit.vision.WeekPair;
import com.oplus.aiunit.vision.a8l;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gsn;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.z45;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.TemporalAdjusters;
import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 <2\u00020\u0001:\u00015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u0003J/\u0010%\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"H\u0016¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020(2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u000fH\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u000fH\u0016¢\u0006\u0004\b+\u0010\u001dJ\u001f\u0010.\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020\u001fH\u0016¢\u0006\u0004\b.\u0010/J\u0019\u00102\u001a\u00020\u00002\b\u00101\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u000fH\u0016¢\u0006\u0004\b4\u0010\u001dJ\u0017\u00105\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b5\u0010\u0016R\u001b\u0010;\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:¨\u0006="}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/fragment/StepDetailMonthFrag;", "Lcom/heytap/health/step/detail/ui/stephistory2/fragment/StepDetailBaseFrag;", "<init>", "()V", "", "w3", "Lcom/heytap/health/core/widget/charts/HealthTimeXBarChart;", "chart", "O3", "(Lcom/heytap/health/core/widget/charts/HealthTimeXBarChart;)V", "", "isPatch", "P3", "(Z)V", "Z3", "Ljava/time/LocalDate;", "startDate", "Lcom/oplus/aiunit/vision/ggp;", "v3", "(Ljava/time/LocalDate;)Lcom/oplus/aiunit/vision/ggp;", "date", "d4", "(Ljava/time/LocalDate;)V", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "initData", "j1", "()Ljava/time/LocalDate;", "G2", "", "lowX", "highX", "", "startTime", "endTime", "Y1", "(FFJJ)V", "endDate", "", "H0", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)Ljava/lang/String;", "k1", "motionX", "motionY", "X1", "(FF)V", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "dialogFragment", "t3", "(Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;)Lcom/heytap/health/step/detail/ui/stephistory2/fragment/StepDetailMonthFrag;", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroidx/recyclerview/widget/RecyclerView;", "C", "Lkotlin/Lazy;", "u3", "()Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "D", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class StepDetailMonthFrag extends StepDetailBaseFrag {

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final Lazy recyclerView = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.cal
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return StepDetailMonthFrag.c4(this.i);
        }
    });

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public b(Function1 function) {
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

    public static final void A3(final StepDetailMonthFrag stepDetailMonthFrag, View view) {
        LocalDate localDateK1 = stepDetailMonthFrag.k1();
        f2b.o("StepDetailMonthFrag", "iv_last switchToStandardWeek");
        a8l chartAttrHelper = stepDetailMonthFrag.getChartAttrHelper();
        if (chartAttrHelper != null) {
            chartAttrHelper.F(stepDetailMonthFrag.V0(), localDateK1, true, new Function5() { // from class: com.oplus.aiunit.vision.jal
                @Override // kotlin.jvm.functions.Function5
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                    return StepDetailMonthFrag.B3(this.i, ((Boolean) obj).booleanValue(), ((Float) obj2).floatValue(), ((Float) obj3).floatValue(), ((Long) obj4).longValue(), ((Long) obj5).longValue());
                }
            });
        }
    }

    public static final Unit B3(final StepDetailMonthFrag stepDetailMonthFrag, final boolean z, float f, float f2, final long j, final long j2) {
        stepDetailMonthFrag.P0(new Function0() { // from class: com.oplus.aiunit.vision.z9l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StepDetailMonthFrag.C3(this.i, z, j, j2);
            }
        });
        stepDetailMonthFrag.Y1(f, f2, j, j2);
        return Unit.INSTANCE;
    }

    public static final Unit C3(StepDetailMonthFrag stepDetailMonthFrag, boolean z, long j, long j2) {
        stepDetailMonthFrag.r1().f(z, stepDetailMonthFrag.H0(z45.t(j), z45.t(j2)));
        return Unit.INSTANCE;
    }

    public static final void E3(final StepDetailMonthFrag stepDetailMonthFrag, View view) {
        LocalDate localDateK1 = stepDetailMonthFrag.k1();
        f2b.o("StepDetailMonthFrag", "iv_next switchToStandardWeek");
        a8l chartAttrHelper = stepDetailMonthFrag.getChartAttrHelper();
        if (chartAttrHelper != null) {
            chartAttrHelper.F(stepDetailMonthFrag.V0(), localDateK1, false, new Function5() { // from class: com.oplus.aiunit.vision.hal
                @Override // kotlin.jvm.functions.Function5
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                    return StepDetailMonthFrag.F3(this.i, ((Boolean) obj).booleanValue(), ((Float) obj2).floatValue(), ((Float) obj3).floatValue(), ((Long) obj4).longValue(), ((Long) obj5).longValue());
                }
            });
        }
    }

    public static final Unit F3(final StepDetailMonthFrag stepDetailMonthFrag, final boolean z, float f, float f2, final long j, final long j2) {
        stepDetailMonthFrag.P0(new Function0() { // from class: com.oplus.aiunit.vision.aal
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StepDetailMonthFrag.M3(this.i, z, j, j2);
            }
        });
        stepDetailMonthFrag.Y1(f, f2, j, j2);
        return Unit.INSTANCE;
    }

    public static final Unit M3(StepDetailMonthFrag stepDetailMonthFrag, boolean z, long j, long j2) {
        stepDetailMonthFrag.r1().f(z, stepDetailMonthFrag.H0(z45.t(j), z45.t(j2)));
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void Q3(StepDetailMonthFrag stepDetailMonthFrag, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        stepDetailMonthFrag.P3(z);
    }

    public static final String V3(HealthTimeXBarChart healthTimeXBarChart, StepDetailMonthFrag stepDetailMonthFrag, int i, double d) {
        long unit = ((long) (d * healthTimeXBarChart.getXAxisTimeUnit().getUnit())) + 1000;
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(unit));
        if (i == 0) {
            return op9.d(unit, "MMMdd");
        }
        if (!op9.b(unit, System.currentTimeMillis())) {
            return c3d.h(calendar.get(5));
        }
        if (stepDetailMonthFrag.getContext() == null) {
            return "";
        }
        String string = stepDetailMonthFrag.getString(R$string.lib_base_chart_today);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String Y3(Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!(it.getData() instanceof TimeStampedData)) {
            return "";
        }
        Object data = it.getData();
        Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
        String strR = com.heytap.health.step.detail.ui.stephistory2.datamanager.b.r(((TimeStampedData) data).getTimestamp());
        Intrinsics.checkNotNull(strR);
        return strR;
    }

    public static final Unit a4(StepDetailMonthFrag stepDetailMonthFrag, ConcurrentHashMap concurrentHashMap) {
        stepDetailMonthFrag.H2(stepDetailMonthFrag.getDataFetchProgress() + 1);
        f2b.o("StepDetailMonthFrag", "month statDataMutLiveData refresh:" + stepDetailMonthFrag.getDataFetchProgress());
        LocalDate localDatePlusDays = z45.t(stepDetailMonthFrag.getJumpTime()).plusDays(30L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
        RelativeDateRange relativeDateRangeL = z45.l(localDatePlusDays);
        f2b.o("StepDetailMonthFrag", "final refresh date:" + relativeDateRangeL);
        StepDetailBaseFrag.z2(stepDetailMonthFrag, new WeekPair(relativeDateRangeL.f(), relativeDateRangeL.e(), relativeDateRangeL.h(), relativeDateRangeL.g()), false, 2, null);
        Q3(stepDetailMonthFrag, false, 1, null);
        StepDetailBaseFrag.s2(stepDetailMonthFrag, relativeDateRangeL.h(), relativeDateRangeL.g(), false, 4, null);
        a8l chartAttrHelper = stepDetailMonthFrag.getChartAttrHelper();
        if (chartAttrHelper != null) {
            chartAttrHelper.e(30);
        }
        StepRecycleAttrHelper stepRecycleAttrHelper = stepDetailMonthFrag.getStepRecycleAttrHelper();
        if (stepRecycleAttrHelper != null) {
            stepRecycleAttrHelper.y();
        }
        return Unit.INSTANCE;
    }

    public static final Unit b4(StepDetailMonthFrag stepDetailMonthFrag, Integer num) {
        Intrinsics.checkNotNull(num);
        stepDetailMonthFrag.B2(num.intValue(), stepDetailMonthFrag.a1());
        return Unit.INSTANCE;
    }

    public static final RecyclerView c4(StepDetailMonthFrag stepDetailMonthFrag) {
        return (RecyclerView) stepDetailMonthFrag.g0(R$id.week_recycleView);
    }

    public static final Unit g4(StepDetailMonthFrag stepDetailMonthFrag) {
        gsn gsnVarR1 = stepDetailMonthFrag.r1();
        View viewG0 = stepDetailMonthFrag.g0(R$id.vp_view);
        Intrinsics.checkNotNullExpressionValue(viewG0, "findViewById(...)");
        gsnVarR1.m((NestedScrollView) viewG0, StepChartType.MONTH);
        return Unit.INSTANCE;
    }

    private final RecyclerView u3() {
        Object value = this.recyclerView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RecyclerView) value;
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag
    public void G2() {
        P0(new Function0() { // from class: com.oplus.aiunit.vision.ial
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StepDetailMonthFrag.g4(this.i);
            }
        });
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag
    @NotNull
    public String H0(@NotNull LocalDate startDate, @NotNull LocalDate endDate) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        f2b.o("StepDetailMonthFrag", "buildHeader " + startDate + "- " + endDate + "}");
        if (startDate.getDayOfMonth() == 1) {
            String strQ = com.heytap.health.step.detail.ui.stephistory2.datamanager.b.q(startDate);
            Intrinsics.checkNotNull(strQ);
            return strQ;
        }
        int year = startDate.getYear();
        a.Companion companion = a.INSTANCE;
        if (year == companion.o().getYear() && endDate.getYear() == companion.o().getYear()) {
            return com.heytap.health.step.detail.ui.stephistory2.datamanager.b.n(startDate) + "-" + com.heytap.health.step.detail.ui.stephistory2.datamanager.b.n(endDate);
        }
        return com.heytap.health.step.detail.ui.stephistory2.datamanager.b.s(startDate) + "-" + com.heytap.health.step.detail.ui.stephistory2.datamanager.b.s(endDate);
    }

    public final void O3(final HealthTimeXBarChart chart) {
        chart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.dal
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return StepDetailMonthFrag.V3(chart, this, i, d);
            }
        });
        a8l chartAttrHelper = getChartAttrHelper();
        if (chartAttrHelper != null) {
            chartAttrHelper.w(new Function1() { // from class: com.oplus.aiunit.vision.eal
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StepDetailMonthFrag.Y3((Entry) obj);
                }
            });
        }
    }

    public final void P3(boolean isPatch) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new StepDetailMonthFrag$initChart$3(this, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag
    public void X1(float motionX, float motionY) {
        MPPointD valuesByTouchPoint = V0().getTransformer(YAxis.AxisDependency.RIGHT).getValuesByTouchPoint(motionX, motionY);
        Intrinsics.checkNotNullExpressionValue(valuesByTouchPoint, "getValuesByTouchPoint(...)");
        IBarDataSet iBarDataSet = (IBarDataSet) ((BarData) V0().getData()).getDataSetByIndex(0);
        LocalDateTime lowestVisiableDate = V0().getLowestVisiableDate();
        Object data = ((BarEntry) iBarDataSet.getEntryForXValue((float) valuesByTouchPoint.x, 0.0f)).getData();
        if (data instanceof TimeStampedData) {
            LocalDate localDateJ = a.INSTANCE.j(((TimeStampedData) data).getTimestamp());
            if (lowestVisiableDate.getDayOfMonth() == 1 && localDateJ.getMonthValue() != lowestVisiableDate.getMonthValue()) {
                V0().setHighlightPerTapEnabled(false);
                return;
            }
        }
        super.X1(motionX, motionY);
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag
    public void Y1(float lowX, float highX, long startTime, long endTime) {
        super.Y1(lowX, highX, startTime, endTime);
        WeekPair weekPairV3 = v3(z45.t(startTime));
        f2b.o("StepDetailMonthFrag", "onChartSlide weekPair:" + z45.t(startTime) + ", weekPair:" + weekPairV3);
        n2(lowX, highX, weekPairV3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Z3() {
        LinearLayout linearLayout = (LinearLayout) g0(R$id.week_loading_layout);
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        V0().enableForceXAxisStartEndVal();
        V0().setTouchEnabled(true);
        V0().setXAxisMaximum(((BarData) V0().getData()).getXMax());
        V0().setVisibleXRange(30.0f, 30.0f);
        f2b.o("StepDetailMonthFrag", "initChartAttr chart time:" + z45.t(getJumpTime()));
        S1(z45.t(getJumpTime()), 30, StepChartType.MONTH);
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.CalendarPanelFragment.a
    public void a(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        d4(date);
    }

    public final void d4(LocalDate date) {
        f2b.o("StepDetailMonthFrag", "refreshWeekViewOnClickDate: " + date);
        LocalDate localDate = (LocalDate) RangesKt.coerceAtLeast(date.withDayOfMonth(1), k1());
        LocalDate localDatePlusDays = localDate.plusDays(30L);
        Intrinsics.checkNotNull(localDate);
        Pair<Float, Float> pairS1 = S1(localDate, 30, StepChartType.MONTH);
        float fFloatValue = pairS1.component1().floatValue();
        float fFloatValue2 = pairS1.component2().floatValue();
        a8l chartAttrHelper = getChartAttrHelper();
        if (chartAttrHelper != null) {
            chartAttrHelper.f(Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2));
        }
        long jM = com.heytap.health.step.detail.ui.stephistory2.datamanager.b.m(localDate);
        Intrinsics.checkNotNull(localDatePlusDays);
        Y1(fFloatValue, fFloatValue2, jM, com.heytap.health.step.detail.ui.stephistory2.datamanager.b.m(localDatePlusDays));
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag, com.heytap.health.base.base.BaseFragment
    public void initData() {
        super.initData();
        getDetailViewModel().u0().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.fal
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StepDetailMonthFrag.a4(this.i, (ConcurrentHashMap) obj);
            }
        }));
        getDetailViewModel().i0().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.gal
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StepDetailMonthFrag.b4(this.i, (Integer) obj);
            }
        }));
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag, com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) {
        super.initView(view);
        u1(u3());
        LinearLayout linearLayout = (LinearLayout) g0(R$id.week_loading_layout);
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        w3();
        h2();
        O3(V0());
        WeekPair weekPairH = a.INSTANCE.h(BaseItemView.CARD_MODE.MONTH, getJumpTime());
        StepDetailBaseFrag.s2(this, weekPairH.getStartDate(), weekPairH.getEndDate(), false, 4, null);
        rlo.d(this, g0(com.heytap.health.base.R$id.lib_base_content_container));
        rlo.e(this, g0(R$id.week_chart_container));
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag
    @NotNull
    public LocalDate j1() {
        a.Companion companion = a.INSTANCE;
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        return companion.i(localDateNow);
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag
    @NotNull
    public LocalDate k1() {
        LocalDate localDateT = z45.t(getJumpTime());
        LocalDate statMinDate = getDetailViewModel().getStatMinDate();
        return statMinDate.isAfter(localDateT) ? localDateT : statMinDate;
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.CalendarPanelFragment.a
    @NotNull
    public LocalDate l() {
        LocalDate localDate = V0().getLowestVisiableDate().toLocalDate();
        Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
        return localDate;
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag
    @NotNull
    /* renamed from: t3, reason: merged with bridge method [inline-methods] */
    public StepDetailMonthFrag S0(@Nullable COUIBottomSheetDialogFragment dialogFragment) {
        return this;
    }

    public final WeekPair v3(LocalDate startDate) {
        LocalDate localDatePlusDays = ((LocalDate) RangesKt.coerceAtLeast(startDate, k1())).plusDays(30L);
        LocalDate localDateMinusDays = startDate.minusDays(1L);
        LocalDate localDateMinusDays2 = localDateMinusDays.minusDays(30L);
        if (startDate.getDayOfMonth() == 1) {
            localDatePlusDays = startDate.with(TemporalAdjusters.lastDayOfMonth());
            Intrinsics.checkNotNull(localDateMinusDays);
            localDateMinusDays2 = z45.o(localDateMinusDays);
        }
        Intrinsics.checkNotNull(localDateMinusDays2);
        Intrinsics.checkNotNull(localDateMinusDays);
        Intrinsics.checkNotNull(localDatePlusDays);
        return new WeekPair(localDateMinusDays2, localDateMinusDays, startDate, localDatePlusDays);
    }

    public final void w3() {
        ImageView imageView = (ImageView) g0(R$id.iv_last);
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.y9l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StepDetailMonthFrag.A3(this.i, view);
                }
            });
        }
        ImageView imageView2 = (ImageView) g0(R$id.iv_next);
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.bal
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StepDetailMonthFrag.E3(this.i, view);
                }
            });
        }
    }
}
