package com.oplus.aiunit.vision;

import android.content.Context;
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
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.databaseengine.model.sunshine.SunshineStat;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.heytap.health.sunshine.constant.SunshineConstant;
import com.heytap.health.sunshine.ui.chart.BaseChart;
import com.heytap.health.sunshine.ui.chart.HChartTouchListener;
import com.heytap.health.sunshine.util.ChartType;
import com.heytap.health.sunshine.viewmodel.SunshineStatAnalyzeVM;
import com.heytap.sporthealth.blib.compose.modifier.OverScrollModifierKt;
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
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 52\u00020\u0001:\u0001\u001bB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\fJ\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001e\u001a\u00020\n2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010\"\u001a\u00020\n2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060 H\u0002¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020-0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00066"}, d2 = {"Lcom/oplus/aiunit/vision/vwl;", "Lcom/oplus/aiunit/vision/xe1;", "Lcom/heytap/health/base/base/BaseFragment;", "fragment", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "familyConfig", "", "locationTime", "<init>", "(Lcom/heytap/health/base/base/BaseFragment;Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;J)V", "", "f0", "()V", "Lcom/heytap/health/sunshine/ui/chart/BaseChart;", "chart", "", "Lcom/heytap/databaseengine/model/sunshine/SunshineStat;", "list", "h0", "(Lcom/heytap/health/sunshine/ui/chart/BaseChart;Ljava/util/List;)V", "a0", "Lcom/heytap/health/sunshine/util/ChartType;", "type", "()Lcom/heytap/health/sunshine/util/ChartType;", "Landroid/view/View;", ExifInterface.GPS_DIRECTION_TRUE, "()Landroid/view/View;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/sunshine/ui/chart/BaseChart;)V", "", "g0", "(Ljava/util/List;)V", "Lkotlin/Pair;", "rangePair", "i0", "(Lkotlin/Pair;)V", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/base/base/BaseFragment;", "d0", "()Lcom/heytap/health/base/base/BaseFragment;", CmcdData.OBJECT_TYPE_MANIFEST, "J", "getLocationTime", "()J", "Landroidx/compose/runtime/MutableState;", "", "n", "Landroidx/compose/runtime/MutableState;", "mDateTitle", "Lcom/heytap/health/sunshine/viewmodel/SunshineStatAnalyzeVM;", "o", "Lcom/heytap/health/sunshine/viewmodel/SunshineStatAnalyzeVM;", "mStatFragmentVM", TtmlNode.TAG_P, "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSunshineWeekView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SunshineWeekView.kt\ncom/heytap/health/sunshine/ui/detail/SunshineWeekView\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,247:1\n73#2,7:248\n80#2:283\n84#2:352\n78#3,11:255\n78#3,11:290\n91#3:340\n91#3:351\n456#4,8:266\n464#4,3:280\n456#4,8:301\n464#4,3:315\n467#4,3:337\n467#4,3:348\n3737#5,6:274\n3737#5,6:309\n68#6,6:284\n74#6:318\n78#6:341\n1225#7,6:319\n1225#7,6:325\n1225#7,6:331\n1225#7,6:342\n*S KotlinDebug\n*F\n+ 1 SunshineWeekView.kt\ncom/heytap/health/sunshine/ui/detail/SunshineWeekView\n*L\n60#1:248,7\n60#1:283\n60#1:352\n60#1:255,11\n61#1:290,11\n61#1:340\n60#1:351\n60#1:266,8\n60#1:280,3\n61#1:301,8\n61#1:315,3\n61#1:337,3\n60#1:348,3\n60#1:274,6\n61#1:309,6\n61#1:284,6\n61#1:318\n61#1:341\n68#1:319,6\n69#1:325,6\n71#1:331,6\n75#1:342,6\n*E\n"})
/* loaded from: classes11.dex */
public final class vwl extends xe1 {
    public static final int q = 8;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final BaseFragment fragment;

    /* renamed from: m, reason: from kotlin metadata */
    public final long locationTime;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final MutableState<String> mDateTitle;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final SunshineStatAnalyzeVM mStatFragmentVM;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/oplus/aiunit/vision/vwl$b", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends MarkerViewValueFormatter {
        public b() {
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getContentLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            Object data = entry.getData();
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
            return c3d.h((int) ((TimeStampedData) data).getY()) + vwl.this.getFragment().getString(com.heytap.health.sunshine.R$string.health_sunshine_minute);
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
    public vwl(@NotNull BaseFragment fragment, @Nullable FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean, long j) {
        super(fragment, familyMoreDataDetailConfigBean);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
        this.locationTime = j;
        this.mDateTitle = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
        this.mStatFragmentVM = (SunshineStatAnalyzeVM) new ViewModelProvider(fragment).get(SunshineStatAnalyzeVM.class);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit U(final vwl vwlVar, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1477532074, i, -1, "com.heytap.health.sunshine.ui.detail.SunshineWeekView.createView.<anonymous>.<anonymous> (SunshineWeekView.kt:59)");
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
            MutableState<String> mutableState = vwlVar.mDateTitle;
            boolean zChangedInstance = composer.changedInstance(vwlVar);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.nwl
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return vwl.V(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            boolean zChangedInstance2 = composer.changedInstance(vwlVar);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.owl
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return vwl.W(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            Function0 function02 = (Function0) objRememberedValue2;
            MutableState<Pair<Boolean, Boolean>> mutableStateY = vwlVar.y();
            boolean zChangedInstance3 = composer.changedInstance(vwlVar);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.pwl
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return vwl.X(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            s45.e(mutableState, function0, function02, mutableStateY, (Function0) objRememberedValue3, composer, 0, 0);
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            Modifier modifierG = OverScrollModifierKt.g(companion, false, null, 0.0f, 0.0f, null, null, 63, null);
            boolean zChangedInstance4 = composer.changedInstance(vwlVar);
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.oplus.aiunit.vision.qwl
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return vwl.Y(this.i, (LazyListScope) obj);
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

    public static final Unit V(vwl vwlVar) {
        vwlVar.B(false);
        return Unit.INSTANCE;
    }

    public static final Unit W(vwl vwlVar) {
        vwlVar.B(true);
        return Unit.INSTANCE;
    }

    public static final Unit X(vwl vwlVar) {
        vwlVar.E();
        return Unit.INSTANCE;
    }

    public static final Unit Y(final vwl vwlVar, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-280736244, true, new Function3() { // from class: com.oplus.aiunit.vision.rwl
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return vwl.Z(this.i, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Z(vwl vwlVar, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-280736244, i, -1, "com.heytap.health.sunshine.ui.detail.SunshineWeekView.createView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SunshineWeekView.kt:76)");
            }
            vwlVar.n(composer, 0);
            k5l.k(dv0.c(Modifier.INSTANCE), 5, vwlVar.mStatFragmentVM.G(), composer, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private final void a0() {
        getMViewModel().A().observe(this.fragment, new c(new Function1() { // from class: com.oplus.aiunit.vision.twl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return vwl.b0(this.i, (List) obj);
            }
        }));
        this.mStatFragmentVM.H().observe(this.fragment, new c(new Function1() { // from class: com.oplus.aiunit.vision.uwl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return vwl.c0(this.i, (Pair) obj);
            }
        }));
    }

    public static final Unit b0(vwl vwlVar, List list) throws NumberFormatException {
        Intrinsics.checkNotNull(list);
        List<SunshineStat> mutableList = CollectionsKt.toMutableList((Collection) list);
        vwlVar.g0(mutableList);
        vwlVar.h0(vwlVar.x(), mutableList);
        BaseChart baseChartX = vwlVar.x();
        BaseFragment baseFragment = vwlVar.fragment;
        BaseChart baseChartX2 = vwlVar.x();
        ViewPortHandler viewPortHandler = vwlVar.x().getViewPortHandler();
        baseChartX.setOnTouchListener((ChartTouchListener) new HChartTouchListener(baseFragment, baseChartX2, viewPortHandler != null ? viewPortHandler.getMatrixTouch() : null, 3.0f, 0, 0, 32, null));
        return Unit.INSTANCE;
    }

    public static final Unit c0(vwl vwlVar, Pair pair) throws NumberFormatException {
        Intrinsics.checkNotNull(pair);
        vwlVar.i0(pair);
        ztl ztlVar = ztl.a;
        LocalDate localDateC = ztlVar.c(((Number) pair.getFirst()).longValue());
        LocalDate localDateC2 = ztlVar.c(((Number) pair.getSecond()).longValue());
        List<SunshineStat> value = vwlVar.getMViewModel().A().getValue();
        if (value != null) {
            SunshineStatAnalyzeVM sunshineStatAnalyzeVM = vwlVar.mStatFragmentVM;
            String str = localDateC.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            int i = Integer.parseInt(str);
            String str2 = localDateC2.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            sunshineStatAnalyzeVM.y(value, i, Integer.parseInt(str2), 5);
        }
        vwlVar.x().moveViewToX(vwlVar.G(((Number) pair.getFirst()).longValue(), vwlVar.x()));
        vwlVar.J(((Number) pair.getFirst()).longValue(), ((Number) pair.getSecond()).longValue());
        vwlVar.I(((Number) pair.getFirst()).longValue(), ((Number) pair.getSecond()).longValue());
        return Unit.INSTANCE;
    }

    public static final String e0(BaseChart baseChart, vwl vwlVar, int i, double d) {
        long unit = (long) (d * baseChart.getXAxisTimeUnit().getUnit());
        return op9.b(unit, System.currentTimeMillis()) ? vwlVar.fragment.getString(com.heytap.health.base.R$string.lib_base_chart_today) : vgp.e(unit);
    }

    private final void f0() {
        a0();
    }

    private final void h0(BaseChart chart, List<SunshineStat> list) throws NumberFormatException {
        long jX;
        Pair<Long, Long> value;
        f2b.o("SunshineWeekView", "updateChartData list:" + list);
        if (list.isEmpty()) {
            return;
        }
        ztl ztlVar = ztl.a;
        int i = 0;
        Comparable comparableCoerceAtLeast = RangesKt.coerceAtLeast(ztlVar.c(h55.a(list.get(0).getDate())).with((TemporalAdjuster) DayOfWeek.MONDAY), SunshineConstant.a.a());
        Intrinsics.checkNotNullExpressionValue(comparableCoerceAtLeast, "coerceAtLeast(...)");
        long jX2 = z45.x((LocalDate) comparableCoerceAtLeast);
        LocalDate localDateWith = ztlVar.c(h55.a(((SunshineStat) CollectionsKt.last((List) list)).getDate())).with((TemporalAdjuster) DayOfWeek.SUNDAY);
        Intrinsics.checkNotNullExpressionValue(localDateWith, "with(...)");
        long jX3 = z45.x(localDateWith);
        f2b.c("SunshineWeekView", "firstDate:" + list.get(0).getDate() + ", :" + jX2 + ", lastDate:" + ((SunshineStat) CollectionsKt.last((List) list)).getDate() + ", :" + jX3);
        chart.setTimeXAxisMinimum(jX2);
        chart.setTimeXAxisMaximum(jX3);
        chart.setVisibleXRange(7.0f, 7.0f);
        z().clear();
        z().addAll(CollectionsKt.toMutableList((Collection) v(list)));
        chart.e(z(), 0.4f);
        if (getInitedTime() && (value = this.mStatFragmentVM.H().getValue()) != null) {
            LocalDate localDateC = ztlVar.c(value.getFirst().longValue());
            LocalDate localDateC2 = ztlVar.c(value.getSecond().longValue());
            SunshineStatAnalyzeVM sunshineStatAnalyzeVM = this.mStatFragmentVM;
            String str = localDateC.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            int i2 = Integer.parseInt(str);
            String str2 = localDateC2.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            sunshineStatAnalyzeVM.y(list, i2, Integer.parseInt(str2), 5);
            return;
        }
        C(true);
        long jX4 = this.locationTime;
        if (jX4 > 0) {
            LocalDate localDateMinusDays = z45.t(jX4).plusWeeks(1L).minusDays(1L);
            Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
            jX = z45.x(localDateMinusDays);
        } else {
            int size = list.size() - 1;
            while (true) {
                if (-1 >= size) {
                    break;
                }
                SunshineStat sunshineStat = list.get(size);
                if (h9o.a.a(sunshineStat)) {
                    i = sunshineStat.getDate();
                    break;
                }
                size--;
            }
            if (i == 0) {
                i = h55.i(System.currentTimeMillis());
            }
            ztl ztlVar2 = ztl.a;
            LocalDate localDateWith2 = ztlVar2.c(h55.a(i)).with((TemporalAdjuster) DayOfWeek.MONDAY);
            Intrinsics.checkNotNullExpressionValue(localDateWith2, "with(...)");
            jX4 = z45.x(localDateWith2);
            LocalDate localDateWith3 = ztlVar2.c(h55.a(i)).with((TemporalAdjuster) DayOfWeek.SUNDAY);
            Intrinsics.checkNotNullExpressionValue(localDateWith3, "with(...)");
            jX = z45.x(localDateWith3);
        }
        this.mStatFragmentVM.K(new Pair<>(Long.valueOf(jX4), Long.valueOf(jX)));
    }

    @NotNull
    public View T() {
        Context contextRequireContext = this.fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-1477532074, true, new Function2() { // from class: com.oplus.aiunit.vision.mwl
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return vwl.U(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        return composeView;
    }

    @Override // com.oplus.aiunit.vision.ww9
    public void a(@NotNull final BaseChart chart) {
        Intrinsics.checkNotNullParameter(chart, "chart");
        chart.getXAxis().setLabelCount(7);
        chart.setExtraSpace(0.5f);
        chart.setXAxisTimeUnit(TimeUnit.DAY);
        CommonMarkerView commonMarkerView = new CommonMarkerView(chart.getContext(), new b());
        chart.setMarker(commonMarkerView);
        commonMarkerView.setChartView(chart);
        chart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.swl
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return vwl.e0(chart, this, i, d);
            }
        });
        f0();
    }

    @NotNull
    /* renamed from: d0, reason: from getter */
    public final BaseFragment getFragment() {
        return this.fragment;
    }

    public final void g0(List<SunshineStat> list) {
        if (list.isEmpty()) {
            return;
        }
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("yyyyMMdd");
        LocalDate localDateT = z45.t(h55.a(((SunshineStat) CollectionsKt.last((List) list)).getDate()));
        int value = 7 - localDateT.getDayOfWeek().getValue();
        int i = 1;
        if (1 > value) {
            return;
        }
        while (true) {
            String str = localDateT.plusDays(i).format(dateTimeFormatterOfPattern);
            Intrinsics.checkNotNull(str);
            list.add(new SunshineStat(null, null, null, Integer.parseInt(str), 0, 0, 0, 0, 0L, 0, 0, 0, 0, 8183, null));
            if (i == value) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void i0(Pair<Long, Long> rangePair) {
        String strD;
        String strD2;
        if (z45.t(rangePair.getFirst().longValue()).getYear() == w45.g(System.currentTimeMillis()).getYear()) {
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
        MutableState<String> mutableState = this.mDateTitle;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%1$s-%2$s", Arrays.copyOf(new Object[]{strD, strD2}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        mutableState.setValue(str);
    }

    @Override // com.oplus.aiunit.vision.ww9
    @NotNull
    public ChartType type() {
        return ChartType.WEEK;
    }
}
