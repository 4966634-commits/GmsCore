package com.heytap.health.step.detail.ui.stephistory2.fragment;

import android.annotation.SuppressLint;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.camera.video.AudioStats;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.heytap.health.core.widget.charts.HealthTimeXBarChart;
import com.heytap.health.core.widget.charts.data.HealthSingleBarEntry;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.step.R$id;
import com.heytap.health.step.detail.bean.StepChartType;
import com.heytap.health.step.detail.ui.stephistory2.datamanager.a;
import com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView;
import com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailYearFrag;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.WeekPair;
import com.oplus.aiunit.vision.a8l;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gsn;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.rlo;
import java.time.LocalDate;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 =2\u00020\u0001:\u00011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ/\u0010#\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 H\u0017¢\u0006\u0004\b#\u0010$J\u001f\u0010'\u001a\u00020&2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010%\u001a\u00020\fH\u0016¢\u0006\u0004\b'\u0010(J\u001d\u0010)\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010%\u001a\u00020\f¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\fH\u0016¢\u0006\u0004\b+\u0010\u001cJ\u0019\u0010.\u001a\u00020\u00002\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\fH\u0016¢\u0006\u0004\b0\u0010\u001cJ\u0017\u00101\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b1\u0010\u000fR\u001b\u00107\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001b\u0010<\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u00104\u001a\u0004\b:\u0010;¨\u0006>"}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/fragment/StepDetailYearFrag;", "Lcom/heytap/health/step/detail/ui/stephistory2/fragment/StepDetailBaseFrag;", "<init>", "()V", "", "F3", "Lcom/heytap/health/core/widget/charts/HealthTimeXBarChart;", "chart", "h4", "(Lcom/heytap/health/core/widget/charts/HealthTimeXBarChart;)V", "Z3", "a4", "Ljava/time/LocalDate;", "date", "w4", "(Ljava/time/LocalDate;)V", "startDate", "Lcom/oplus/aiunit/vision/ggp;", "E3", "(Ljava/time/LocalDate;)Lcom/oplus/aiunit/vision/ggp;", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "initData", "G2", "s1", "j1", "()Ljava/time/LocalDate;", "", "lowX", "highX", "", "startTime", "endTime", "Y1", "(FFJJ)V", "endDate", "", "H0", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)Ljava/lang/String;", "r4", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)V", "k1", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "dialogFragment", "A3", "(Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;)Lcom/heytap/health/step/detail/ui/stephistory2/fragment/StepDetailYearFrag;", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroidx/recyclerview/widget/RecyclerView;", "C", "Lkotlin/Lazy;", "C3", "()Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroid/widget/LinearLayout;", "D", "B3", "()Landroid/widget/LinearLayout;", "loadingLayout", ExifInterface.LONGITUDE_EAST, "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class StepDetailYearFrag extends StepDetailBaseFrag {

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final Lazy recyclerView = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.sbl
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return StepDetailYearFrag.m4(this.i);
        }
    });

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final Lazy loadingLayout = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.acl
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return StepDetailYearFrag.l4(this.i);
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

    private final LinearLayout B3() {
        Object value = this.loadingLayout.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    private final RecyclerView C3() {
        Object value = this.recyclerView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RecyclerView) value;
    }

    private final void F3() {
        ImageView imageView = (ImageView) g0(R$id.iv_last);
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.bcl
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StepDetailYearFrag.Q3(this.i, view);
                }
            });
        }
        ImageView imageView2 = (ImageView) g0(R$id.iv_next);
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ccl
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StepDetailYearFrag.M3(this.i, view);
                }
            });
        }
    }

    public static final void M3(final StepDetailYearFrag stepDetailYearFrag, View view) {
        LocalDate localDateK1 = stepDetailYearFrag.k1();
        f2b.o("StepDetailYearFrag", "iv_next switchToStandardWeek,minDate:" + localDateK1);
        a8l chartAttrHelper = stepDetailYearFrag.getChartAttrHelper();
        if (chartAttrHelper != null) {
            chartAttrHelper.H(stepDetailYearFrag.V0(), localDateK1, false, new Function5() { // from class: com.oplus.aiunit.vision.tbl
                @Override // kotlin.jvm.functions.Function5
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                    return StepDetailYearFrag.O3(this.i, ((Boolean) obj).booleanValue(), ((Float) obj2).floatValue(), ((Float) obj3).floatValue(), ((Long) obj4).longValue(), ((Long) obj5).longValue());
                }
            });
        }
    }

    public static final Unit O3(final StepDetailYearFrag stepDetailYearFrag, final boolean z, float f, float f2, final long j, final long j2) {
        stepDetailYearFrag.P0(new Function0() { // from class: com.oplus.aiunit.vision.vbl
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StepDetailYearFrag.P3(this.i, z, j, j2);
            }
        });
        stepDetailYearFrag.w4(com.heytap.health.step.detail.ui.stephistory2.datamanager.b.j(j));
        return Unit.INSTANCE;
    }

    public static final Unit P3(StepDetailYearFrag stepDetailYearFrag, boolean z, long j, long j2) {
        stepDetailYearFrag.r1().f(z, stepDetailYearFrag.H0(com.heytap.health.step.detail.ui.stephistory2.datamanager.b.j(j), com.heytap.health.step.detail.ui.stephistory2.datamanager.b.j(j2)));
        return Unit.INSTANCE;
    }

    public static final void Q3(final StepDetailYearFrag stepDetailYearFrag, View view) {
        LocalDate localDateK1 = stepDetailYearFrag.k1();
        f2b.o("StepDetailYearFrag", "iv_last switchToStandardWeek,minDate:" + localDateK1);
        a8l chartAttrHelper = stepDetailYearFrag.getChartAttrHelper();
        if (chartAttrHelper != null) {
            chartAttrHelper.H(stepDetailYearFrag.V0(), localDateK1, true, new Function5() { // from class: com.oplus.aiunit.vision.ubl
                @Override // kotlin.jvm.functions.Function5
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                    return StepDetailYearFrag.V3(this.i, ((Boolean) obj).booleanValue(), ((Float) obj2).floatValue(), ((Float) obj3).floatValue(), ((Long) obj4).longValue(), ((Long) obj5).longValue());
                }
            });
        }
    }

    public static final Unit V3(final StepDetailYearFrag stepDetailYearFrag, final boolean z, float f, float f2, final long j, final long j2) {
        stepDetailYearFrag.P0(new Function0() { // from class: com.oplus.aiunit.vision.wbl
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StepDetailYearFrag.Y3(this.i, z, j, j2);
            }
        });
        stepDetailYearFrag.w4(com.heytap.health.step.detail.ui.stephistory2.datamanager.b.j(j));
        return Unit.INSTANCE;
    }

    public static final Unit Y3(StepDetailYearFrag stepDetailYearFrag, boolean z, long j, long j2) {
        stepDetailYearFrag.r1().f(z, stepDetailYearFrag.H0(com.heytap.health.step.detail.ui.stephistory2.datamanager.b.j(j), com.heytap.health.step.detail.ui.stephistory2.datamanager.b.j(j2)));
        return Unit.INSTANCE;
    }

    private final void Z3() {
        List<HealthSingleBarEntry> listC0 = getDetailViewModel().C0();
        f2b.o("StepDetailBaseFrag", "initChart data:" + listC0);
        V0().setEntryList(listC0);
        a4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void a4() {
        V0().setTouchEnabled(true);
        float xMax = ((BarData) V0().getData()).getXMax() < 11.0f ? 11.0f : ((BarData) V0().getData()).getXMax();
        V0().setXAxisMinimum(0.0f);
        V0().setXAxisMaximum(xMax);
        V0().setVisibleXRange(11.0f, 11.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final String b4(StepDetailYearFrag stepDetailYearFrag, int i, double d) {
        T dataSetByIndex = ((BarData) stepDetailYearFrag.V0().getData()).getDataSetByIndex(0);
        Intrinsics.checkNotNull(dataSetByIndex, "null cannot be cast to non-null type com.github.mikephil.charting.data.BarDataSet");
        BarDataSet barDataSet = (BarDataSet) dataSetByIndex;
        if (d > barDataSet.getEntryCount() - 1 || d < AudioStats.AUDIO_AMPLITUDE_NONE) {
            return "";
        }
        Object data = ((BarEntry) barDataSet.getEntryForIndex((int) d)).getData();
        long timestamp = data instanceof TimeStampedData ? ((TimeStampedData) data).getTimestamp() : System.currentTimeMillis();
        return i == 0 ? op9.d(timestamp, "MMM") : c3d.h(a.INSTANCE.j(timestamp).getMonthValue());
    }

    public static final String c4(Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!(it.getData() instanceof TimeStampedData)) {
            return "";
        }
        Object data = it.getData();
        Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
        String strP = com.heytap.health.step.detail.ui.stephistory2.datamanager.b.p(((TimeStampedData) data).getTimestamp());
        Intrinsics.checkNotNull(strP);
        return strP;
    }

    public static final Unit d4(StepDetailYearFrag stepDetailYearFrag, ConcurrentHashMap concurrentHashMap) {
        stepDetailYearFrag.H2(stepDetailYearFrag.getDataFetchProgress() + 1);
        f2b.o("StepDetailYearFrag", "year stat data has refresh:" + stepDetailYearFrag.getDataFetchProgress());
        stepDetailYearFrag.h4(stepDetailYearFrag.V0());
        stepDetailYearFrag.B3().setVisibility(8);
        stepDetailYearFrag.Z3();
        stepDetailYearFrag.w4(com.heytap.health.step.detail.ui.stephistory2.datamanager.b.j(stepDetailYearFrag.getJumpTime()));
        return Unit.INSTANCE;
    }

    public static final Unit g4(StepDetailYearFrag stepDetailYearFrag, Integer num) {
        Intrinsics.checkNotNull(num);
        stepDetailYearFrag.B2(num.intValue(), stepDetailYearFrag.a1());
        return Unit.INSTANCE;
    }

    public static final Unit i4(StepDetailYearFrag stepDetailYearFrag, HealthTimeXBarChart healthTimeXBarChart, float f, float f2, long j, long j2) {
        WeekPair weekPairA1 = stepDetailYearFrag.a1();
        LocalDate startDate = weekPairA1.getStartDate();
        LocalDate endDate = weekPairA1.getEndDate();
        f2b.o("StepDetailYearFrag", "initChartGestureListener, " + startDate + "-" + endDate + ", visibleRange:" + f + "-" + f2);
        a.Companion companion = a.INSTANCE;
        long jP = companion.p(startDate);
        long jP2 = companion.p(endDate);
        if (Intrinsics.compare(stepDetailYearFrag.getLastStartTime(), jP) != 0 && Intrinsics.compare(stepDetailYearFrag.getLastEndTime(), jP2) != 0) {
            stepDetailYearFrag.E2(f, f2);
            float f3 = 2;
            stepDetailYearFrag.Y1((float) ((healthTimeXBarChart.getLowestVisibleValueX() - healthTimeXBarChart.getxStart()) + (healthTimeXBarChart.getBarWidth() / f3) + healthTimeXBarChart.getExtraXAxisSpace()), (float) (((healthTimeXBarChart.getHighestVisibleValueX() - healthTimeXBarChart.getxStart()) - (healthTimeXBarChart.getBarWidth() / f3)) - healthTimeXBarChart.getExtraXAxisSpace()), jP, jP2);
            stepDetailYearFrag.K2(jP);
            stepDetailYearFrag.J2(jP2);
        }
        return Unit.INSTANCE;
    }

    public static final Unit j4(StepDetailYearFrag stepDetailYearFrag, float f, float f2) {
        f2b.o("StepDetailYearFrag", "StepDetailYearFrag onChartSingleTap");
        stepDetailYearFrag.X1(f, f2);
        return Unit.INSTANCE;
    }

    public static final Unit k4(StepDetailYearFrag stepDetailYearFrag) {
        ((Group) stepDetailYearFrag.g0(R$id.header_text_group)).setVisibility(4);
        return Unit.INSTANCE;
    }

    public static final LinearLayout l4(StepDetailYearFrag stepDetailYearFrag) {
        return (LinearLayout) stepDetailYearFrag.g0(R$id.week_loading_layout);
    }

    public static final RecyclerView m4(StepDetailYearFrag stepDetailYearFrag) {
        return (RecyclerView) stepDetailYearFrag.g0(R$id.week_recycleView);
    }

    public static final void x4(StepDetailYearFrag stepDetailYearFrag, float f, float f2) {
        stepDetailYearFrag.V0().moveViewToX((f - (stepDetailYearFrag.V0().getBarWidth() / 2)) - stepDetailYearFrag.V0().getExtraXAxisSpace());
        a8l chartAttrHelper = stepDetailYearFrag.getChartAttrHelper();
        if (chartAttrHelper != null) {
            chartAttrHelper.f(Float.valueOf(f), Float.valueOf(f2));
        }
    }

    public static final Unit z4(StepDetailYearFrag stepDetailYearFrag) {
        gsn gsnVarR1 = stepDetailYearFrag.r1();
        View viewG0 = stepDetailYearFrag.g0(R$id.vp_view);
        Intrinsics.checkNotNullExpressionValue(viewG0, "findViewById(...)");
        gsnVarR1.m((NestedScrollView) viewG0, StepChartType.YEAR);
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag
    @NotNull
    /* renamed from: A3, reason: merged with bridge method [inline-methods] */
    public StepDetailYearFrag S0(@Nullable COUIBottomSheetDialogFragment dialogFragment) {
        return this;
    }

    public final WeekPair E3(LocalDate startDate) {
        LocalDate localDatePlusMonths = com.heytap.health.step.detail.ui.stephistory2.datamanager.b.i(startDate).plusMonths(11L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusMonths, "plusMonths(...)");
        LocalDate localDateD = com.heytap.health.step.detail.ui.stephistory2.datamanager.b.d(localDatePlusMonths);
        LocalDate localDateMinusDays = startDate.minusDays(1L);
        Intrinsics.checkNotNull(localDateMinusDays);
        LocalDate localDateMinusMonths = com.heytap.health.step.detail.ui.stephistory2.datamanager.b.i(localDateMinusDays).minusMonths(11L);
        Intrinsics.checkNotNull(localDateMinusMonths);
        return new WeekPair(localDateMinusMonths, localDateMinusDays, startDate, localDateD);
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag
    public void G2() {
        P0(new Function0() { // from class: com.oplus.aiunit.vision.icl
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StepDetailYearFrag.z4(this.i);
            }
        });
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag
    @NotNull
    public String H0(@NotNull LocalDate startDate, @NotNull LocalDate endDate) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        if (startDate.getMonthValue() == 1) {
            String strO = com.heytap.health.step.detail.ui.stephistory2.datamanager.b.o(a.INSTANCE.f(startDate));
            Intrinsics.checkNotNull(strO);
            return strO;
        }
        a.Companion companion = a.INSTANCE;
        return com.heytap.health.step.detail.ui.stephistory2.datamanager.b.q(companion.f(startDate)) + "-" + com.heytap.health.step.detail.ui.stephistory2.datamanager.b.q((LocalDate) RangesKt.coerceAtMost(companion.i(endDate), companion.v()));
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag
    @SuppressLint({"AutoDispose"})
    public void Y1(float lowX, float highX, long startTime, long endTime) {
        super.Y1(lowX, highX, startTime, endTime);
        StepDetailBaseFrag.z2(this, E3(com.heytap.health.step.detail.ui.stephistory2.datamanager.b.j(startTime)), false, 2, null);
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.CalendarPanelFragment.a
    public void a(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        w4(date);
    }

    public final void h4(final HealthTimeXBarChart chart) {
        f2b.o("StepDetailYearFrag", "initYearChart month chart:" + chart);
        a8l chartAttrHelper = getChartAttrHelper();
        if (chartAttrHelper != null) {
            chartAttrHelper.t(new Function4() { // from class: com.oplus.aiunit.vision.xbl
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return StepDetailYearFrag.i4(this.i, chart, ((Float) obj).floatValue(), ((Float) obj2).floatValue(), ((Long) obj3).longValue(), ((Long) obj4).longValue());
                }
            }, new Function2() { // from class: com.oplus.aiunit.vision.ybl
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return StepDetailYearFrag.j4(this.i, ((Float) obj).floatValue(), ((Float) obj2).floatValue());
                }
            }, new Function0() { // from class: com.oplus.aiunit.vision.zbl
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return StepDetailYearFrag.k4(this.i);
                }
            });
        }
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag, com.heytap.health.base.base.BaseFragment
    public void initData() {
        super.initData();
        getDetailViewModel().u0().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.ecl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StepDetailYearFrag.d4(this.i, (ConcurrentHashMap) obj);
            }
        }));
        getDetailViewModel().i0().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.fcl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StepDetailYearFrag.g4(this.i, (Integer) obj);
            }
        }));
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag, com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) {
        super.initView(view);
        f2b.o("StepDetailYearFrag", "StepDetailYearFrag initView");
        u1(C3());
        h2();
        F3();
        WeekPair weekPairH = a.INSTANCE.h(BaseItemView.CARD_MODE.YEAR, getJumpTime());
        r4(weekPairH.getStartDate(), weekPairH.getEndDate());
        rlo.d(this, g0(com.heytap.health.base.R$id.lib_base_content_container));
        rlo.e(this, g0(R$id.week_chart_container));
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag
    @NotNull
    public LocalDate j1() {
        return a.INSTANCE.v();
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag
    @NotNull
    public LocalDate k1() {
        LocalDate localDateJ = com.heytap.health.step.detail.ui.stephistory2.datamanager.b.j(getJumpTime());
        LocalDate statMinDate = getDetailViewModel().getStatMinDate();
        if (!statMinDate.isAfter(localDateJ)) {
            localDateJ = statMinDate;
        }
        LocalDate localDateWithDayOfMonth = localDateJ.withDayOfMonth(1);
        Intrinsics.checkNotNullExpressionValue(localDateWithDayOfMonth, "withDayOfMonth(...)");
        return localDateWithDayOfMonth;
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.CalendarPanelFragment.a
    @NotNull
    public LocalDate l() {
        return a1().e();
    }

    public final void r4(@NotNull LocalDate startDate, @NotNull LocalDate endDate) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new StepDetailYearFrag$refreshHeader$1(this, startDate, endDate, null), 3, null);
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag
    public void s1() {
        V0().setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.gcl
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return StepDetailYearFrag.b4(this.a, i, d);
            }
        });
        a8l chartAttrHelper = getChartAttrHelper();
        if (chartAttrHelper != null) {
            chartAttrHelper.w(new Function1() { // from class: com.oplus.aiunit.vision.hcl
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StepDetailYearFrag.c4((Entry) obj);
                }
            });
        }
    }

    public final void w4(LocalDate date) {
        f2b.o("StepDetailYearFrag", "refreshYearViewOnClickDate: " + date);
        LocalDate localDateK1 = k1();
        LocalDate localDateWithDayOfMonth = date.withDayOfMonth(1);
        LocalDate localDateMinusDays = localDateWithDayOfMonth.plusYears(1L).minusDays(1L);
        a.Companion companion = a.INSTANCE;
        LocalDate localDateMinusMonths = ((LocalDate) RangesKt.coerceAtMost(localDateMinusDays, companion.v())).withDayOfMonth(1).minusMonths(11L);
        Intrinsics.checkNotNullExpressionValue(localDateMinusMonths, "minusMonths(...)");
        LocalDate localDate = (LocalDate) RangesKt.coerceAtMost(localDateWithDayOfMonth, localDateMinusMonths);
        Intrinsics.checkNotNull(localDate);
        final float fB = companion.b(localDateK1, localDate);
        final float f = 11.0f + fB;
        f2b.o("StepDetailBaseFrag", "refreshYearViewOnClickDate move:(" + fB + Consistents.SPLIT_DOS + f + "),max:" + V0().getXAxisMaximum());
        E2(fB, f);
        V0().post(new Runnable() { // from class: com.oplus.aiunit.vision.dcl
            @Override // java.lang.Runnable
            public final void run() {
                StepDetailYearFrag.x4(this.i, fB, f);
            }
        });
        Intrinsics.checkNotNull(localDate);
        StepDetailBaseFrag.z2(this, E3(localDate), false, 2, null);
    }
}
