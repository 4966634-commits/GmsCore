package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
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
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.hrv.ui.chart.BaseChart;
import com.heytap.health.hrv.ui.chart.HChartTouchListener;
import com.heytap.health.hrv.util.ChartType;
import com.heytap.health.hrv.viewmodel.StressStatAnalyzeVM;
import com.heytap.sporthealth.blib.compose.modifier.OverScrollModifierKt;
import com.oplus.aiunit.vision.gm8;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 .2\u00020\u0001:\u0001\u0017B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ#\u0010\r\u001a\u00020\u00062\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001f\u001a\u00020\u00062\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lcom/oplus/aiunit/vision/p1q;", "Lcom/oplus/aiunit/vision/we1;", "Lcom/heytap/health/base/base/BaseFragment;", "fragment", "<init>", "(Lcom/heytap/health/base/base/BaseFragment;)V", "", "h0", "()V", "d0", "Lkotlin/Pair;", "", "rangePair", "k0", "(Lkotlin/Pair;)V", "Lcom/heytap/health/hrv/util/ChartType;", "type", "()Lcom/heytap/health/hrv/util/ChartType;", "Landroid/view/View;", ExifInterface.LONGITUDE_WEST, "()Landroid/view/View;", "Lcom/heytap/health/hrv/ui/chart/BaseChart;", "chart", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/hrv/ui/chart/BaseChart;)V", "", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalStat;", "list", "j0", "(Lcom/heytap/health/hrv/ui/chart/BaseChart;Ljava/util/List;)V", "", "i0", "(Ljava/util/List;)V", "j", "Lcom/heytap/health/base/base/BaseFragment;", "getFragment", "()Lcom/heytap/health/base/base/BaseFragment;", "Landroidx/compose/runtime/MutableState;", "", "k", "Landroidx/compose/runtime/MutableState;", "mDateTitle", "Lcom/heytap/health/hrv/viewmodel/StressStatAnalyzeVM;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/hrv/viewmodel/StressStatAnalyzeVM;", "mStatFragmentVM", CmcdData.OBJECT_TYPE_MANIFEST, "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nYearStatView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 YearStatView.kt\ncom/heytap/health/hrv/ui/item/YearStatView\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,245:1\n73#2,7:246\n80#2:281\n84#2:350\n78#3,11:253\n78#3,11:288\n91#3:338\n91#3:349\n456#4,8:264\n464#4,3:278\n456#4,8:299\n464#4,3:313\n467#4,3:335\n467#4,3:346\n3737#5,6:272\n3737#5,6:307\n68#6,6:282\n74#6:316\n78#6:339\n1225#7,6:317\n1225#7,6:323\n1225#7,6:329\n1225#7,6:340\n*S KotlinDebug\n*F\n+ 1 YearStatView.kt\ncom/heytap/health/hrv/ui/item/YearStatView\n*L\n68#1:246,7\n68#1:281\n68#1:350\n68#1:253,11\n69#1:288,11\n69#1:338\n68#1:349\n68#1:264,8\n68#1:278,3\n69#1:299,8\n69#1:313,3\n69#1:335,3\n68#1:346,3\n68#1:272,6\n69#1:307,6\n69#1:282,6\n69#1:316\n69#1:339\n72#1:317,6\n73#1:323,6\n75#1:329,6\n79#1:340,6\n*E\n"})
/* loaded from: classes10.dex */
public final class p1q extends we1 {
    public static final int n = 8;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final BaseFragment fragment;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final MutableState<String> mDateTitle;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final StressStatAnalyzeVM mStatFragmentVM;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/oplus/aiunit/vision/p1q$b", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends MarkerViewValueFormatter {
        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getContentLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            Object data = entry.getData();
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
            TimeStampedData timeStampedData = (TimeStampedData) data;
            return uk9.a(timeStampedData.getHeartRateType()) + " " + c3d.h((int) timeStampedData.getY());
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getTitleLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            if (!(entry.getData() instanceof TimeStampedData)) {
                return "anything";
            }
            Object data = entry.getData();
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
            String strD = op9.d(((TimeStampedData) data).getTimestamp(), "yyyMMM");
            Intrinsics.checkNotNull(strD);
            return strD;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1q(@NotNull BaseFragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
        this.mDateTitle = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
        this.mStatFragmentVM = (StressStatAnalyzeVM) new ViewModelProvider(fragment).get(StressStatAnalyzeVM.class);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit X(final p1q p1qVar, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(552647585, i, -1, "com.heytap.health.hrv.ui.item.YearStatView.createView.<anonymous>.<anonymous> (YearStatView.kt:67)");
            }
            composer.startReplaceableGroup(-483455358);
            Modifier.Companion companion = Modifier.INSTANCE;
            Arrangement.Vertical top = Arrangement.INSTANCE.getTop();
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion2.getStart(), composer, 0);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            Modifier modifierC = dv0.c(BackgroundKt.m202backgroundbw27NRU$default(companion, ColorResources_androidKt.colorResource(com.heytap.health.base.R$color.lib_base_card_white_bg, composer, 0), null, 2, null));
            composer.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion2.getTopStart(), false, composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierC);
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
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            MutableState<String> mutableState = p1qVar.mDateTitle;
            boolean zChangedInstance = composer.changedInstance(p1qVar);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.h1q
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return p1q.Y(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            boolean zChangedInstance2 = composer.changedInstance(p1qVar);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.i1q
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return p1q.Z(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            Function0 function02 = (Function0) objRememberedValue2;
            MutableState<Pair<Boolean, Boolean>> mutableStateC = p1qVar.C();
            boolean zChangedInstance3 = composer.changedInstance(p1qVar);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.j1q
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return p1q.a0(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            dq3.g(mutableState, function0, function02, mutableStateC, (Function0) objRememberedValue3, composer, 0, 0);
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            Modifier modifierG = OverScrollModifierKt.g(SizeKt.fillMaxHeight$default(companion, 0.0f, 1, null), false, null, 0.0f, 0.0f, null, null, 63, null);
            boolean zChangedInstance4 = composer.changedInstance(p1qVar);
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.oplus.aiunit.vision.k1q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return p1q.b0(this.i, (LazyListScope) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue4);
            }
            LazyDslKt.LazyColumn(modifierG, null, null, false, null, null, null, false, (Function1) objRememberedValue4, composer, 0, 254);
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

    public static final Unit Y(p1q p1qVar) {
        p1qVar.F(false);
        return Unit.INSTANCE;
    }

    public static final Unit Z(p1q p1qVar) {
        p1qVar.F(true);
        return Unit.INSTANCE;
    }

    public static final Unit a0(p1q p1qVar) {
        p1qVar.H();
        return Unit.INSTANCE;
    }

    public static final Unit b0(final p1q p1qVar, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(2035506859, true, new Function3() { // from class: com.oplus.aiunit.vision.l1q
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return p1q.c0(this.i, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit c0(p1q p1qVar, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2035506859, i, -1, "com.heytap.health.hrv.ui.item.YearStatView.createView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (YearStatView.kt:80)");
            }
            p1qVar.n(composer, 0);
            eol.w(p1qVar.mStatFragmentVM.C(), composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private final void d0() {
        getMViewModel().B().observe(this.fragment, new c(new Function1() { // from class: com.oplus.aiunit.vision.n1q
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return p1q.e0(this.i, (List) obj);
            }
        }));
        this.mStatFragmentVM.E().observe(this.fragment, new c(new Function1() { // from class: com.oplus.aiunit.vision.o1q
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return p1q.f0(this.i, (Pair) obj);
            }
        }));
    }

    public static final Unit e0(p1q p1qVar, List list) {
        Intrinsics.checkNotNull(list);
        List<PhysicalMentalStat> mutableList = CollectionsKt.toMutableList((Collection) list);
        p1qVar.i0(mutableList);
        p1qVar.j0(p1qVar.B(), mutableList);
        return Unit.INSTANCE;
    }

    public static final Unit f0(p1q p1qVar, Pair pair) throws NumberFormatException {
        Intrinsics.checkNotNull(pair);
        p1qVar.k0(pair);
        gm8.Companion companion = gm8.INSTANCE;
        LocalDate localDateO = z45.o(companion.g(((Number) pair.getFirst()).longValue()));
        LocalDate localDateG = z45.g(companion.g(((Number) pair.getSecond()).longValue()));
        List<PhysicalMentalStat> value = p1qVar.getMViewModel().A().getValue();
        if (value != null) {
            StressStatAnalyzeVM stressStatAnalyzeVM = p1qVar.mStatFragmentVM;
            String str = localDateO.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            int i = Integer.parseInt(str);
            String str2 = localDateG.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            stressStatAnalyzeVM.v(value, i, Integer.parseInt(str2), 7);
        }
        p1qVar.B().moveViewToX(p1qVar.K(((Number) pair.getFirst()).longValue()));
        p1qVar.L(z45.x(z45.o(companion.g(((Number) pair.getFirst()).longValue()))), z45.x(z45.g(companion.g(((Number) pair.getSecond()).longValue()))));
        return Unit.INSTANCE;
    }

    public static final String g0(p1q p1qVar, int i, double d) {
        int i2 = (int) d;
        if (i2 < 0 || p1qVar.D().size() <= i2) {
            return "";
        }
        long timestamp = p1qVar.D().get(i2).getTimestamp();
        return i == 0 ? op9.d(timestamp, "MMM") : c3d.h(LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault()).toLocalDate().getMonthValue());
    }

    private final void h0() {
        d0();
    }

    private final void k0(Pair<Long, Long> rangePair) {
        String strD;
        String strD2;
        String str;
        gm8.Companion companion = gm8.INSTANCE;
        LocalDate localDateG = companion.g(rangePair.getFirst().longValue());
        LocalDate localDateA = companion.a();
        if (localDateG.getMonthValue() == 1) {
            strD = op9.d(rangePair.getFirst().longValue(), "yyyy");
            Intrinsics.checkNotNullExpressionValue(strD, "localeDateFormat(...)");
            strD2 = op9.d(rangePair.getSecond().longValue(), "yyyy");
            Intrinsics.checkNotNullExpressionValue(strD2, "localeDateFormat(...)");
        } else if (localDateG.getYear() == localDateA.getYear()) {
            strD = op9.d(rangePair.getFirst().longValue(), "MMM");
            Intrinsics.checkNotNullExpressionValue(strD, "localeDateFormat(...)");
            strD2 = op9.d(rangePair.getSecond().longValue(), "MMM");
            Intrinsics.checkNotNullExpressionValue(strD2, "localeDateFormat(...)");
        } else {
            strD = op9.d(rangePair.getFirst().longValue(), "yyyyMMM");
            Intrinsics.checkNotNullExpressionValue(strD, "localeDateFormat(...)");
            strD2 = op9.d(rangePair.getSecond().longValue(), "yyyyMMM");
            Intrinsics.checkNotNullExpressionValue(strD2, "localeDateFormat(...)");
        }
        if (localDateG.getMonthValue() == 1) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            str = String.format("%1$s", Arrays.copyOf(new Object[]{strD}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            str = String.format("%1$s-%2$s", Arrays.copyOf(new Object[]{strD, strD2}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        this.mDateTitle.setValue(str);
    }

    @NotNull
    public View W() {
        Context contextRequireContext = this.fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(552647585, true, new Function2() { // from class: com.oplus.aiunit.vision.g1q
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return p1q.X(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        return composeView;
    }

    @Override // com.oplus.aiunit.vision.xw9
    public void a(@NotNull BaseChart chart) {
        Intrinsics.checkNotNullParameter(chart, "chart");
        chart.getXAxis().setLabelCount(12);
        chart.setExtraSpace(0.5f);
        CommonMarkerView commonMarkerView = new CommonMarkerView(chart.getContext(), new b());
        chart.setMarker(commonMarkerView);
        commonMarkerView.setChartView(chart);
        chart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.m1q
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return p1q.g0(this.a, i, d);
            }
        });
        BaseFragment baseFragment = this.fragment;
        BaseChart baseChartB = B();
        ViewPortHandler viewPortHandler = B().getViewPortHandler();
        chart.setOnTouchListener(new HChartTouchListener(baseFragment, baseChartB, viewPortHandler != null ? viewPortHandler.getMatrixTouch() : null, 3.0f, 2, 0, 32, null));
        h0();
    }

    public final void i0(List<PhysicalMentalStat> list) {
        if (list.isEmpty()) {
            return;
        }
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("yyyyMMdd");
        LocalDate localDateT = z45.t(h55.a(((PhysicalMentalStat) CollectionsKt.last((List) list)).getDate()));
        int monthValue = 12 - localDateT.getMonthValue();
        int i = 1;
        if (1 > monthValue) {
            return;
        }
        while (true) {
            String str = localDateT.plusMonths(i).format(dateTimeFormatterOfPattern);
            Intrinsics.checkNotNull(str);
            list.add(new PhysicalMentalStat(null, Integer.parseInt(str), null, null, 0, 0, 0, 0, 0, 0L, 0, 0L, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16777213, null));
            if (i == monthValue) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void j0(BaseChart chart, List<PhysicalMentalStat> list) {
        Intent intent;
        f2b.o("YearStatView", "updateChartData list:" + list);
        if (list.isEmpty()) {
            return;
        }
        long jA = h55.a(((PhysicalMentalStat) CollectionsKt.first((List) list)).getDate());
        gm8.Companion companion = gm8.INSTANCE;
        long jC = companion.c(h55.a(((PhysicalMentalStat) CollectionsKt.last((List) list)).getDate()));
        long jBetween = ChronoUnit.MONTHS.between(companion.g(jA), companion.g(jC));
        chart.setTimeXAxisMinimum(0L);
        chart.setTimeXAxisMaximum(jBetween);
        chart.setVisibleXRange(12.0f, 12.0f);
        D().clear();
        D().addAll(CollectionsKt.toMutableList((Collection) A(list)));
        chart.setLineStrokeWidth(10.0f);
        chart.setCircleStrokeRadius(4.0f);
        chart.setCircleStrokeHoleRadius(5.0f);
        chart.setBarEntryDataYear(D());
        long jD = companion.d(jC);
        long jC2 = companion.c(jC);
        FragmentActivity activity = this.fragment.getActivity();
        Long l = (Long) ((activity == null || (intent = activity.getIntent()) == null) ? null : intent.getSerializableExtra("jump_date"));
        if (l != null) {
            jC2 = l.longValue();
            LocalDate localDatePlusDays = z45.t(jC).minusYears(1L).plusDays(1L);
            Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
            jD = companion.k(localDatePlusDays);
        }
        this.mStatFragmentVM.H(new Pair<>(Long.valueOf(jD), Long.valueOf(jC2)));
    }

    @Override // com.oplus.aiunit.vision.xw9
    @NotNull
    public ChartType type() {
        return ChartType.YEAR;
    }
}
