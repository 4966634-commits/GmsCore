package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.text.format.DateFormat;
import android.view.View;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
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
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalAchievement;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.hrv.ui.achievement.AchMonthEnterViewKt;
import com.heytap.health.hrv.ui.chart.BaseChart;
import com.heytap.health.hrv.ui.chart.HChartTouchListener;
import com.heytap.health.hrv.util.ChartType;
import com.heytap.health.hrv.viewmodel.StressStatAnalyzeVM;
import com.heytap.sporthealth.blib.compose.modifier.OverScrollModifierKt;
import com.oplus.aiunit.vision.gm8;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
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
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 )2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0019\u001a\u00020\u000e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001b\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lcom/oplus/aiunit/vision/zdc;", "Lcom/oplus/aiunit/vision/we1;", "Lcom/heytap/health/base/base/BaseFragment;", "fragment", "<init>", "(Lcom/heytap/health/base/base/BaseFragment;)V", "Lcom/heytap/health/hrv/util/ChartType;", "type", "()Lcom/heytap/health/hrv/util/ChartType;", "Landroid/view/View;", "X", "()Landroid/view/View;", "Lcom/heytap/health/hrv/ui/chart/BaseChart;", "chart", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/hrv/ui/chart/BaseChart;)V", "j0", "()V", "", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalStat;", "list", "l0", "(Lcom/heytap/health/hrv/ui/chart/BaseChart;Ljava/util/List;)V", "", "k0", "(Ljava/util/List;)V", "f0", "j", "Lcom/heytap/health/base/base/BaseFragment;", "getFragment", "()Lcom/heytap/health/base/base/BaseFragment;", "Landroidx/compose/runtime/MutableState;", "", "k", "Landroidx/compose/runtime/MutableState;", "mDateTitle", "Lcom/heytap/health/hrv/viewmodel/StressStatAnalyzeVM;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/hrv/viewmodel/StressStatAnalyzeVM;", "mStatFragmentVM", CmcdData.OBJECT_TYPE_MANIFEST, "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMonthStatView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MonthStatView.kt\ncom/heytap/health/hrv/ui/item/MonthStatView\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,261:1\n1225#2,6:262\n1225#2,6:339\n1225#2,6:345\n1225#2,6:351\n1225#2,6:362\n73#3,7:268\n80#3:303\n84#3:372\n78#4,11:275\n78#4,11:310\n91#4:360\n91#4:371\n456#5,8:286\n464#5,3:300\n456#5,8:321\n464#5,3:335\n467#5,3:357\n467#5,3:368\n3737#6,6:294\n3737#6,6:329\n68#7,6:304\n74#7:338\n78#7:361\n*S KotlinDebug\n*F\n+ 1 MonthStatView.kt\ncom/heytap/health/hrv/ui/item/MonthStatView\n*L\n82#1:262,6\n72#1:339,6\n73#1:345,6\n75#1:351,6\n79#1:362,6\n68#1:268,7\n68#1:303\n68#1:372\n68#1:275,11\n69#1:310,11\n69#1:360\n68#1:371\n68#1:286,8\n68#1:300,3\n69#1:321,8\n69#1:335,3\n69#1:357,3\n68#1:368,3\n68#1:294,6\n69#1:329,6\n69#1:304,6\n69#1:338\n69#1:361\n*E\n"})
/* loaded from: classes10.dex */
public final class zdc extends we1 {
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

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/oplus/aiunit/vision/zdc$b", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
            String strD = op9.d(((TimeStampedData) data).getTimestamp(), "yyyMMMdd");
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
    public zdc(@NotNull BaseFragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
        this.mDateTitle = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
        this.mStatFragmentVM = (StressStatAnalyzeVM) new ViewModelProvider(fragment).get(StressStatAnalyzeVM.class);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Y(final zdc zdcVar, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1292339305, i, -1, "com.heytap.health.hrv.ui.item.MonthStatView.createView.<anonymous>.<anonymous> (MonthStatView.kt:67)");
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
            MutableState<String> mutableState = zdcVar.mDateTitle;
            boolean zChangedInstance = composer.changedInstance(zdcVar);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.qdc
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return zdc.c0(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            boolean zChangedInstance2 = composer.changedInstance(zdcVar);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.rdc
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return zdc.d0(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            Function0 function02 = (Function0) objRememberedValue2;
            MutableState<Pair<Boolean, Boolean>> mutableStateC = zdcVar.C();
            boolean zChangedInstance3 = composer.changedInstance(zdcVar);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.sdc
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return zdc.e0(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            dq3.g(mutableState, function0, function02, mutableStateC, (Function0) objRememberedValue3, composer, 0, 0);
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            Modifier modifierG = OverScrollModifierKt.g(companion, false, null, 0.0f, 0.0f, null, null, 63, null);
            boolean zChangedInstance4 = composer.changedInstance(zdcVar);
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.oplus.aiunit.vision.tdc
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return zdc.Z(this.i, (LazyListScope) obj);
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

    public static final Unit Z(final zdc zdcVar, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(2101248033, true, new Function3() { // from class: com.oplus.aiunit.vision.udc
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return zdc.a0(this.i, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit a0(final zdc zdcVar, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2101248033, i, -1, "com.heytap.health.hrv.ui.item.MonthStatView.createView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MonthStatView.kt:80)");
            }
            zdcVar.n(composer, 0);
            LiveData<List<Boolean>> liveDataB = zdcVar.mStatFragmentVM.B();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierC = dv0.c(companion);
            boolean zChangedInstance = composer.changedInstance(zdcVar);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.vdc
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return zdc.b0(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            AchMonthEnterViewKt.k(liveDataB, modifierC, (Function0) objRememberedValue, composer, 0, 0);
            eol.k(6, zdcVar.mStatFragmentVM.C(), zdcVar.mStatFragmentVM.D(), dv0.c(companion), composer, 6, 0);
            hyb.d(zdcVar.mStatFragmentVM.D(), dv0.c(companion), composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final String b0(zdc zdcVar) {
        Pair<Long, Long> value = zdcVar.mStatFragmentVM.E().getValue();
        return String.valueOf(h55.i(value != null ? value.getFirst().longValue() : System.currentTimeMillis()));
    }

    public static final Unit c0(zdc zdcVar) {
        zdcVar.F(false);
        return Unit.INSTANCE;
    }

    public static final Unit d0(zdc zdcVar) {
        zdcVar.F(true);
        return Unit.INSTANCE;
    }

    public static final Unit e0(zdc zdcVar) {
        zdcVar.H();
        return Unit.INSTANCE;
    }

    public static final Unit g0(zdc zdcVar, List list) {
        Intrinsics.checkNotNull(list);
        List<PhysicalMentalStat> mutableList = CollectionsKt.toMutableList((Collection) list);
        zdcVar.k0(mutableList);
        zdcVar.l0(zdcVar.B(), mutableList);
        return Unit.INSTANCE;
    }

    public static final Unit h0(zdc zdcVar, Pair pair) throws NumberFormatException {
        String strD;
        String strD2;
        String str;
        gm8.Companion companion = gm8.INSTANCE;
        LocalDate localDateG = companion.g(((Number) pair.getFirst()).longValue());
        LocalDate localDateG2 = companion.g(((Number) pair.getSecond()).longValue());
        LocalDate localDateA = companion.a();
        if (localDateG.getDayOfMonth() == 1) {
            strD = op9.d(((Number) pair.getFirst()).longValue(), "yyyyMMM");
            Intrinsics.checkNotNullExpressionValue(strD, "localeDateFormat(...)");
            strD2 = op9.d(((Number) pair.getSecond()).longValue(), "yyyyMMM");
            Intrinsics.checkNotNullExpressionValue(strD2, "localeDateFormat(...)");
        } else if (localDateG.getYear() == localDateA.getYear()) {
            strD = op9.d(((Number) pair.getFirst()).longValue(), "MMMdd");
            Intrinsics.checkNotNullExpressionValue(strD, "localeDateFormat(...)");
            strD2 = op9.d(((Number) pair.getSecond()).longValue(), "MMMdd");
            Intrinsics.checkNotNullExpressionValue(strD2, "localeDateFormat(...)");
        } else {
            strD = op9.d(((Number) pair.getFirst()).longValue(), "yyyyMMMdd");
            Intrinsics.checkNotNullExpressionValue(strD, "localeDateFormat(...)");
            strD2 = op9.d(((Number) pair.getSecond()).longValue(), "yyyyMMMdd");
            Intrinsics.checkNotNullExpressionValue(strD2, "localeDateFormat(...)");
        }
        if (localDateG.getDayOfMonth() == 1) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            str = String.format("%1$s", Arrays.copyOf(new Object[]{strD}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            str = String.format("%1$s-%2$s", Arrays.copyOf(new Object[]{strD, strD2}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        zdcVar.mDateTitle.setValue(str);
        List<PhysicalMentalStat> value = zdcVar.getMViewModel().A().getValue();
        if (value != null) {
            LocalDate localDateG3 = localDateG.getDayOfMonth() == 1 ? z45.g(localDateG) : localDateG2;
            StressStatAnalyzeVM stressStatAnalyzeVM = zdcVar.mStatFragmentVM;
            String str2 = localDateG.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            int i = Integer.parseInt(str2);
            String str3 = localDateG3.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            stressStatAnalyzeVM.v(value, i, Integer.parseInt(str3), 6);
            StressStatAnalyzeVM stressStatAnalyzeVM2 = zdcVar.mStatFragmentVM;
            String str4 = localDateG.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            int i2 = Integer.parseInt(str4);
            String str5 = localDateG3.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
            Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
            stressStatAnalyzeVM2.w(value, i2, Integer.parseInt(str5), ((Number) pair.getFirst()).longValue(), ((Number) pair.getSecond()).longValue());
        }
        List<PhysicalMentalAchievement> value2 = zdcVar.getMViewModel().z().getValue();
        if (value2 != null) {
            StressStatAnalyzeVM stressStatAnalyzeVM3 = zdcVar.mStatFragmentVM;
            String str6 = localDateG.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
            Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
            int i3 = Integer.parseInt(str6);
            String str7 = localDateG2.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
            Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
            stressStatAnalyzeVM3.A(value2, i3, Integer.parseInt(str7));
        }
        zdcVar.B().moveViewToX(zdcVar.J(((Number) pair.getFirst()).longValue(), zdcVar.B()));
        zdcVar.L(((Number) pair.getFirst()).longValue(), ((Number) pair.getSecond()).longValue());
        return Unit.INSTANCE;
    }

    public static final String i0(zdc zdcVar, int i, double d) {
        long unit = (long) (d * zdcVar.B().getXAxisTimeUnit().getUnit());
        return i == 0 ? op9.d(unit, "MMMdd") : op9.b(unit, System.currentTimeMillis()) ? zdcVar.fragment.getString(com.heytap.health.base.R$string.lib_base_chart_today) : DateFormat.format("d", new Date(unit)).toString();
    }

    @NotNull
    public View X() {
        Context contextRequireContext = this.fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-1292339305, true, new Function2() { // from class: com.oplus.aiunit.vision.pdc
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return zdc.Y(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        return composeView;
    }

    @Override // com.oplus.aiunit.vision.xw9
    public void a(@NotNull BaseChart chart) {
        Intrinsics.checkNotNullParameter(chart, "chart");
        chart.getXAxis().setLabelCount(5, true);
        chart.setExtraSpace(0.5f);
        chart.setXAxisTimeUnit(TimeUnit.DAY);
        CommonMarkerView commonMarkerView = new CommonMarkerView(chart.getContext(), new b());
        chart.setMarker(commonMarkerView);
        commonMarkerView.setChartView(chart);
        chart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.wdc
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return zdc.i0(this.a, i, d);
            }
        });
        BaseFragment baseFragment = this.fragment;
        BaseChart baseChartB = B();
        ViewPortHandler viewPortHandler = B().getViewPortHandler();
        chart.setOnTouchListener(new HChartTouchListener(baseFragment, baseChartB, viewPortHandler != null ? viewPortHandler.getMatrixTouch() : null, 3.0f, 1, 0, 32, null));
        j0();
    }

    public final void f0() {
        getMViewModel().A().observe(this.fragment, new c(new Function1() { // from class: com.oplus.aiunit.vision.xdc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return zdc.g0(this.i, (List) obj);
            }
        }));
        this.mStatFragmentVM.E().observe(this.fragment, new c(new Function1() { // from class: com.oplus.aiunit.vision.ydc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return zdc.h0(this.i, (Pair) obj);
            }
        }));
    }

    public final void j0() {
        f0();
    }

    public final void k0(List<PhysicalMentalStat> list) {
        if (list.isEmpty()) {
            return;
        }
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("yyyyMMdd");
        LocalDate localDateT = z45.t(h55.a(((PhysicalMentalStat) CollectionsKt.last((List) list)).getDate()));
        int dayOfMonth = 31 - localDateT.getDayOfMonth();
        int i = 1;
        if (1 > dayOfMonth) {
            return;
        }
        while (true) {
            String str = localDateT.plusDays(i).format(dateTimeFormatterOfPattern);
            Intrinsics.checkNotNull(str);
            list.add(new PhysicalMentalStat(null, Integer.parseInt(str), null, null, 0, 0, 0, 0, 0, 0L, 0, 0L, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16777213, null));
            if (i == dayOfMonth) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void l0(BaseChart chart, List<PhysicalMentalStat> list) {
        Intent intent;
        f2b.o("MonthStatView", "updateChartData list:" + list);
        if (list.isEmpty()) {
            return;
        }
        gm8.Companion companion = gm8.INSTANCE;
        long jB = companion.b(h55.a(list.get(0).getDate()));
        long jA = h55.a(((PhysicalMentalStat) CollectionsKt.last((List) list)).getDate());
        chart.setTimeXAxisMinimum(jB);
        chart.setTimeXAxisMaximum(jA);
        chart.setVisibleXRange(31.0f, 31.0f);
        D().clear();
        D().addAll(CollectionsKt.toMutableList((Collection) A(list)));
        chart.m(D(), 0.6f);
        long jB2 = companion.b(System.currentTimeMillis());
        LocalDate localDatePlusDays = z45.t(jB2).plusDays(30L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
        long jX = z45.x(localDatePlusDays);
        FragmentActivity activity = this.fragment.getActivity();
        Long l = (Long) ((activity == null || (intent = activity.getIntent()) == null) ? null : intent.getSerializableExtra("jump_date"));
        if (l != null) {
            jX = l.longValue();
            LocalDate localDateMinusDays = z45.t(jA).minusDays(30L);
            Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
            jB2 = companion.k(localDateMinusDays);
        }
        this.mStatFragmentVM.H(new Pair<>(Long.valueOf(jB2), Long.valueOf(jX)));
    }

    @Override // com.oplus.aiunit.vision.xw9
    @NotNull
    public ChartType type() {
        return ChartType.MONTH;
    }
}
