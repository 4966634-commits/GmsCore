package com.heytap.health.hrv.ui.detail;

import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.core.widget.charts.data.ChartScrollState;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener;
import com.heytap.health.hrv.R$id;
import com.heytap.health.hrv.R$layout;
import com.heytap.health.hrv.bean.StressDayBean;
import com.heytap.health.hrv.constant.HrvConstant;
import com.heytap.health.hrv.constant.HrvStatusType;
import com.heytap.health.hrv.ui.chart.BaseChart;
import com.heytap.health.hrv.ui.detail.StressDataChartFragment;
import com.heytap.health.hrv.viewmodel.StressDataChartVM;
import com.oplus.aiunit.vision.dv0;
import com.oplus.aiunit.vision.gm8;
import com.oplus.aiunit.vision.s55;
import com.oplus.aiunit.vision.z45;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u0003J-\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006)"}, d2 = {"Lcom/heytap/health/hrv/ui/detail/StressDataChartFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "<init>", "()V", "", "u0", "", "h0", "()I", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "initData", "", "minTime", "maxTime", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "chartList", "G0", "(JJLjava/util/List;)V", "Lcom/heytap/health/hrv/viewmodel/StressDataChartVM;", "n", "Lcom/heytap/health/hrv/viewmodel/StressDataChartVM;", "mViewModel", "Ljava/time/LocalDate;", "o", "Ljava/time/LocalDate;", "mLocalDate", "Lcom/heytap/health/hrv/ui/chart/BaseChart;", TtmlNode.TAG_P, "Lcom/heytap/health/hrv/ui/chart/BaseChart;", "mChart", "Landroidx/compose/runtime/MutableState;", "", "q", "Landroidx/compose/runtime/MutableState;", "mMarkerState", "r", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStressDataChartFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StressDataChartFragment.kt\ncom/heytap/health/hrv/ui/detail/StressDataChartFragment\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,183:1\n1225#2,6:184\n1225#2,6:226\n154#3:190\n74#4,6:191\n80#4:225\n84#4:236\n78#5,11:197\n91#5:235\n456#6,8:208\n464#6,3:222\n467#6,3:232\n3737#7,6:216\n*S KotlinDebug\n*F\n+ 1 StressDataChartFragment.kt\ncom/heytap/health/hrv/ui/detail/StressDataChartFragment\n*L\n84#1:184,6\n81#1:226,6\n78#1:190\n76#1:191,6\n76#1:225\n76#1:236\n76#1:197,11\n76#1:235\n76#1:208,8\n76#1:222,3\n76#1:232,3\n76#1:216,6\n*E\n"})
/* loaded from: classes10.dex */
public final class StressDataChartFragment extends BaseFragment {

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int s = 8;

    /* renamed from: n, reason: from kotlin metadata */
    public StressDataChartVM mViewModel;

