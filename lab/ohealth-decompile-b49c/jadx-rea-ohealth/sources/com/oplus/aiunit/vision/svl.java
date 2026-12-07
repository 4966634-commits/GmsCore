package com.oplus.aiunit.vision;

import android.content.Context;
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
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.heytap.databaseengine.model.sunshine.SunshineStat;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.core.widget.charts.components.markerview.CommonMarkerView;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.heytap.health.sunshine.ui.chart.BaseChart;
import com.heytap.health.sunshine.ui.chart.HChartTouchListener;
import com.heytap.health.sunshine.util.ChartType;
import com.heytap.health.sunshine.viewmodel.SunshineStatAnalyzeVM;
import com.heytap.sporthealth.blib.compose.modifier.OverScrollModifierKt;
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
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 12\u00020\u0001:\u0001\u0013B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001d\u001a\u00020\u00122\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001f\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00062"}, d2 = {"Lcom/oplus/aiunit/vision/svl;", "Lcom/oplus/aiunit/vision/xe1;", "Lcom/heytap/health/base/base/BaseFragment;", "fragment", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "familyConfig", "", "locationTime", "<init>", "(Lcom/heytap/health/base/base/BaseFragment;Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;J)V", "Lcom/heytap/health/sunshine/util/ChartType;", "type", "()Lcom/heytap/health/sunshine/util/ChartType;", "Landroid/view/View;", ExifInterface.GPS_DIRECTION_TRUE, "()Landroid/view/View;", "Lcom/heytap/health/sunshine/ui/chart/BaseChart;", "chart", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/sunshine/ui/chart/BaseChart;)V", "f0", "()V", "", "Lcom/heytap/databaseengine/model/sunshine/SunshineStat;", "list", "h0", "(Lcom/heytap/health/sunshine/ui/chart/BaseChart;Ljava/util/List;)V", "", "g0", "(Ljava/util/List;)V", "a0", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/base/base/BaseFragment;", "d0", "()Lcom/heytap/health/base/base/BaseFragment;", CmcdData.OBJECT_TYPE_MANIFEST, "J", "getLocationTime", "()J", "Landroidx/compose/runtime/MutableState;", "", "n", "Landroidx/compose/runtime/MutableState;", "mDateTitle", "Lcom/heytap/health/sunshine/viewmodel/SunshineStatAnalyzeVM;", "o", "Lcom/heytap/health/sunshine/viewmodel/SunshineStatAnalyzeVM;", "mStatFragmentVM", TtmlNode.TAG_P, "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSunshineMonthView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SunshineMonthView.kt\ncom/heytap/health/sunshine/ui/detail/SunshineMonthView\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,260:1\n73#2,7:261\n80#2:296\n84#2:365\n78#3,11:268\n78#3,11:303\n91#3:353\n91#3:364\n456#4,8:279\n464#4,3:293\n456#4,8:314\n464#4,3:328\n467#4,3:350\n467#4,3:361\n3737#5,6:287\n3737#5,6:322\n68#6,6:297\n74#6:331\n78#6:354\n1225#7,6:332\n1225#7,6:338\n1225#7,6:344\n1225#7,6:355\n*S KotlinDebug\n*F\n+ 1 SunshineMonthView.kt\ncom/heytap/health/sunshine/ui/detail/SunshineMonthView\n*L\n60#1:261,7\n60#1:296\n60#1:365\n60#1:268,11\n61#1:303,11\n61#1:353\n60#1:364\n60#1:279,8\n60#1:293,3\n61#1:314,8\n61#1:328,3\n61#1:350,3\n60#1:361,3\n60#1:287,6\n61#1:322,6\n61#1:297,6\n61#1:331\n61#1:354\n68#1:332,6\n69#1:338,6\n71#1:344,6\n75#1:355,6\n*E\n"})
/* loaded from: classes11.dex */
public final class svl extends xe1 {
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

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/oplus/aiunit/vision/svl$b", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends MarkerViewValueFormatter {
        public b() {
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getContentLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            Object data = entry.getData();
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
            return c3d.h((int) ((TimeStampedData) data).getY()) + svl.this.getFragment().getString(com.heytap.health.sunshine.R$string.health_sunshine_minute);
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
    public svl(@NotNull BaseFragment fragment, @Nullable FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean, long j) {
        super(fragment, familyMoreDataDetailConfigBean);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
        this.locationTime = j;
        this.mDateTitle = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
        this.mStatFragmentVM = (SunshineStatAnalyzeVM) new ViewModelProvider(fragment).get(SunshineStatAnalyzeVM.class);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit U(final svl svlVar, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(492817494, i, -1, "com.heytap.health.sunshine.ui.detail.SunshineMonthView.createView.<anonymous>.<anonymous> (SunshineMonthView.kt:59)");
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
            MutableState<String> mutableState = svlVar.mDateTitle;
            boolean zChangedInstance = composer.changedInstance(svlVar);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.kvl
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return svl.V(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            boolean zChangedInstance2 = composer.changedInstance(svlVar);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.lvl
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return svl.W(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            Function0 function02 = (Function0) objRememberedValue2;
            MutableState<Pair<Boolean, Boolean>> mutableStateY = svlVar.y();
            boolean zChangedInstance3 = composer.changedInstance(svlVar);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.mvl
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return svl.X(this.i);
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
            boolean zChangedInstance4 = composer.changedInstance(svlVar);
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.oplus.aiunit.vision.nvl
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return svl.Y(this.i, (LazyListScope) obj);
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

    public static final Unit V(svl svlVar) {
        svlVar.B(false);
        return Unit.INSTANCE;
    }

    public static final Unit W(svl svlVar) {
        svlVar.B(true);
        return Unit.INSTANCE;
    }

    public static final Unit X(svl svlVar) {
        svlVar.E();
        return Unit.INSTANCE;
    }

    public static final Unit Y(final svl svlVar, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-437625204, true, new Function3() { // from class: com.oplus.aiunit.vision.ovl
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return svl.Z(this.i, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Z(svl svlVar, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-437625204, i, -1, "com.heytap.health.sunshine.ui.detail.SunshineMonthView.createView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SunshineMonthView.kt:76)");
            }
            svlVar.n(composer, 0);
            k5l.k(dv0.c(Modifier.INSTANCE), 6, svlVar.mStatFragmentVM.G(), composer, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit b0(svl svlVar, List list) throws NumberFormatException {
        Intrinsics.checkNotNull(list);
        List<SunshineStat> mutableList = CollectionsKt.toMutableList((Collection) list);
        svlVar.g0(mutableList);
        svlVar.h0(svlVar.x(), mutableList);
        return Unit.INSTANCE;
    }

    public static final Unit c0(svl svlVar, Pair pair) throws NumberFormatException {
        String strD;
        String strD2;
        String str;
        ztl ztlVar = ztl.a;
        LocalDate localDateC = ztlVar.c(((Number) pair.getFirst()).longValue());
        LocalDate localDateC2 = ztlVar.c(((Number) pair.getSecond()).longValue());
        LocalDate localDateA = ztlVar.a();
        if (localDateC.getDayOfMonth() == 1) {
            strD = op9.d(((Number) pair.getFirst()).longValue(), "yyyyMMM");
            Intrinsics.checkNotNullExpressionValue(strD, "localeDateFormat(...)");
            strD2 = op9.d(((Number) pair.getSecond()).longValue(), "yyyyMMM");
            Intrinsics.checkNotNullExpressionValue(strD2, "localeDateFormat(...)");
        } else if (localDateC.getYear() == localDateA.getYear()) {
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
        if (localDateC.getDayOfMonth() == 1) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            str = String.format("%1$s", Arrays.copyOf(new Object[]{strD}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            str = String.format("%1$s-%2$s", Arrays.copyOf(new Object[]{strD, strD2}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        svlVar.mDateTitle.setValue(str);
        List<SunshineStat> value = svlVar.getMViewModel().A().getValue();
        if (value != null) {
            if (localDateC.getDayOfMonth() == 1) {
                localDateC2 = z45.g(localDateC);
            }
            SunshineStatAnalyzeVM sunshineStatAnalyzeVM = svlVar.mStatFragmentVM;
            String str2 = localDateC.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            int i = Integer.parseInt(str2);
            String str3 = localDateC2.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            sunshineStatAnalyzeVM.y(value, i, Integer.parseInt(str3), 6);
        }
        svlVar.x().moveViewToX(svlVar.G(((Number) pair.getFirst()).longValue(), svlVar.x()));
        svlVar.J(((Number) pair.getFirst()).longValue(), ((Number) pair.getSecond()).longValue());
        svlVar.I(((Number) pair.getFirst()).longValue(), ((Number) pair.getSecond()).longValue());
        return Unit.INSTANCE;
    }

    public static final String e0(svl svlVar, int i, double d) {
        long unit = (long) (d * svlVar.x().getXAxisTimeUnit().getUnit());
        return i == 0 ? op9.d(unit, "MMMdd") : op9.b(unit, System.currentTimeMillis()) ? svlVar.fragment.getString(com.heytap.health.base.R$string.lib_base_chart_today) : DateFormat.format("d", new Date(unit)).toString();
    }

    @NotNull
    public View T() {
        Context contextRequireContext = this.fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(492817494, true, new Function2() { // from class: com.oplus.aiunit.vision.jvl
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return svl.U(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        return composeView;
    }

    @Override // com.oplus.aiunit.vision.ww9
    public void a(@NotNull BaseChart chart) {
        Intrinsics.checkNotNullParameter(chart, "chart");
        chart.getXAxis().setLabelCount(5, true);
        chart.setExtraSpace(0.5f);
        chart.setXAxisTimeUnit(TimeUnit.DAY);
        CommonMarkerView commonMarkerView = new CommonMarkerView(chart.getContext(), new b());
        chart.setMarker(commonMarkerView);
        commonMarkerView.setChartView(chart);
        chart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.pvl
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return svl.e0(this.a, i, d);
            }
        });
        BaseFragment baseFragment = this.fragment;
        BaseChart baseChartX = x();
        ViewPortHandler viewPortHandler = x().getViewPortHandler();
        chart.setOnTouchListener(new HChartTouchListener(baseFragment, baseChartX, viewPortHandler != null ? viewPortHandler.getMatrixTouch() : null, 3.0f, 1, 0, 32, null));
        f0();
    }

    public final void a0() {
        getMViewModel().A().observe(this.fragment, new c(new Function1() { // from class: com.oplus.aiunit.vision.qvl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return svl.b0(this.i, (List) obj);
            }
        }));
        this.mStatFragmentVM.H().observe(this.fragment, new c(new Function1() { // from class: com.oplus.aiunit.vision.rvl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return svl.c0(this.i, (Pair) obj);
            }
        }));
    }

    @NotNull
    /* renamed from: d0, reason: from getter */
    public final BaseFragment getFragment() {
        return this.fragment;
    }

    public final void f0() {
        a0();
    }

    public final void g0(List<SunshineStat> list) {
        if (list.isEmpty()) {
            return;
        }
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("yyyyMMdd");
        LocalDate localDateT = z45.t(h55.a(((SunshineStat) CollectionsKt.last((List) list)).getDate()));
        int dayOfMonth = 31 - localDateT.getDayOfMonth();
        int i = 1;
        if (1 > dayOfMonth) {
            return;
        }
        while (true) {
            String str = localDateT.plusDays(i).format(dateTimeFormatterOfPattern);
            Intrinsics.checkNotNull(str);
            list.add(new SunshineStat(null, null, null, Integer.parseInt(str), 0, 0, 0, 0, 0L, 0, 0, 0, 0, 8183, null));
            if (i == dayOfMonth) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void h0(BaseChart chart, List<SunshineStat> list) throws NumberFormatException {
        long jA;
        long j;
        Pair<Long, Long> value;
        f2b.o("SunshineMonthView", "updateChartData list:" + list);
        if (list.isEmpty()) {
            return;
        }
        ztl ztlVar = ztl.a;
        int i = 0;
        long jX = z45.x(ztlVar.c(h55.a(list.get(0).getDate())));
        long jA2 = h55.a(((SunshineStat) CollectionsKt.last((List) list)).getDate());
        chart.setTimeXAxisMinimum(jX);
        chart.setTimeXAxisMaximum(jA2);
        chart.setVisibleXRange(31.0f, 31.0f);
        z().clear();
        z().addAll(CollectionsKt.toMutableList((Collection) v(list)));
        chart.e(z(), 0.6f);
        if (getInitedTime() && (value = this.mStatFragmentVM.H().getValue()) != null) {
            LocalDate localDateC = ztlVar.c(value.getFirst().longValue());
            LocalDate localDateC2 = ztlVar.c(value.getSecond().longValue());
            if (localDateC.getDayOfMonth() == 1) {
                localDateC2 = z45.g(localDateC);
            }
            SunshineStatAnalyzeVM sunshineStatAnalyzeVM = this.mStatFragmentVM;
            String str = localDateC.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            int i2 = Integer.parseInt(str);
            String str2 = localDateC2.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            sunshineStatAnalyzeVM.y(list, i2, Integer.parseInt(str2), 6);
            return;
        }
        long j2 = this.locationTime;
        if (j2 > 0) {
            f2b.c("SunshineMonthView", "locationTime:" + j2);
            j = this.locationTime;
            wv8 wv8Var = wv8.a;
            LocalDate localDatePlusDays = z45.t(j).plusDays(30L);
            Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
            jA = wv8Var.a(z45.x(localDatePlusDays));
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
            f2b.c("SunshineMonthView", "lastValidDate:" + i);
            wv8 wv8Var2 = wv8.a;
            long jL = wv8Var2.l(wv8Var2.f(i));
            LocalDate localDatePlusDays2 = z45.t(jL).plusDays(30L);
            Intrinsics.checkNotNullExpressionValue(localDatePlusDays2, "plusDays(...)");
            jA = wv8Var2.a(z45.x(localDatePlusDays2));
            j = jL;
        }
        C(true);
        this.mStatFragmentVM.K(new Pair<>(Long.valueOf(j), Long.valueOf(jA)));
    }

    @Override // com.oplus.aiunit.vision.ww9
    @NotNull
    public ChartType type() {
        return ChartType.MONTH;
    }
}
