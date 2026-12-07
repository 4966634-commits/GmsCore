package com.heytap.health.menstrual_period.view;

import android.content.Context;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.util.AttributeSet;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.renderer.XAxisRenderer;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.base.R$font;
import com.heytap.health.core.widget.charts.HealthBarChart;
import com.heytap.health.core.widget.charts.HealthTimeXBarChart;
import com.heytap.health.core.widget.charts.renderer.BaseYAxisRenderer;
import com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer;
import com.heytap.health.lib_chart.R$color;
import com.heytap.health.menstrual_period.view.CycleBarChart;
import com.oplus.aiunit.vision.Cycle;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.wtb;
import com.oplus.aiunit.vision.y45;
import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__CollectionKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001cB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0010\u0010\u000fJ\u001b\u0010\u0014\u001a\u00020\u000b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\rJ\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/heytap/health/menstrual_period/view/CycleBarChart;", "Lcom/heytap/health/core/widget/charts/HealthTimeXBarChart;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/github/mikephil/charting/data/BarDataSet;", "dataSet", "", "setDataSetAttr", "(Lcom/github/mikephil/charting/data/BarDataSet;)V", "init", "()V", DBTableConstants.BreathRateTable.CONFIG, "", "Lcom/oplus/aiunit/vision/xh4;", "cycleList", "setMenstrualBarData", "(Ljava/util/List;)V", "barDataSet", CmcdData.STREAMING_FORMAT_HLS, "", "g", "(Lcom/github/mikephil/charting/data/BarDataSet;)F", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class CycleBarChart extends HealthTimeXBarChart {
    public static final int j = 8;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/menstrual_period/view/CycleBarChart$b", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "", "value", "", "getFormattedValue", "(F)Ljava/lang/String;", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCycleBarChart.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CycleBarChart.kt\ncom/heytap/health/menstrual_period/view/CycleBarChart$initChartAttr$1$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,194:1\n1#2:195\n*E\n"})
    public static final class b extends ValueFormatter {
        public final /* synthetic */ BarDataSet a;

        public b(BarDataSet barDataSet) {
            this.a = barDataSet;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.github.mikephil.charting.formatter.ValueFormatter
        public String getFormattedValue(float value) {
            Cycle cycle;
            if (value >= 0.0f && value < this.a.getValues().size()) {
                BarEntry barEntry = (BarEntry) this.a.getEntryForIndex((int) value);
                LocalDate localDateA = null;
                if (barEntry != null && (cycle = (Cycle) barEntry.getData()) != null) {
                    localDateA = y45.A(cycle.getStartDate(), null, 1, null);
                }
                if (localDateA != null) {
                    String str = "\u202a" + c3d.h(localDateA.getMonthValue()) + "/" + c3d.h(localDateA.getDayOfMonth()) + "\u202c";
                    if (str != null) {
                        return str;
                    }
                }
            }
            return "";
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/menstrual_period/view/CycleBarChart$c", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "", "value", "", "getFormattedValue", "(F)Ljava/lang/String;", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends ValueFormatter {
        @Override // com.github.mikephil.charting.formatter.ValueFormatter
        public String getFormattedValue(float value) {
            return String.valueOf((int) value);
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/heytap/health/menstrual_period/view/CycleBarChart$d", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "", "value", "Lcom/github/mikephil/charting/data/BarEntry;", "stackedEntry", "", "getBarStackedLabel", "(FLcom/github/mikephil/charting/data/BarEntry;)Ljava/lang/String;", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCycleBarChart.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CycleBarChart.kt\ncom/heytap/health/menstrual_period/view/CycleBarChart$setDataSetAttr$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,194:1\n1#2:195\n*E\n"})
    public static final class d extends ValueFormatter {
        @Override // com.github.mikephil.charting.formatter.ValueFormatter
        public String getBarStackedLabel(float value, BarEntry stackedEntry) {
            float[] yVals;
            int i = 1;
            if (stackedEntry == null || (yVals = stackedEntry.getYVals()) == null) {
                yVals = new float[]{value};
            }
            if (yVals.length == 0) {
                throw new NoSuchElementException();
            }
            float fMax = yVals[0];
            int lastIndex = ArraysKt.getLastIndex(yVals);
            if (1 <= lastIndex) {
                while (true) {
                    fMax = Math.max(fMax, yVals[i]);
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            if (value != fMax) {
                return value == 0.0f ? "" : String.valueOf((int) value);
            }
            int i2 = 0;
            for (float f : yVals) {
                i2 += (int) f;
            }
            return String.valueOf(i2);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.menstrual_period.view.CycleBarChart$setMenstrualBarData$1", f = "CycleBarChart.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nCycleBarChart.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CycleBarChart.kt\ncom/heytap/health/menstrual_period/view/CycleBarChart$setMenstrualBarData$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,194:1\n35#2,6:195\n1#3:201\n*S KotlinDebug\n*F\n+ 1 CycleBarChart.kt\ncom/heytap/health/menstrual_period/view/CycleBarChart$setMenstrualBarData$1\n*L\n56#1:195,6\n*E\n"})
    /* renamed from: com.heytap.health.menstrual_period.view.CycleBarChart$setMenstrualBarData$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<Cycle> $cycleList;
        int label;
        final /* synthetic */ CycleBarChart this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(List<Cycle> list, CycleBarChart cycleBarChart, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$cycleList = list;
            this.this$0 = cycleBarChart;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$cycleList, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowFlowOn = FlowKt.flowOn(FlowKt.flow(new CycleBarChart$setMenstrualBarData$1$invokeSuspend$$inlined$transform$1(FlowKt.asFlow(this.$cycleList), null, this.$cycleList)), fw8.a.d());
                this.label = 1;
                obj = FlowKt__CollectionKt.toList$default(flowFlowOn, null, this, 1, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            List list = (List) obj;
            f2b.c("MenstrualBarChart", "final barEntries:" + list);
            List listListOf = list;
            if (listListOf.isEmpty()) {
                listListOf = CollectionsKt.listOf(new BarEntry(-6.0f, 0.0f));
            }
            BarDataSet barDataSet = new BarDataSet(listListOf, "");
            this.this$0.setDataSetAttr(barDataSet);
            BarData barData = new BarData(barDataSet);
            barData.setBarWidth(((HealthBarChart) this.this$0).barWidth);
            this.this$0.setData(barData);
            this.this$0.h(barDataSet);
            this.this$0.invalidate();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CycleBarChart(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void i(CycleBarChart cycleBarChart) {
        if (cycleBarChart.getRendererXAxis() instanceof LineCombinedXAxisRenderer) {
            float[] fArr = {0.0f, cycleBarChart.getViewPortHandler().contentRight() + cycleBarChart.getViewPortHandler().offsetRight()};
            XAxisRenderer rendererXAxis = cycleBarChart.getRendererXAxis();
            Intrinsics.checkNotNull(rendererXAxis, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer");
            ((LineCombinedXAxisRenderer) rendererXAxis).setGridLinePos(new float[]{0.0f, cycleBarChart.getWidth() - oth.a(cycleBarChart.getContext(), 34.0f)});
            XAxisRenderer rendererXAxis2 = cycleBarChart.getRendererXAxis();
            Intrinsics.checkNotNull(rendererXAxis2, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.LineCombinedXAxisRenderer");
            ((LineCombinedXAxisRenderer) rendererXAxis2).setAxisLineStartEndPos(fArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDataSetAttr(BarDataSet dataSet) {
        dataSet.setAxisDependency(YAxis.AxisDependency.RIGHT);
        dataSet.setColors(SupportMenu.CATEGORY_MASK, -7829368);
        dataSet.setHighlightEnabled(false);
        dataSet.setValueTextSize(10.0f);
        dataSet.setValueTypeface(ResourcesCompat.getFont(getContext(), R$font.opposans_en_os_regular));
        dataSet.setValueFormatter(new d());
        dataSet.setValueTextColors(CollectionsKt.mutableListOf(-1, Integer.valueOf(ViewCompat.MEASURED_STATE_MASK)));
    }

    @Override // com.heytap.health.core.widget.charts.HealthTimeXBarChart, com.heytap.health.core.widget.charts.HealthBarChart
    public void config() {
        super.config();
        customOffsetsEnabled(true, true, true, true);
        setOffsets(0.0f, 0.0f, 44.0f, 40.0f);
    }

    public final float g(BarDataSet barDataSet) {
        if (barDataSet.getYMax() < 20.0f) {
            return 20.0f;
        }
        return (float) (Math.ceil(barDataSet.getYMax() / 10) * 10);
    }

    public final void h(BarDataSet barDataSet) {
        setRadius(2.0f);
        setBarWidth(0.5f, getContext());
        float f = 2;
        this.extraXAxisSpace = (1 - ((HealthBarChart) this).barWidth) / f;
        setDrawValueAboveBar(false);
        XAxis xAxis = getXAxis();
        xAxis.setLabelCount(7);
        xAxis.setGranularity(1.0f);
        setXAxisMaximum(barDataSet.getXMax());
        setXAxisMinimum(RangesKt.coerceAtMost(getXAxisMaximum() - 6.0f, 0.0f));
        xAxis.setDrawAxisLine(true);
        xAxis.setAxisLineColor(getContext().getColor(R$color.lib_core_charts_grid_line));
        float[] fArr = new float[2];
        for (int i = 0; i < 2; i++) {
            fArr[i] = oth.a(getContext(), 3.0f);
        }
        xAxis.setAxisLineDashedLine(new DashPathEffect(fArr, 0.0f));
        xAxis.setAxisLineWidth(0.6f);
        xAxis.setValueFormatter(new b(barDataSet));
        setUseDefaultLabelPosition(true);
        setForceGranularity(true);
        setForceRadiusHalfBarWidth(false);
        setYAxisMinimum(0.0f);
        setYAxisMaximum(g(barDataSet));
        f2b.c("MenstrualBarChart", "yAxisMaximum:" + getAxisRight().mAxisMaximum);
        setYInterval(getAxisRight().getAxisMaximum() / f);
        YAxis axisRight = getAxisRight();
        float[] fArr2 = new float[2];
        for (int i2 = 0; i2 < 2; i2++) {
            fArr2[i2] = oth.a(getContext(), 3.0f);
        }
        axisRight.setGridDashedLine(new DashPathEffect(fArr2, 0.0f));
        setYAxisValues(new float[]{0.0f, getAxisRight().getAxisMaximum() / f, getAxisRight().getAxisMaximum()});
        getAxisRight().setValueFormatter(new c());
        getAxisRight().setYOffset(10.0f);
        setGridLineEndPos(BaseYAxisRenderer.LinePosition.END, 0.0f);
        setGridLineStartPos(BaseYAxisRenderer.LinePosition.CUSTOM_DP, 0.0f);
        setVisibleXRange(6.0f, 6.0f);
        post(new Runnable() { // from class: com.oplus.aiunit.vision.xi4
            @Override // java.lang.Runnable
            public final void run() {
                CycleBarChart.i(this.i);
            }
        });
    }

    @Override // com.heytap.health.core.widget.charts.HealthBarChart, com.heytap.health.core.widget.charts.ControllableOffsetBarChart, com.github.mikephil.charting.charts.BarChart, com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart
    public void init() {
        super.init();
        this.mRenderer = new wtb(this, this.mAnimator, this.mViewPortHandler);
        Object context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        Matrix matrix = getMatrix();
        Intrinsics.checkNotNullExpressionValue(matrix, "getMatrix(...)");
        this.mChartTouchListener = new MenstrualBarTouchListener((LifecycleOwner) context, this, matrix, 3.0f);
    }

    public final void setMenstrualBarData(@NotNull List<Cycle> cycleList) {
        Intrinsics.checkNotNullParameter(cycleList, "cycleList");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.f()), null, null, new AnonymousClass1(cycleList, this, null), 3, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CycleBarChart(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
    }
}
