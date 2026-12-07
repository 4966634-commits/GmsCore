package com.heytap.health.menstrual_period.ui;

import android.os.Bundle;
import android.view.View;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.livedata.LiveDataAdapterKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import com.heytap.health.base.base.ToolbarActivity;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.health.menstrual_period.R$id;
import com.heytap.health.menstrual_period.R$layout;
import com.heytap.health.menstrual_period.R$string;
import com.heytap.health.menstrual_period.data.SymptomType;
import com.heytap.health.menstrual_period.ui.HistorySymptomActivity;
import com.heytap.health.menstrual_period.view.compose.CycleAnalysisListKt;
import com.heytap.health.menstrual_period.viewmodel.CycleViewModel;
import com.heytap.health.menstrual_period.viewmodel.HistoryAnalysisViewModel;
import com.heytap.health.menstrual_period.viewmodel.SymptomViewModel;
import com.oplus.aiunit.vision.Cycle;
import com.oplus.aiunit.vision.SymptomWithTime;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.md9;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tR\u001b\u0010\u000f\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0014\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0017\u0010\u0018¨\u0006(²\u0006$\u0010!\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u001d0\u001c8\nX\u008a\u0084\u0002²\u0006\u0014\u0010#\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u001c8\nX\u008a\u0084\u0002²\u0006 \u0010'\u001a\u0016\u0012\u0004\u0012\u00020%\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0\u001c\u0018\u00010$8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/heytap/health/menstrual_period/ui/HistorySymptomActivity;", "Lcom/heytap/health/base/base/ToolbarActivity;", "<init>", "()V", "", "za", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel;", "k", "Lkotlin/Lazy;", "va", "()Lcom/heytap/health/menstrual_period/viewmodel/CycleViewModel;", "cycleViewModel", "Lcom/heytap/health/menstrual_period/viewmodel/HistoryAnalysisViewModel;", CmcdData.STREAM_TYPE_LIVE, "wa", "()Lcom/heytap/health/menstrual_period/viewmodel/HistoryAnalysisViewModel;", "historyAnalysisViewModel", "Lcom/heytap/health/menstrual_period/viewmodel/SymptomViewModel;", CmcdData.OBJECT_TYPE_MANIFEST, "xa", "()Lcom/heytap/health/menstrual_period/viewmodel/SymptomViewModel;", "symptomViewModel", "n", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "", "Lkotlin/Triple;", "Lcom/heytap/health/menstrual_period/data/SymptomType;", "Lcom/heytap/health/menstrual_period/data/SymptomType$SymptomValueBase;", "", "symptomList", "Lcom/oplus/aiunit/vision/xh4;", "cycleList", "", "Ljava/time/LocalDate;", "Lcom/oplus/aiunit/vision/tzl;", "allSymptom", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHistorySymptomActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HistorySymptomActivity.kt\ncom/heytap/health/menstrual_period/ui/HistorySymptomActivity\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,106:1\n81#2:107\n81#2:108\n81#2:109\n67#3,7:110\n74#3:145\n78#3:192\n78#4,11:117\n78#4,11:153\n91#4:186\n91#4:191\n456#5,8:128\n464#5,3:142\n456#5,8:164\n464#5,3:178\n467#5,3:183\n467#5,3:188\n3737#6,6:136\n3737#6,6:172\n154#7:146\n154#7:182\n74#8,6:147\n80#8:181\n84#8:187\n*S KotlinDebug\n*F\n+ 1 HistorySymptomActivity.kt\ncom/heytap/health/menstrual_period/ui/HistorySymptomActivity\n*L\n76#1:107\n77#1:108\n78#1:109\n73#1:110,7\n73#1:145\n73#1:192\n73#1:117,11\n74#1:153,11\n74#1:186\n73#1:191\n73#1:128,8\n73#1:142,3\n74#1:164,8\n74#1:178,3\n74#1:183,3\n73#1:188,3\n73#1:136,6\n74#1:172,6\n74#1:146\n75#1:182\n74#1:147,6\n74#1:181\n74#1:187\n*E\n"})
/* loaded from: classes10.dex */
public final class HistorySymptomActivity extends ToolbarActivity {
    public static final int o = 8;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy cycleViewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.me9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HistorySymptomActivity.ua(this.i);
        }
    });

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy historyAnalysisViewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ne9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HistorySymptomActivity.ya(this.i);
        }
    });

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy symptomViewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.oe9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HistorySymptomActivity.Ea(this.i);
        }
    });

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Aa(HistorySymptomActivity historySymptomActivity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(269409618, i, -1, "com.heytap.health.menstrual_period.ui.HistorySymptomActivity.onCreate.<anonymous> (HistorySymptomActivity.kt:72)");
            }
            composer.startReplaceableGroup(733328855);
            Modifier.Companion companion = Modifier.INSTANCE;
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion3 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            Modifier modifierM555paddingVpY3zN4 = PaddingKt.m555paddingVpY3zN4(companion, Dp.m4370constructorimpl(16), Dp.m4370constructorimpl(0));
            composer.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), companion2.getStart(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM555paddingVpY3zN4);
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer composerM1583constructorimpl2 = Updater.m1583constructorimpl(composer);
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            SpacerKt.Spacer(SizeKt.m589height3ABfNKs(companion, Dp.m4370constructorimpl(12)), composer, 6);
            State stateObserveAsState = LiveDataAdapterKt.observeAsState(historySymptomActivity.wa().N(), CollectionsKt.emptyList(), composer, 48);
            State stateObserveAsState2 = LiveDataAdapterKt.observeAsState(historySymptomActivity.va().a0(), composer, 0);
            State stateO0 = CycleAnalysisListKt.o0(historySymptomActivity.xa().E(), historySymptomActivity.xa().E().getValue(), composer, 0);
            long jCurrentTimeMillis = System.currentTimeMillis();
            historySymptomActivity.wa().C(SlicePageUtil.CHART_DETAILS_START_TIME, jCurrentTimeMillis, Ca(stateObserveAsState2));
            historySymptomActivity.wa().E(SlicePageUtil.CHART_DETAILS_START_TIME, jCurrentTimeMillis, Da(stateO0), Ca(stateObserveAsState2));
            md9.l(Ba(stateObserveAsState), composer, 0);
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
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

    public static final List<Triple<SymptomType, SymptomType.SymptomValueBase, Integer>> Ba(State<? extends List<? extends Triple<? extends SymptomType, ? extends SymptomType.SymptomValueBase, Integer>>> state) {
        return (List) state.getValue();
    }

    public static final List<Cycle> Ca(State<? extends List<Cycle>> state) {
        return state.getValue();
    }

    public static final Map<LocalDate, List<SymptomWithTime>> Da(State<? extends Map<LocalDate, List<SymptomWithTime>>> state) {
        return state.getValue();
    }

    public static final SymptomViewModel Ea(HistorySymptomActivity historySymptomActivity) {
        return (SymptomViewModel) new ViewModelProvider(historySymptomActivity).get(SymptomViewModel.class);
    }

    public static final CycleViewModel ua(HistorySymptomActivity historySymptomActivity) {
        return (CycleViewModel) new ViewModelProvider(historySymptomActivity).get(CycleViewModel.class);
    }

    public static final HistoryAnalysisViewModel ya(HistorySymptomActivity historySymptomActivity) {
        return (HistoryAnalysisViewModel) new ViewModelProvider(historySymptomActivity).get(HistoryAnalysisViewModel.class);
    }

    private final void za() {
        f2b.o("HistorySymptomAT", "initData: first time, prefetch and query data");
        if (va().t0()) {
            f2b.o("HistorySymptomAT", "initData: already initialized, skip prefetch");
            return;
        }
        va().C0();
        xa().P();
        va().G0();
        xa().S();
    }

    @Override // com.heytap.health.base.base.ToolbarActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.health_menstrual_period_activity_history_symptom);
        View decorView = getWindow().getDecorView();
        Intrinsics.checkNotNull(decorView);
        ViewTreeLifecycleOwner.set(decorView, this);
        ViewTreeViewModelStoreOwner.set(decorView, this);
        ViewTreeSavedStateRegistryOwner.set(decorView, this);
        this.i.setTitle(getString(R$string.health_menstrual_period_historical_symptoms));
        initToolbar(this, this.i, true);
        ((ComposeView) findViewById(R$id.compose_history_symptom)).setContent(ComposableLambdaKt.composableLambdaInstance(269409618, true, new Function2() { // from class: com.oplus.aiunit.vision.le9
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return HistorySymptomActivity.Aa(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        za();
    }

    public final CycleViewModel va() {
        return (CycleViewModel) this.cycleViewModel.getValue();
    }

    public final HistoryAnalysisViewModel wa() {
        return (HistoryAnalysisViewModel) this.historyAnalysisViewModel.getValue();
    }

    public final SymptomViewModel xa() {
        return (SymptomViewModel) this.symptomViewModel.getValue();
    }
}
