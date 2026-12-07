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
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.hrv.ui.chart.BaseChart;
import com.heytap.health.hrv.ui.chart.HChartTouchListener;
import com.heytap.health.hrv.util.ChartType;
import com.heytap.health.hrv.viewmodel.StressStatAnalyzeVM;
import com.heytap.sporthealth.blib.compose.modifier.OverScrollModifierKt;
import com.oplus.aiunit.vision.gm8;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjuster;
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
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 .2\u00020\u0001:\u0001\u0017B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\bJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001f\u001a\u00020\u00062\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lcom/oplus/aiunit/vision/sgp;", "Lcom/oplus/aiunit/vision/we1;", "Lcom/heytap/health/base/base/BaseFragment;", "fragment", "<init>", "(Lcom/heytap/health/base/base/BaseFragment;)V", "", "h0", "()V", "Lcom/heytap/health/hrv/ui/chart/BaseChart;", "chart", "", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalStat;", "list", "j0", "(Lcom/heytap/health/hrv/ui/chart/BaseChart;Ljava/util/List;)V", "d0", "Lcom/heytap/health/hrv/util/ChartType;", "type", "()Lcom/heytap/health/hrv/util/ChartType;", "Landroid/view/View;", ExifInterface.LONGITUDE_WEST, "()Landroid/view/View;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/hrv/ui/chart/BaseChart;)V", "", "i0", "(Ljava/util/List;)V", "Lkotlin/Pair;", "", "rangePair", "k0", "(Lkotlin/Pair;)V", "j", "Lcom/heytap/health/base/base/BaseFragment;", "getFragment", "()Lcom/heytap/health/base/base/BaseFragment;", "Landroidx/compose/runtime/MutableState;", "", "k", "Landroidx/compose/runtime/MutableState;", "mDateTitle", "Lcom/heytap/health/hrv/viewmodel/StressStatAnalyzeVM;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/hrv/viewmodel/StressStatAnalyzeVM;", "mStatFragmentVM", CmcdData.OBJECT_TYPE_MANIFEST, "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWeekStatView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WeekStatView.kt\ncom/heytap/health/hrv/ui/item/WeekStatView\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,231:1\n73#2,7:232\n80#2:267\n84#2:336\n78#3,11:239\n78#3,11:274\n91#3:324\n91#3:335\n456#4,8:250\n464#4,3:264\n456#4,8:285\n464#4,3:299\n467#4,3:321\n467#4,3:332\n3737#5,6:258\n3737#5,6:293\n68#6,6:268\n74#6:302\n78#6:325\n1225#7,6:303\n1225#7,6:309\n1225#7,6:315\n1225#7,6:326\n*S KotlinDebug\n*F\n+ 1 WeekStatView.kt\ncom/heytap/health/hrv/ui/item/WeekStatView\n*L\n65#1:232,7\n65#1:267\n65#1:336\n65#1:239,11\n66#1:274,11\n66#1:324\n65#1:335\n65#1:250,8\n65#1:264,3\n66#1:285,8\n66#1:299,3\n66#1:321,3\n65#1:332,3\n65#1:258,6\n66#1:293,6\n66#1:268,6\n66#1:302\n66#1:325\n69#1:303,6\n70#1:309,6\n72#1:315,6\n76#1:326,6\n*E\n"})
/* loaded from: classes10.dex */
public final class sgp extends we1 {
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

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/oplus/aiunit/vision/sgp$b", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
    public sgp(@NotNull BaseFragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
        this.mDateTitle = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
        this.mStatFragmentVM = (StressStatAnalyzeVM) new ViewModelProvider(fragment).get(StressStatAnalyzeVM.class);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit X(final sgp sgpVar, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-63026957, i, -1, "com.heytap.health.hrv.ui.item.WeekStatView.createView.<anonymous>.<anonymous> (WeekStatView.kt:64)");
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
            MutableState<String> mutableState = sgpVar.mDateTitle;
            boolean zChangedInstance = composer.changedInstance(sgpVar);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.kgp
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return sgp.Y(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            boolean zChangedInstance2 = composer.changedInstance(sgpVar);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.lgp
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return sgp.Z(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            Function0 function02 = (Function0) objRememberedValue2;
            MutableState<Pair<Boolean, Boolean>> mutableStateC = sgpVar.C();
            boolean zChangedInstance3 = composer.changedInstance(sgpVar);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.mgp
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return sgp.a0(this.i);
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
            boolean zChangedInstance4 = composer.changedInstance(sgpVar);
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.oplus.aiunit.vision.ngp
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return sgp.b0(this.i, (LazyListScope) obj);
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

    public static final Unit Y(sgp sgpVar) {
        sgpVar.F(false);
        return Unit.INSTANCE;
    }

    public static final Unit Z(sgp sgpVar) {
        sgpVar.F(true);
        return Unit.INSTANCE;
    }

    public static final Unit a0(sgp sgpVar) {
        sgpVar.H();
        return Unit.INSTANCE;
    }

    public static final Unit b0(final sgp sgpVar, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1419832317, true, new Function3() { // from class: com.oplus.aiunit.vision.ogp
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return sgp.c0(this.i, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit c0(sgp sgpVar, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1419832317, i, -1, "com.heytap.health.hrv.ui.item.WeekStatView.createView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (WeekStatView.kt:77)");
            }
            sgpVar.n(composer, 0);
            eol.k(5, sgpVar.mStatFragmentVM.C(), null, dv0.c(Modifier.INSTANCE), composer, 6, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private final void d0() {
        getMViewModel().A().observe(this.fragment, new c(new Function1() { // from class: com.oplus.aiunit.vision.qgp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return sgp.e0(this.i, (List) obj);
            }
        }));
        this.mStatFragmentVM.E().observe(this.fragment, new c(new Function1() { // from class: com.oplus.aiunit.vision.rgp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return sgp.f0(this.i, (Pair) obj);
            }
        }));
    }

    public static final Unit e0(sgp sgpVar, List list) {
        Intrinsics.checkNotNull(list);
        List<PhysicalMentalStat> mutableList = CollectionsKt.toMutableList((Collection) list);
        sgpVar.i0(mutableList);
        sgpVar.j0(sgpVar.B(), mutableList);
        BaseChart baseChartB = sgpVar.B();
        BaseFragment baseFragment = sgpVar.fragment;
        BaseChart baseChartB2 = sgpVar.B();
        ViewPortHandler viewPortHandler = sgpVar.B().getViewPortHandler();
        baseChartB.setOnTouchListener((ChartTouchListener) new HChartTouchListener(baseFragment, baseChartB2, viewPortHandler != null ? viewPortHandler.getMatrixTouch() : null, 3.0f, 0, 0, 32, null));
        return Unit.INSTANCE;
    }

    public static final Unit f0(sgp sgpVar, Pair pair) throws NumberFormatException {
        Intrinsics.checkNotNull(pair);
        sgpVar.k0(pair);
        gm8.Companion companion = gm8.INSTANCE;
        LocalDate localDateG = companion.g(((Number) pair.getFirst()).longValue());
        LocalDate localDateG2 = companion.g(((Number) pair.getSecond()).longValue());
        List<PhysicalMentalStat> value = sgpVar.getMViewModel().A().getValue();
        if (value != null) {
            StressStatAnalyzeVM stressStatAnalyzeVM = sgpVar.mStatFragmentVM;
            String str = localDateG.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            int i = Integer.parseInt(str);
            String str2 = localDateG2.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            stressStatAnalyzeVM.v(value, i, Integer.parseInt(str2), 5);
        }
        sgpVar.B().moveViewToX(sgpVar.J(((Number) pair.getFirst()).longValue(), sgpVar.B()));
        sgpVar.L(((Number) pair.getFirst()).longValue(), ((Number) pair.getSecond()).longValue());
        return Unit.INSTANCE;
    }

    public static final String g0(BaseChart baseChart, sgp sgpVar, int i, double d) {
        long unit = (long) (d * baseChart.getXAxisTimeUnit().getUnit());
        return op9.b(unit, System.currentTimeMillis()) ? sgpVar.fragment.getString(com.heytap.health.base.R$string.lib_base_chart_today) : vgp.e(unit);
    }

    private final void h0() {
        d0();
    }

    private final void j0(BaseChart chart, List<PhysicalMentalStat> list) {
        Intent intent;
        f2b.o("WeekStatView", "updateChartData list:" + list);
        if (list.isEmpty()) {
            return;
        }
        gm8.Companion companion = gm8.INSTANCE;
        LocalDate localDateG = companion.g(h55.a(list.get(0).getDate()));
        DayOfWeek dayOfWeek = DayOfWeek.MONDAY;
        LocalDate localDateWith = localDateG.with((TemporalAdjuster) dayOfWeek);
        Intrinsics.checkNotNullExpressionValue(localDateWith, "with(...)");
        long jX = z45.x(localDateWith);
        LocalDate localDateWith2 = companion.g(h55.a(((PhysicalMentalStat) CollectionsKt.last((List) list)).getDate())).with((TemporalAdjuster) DayOfWeek.SUNDAY);
        Intrinsics.checkNotNullExpressionValue(localDateWith2, "with(...)");
        long jX2 = z45.x(localDateWith2);
        chart.setTimeXAxisMinimum(jX);
        chart.setTimeXAxisMaximum(jX2);
        chart.setVisibleXRange(7.0f, 7.0f);
        D().clear();
        D().addAll(CollectionsKt.toMutableList((Collection) A(list)));
        chart.m(D(), 0.4f);
        LocalDate localDateWith3 = companion.g(h55.a(((PhysicalMentalStat) CollectionsKt.last((List) list)).getDate())).with((TemporalAdjuster) dayOfWeek);
        Intrinsics.checkNotNullExpressionValue(localDateWith3, "with(...)");
        long jX3 = z45.x(localDateWith3);
        FragmentActivity activity = this.fragment.getActivity();
        Long l = (Long) ((activity == null || (intent = activity.getIntent()) == null) ? null : intent.getSerializableExtra("jump_date"));
        if (l != null) {
            jX2 = l.longValue();
            LocalDate localDatePlusDays = z45.t(jX2).minusWeeks(1L).plusDays(1L);
            Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
            jX3 = companion.k(localDatePlusDays);
        }
        this.mStatFragmentVM.H(new Pair<>(Long.valueOf(jX3), Long.valueOf(jX2)));
    }

    @NotNull
    public View W() {
        Context contextRequireContext = this.fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-63026957, true, new Function2() { // from class: com.oplus.aiunit.vision.jgp
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return sgp.X(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        return composeView;
    }

    @Override // com.oplus.aiunit.vision.xw9
    public void a(@NotNull final BaseChart chart) {
        Intrinsics.checkNotNullParameter(chart, "chart");
        chart.getXAxis().setLabelCount(7);
        chart.setExtraSpace(0.5f);
        chart.setXAxisTimeUnit(TimeUnit.DAY);
        CommonMarkerView commonMarkerView = new CommonMarkerView(chart.getContext(), new b());
        chart.setMarker(commonMarkerView);
        commonMarkerView.setChartView(chart);
        chart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.pgp
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return sgp.g0(chart, this, i, d);
            }
        });
        h0();
    }

    public final void i0(List<PhysicalMentalStat> list) {
        if (list.isEmpty()) {
            return;
        }
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("yyyyMMdd");
        LocalDate localDateT = z45.t(h55.a(((PhysicalMentalStat) CollectionsKt.last((List) list)).getDate()));
        int value = 7 - localDateT.getDayOfWeek().getValue();
        int i = 1;
        if (1 > value) {
            return;
        }
        while (true) {
            String str = localDateT.plusDays(i).format(dateTimeFormatterOfPattern);
            Intrinsics.checkNotNull(str);
            list.add(new PhysicalMentalStat(null, Integer.parseInt(str), null, null, 0, 0, 0, 0, 0, 0L, 0, 0L, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16777213, null));
            if (i == value) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void k0(Pair<Long, Long> rangePair) {
        String strD;
        String strD2;
        gm8.Companion companion = gm8.INSTANCE;
        if (companion.g(rangePair.getFirst().longValue()).getYear() == companion.a().getYear()) {
            strD = op9.d(rangePair.getFirst().longValue(), "MMMdd");
            Intrinsics.checkNotNullExpressionValue(strD, "localeDateFormat(...)");
            strD2 = op9.d(rangePair.getSecond().longValue(), "MMMdd");
            Intrinsics.checkNotNullExpressionValue(strD2, "localeDateFormat(...)");
        } else {
            strD = op9.d(rangePair.getFirst().longValue(), "yyyyMMMdd");
            Intrinsics.checkNotNullExpressionValue(strD, "localeDateFormat(...)");
            strD2 = op9.d(rangePair.getSecond().longValue(), "yyyyMMMdd");
            Intrinsics.checkNotNullExpressionValue(strD2, "localeDateFormat(...)");
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%1$s-%2$s", Arrays.copyOf(new Object[]{strD, strD2}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        this.mDateTitle.setValue(str);
    }

    @Override // com.oplus.aiunit.vision.xw9
    @NotNull
    public ChartType type() {
        return ChartType.WEEK;
    }
}
