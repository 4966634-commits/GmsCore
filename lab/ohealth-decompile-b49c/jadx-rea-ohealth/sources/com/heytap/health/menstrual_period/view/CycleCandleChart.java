package com.heytap.health.menstrual_period.view;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.WindowManager;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.interfaces.datasets.IBarDataSet;
import com.github.mikephil.charting.renderer.DataRenderer;
import com.github.mikephil.charting.utils.Utils;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.core.widget.charts.HealthTimeXBarChart;
import com.heytap.health.core.widget.charts.renderer.BaseBarChartRenderer;
import com.heytap.health.menstrual.data.DateType;
import com.heytap.health.menstrual_period.R$color;
import com.heytap.health.menstrual_period.datahandler.CycleDataHandler;
import com.heytap.health.menstrual_period.view.CycleCandleChart;
import com.oplus.aiunit.vision.Cycle;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.y45;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__CollectionKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001)B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\t2\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0015¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001f\u0010\u000bJ\u000f\u0010 \u001a\u00020\tH\u0002¢\u0006\u0004\b \u0010\u000bJ\u001d\u0010$\u001a\u00020\u00152\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0002¢\u0006\u0004\b$\u0010%R\u001e\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lcom/heytap/health/menstrual_period/view/CycleCandleChart;", "Lcom/heytap/health/core/widget/charts/HealthTimeXBarChart;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", DBTableConstants.BreathRateTable.CONFIG, "()V", "Lcom/oplus/aiunit/vision/xh4;", "cycle", "setCycleCandleData", "(Lcom/oplus/aiunit/vision/xh4;)V", "", "Landroid/graphics/drawable/Drawable;", "drawableArray", "setCandleDrawable", "([Landroid/graphics/drawable/Drawable;)V", "", "chartWidth", "entryCount", "", "barDp", "spacePercent", "j", "(IIFF)V", "getWindowWidthInPx", "()I", "k", CmcdData.STREAMING_FORMAT_HLS, "", "Lcom/heytap/health/menstrual/data/DateType;", "dateType", "g", "(Ljava/util/List;)I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "[Landroid/graphics/drawable/Drawable;", "candleDrawableArray", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class CycleCandleChart extends HealthTimeXBarChart {
    public static final int k = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public Drawable[] candleDrawableArray;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.menstrual_period.view.CycleCandleChart$setCycleCandleData$1", f = "CycleCandleChart.kt", i = {0, 0, 0, 1, 1, 1, 1, 1}, l = {80, 95}, m = "invokeSuspend", n = {"$this$launch", "cycleDataHandler", "dateRange", "$this$launch", "cycleDataHandler", "barEntries", "dataSet", "dateRange"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0"})
    @SourceDebugExtension({"SMAP\nCycleCandleChart.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CycleCandleChart.kt\ncom/heytap/health/menstrual_period/view/CycleCandleChart$setCycleCandleData$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,169:1\n35#2,6:170\n*S KotlinDebug\n*F\n+ 1 CycleCandleChart.kt\ncom/heytap/health/menstrual_period/view/CycleCandleChart$setCycleCandleData$1\n*L\n73#1:170,6\n*E\n"})
    /* renamed from: com.heytap.health.menstrual_period.view.CycleCandleChart$setCycleCandleData$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Cycle $cycle;
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        final /* synthetic */ CycleCandleChart this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Cycle cycle, CycleCandleChart cycleCandleChart, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$cycle = cycle;
            this.this$0 = cycleCandleChart;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$cycle, this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int iE;
            CycleDataHandler cycleDataHandler;
            Object list$default;
            IBarDataSet[] iBarDataSetArr;
            Object objAwait;
            Object[] objArr;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 0;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                iE = y45.e(this.$cycle.getStartDate(), this.$cycle.getEndDate());
                cycleDataHandler = new CycleDataHandler();
                Flow flowFlowOn = FlowKt.flowOn(FlowKt.flow(new CycleCandleChart$setCycleCandleData$1$invokeSuspend$$inlined$transform$1(FlowKt.asFlow(RangesKt.until(0, iE)), null, this.$cycle, cycleDataHandler, this.this$0)), fw8.a.d());
                this.L$0 = coroutineScope;
                this.L$1 = SpillingKt.nullOutSpilledVariable(cycleDataHandler);
                this.I$0 = iE;
                this.label = 1;
                list$default = FlowKt__CollectionKt.toList$default(flowFlowOn, null, this, 1, null);
                if (list$default != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i2 = this.I$1;
                Object[] objArr2 = (IBarDataSet[]) this.L$5;
                IBarDataSet[] iBarDataSetArr2 = (IBarDataSet[]) this.L$4;
                ResultKt.throwOnFailure(obj);
                iBarDataSetArr = iBarDataSetArr2;
                objAwait = obj;
                objArr = objArr2;
                objArr[i2] = objAwait;
                this.this$0.setData(new BarData(iBarDataSetArr));
                this.this$0.h();
                this.this$0.notifyDataSetChanged();
                this.this$0.invalidate();
                return Unit.INSTANCE;
            }
            iE = this.I$0;
            CycleDataHandler cycleDataHandler2 = (CycleDataHandler) this.L$1;
            ResultKt.throwOnFailure(obj);
            cycleDataHandler = cycleDataHandler2;
            list$default = obj;
            int i3 = iE;
            List list = (List) list$default;
            Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, fw8.a.d(), null, new CycleCandleChart$setCycleCandleData$1$dataSet$1(list, null), 2, null);
            iBarDataSetArr = new IBarDataSet[1];
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(cycleDataHandler);
            this.L$2 = SpillingKt.nullOutSpilledVariable(list);
            this.L$3 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
            this.L$4 = iBarDataSetArr;
            this.L$5 = iBarDataSetArr;
            this.I$0 = i3;
            this.I$1 = 0;
            this.label = 2;
            objAwait = deferredAsync$default.await(this);
            if (objAwait != coroutine_suspended) {
                objArr = iBarDataSetArr;
                objArr[i2] = objAwait;
                this.this$0.setData(new BarData(iBarDataSetArr));
                this.this$0.h();
                this.this$0.notifyDataSetChanged();
                this.this$0.invalidate();
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CycleCandleChart(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.candleDrawableArray = new Drawable[]{null};
    }

    public static final void i(CycleCandleChart cycleCandleChart, BarDataSet barDataSet) {
        f2b.o("CycleCandleChart", "obtainChartWidth:" + cycleCandleChart.getWidth());
        cycleCandleChart.j(cycleCandleChart.getWidth(), barDataSet.getEntryCount(), 8.0f, 0.375f);
        cycleCandleChart.invalidate();
    }

    @Override // com.heytap.health.core.widget.charts.HealthTimeXBarChart, com.heytap.health.core.widget.charts.HealthBarChart
    public void config() {
        super.config();
        getAxisLeft().setEnabled(false);
        YAxis axisRight = getAxisRight();
        axisRight.setDrawLabels(false);
        axisRight.setDrawAxisLine(false);
        axisRight.setDrawGridLines(false);
        axisRight.setAxisMinimum(0.0f);
        axisRight.setAxisMaximum(1.0f);
        XAxis xAxis = getXAxis();
        xAxis.setDrawLabels(false);
        xAxis.setDrawAxisLine(false);
        xAxis.setDrawGridLines(false);
        customOffsetsEnabled(true);
        setOffsets(0.0f, 0.0f, 0.0f, 0.0f);
        k();
    }

    public final int g(List<? extends DateType> dateType) {
        return dateType.contains(DateType.PERIOD) ? w0h.f(R$color.menstrual_period_FF688E, getContext()) : dateType.contains(DateType.OVULATION_DAY) ? w0h.f(R$color.menstrual_266bf5, getContext()) : dateType.contains(DateType.OVULATION) ? w0h.f(R$color.menstrual_D9E8FF, getContext()) : w0h.f(R$color.menstrual_cycle_bar_chart_default, getContext());
    }

    public final int getWindowWidthInPx() {
        Object systemService = getContext().getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        ((WindowManager) systemService).getDefaultDisplay().getSize(new Point());
        return (int) (r0.x - (Utils.convertDpToPixel(16.0f) * 2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h() {
        T dataSetByIndex = ((BarData) getData()).getDataSetByIndex(0);
        Intrinsics.checkNotNull(dataSetByIndex, "null cannot be cast to non-null type com.github.mikephil.charting.data.BarDataSet");
        final BarDataSet barDataSet = (BarDataSet) dataSetByIndex;
        barDataSet.setDrawValues(false);
        barDataSet.setHighlightEnabled(false);
        j(getWindowWidthInPx(), barDataSet.getEntryCount(), 8.0f, 0.375f);
        post(new Runnable() { // from class: com.oplus.aiunit.vision.zi4
            @Override // java.lang.Runnable
            public final void run() {
                CycleCandleChart.i(this.i, barDataSet);
            }
        });
        DataRenderer dataRenderer = this.mRenderer;
        if (dataRenderer instanceof BaseBarChartRenderer) {
            Intrinsics.checkNotNull(dataRenderer, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.renderer.BaseBarChartRenderer");
            ((BaseBarChartRenderer) dataRenderer).setShowBarRoundBottom(true);
        }
    }

    public final void j(int chartWidth, int entryCount, float barDp, float spacePercent) {
        float fConvertDpToPixel = Utils.convertDpToPixel(barDp);
        int i = (int) (chartWidth / (fConvertDpToPixel + (fConvertDpToPixel * spacePercent)));
        float f = 1;
        float f2 = f / (spacePercent + f);
        setBarWidth(f2);
        XAxis xAxis = getXAxis();
        xAxis.setAxisMinimum(-0.5f);
        xAxis.setAxisMaximum((entryCount - 1.0f) + (f2 / 2));
        float f3 = i + f2;
        setVisibleXRange(f3, f3);
    }

    public final void k() {
        setData(new BarData(new BarDataSet(CollectionsKt.mutableListOf(new BarEntry(0.0f, 0.0f)), "")));
        notifyDataSetChanged();
        invalidate();
    }

    public final void setCandleDrawable(@NotNull Drawable[] drawableArray) {
        Intrinsics.checkNotNullParameter(drawableArray, "drawableArray");
        this.candleDrawableArray = drawableArray;
    }

    public final void setCycleCandleData(@NotNull Cycle cycle) {
        Intrinsics.checkNotNullParameter(cycle, "cycle");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.f()), null, null, new AnonymousClass1(cycle, this, null), 3, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CycleCandleChart(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.candleDrawableArray = new Drawable[]{null};
    }
}
