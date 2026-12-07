package com.heytap.health.step.detail.ui.stephistory2.view;

import android.view.View;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleOwner;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.interfaces.datasets.IBarDataSet;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.heytap.health.core.widget.charts.HealthBarChart;
import com.heytap.health.core.widget.charts.HealthTimeXBarChart;
import com.heytap.health.core.widget.charts.StepPieChart;
import com.heytap.health.core.widget.charts.animator.CustomChartAnimator;
import com.heytap.health.core.widget.charts.data.HealthSingleBarEntry;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.listener.HealthChartOrienInterceptListener;
import com.heytap.health.lib_chart.R$string;
import com.heytap.health.step.R$id;
import com.heytap.health.step.R$plurals;
import com.heytap.health.step.detail.bean.StepChartType;
import com.heytap.health.step.detail.listener.SportBarChartTouchListener;
import com.heytap.health.step.detail.ui.stephistory2.datamanager.StepDetailViewModel;
import com.heytap.health.step.detail.ui.stephistory2.datamanager.a;
import com.heytap.health.step.detail.ui.stephistory2.view.StepDetailVpHolder;
import com.oplus.aiunit.vision.StepStat;
import com.oplus.aiunit.vision.a8l;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.d3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.j9e;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.qc7;
import com.oplus.aiunit.vision.xt7;
import com.oplus.aiunit.vision.zcl;
import java.time.LocalDateTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 ;2\u00020\u0001:\u0001<B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0018\u001a\u00020\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u000e¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u000e¢\u0006\u0004\b\u001d\u0010\u001bJ\r\u0010\u001e\u001a\u00020\u000e¢\u0006\u0004\b\u001e\u0010\u001bJ\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000eH\u0002¢\u0006\u0004\b#\u0010\u001bJ\u000f\u0010$\u001a\u00020\u000eH\u0002¢\u0006\u0004\b$\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001c\u0010-\u001a\n **\u0004\u0018\u00010)0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001c\u0010\t\u001a\n **\u0004\u0018\u00010.0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001c\u00104\u001a\n **\u0004\u0018\u000101018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006="}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/view/StepDetailVpHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDetailViewModel;", "detailViewModel", "<init>", "(Landroid/view/View;Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDetailViewModel;)V", "Lcom/heytap/health/core/widget/charts/HealthBarChart;", "chart", "", "highlightX", "", "isLongPressed", "", "X", "(Lcom/heytap/health/core/widget/charts/HealthBarChart;FZ)V", "Lcom/oplus/aiunit/vision/zdl;", "stepStat", "a0", "(Lcom/oplus/aiunit/vision/zdl;)V", "", "Lcom/heytap/health/core/widget/charts/data/HealthSingleBarEntry;", "entries", "Z", "(Ljava/util/List;Lcom/oplus/aiunit/vision/zdl;)V", "L", "()V", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "N", ExifInterface.LONGITUDE_WEST, "", "step", ExifInterface.GPS_DIRECTION_TRUE, "(I)V", "M", "U", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDetailViewModel;", "getDetailViewModel", "()Lcom/heytap/health/step/detail/ui/stephistory2/datamanager/StepDetailViewModel;", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "j", "Landroid/widget/TextView;", "stepsTv", "Lcom/heytap/health/core/widget/charts/HealthTimeXBarChart;", "k", "Lcom/heytap/health/core/widget/charts/HealthTimeXBarChart;", "Lcom/heytap/health/core/widget/charts/StepPieChart;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/core/widget/charts/StepPieChart;", "stepPieChart", "Lcom/oplus/aiunit/vision/a8l;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/oplus/aiunit/vision/a8l;", "chartAttrHelper", "n", "Lcom/oplus/aiunit/vision/zdl;", "o", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class StepDetailVpHolder extends RecyclerView.ViewHolder {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final StepDetailViewModel detailViewModel;

    /* renamed from: j, reason: from kotlin metadata */
    public final TextView stepsTv;

    /* renamed from: k, reason: from kotlin metadata */
    public final HealthTimeXBarChart chart;

    /* renamed from: l, reason: from kotlin metadata */
    public final StepPieChart stepPieChart;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final a8l chartAttrHelper;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public StepStat stepStat;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/health/step/detail/ui/stephistory2/view/StepDetailVpHolder$b", "Lcom/heytap/health/core/widget/charts/listener/HealthChartOrienInterceptListener;", "", "onVerticalIntercept", "()V", "onHorizontalIntercept", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements HealthChartOrienInterceptListener {
        public b() {
        }

        @Override // com.heytap.health.core.widget.charts.listener.HealthChartOrienInterceptListener
        public void onHorizontalIntercept() {
            ViewParent parent;
            ViewParent parent2 = StepDetailVpHolder.this.itemView.getParent();
            if (parent2 == null || (parent = parent2.getParent()) == null) {
                return;
            }
            parent.requestDisallowInterceptTouchEvent(true);
        }

        @Override // com.heytap.health.core.widget.charts.listener.HealthChartInterceptListener
        public void onVerticalIntercept() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepDetailVpHolder(@NotNull View itemView, @NotNull StepDetailViewModel detailViewModel) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(detailViewModel, "detailViewModel");
        this.detailViewModel = detailViewModel;
        this.stepsTv = (TextView) itemView.findViewById(R$id.steps);
        HealthTimeXBarChart chart = (HealthTimeXBarChart) itemView.findViewById(R$id.step_bar_chart);
        this.chart = chart;
        this.stepPieChart = (StepPieChart) itemView.findViewById(R$id.step_pie_chart);
        Intrinsics.checkNotNullExpressionValue(chart, "chart");
        this.chartAttrHelper = new a8l(chart, StepChartType.DAY);
    }

    public static final String O(Entry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        if (!(entry.getData() instanceof Long)) {
            return d3d.c((int) entry.getX(), 0) + "-" + d3d.c(((int) entry.getX()) + 1, 0);
        }
        a.Companion companion = a.INSTANCE;
        Object data = entry.getData();
        Intrinsics.checkNotNull(data, "null cannot be cast to non-null type kotlin.Long");
        LocalDateTime localDateTimeK = companion.k(((Long) data).longValue());
        LocalDateTime localDateTimeOf = LocalDateTime.of(localDateTimeK.getYear(), localDateTimeK.getMonth(), localDateTimeK.getDayOfMonth(), localDateTimeK.getHour(), localDateTimeK.getMinute() < 30 ? 0 : 30, 0);
        Intrinsics.checkNotNull(localDateTimeOf);
        String strD = op9.d(companion.q(localDateTimeOf), "HHmm");
        LocalDateTime localDateTimePlusMinutes = localDateTimeOf.plusMinutes(30L);
        Intrinsics.checkNotNullExpressionValue(localDateTimePlusMinutes, "plusMinutes(...)");
        return strD + "-" + op9.d(companion.q(localDateTimePlusMinutes), "HHmm");
    }

    public static final Unit P(float f, float f2, long j, long j2) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit Q(StepDetailVpHolder stepDetailVpHolder, float f, float f2) {
        if (stepDetailVpHolder.chartAttrHelper.y(f, f2) || stepDetailVpHolder.chartAttrHelper.A(f, f2, 1.0f) == -1.0f) {
            HealthTimeXBarChart chart = stepDetailVpHolder.chart;
            Intrinsics.checkNotNullExpressionValue(chart, "chart");
            Y(stepDetailVpHolder, chart, -1.0f, false, 4, null);
        } else {
            float fA = stepDetailVpHolder.chartAttrHelper.A(f, f2, 1.0f);
            BarEntry barEntry = (BarEntry) ((IBarDataSet) ((BarData) stepDetailVpHolder.chart.getData()).getDataSetByIndex(0)).getEntryForXValue(fA, 0.0f);
            f2b.o("StepDetailVpHolder", "final highlightX:" + fA + ",find highlightx:" + barEntry.getX());
            HealthTimeXBarChart chart2 = stepDetailVpHolder.chart;
            Intrinsics.checkNotNullExpressionValue(chart2, "chart");
            Y(stepDetailVpHolder, chart2, fA == barEntry.getX() ? fA : -1.0f, false, 4, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit R(StepDetailVpHolder stepDetailVpHolder) {
        ((Group) stepDetailVpHolder.itemView.findViewById(R$id.header_msg_group)).setVisibility(4);
        return Unit.INSTANCE;
    }

    public static final String S(int i, double d) {
        return c3d.h((int) d);
    }

    private final void X(HealthBarChart chart, float highlightX, boolean isLongPressed) {
        if (highlightX == -1.0f) {
            f2b.o("StepDetailVpHolder", "***** showHeader *****");
            ((Group) this.itemView.findViewById(R$id.header_msg_group)).setVisibility(0);
            chart.highlightValue((Highlight) null, false);
            chart.setHighlightPerTapEnabled(false);
            return;
        }
        f2b.o("StepDetailVpHolder", "***** showhighlight ****");
        ((Group) this.itemView.findViewById(R$id.header_msg_group)).setVisibility(4);
        chart.highlightValue(highlightX, 0);
        if (!isLongPressed) {
            chart.animateMarker(false);
        }
        chart.setHighlightPerTapEnabled(false);
    }

    public static /* synthetic */ void Y(StepDetailVpHolder stepDetailVpHolder, HealthBarChart healthBarChart, float f, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            f = -1.0f;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        stepDetailVpHolder.X(healthBarChart, f, z);
    }

    public final void L() {
        StepStat stepStat = this.stepStat;
        if (stepStat == null) {
            return;
        }
        Intrinsics.checkNotNull(stepStat);
        if (Intrinsics.areEqual(com.heytap.health.step.detail.ui.stephistory2.datamanager.b.j(stepStat.getTimeStamp()), this.detailViewModel.j0().getValue())) {
            f2b.o("StepDetailVpHolder", "animate");
            if (qc7.a()) {
                this.chartAttrHelper.f(Float.valueOf(0.0f), Float.valueOf(24.0f));
                return;
            }
            CharSequence text = this.stepsTv.getText();
            f2b.o(CustomChartAnimator.TAG, "stepTx:" + ((Object) text) + ",chartAnimator:" + this.stepPieChart.getAnimator() + ",time:" + this.stepPieChart.getAnimateTime() + ",chart:" + this.stepPieChart);
            V();
            StepPieChart stepPieChart = this.stepPieChart;
            stepPieChart.animateY(stepPieChart.getAnimateTime());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M() {
        StepStat stepStat;
        if (qc7.a() && (stepStat = this.stepStat) != null && stepStat.getStep() == 0) {
            IBarDataSet iBarDataSet = (IBarDataSet) ((BarData) this.chart.getData()).getDataSetByIndex(0);
            int entryCount = iBarDataSet.getEntryCount();
            float y = 0.0f;
            for (int i = 0; i < entryCount; i++) {
                y += ((BarEntry) iBarDataSet.getEntryForIndex(i)).getY();
            }
            if (y > 0.0f) {
                f2b.o("StepDetailVpHolder", "fixDataNotBack:" + y);
                T((int) y);
            }
        }
    }

    public final void N() {
        HealthTimeXBarChart healthTimeXBarChart = this.chart;
        this.chartAttrHelper.u();
        this.chartAttrHelper.w(new Function1() { // from class: com.oplus.aiunit.vision.bbl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StepDetailVpHolder.O((Entry) obj);
            }
        });
        this.chartAttrHelper.t(new Function4() { // from class: com.oplus.aiunit.vision.cbl
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return StepDetailVpHolder.P(((Float) obj).floatValue(), ((Float) obj2).floatValue(), ((Long) obj3).longValue(), ((Long) obj4).longValue());
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.dbl
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return StepDetailVpHolder.Q(this.i, ((Float) obj).floatValue(), ((Float) obj2).floatValue());
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.ebl
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StepDetailVpHolder.R(this.i);
            }
        });
        healthTimeXBarChart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.fbl
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return StepDetailVpHolder.S(i, d);
            }
        });
        this.chartAttrHelper.n();
    }

    public final void T(int step) {
        this.stepsTv.setText(new j9e.a(this.chart.getContext(), xt7.e(R$plurals.step_steps1, step, Integer.valueOf(step))).h(ViewCompat.MEASURED_STATE_MASK).i(2).j(oth.n(this.chart.getContext(), 34.0f)).g().a());
        if (step == -1) {
            this.stepsTv.setText(xt7.f(R$string.lib_core_no_data));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void U() {
        this.chartAttrHelper.E(StepChartType.DAY, ((BarData) this.chart.getData()).getYMax());
    }

    public final void V() {
        f2b.o("StepDetailVpHolder", "reset");
        if (qc7.a()) {
            this.chartAttrHelper.B();
        } else {
            if (!(this.stepPieChart.getAnimator() instanceof CustomChartAnimator)) {
                this.stepPieChart.getAnimator().setPhaseY(0.0f);
                return;
            }
            ChartAnimator animator = this.stepPieChart.getAnimator();
            Intrinsics.checkNotNull(animator, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.animator.CustomChartAnimator");
            ((CustomChartAnimator) animator).resetChartYAxisToZeroState();
        }
    }

    public final void W() {
        if (qc7.a()) {
            HealthTimeXBarChart chart = this.chart;
            Intrinsics.checkNotNullExpressionValue(chart, "chart");
            Y(this, chart, -1.0f, false, 4, null);
        }
    }

    public final void Z(@NotNull List<? extends HealthSingleBarEntry> entries, @NotNull StepStat stepStat) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(stepStat, "stepStat");
        zcl.c("StepDetailVpHolder", "entries:" + entries.size() + ",entries first:" + (entries.isEmpty() ? null : entries.get(0)));
        if (!qc7.a()) {
            ((Group) this.itemView.findViewById(R$id.bar_chart_group)).setVisibility(8);
            ((Group) this.itemView.findViewById(R$id.step_pie_chart_group)).setVisibility(0);
            ((TextView) this.itemView.findViewById(R$id.total_step_in_chart)).setText(stepStat.getStep() == -1 ? "--" : c3d.h(stepStat.getStep()));
            ((TextView) this.itemView.findViewById(R$id.step_goal_in_chart)).setText(stepStat.getStepGoal() >= 0 ? xt7.e(R$plurals.step_steps1, stepStat.getStepGoal(), Integer.valueOf(stepStat.getStepGoal())) : "--");
            this.stepPieChart.setStepData(RangesKt.coerceAtLeast(stepStat.getStep(), 0.0f), RangesKt.coerceAtLeast(stepStat.getStepGoal(), 1.0f));
            return;
        }
        ((Group) this.itemView.findViewById(R$id.bar_chart_group)).setVisibility(0);
        ((Group) this.itemView.findViewById(R$id.step_pie_chart_group)).setVisibility(8);
        N();
        this.chart.setEntryList(entries);
        this.chart.setDragEnabled(false);
        this.chart.setScaleEnabled(false);
        HealthTimeXBarChart healthTimeXBarChart = this.chart;
        Object context = this.chart.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        HealthTimeXBarChart healthTimeXBarChart2 = this.chart;
        healthTimeXBarChart.setOnTouchListener((ChartTouchListener) new SportBarChartTouchListener((LifecycleOwner) context, healthTimeXBarChart2, healthTimeXBarChart2.getViewPortHandler().getMatrixTouch(), 3.0f, StepChartType.DAY, new b()));
        M();
        U();
    }

    public final void a0(@NotNull StepStat stepStat) {
        Intrinsics.checkNotNullParameter(stepStat, "stepStat");
        zcl.c("StepDetailVpHolder", "updateHeader:" + stepStat);
        this.stepStat = stepStat;
        T(stepStat.getStep());
        f2b.c("StepDetailVpHolder", "step:" + stepStat.getStep() + ",stepGoal:" + stepStat.getStepGoal());
    }
}
