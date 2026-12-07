package com.heytap.health.step.detail.ui.stephistory2.fragment;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.github.mikephil.charting.data.Entry;
import com.heytap.health.base.R$string;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.step.R$id;
import com.heytap.health.step.detail.bean.StepChartType;
import com.heytap.health.step.detail.ui.stephistory2.datamanager.StepDetailViewModel;
import com.heytap.health.step.detail.ui.stephistory2.datamanager.a;
import com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView;
import com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailWeekFrag;
import com.heytap.health.step.detail.ui.stephistory2.view.StepRecycleAttrHelper;
import com.oplus.aiunit.vision.WeekPair;
import com.oplus.aiunit.vision.a8l;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fz3;
import com.oplus.aiunit.vision.gsn;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.vgp;
import com.oplus.aiunit.vision.xt7;
import com.oplus.aiunit.vision.z45;
import java.time.LocalDate;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 62\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u001b\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001c\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0006H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u0003J/\u0010#\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0007H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0007H\u0016¢\u0006\u0004\b'\u0010&J\u000f\u0010(\u001a\u00020\u0004H\u0016¢\u0006\u0004\b(\u0010\u0003J\u0019\u0010+\u001a\u00020\u00002\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0007H\u0016¢\u0006\u0004\b-\u0010&J\u0017\u0010.\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b.\u0010\u0017J\u000f\u0010/\u001a\u00020\u0004H\u0016¢\u0006\u0004\b/\u0010\u0003R\u001b\u00105\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104¨\u00067"}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/fragment/StepDetailWeekFrag;", "Lcom/heytap/health/step/detail/ui/stephistory2/fragment/StepDetailBaseFrag;", "<init>", "()V", "", "A3", "Lkotlin/Pair;", "Ljava/time/LocalDate;", "u3", "()Lkotlin/Pair;", "startDate", "Lcom/oplus/aiunit/vision/ggp;", "w3", "(Ljava/time/LocalDate;)Lcom/oplus/aiunit/vision/ggp;", "", "isPatch", "P3", "(Z)V", "", "V3", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "date", "d4", "(Ljava/time/LocalDate;)V", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "initData", "s1", "lowX", "highX", "", "startTime", "endTime", "Y1", "(FFJJ)V", "k1", "()Ljava/time/LocalDate;", "j1", "G2", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "dialogFragment", "t3", "(Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;)Lcom/heytap/health/step/detail/ui/stephistory2/fragment/StepDetailWeekFrag;", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "onDestroy", "Landroidx/recyclerview/widget/RecyclerView;", "C", "Lkotlin/Lazy;", "v3", "()Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "D", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class StepDetailWeekFrag extends StepDetailBaseFrag {

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final Lazy recyclerView = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.gbl
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return StepDetailWeekFrag.c4(this.i);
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

    private final void A3() {
        ((ImageView) g0(R$id.iv_last)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.jbl
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StepDetailWeekFrag.B3(this.i, view);
            }
        });
        ((ImageView) g0(R$id.iv_next)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.kbl
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StepDetailWeekFrag.F3(this.i, view);
            }
        });
    }

    public static final void B3(final StepDetailWeekFrag stepDetailWeekFrag, View view) {
        LocalDate localDateK1 = stepDetailWeekFrag.k1();
        f2b.o("StepDetailWeekFrag", "iv_last switchToStandardWeek,minDate:" + localDateK1);
        a8l chartAttrHelper = stepDetailWeekFrag.getChartAttrHelper();
        if (chartAttrHelper != null) {
            chartAttrHelper.G(stepDetailWeekFrag.V0(), localDateK1, true, new Function5() { // from class: com.oplus.aiunit.vision.rbl
                @Override // kotlin.jvm.functions.Function5
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                    return StepDetailWeekFrag.C3(this.i, ((Boolean) obj).booleanValue(), ((Float) obj2).floatValue(), ((Float) obj3).floatValue(), ((Long) obj4).longValue(), ((Long) obj5).longValue());
                }
            });
        }
    }

    public static final Unit C3(final StepDetailWeekFrag stepDetailWeekFrag, final boolean z, float f, float f2, final long j, final long j2) {
        stepDetailWeekFrag.P0(new Function0() { // from class: com.oplus.aiunit.vision.hbl
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StepDetailWeekFrag.E3(this.i, z, j, j2);
            }
        });
        stepDetailWeekFrag.Y1(f, f2, j, j2);
        return Unit.INSTANCE;
    }

    public static final Unit E3(StepDetailWeekFrag stepDetailWeekFrag, boolean z, long j, long j2) {
        stepDetailWeekFrag.r1().f(z, stepDetailWeekFrag.H0(z45.t(j), z45.t(j2)));
        return Unit.INSTANCE;
    }

    public static final void F3(final StepDetailWeekFrag stepDetailWeekFrag, View view) {
        LocalDate localDateK1 = stepDetailWeekFrag.k1();
        f2b.o("StepDetailWeekFrag", "iv_next switchToStandardWeek,minDate:" + localDateK1);
        a8l chartAttrHelper = stepDetailWeekFrag.getChartAttrHelper();
        if (chartAttrHelper != null) {
            chartAttrHelper.G(stepDetailWeekFrag.V0(), localDateK1, false, new Function5() { // from class: com.oplus.aiunit.vision.nbl
                @Override // kotlin.jvm.functions.Function5
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                    return StepDetailWeekFrag.M3(this.i, ((Boolean) obj).booleanValue(), ((Float) obj2).floatValue(), ((Float) obj3).floatValue(), ((Long) obj4).longValue(), ((Long) obj5).longValue());
                }
            });
        }
    }

    public static final Unit M3(final StepDetailWeekFrag stepDetailWeekFrag, final boolean z, float f, float f2, final long j, final long j2) {
        stepDetailWeekFrag.P0(new Function0() { // from class: com.oplus.aiunit.vision.ibl
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StepDetailWeekFrag.O3(this.i, z, j, j2);
            }
        });
        stepDetailWeekFrag.Y1(f, f2, j, j2);
        return Unit.INSTANCE;
    }

    public static final Unit O3(StepDetailWeekFrag stepDetailWeekFrag, boolean z, long j, long j2) {
        stepDetailWeekFrag.r1().f(z, stepDetailWeekFrag.H0(z45.t(j), z45.t(j2)));
        return Unit.INSTANCE;
    }

    private final void P3(boolean isPatch) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new StepDetailWeekFrag$initChart$1(this, null), 3, null);
    }

    public static /* synthetic */ void Q3(StepDetailWeekFrag stepDetailWeekFrag, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        stepDetailWeekFrag.P3(z);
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

    public static final String Z3(StepDetailWeekFrag stepDetailWeekFrag, int i, double d) {
        long unit = ((long) (d * stepDetailWeekFrag.V0().getXAxisTimeUnit().getUnit())) + 1000;
        a.Companion companion = a.INSTANCE;
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        return op9.b(unit, companion.p(localDateNow)) ? xt7.f(R$string.lib_base_chart_today) : vgp.e(unit);
    }

    public static final Unit a4(StepDetailWeekFrag stepDetailWeekFrag, ConcurrentHashMap concurrentHashMap) {
        stepDetailWeekFrag.H2(stepDetailWeekFrag.getDataFetchProgress() + 1);
        f2b.o("StepDetailWeekFrag", "week statDataMutLiveData refresh:" + stepDetailWeekFrag.getDataFetchProgress());
        WeekPair weekPairH = a.INSTANCE.h(BaseItemView.CARD_MODE.WEEK, stepDetailWeekFrag.getJumpTime());
        Q3(stepDetailWeekFrag, false, 1, null);
        f2b.o("StepDetailWeekFrag", "final refresh date:" + weekPairH);
        StepDetailBaseFrag.z2(stepDetailWeekFrag, weekPairH, false, 2, null);
        a8l chartAttrHelper = stepDetailWeekFrag.getChartAttrHelper();
        if (chartAttrHelper != null) {
            chartAttrHelper.e(6);
        }
        StepRecycleAttrHelper stepRecycleAttrHelper = stepDetailWeekFrag.getStepRecycleAttrHelper();
        if (stepRecycleAttrHelper != null) {
            stepRecycleAttrHelper.y();
        }
        return Unit.INSTANCE;
    }

    public static final Unit b4(StepDetailWeekFrag stepDetailWeekFrag, Integer num) {
        Intrinsics.checkNotNull(num);
        stepDetailWeekFrag.B2(num.intValue(), stepDetailWeekFrag.a1());
        return Unit.INSTANCE;
    }

    public static final RecyclerView c4(StepDetailWeekFrag stepDetailWeekFrag) {
        return (RecyclerView) stepDetailWeekFrag.g0(R$id.week_recycleView);
    }

    public static final Unit g4(StepDetailWeekFrag stepDetailWeekFrag) {
        gsn gsnVarR1 = stepDetailWeekFrag.r1();
        View viewG0 = stepDetailWeekFrag.g0(R$id.vp_view);
        Intrinsics.checkNotNullExpressionValue(viewG0, "findViewById(...)");
        gsnVarR1.m((NestedScrollView) viewG0, StepChartType.WEEK);
        return Unit.INSTANCE;
    }

    private final RecyclerView v3() {
        Object value = this.recyclerView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RecyclerView) value;
    }

    private final WeekPair w3(LocalDate startDate) {
        if (startDate.isBefore(fz3.a)) {
            startDate = u3().getFirst();
        }
        Intrinsics.checkNotNull(startDate);
        LocalDate localDatePlusDays = startDate.plusDays(6L);
        LocalDate localDateMinusDays = startDate.minusDays(7L);
        LocalDate localDateMinusDays2 = startDate.minusDays(1L);
        Intrinsics.checkNotNull(localDateMinusDays);
        Intrinsics.checkNotNull(localDateMinusDays2);
        Intrinsics.checkNotNull(localDatePlusDays);
        return new WeekPair(localDateMinusDays, localDateMinusDays2, startDate, localDatePlusDays);
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag
    public void G2() {
        P0(new Function0() { // from class: com.oplus.aiunit.vision.obl
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StepDetailWeekFrag.g4(this.i);
            }
        });
    }

    public final Object V3(Continuation<? super Pair<Float, Float>> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new StepDetailWeekFrag$initChartAttr$2(this, null), continuation);
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag
    public void Y1(float lowX, float highX, long startTime, long endTime) {
        f2b.o("StepDetailWeekFrag", "onChartSlide}");
        super.Y1(lowX, highX, startTime, endTime);
        WeekPair weekPairW3 = w3(z45.t(startTime));
        f2b.o("StepDetailWeekFrag", "onChartSlide pass startDate:" + z45.t(startTime) + ", weekPair:" + weekPairW3);
        n2(lowX, highX, weekPairW3);
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.CalendarPanelFragment.a
    public void a(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        d4(date);
    }

    public final void d4(LocalDate date) {
        f2b.o("StepDetailWeekFrag", "refreshWeekViewOnClickDate: " + date);
        LocalDate localDate = (LocalDate) RangesKt.coerceAtLeast(com.heytap.health.step.detail.ui.stephistory2.datamanager.b.e(date, 0), k1());
        LocalDate localDatePlusDays = localDate.plusDays(6L);
        Pair<Float, Float> pairS1 = S1(localDate, 6, StepChartType.WEEK);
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
        f2b.o("StepDetailWeekFrag", "== initData ==");
        super.initData();
        StepDetailViewModel.f0(getDetailViewModel(), null, null, 3, null);
        getDetailViewModel().u0().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.lbl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StepDetailWeekFrag.a4(this.i, (ConcurrentHashMap) obj);
            }
        }));
        getDetailViewModel().i0().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.mbl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StepDetailWeekFrag.b4(this.i, (Integer) obj);
            }
        }));
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag, com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) {
        f2b.o("StepDetailWeekFrag", "=== initView ===");
        super.initView(view);
        u1(v3());
        LinearLayout linearLayout = (LinearLayout) g0(R$id.week_loading_layout);
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        A3();
        m2();
        LocalDate first = u3().getFirst();
        Intrinsics.checkNotNullExpressionValue(first, "<get-first>(...)");
        LocalDate localDate = first;
        LocalDate second = u3().getSecond();
        Intrinsics.checkNotNullExpressionValue(second, "<get-second>(...)");
        StepDetailBaseFrag.s2(this, localDate, second, false, 4, null);
        rlo.d(this, g0(com.heytap.health.base.R$id.lib_base_content_container));
        rlo.e(this, g0(R$id.week_chart_container));
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag
    @NotNull
    public LocalDate j1() {
        return a.INSTANCE.s();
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

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        f2b.o("StepDetailWeekFrag", "=== onDestroy ===");
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag
    public void s1() {
        V0().setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.pbl
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return StepDetailWeekFrag.Z3(this.a, i, d);
            }
        });
        a8l chartAttrHelper = getChartAttrHelper();
        if (chartAttrHelper != null) {
            chartAttrHelper.w(new Function1() { // from class: com.oplus.aiunit.vision.qbl
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StepDetailWeekFrag.Y3((Entry) obj);
                }
            });
        }
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag
    @NotNull
    /* renamed from: t3, reason: merged with bridge method [inline-methods] */
    public StepDetailWeekFrag S0(@Nullable COUIBottomSheetDialogFragment dialogFragment) {
        return this;
    }

    public final Pair<LocalDate, LocalDate> u3() {
        WeekPair weekPairH = a.INSTANCE.h(BaseItemView.CARD_MODE.WEEK, getJumpTime());
        return TuplesKt.to(weekPairH.getStartDate(), weekPairH.getEndDate());
    }
}