    /* renamed from: o, reason: from kotlin metadata */
    public LocalDate mLocalDate;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public BaseChart mChart;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Boolean> mMarkerState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/health/hrv/ui/detail/StressDataChartFragment$a;", "", "<init>", "()V", "Ljava/time/LocalDate;", "localDate", "Lcom/heytap/health/hrv/ui/detail/StressDataChartFragment;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/time/LocalDate;)Lcom/heytap/health/hrv/ui/detail/StressDataChartFragment;", "", "LOCAL_DATE", "Ljava/lang/String;", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.hrv.ui.detail.StressDataChartFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final StressDataChartFragment a(@NotNull LocalDate localDate) {
            Intrinsics.checkNotNullParameter(localDate, "localDate");
            Bundle bundle = new Bundle();
            bundle.putSerializable("LOCAL_DATE", localDate);
            StressDataChartFragment stressDataChartFragment = new StressDataChartFragment();
            stressDataChartFragment.setArguments(bundle);
            return stressDataChartFragment;
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"com/heytap/health/hrv/ui/detail/StressDataChartFragment$b", "Lcom/heytap/health/core/widget/charts/listener/SimpleChartGestureListener;", "Lcom/heytap/health/core/widget/charts/data/ChartScrollState;", "state", "", "onScrollStateChanged", "(Lcom/heytap/health/core/widget/charts/data/ChartScrollState;)V", "Landroid/view/MotionEvent;", "motionEvent", "onChartSingleTapped", "(Landroid/view/MotionEvent;)V", "onChartLongPressed", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nStressDataChartFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StressDataChartFragment.kt\ncom/heytap/health/hrv/ui/detail/StressDataChartFragment$initChart$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,183:1\n1#2:184\n*E\n"})
    public static final class b extends SimpleChartGestureListener {
        public b() {
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener, com.github.mikephil.charting.listener.OnChartGestureListener
        public void onChartLongPressed(MotionEvent motionEvent) {
            BaseChart baseChart;
            if (motionEvent == null || (baseChart = StressDataChartFragment.this.mChart) == null) {
                return;
            }
            if (baseChart.g()) {
                baseChart.setHighlightPerTapEnabled(false);
                StressDataChartFragment.this.mMarkerState.setValue(Boolean.FALSE);
            } else {
                baseChart.setHighlightPerTapEnabled(true);
                StressDataChartFragment.this.mMarkerState.setValue(Boolean.TRUE);
                super.onChartLongPressed(motionEvent);
            }
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener, com.github.mikephil.charting.listener.OnChartGestureListener
        public void onChartSingleTapped(MotionEvent motionEvent) {
            Entry entryByTouchPoint;
            Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
            BaseChart baseChart = StressDataChartFragment.this.mChart;
            if (baseChart == null) {
                return;
            }
            if (baseChart.h(motionEvent.getX(), motionEvent.getY())) {
                baseChart.highlightValue(null);
                StressDataChartFragment.this.mMarkerState.setValue(Boolean.FALSE);
                baseChart.setHighlightPerTapEnabled(false);
                return;
            }
            if (baseChart.j(motionEvent.getX(), motionEvent.getY(), 30.0f) < 0.0f || (entryByTouchPoint = baseChart.getEntryByTouchPoint(motionEvent.getX(), motionEvent.getY())) == null || entryByTouchPoint.getY() <= 0.0f) {
                baseChart.highlightValue(null);
                StressDataChartFragment.this.mMarkerState.setValue(Boolean.FALSE);
            } else {
                Highlight highlight = new Highlight(entryByTouchPoint.getX(), entryByTouchPoint.getY(), 0);
                highlight.setDataIndex(0);
                baseChart.highlightValue(highlight, false);
                StressDataChartFragment.this.mMarkerState.setValue(Boolean.TRUE);
            }
            baseChart.setHighlightPerTapEnabled(false);
        }

        @Override // com.heytap.health.core.widget.charts.listener.SimpleChartGestureListener
        public void onScrollStateChanged(ChartScrollState state) {
            Intrinsics.checkNotNullParameter(state, "state");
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

    public static final boolean A0(StressDataChartFragment stressDataChartFragment) {
        return stressDataChartFragment.mMarkerState.getValue().booleanValue();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit B0(StressDataChartFragment stressDataChartFragment, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1491434864, i, -1, "com.heytap.health.hrv.ui.detail.StressDataChartFragment.initView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StressDataChartFragment.kt:81)");
            }
            StressDataChartVM stressDataChartVM = stressDataChartFragment.mViewModel;
            if (stressDataChartVM == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                stressDataChartVM = null;
            }
            s55.j(stressDataChartVM, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit D0(final StressDataChartFragment stressDataChartFragment, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-27796847, i, -1, "com.heytap.health.hrv.ui.detail.StressDataChartFragment.initView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (StressDataChartFragment.kt:83)");
            }
            boolean zChangedInstance = composer.changedInstance(stressDataChartFragment);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.fjl
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return StressDataChartFragment.F0(this.i, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            BaseChart baseChartR = s55.r((Function1) objRememberedValue, composer, 0);
            if (stressDataChartFragment.mChart != baseChartR) {
                stressDataChartFragment.mChart = baseChartR;
                stressDataChartFragment.u0();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit F0(StressDataChartFragment stressDataChartFragment, boolean z) {
        stressDataChartFragment.mMarkerState.setValue(Boolean.valueOf(z));
        return Unit.INSTANCE;
    }

    private final void u0() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        TimeStampedData timeStampedData = new TimeStampedData();
        timeStampedData.setTimestamp(jCurrentTimeMillis);
        timeStampedData.setY(0.0f);
        timeStampedData.setHeartRateType(HrvStatusType.DEFAULT.getType());
        List<? extends TimeStampedData> listListOf = CollectionsKt.listOf(timeStampedData);
        gm8.Companion companion = gm8.INSTANCE;
        long jK = companion.k(companion.g(jCurrentTimeMillis));
        LocalDate localDatePlusDays = companion.g(jCurrentTimeMillis).plusDays(1L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
        G0(jK, companion.k(localDatePlusDays), listListOf);
        BaseChart baseChart = this.mChart;
        if (baseChart != null) {
            baseChart.setOnChartGestureListener(new b());
        }
    }

    public static final Unit w0(StressDataChartFragment stressDataChartFragment, StressDayBean stressDayBean) {
        if (stressDayBean.getChartDataList().isEmpty() || stressDataChartFragment.mChart == null) {
            return Unit.INSTANCE;
        }
        stressDataChartFragment.G0(stressDayBean.getCurMinTime(), stressDayBean.getCurMaxTime(), stressDayBean.getChartDataList());
        return Unit.INSTANCE;
    }

    public static final Unit x0(StressDataChartFragment stressDataChartFragment, PhysicalMentalStat physicalMentalStat) {
        HrvConstant hrvConstant = HrvConstant.a;
        List<Integer> listA = hrvConstant.a();
        BaseChart baseChart = stressDataChartFragment.mChart;
        if (baseChart != null) {
            baseChart.setBaseLines(hrvConstant.a());
        }
        float[] fArr = {0.0f, listA.get(2).intValue(), listA.get(1).intValue(), listA.get(0).intValue(), 100.0f};
        BaseChart baseChart2 = stressDataChartFragment.mChart;
        if (baseChart2 != null) {
            baseChart2.setYAxisRightValues(fArr);
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit y0(final StressDataChartFragment stressDataChartFragment, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-373203312, i, -1, "com.heytap.health.hrv.ui.detail.StressDataChartFragment.initView.<anonymous>.<anonymous> (StressDataChartFragment.kt:75)");
            }
            float f = 16;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(dv0.c(Modifier.INSTANCE), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(3), Dp.m4370constructorimpl(f), 0.0f, 8, null);
            composer.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composer);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            boolean zChangedInstance = composer.changedInstance(stressDataChartFragment);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.cjl
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(StressDataChartFragment.A0(this.i));
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            s55.h((Function0) objRememberedValue, ComposableLambdaKt.rememberComposableLambda(-1491434864, true, new Function2() { // from class: com.oplus.aiunit.vision.djl
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return StressDataChartFragment.B0(this.i, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), ComposableLambdaKt.rememberComposableLambda(-27796847, true, new Function2() { // from class: com.oplus.aiunit.vision.ejl
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return StressDataChartFragment.D0(this.i, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 432);
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public final void G0(long minTime, long maxTime, List<? extends TimeStampedData> chartList) {
        BaseChart baseChart = this.mChart;
        if (baseChart == null) {
            return;
        }
        baseChart.setTimeXAxisMinimum(minTime);
        baseChart.setTimeXAxisMaximum(maxTime);
        baseChart.setEntryData(chartList);
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.health_hrv_data_chart_fragment;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        StressDataChartVM stressDataChartVM = (StressDataChartVM) new ViewModelProvider(this).get(StressDataChartVM.class);
        this.mViewModel = stressDataChartVM;
        StressDataChartVM stressDataChartVM2 = null;
        if (stressDataChartVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            stressDataChartVM = null;
        }
        LocalDate localDate = this.mLocalDate;
        if (localDate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLocalDate");
            localDate = null;
        }
        long jX = z45.x(localDate);
        LocalDate localDate2 = this.mLocalDate;
        if (localDate2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLocalDate");
            localDate2 = null;
        }
        LocalDate localDatePlusDays = localDate2.plusDays(1L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
        stressDataChartVM.y(jX, z45.x(localDatePlusDays) - 1);
        StressDataChartVM stressDataChartVM3 = this.mViewModel;
        if (stressDataChartVM3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            stressDataChartVM3 = null;
        }
        stressDataChartVM3.A().observe(this, new c(new Function1() { // from class: com.oplus.aiunit.vision.zil
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StressDataChartFragment.w0(this.i, (StressDayBean) obj);
            }
        }));
        StressDataChartVM stressDataChartVM4 = this.mViewModel;
        if (stressDataChartVM4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
        } else {
            stressDataChartVM2 = stressDataChartVM4;
        }
        stressDataChartVM2.B().observe(this, new c(new Function1() { // from class: com.oplus.aiunit.vision.ajl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StressDataChartFragment.x0(this.i, (PhysicalMentalStat) obj);
            }
        }));
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) {
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("LOCAL_DATE") : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type java.time.LocalDate");
        this.mLocalDate = (LocalDate) serializable;
        FrameLayout frameLayout = (FrameLayout) g0(R$id.hrv_day_chart_fragment);
        if (frameLayout != null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
            composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-373203312, true, new Function2() { // from class: com.oplus.aiunit.vision.bjl
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return StressDataChartFragment.y0(this.i, (Composer) obj, ((Integer) obj2).intValue());
                }
            }));
            frameLayout.addView(composeView);
        }
    }
}
