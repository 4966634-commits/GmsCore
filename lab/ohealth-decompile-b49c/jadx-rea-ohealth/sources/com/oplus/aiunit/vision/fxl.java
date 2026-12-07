package com.oplus.aiunit.vision;

import android.content.Context;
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
import com.heytap.health.core.widget.charts.formatter.AxisValueFormatter;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.heytap.health.sunshine.ui.chart.BaseChart;
import com.heytap.health.sunshine.ui.chart.HChartTouchListener;
import com.heytap.health.sunshine.util.ChartType;
import com.heytap.health.sunshine.viewmodel.SunshineStatAnalyzeVM;
import com.heytap.sporthealth.blib.compose.modifier.OverScrollModifierKt;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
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
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 82\u00020\u0001:\u0001\u001aB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ#\u0010\u0010\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010\"\u001a\u00020\n2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0!H\u0002¢\u0006\u0004\b\"\u0010#J#\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001d0!2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001a\u00103\u001a\b\u0012\u0004\u0012\u0002000/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106¨\u00069"}, d2 = {"Lcom/oplus/aiunit/vision/fxl;", "Lcom/oplus/aiunit/vision/xe1;", "Lcom/heytap/health/base/base/BaseFragment;", "fragment", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "familyConfig", "", "locationTime", "<init>", "(Lcom/heytap/health/base/base/BaseFragment;Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;J)V", "", "g0", "()V", "b0", "Lkotlin/Pair;", "rangePair", "j0", "(Lkotlin/Pair;)V", "Lcom/heytap/health/sunshine/util/ChartType;", "type", "()Lcom/heytap/health/sunshine/util/ChartType;", "Landroid/view/View;", "U", "()Landroid/view/View;", "Lcom/heytap/health/sunshine/ui/chart/BaseChart;", "chart", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/sunshine/ui/chart/BaseChart;)V", "", "Lcom/heytap/databaseengine/model/sunshine/SunshineStat;", "list", "i0", "(Lcom/heytap/health/sunshine/ui/chart/BaseChart;Ljava/util/List;)V", "", "h0", "(Ljava/util/List;)V", "dayStats", ExifInterface.GPS_DIRECTION_TRUE, "(Ljava/util/List;)Ljava/util/List;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/base/base/BaseFragment;", "e0", "()Lcom/heytap/health/base/base/BaseFragment;", CmcdData.OBJECT_TYPE_MANIFEST, "J", "getLocationTime", "()J", "Landroidx/compose/runtime/MutableState;", "", "n", "Landroidx/compose/runtime/MutableState;", "mDateTitle", "Lcom/heytap/health/sunshine/viewmodel/SunshineStatAnalyzeVM;", "o", "Lcom/heytap/health/sunshine/viewmodel/SunshineStatAnalyzeVM;", "mStatFragmentVM", TtmlNode.TAG_P, "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSunshineYearView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SunshineYearView.kt\ncom/heytap/health/sunshine/ui/detail/SunshineYearView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 11 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,294:1\n1491#2:295\n1516#2,3:296\n1519#2,3:306\n1999#2,14:313\n295#2,2:327\n295#2,2:329\n382#3,7:299\n126#4:309\n153#4,2:310\n155#4:331\n1#5:312\n73#6,7:332\n80#6:367\n84#6:436\n78#7,11:339\n78#7,11:374\n91#7:424\n91#7:435\n456#8,8:350\n464#8,3:364\n456#8,8:385\n464#8,3:399\n467#8,3:421\n467#8,3:432\n3737#9,6:358\n3737#9,6:393\n68#10,6:368\n74#10:402\n78#10:425\n1225#11,6:403\n1225#11,6:409\n1225#11,6:415\n1225#11,6:426\n*S KotlinDebug\n*F\n+ 1 SunshineYearView.kt\ncom/heytap/health/sunshine/ui/detail/SunshineYearView\n*L\n250#1:295\n250#1:296,3\n250#1:306,3\n258#1:313,14\n262#1:327,2\n263#1:329,2\n250#1:299,7\n253#1:309\n253#1:310,2\n253#1:331\n64#1:332,7\n64#1:367\n64#1:436\n64#1:339,11\n65#1:374,11\n65#1:424\n64#1:435\n64#1:350,8\n64#1:364,3\n65#1:385,8\n65#1:399,3\n65#1:421,3\n64#1:432,3\n64#1:358,6\n65#1:393,6\n65#1:368,6\n65#1:402\n65#1:425\n72#1:403,6\n73#1:409,6\n75#1:415,6\n79#1:426,6\n*E\n"})
/* loaded from: classes11.dex */
public final class fxl extends xe1 {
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

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/oplus/aiunit/vision/fxl$b", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends MarkerViewValueFormatter {
        public b() {
        }

        @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
        public String getContentLabel(Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            Object data = entry.getData();
            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.heytap.health.core.widget.charts.data.TimeStampedData");
            return c3d.h((int) ((TimeStampedData) data).getY()) + fxl.this.getFragment().getString(com.heytap.health.sunshine.R$string.health_sunshine_minute);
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
    public fxl(@NotNull BaseFragment fragment, @Nullable FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean, long j) {
        super(fragment, familyMoreDataDetailConfigBean);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
        this.locationTime = j;
        this.mDateTitle = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
        this.mStatFragmentVM = (SunshineStatAnalyzeVM) new ViewModelProvider(fragment).get(SunshineStatAnalyzeVM.class);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit V(final fxl fxlVar, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1179152522, i, -1, "com.heytap.health.sunshine.ui.detail.SunshineYearView.createView.<anonymous>.<anonymous> (SunshineYearView.kt:63)");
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
            MutableState<String> mutableState = fxlVar.mDateTitle;
            boolean zChangedInstance = composer.changedInstance(fxlVar);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.xwl
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return fxl.W(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            boolean zChangedInstance2 = composer.changedInstance(fxlVar);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.ywl
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return fxl.X(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            Function0 function02 = (Function0) objRememberedValue2;
            MutableState<Pair<Boolean, Boolean>> mutableStateY = fxlVar.y();
            boolean zChangedInstance3 = composer.changedInstance(fxlVar);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.zwl
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return fxl.Y(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            s45.e(mutableState, function0, function02, mutableStateY, (Function0) objRememberedValue3, composer, 0, 0);
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            Modifier modifierG = OverScrollModifierKt.g(SizeKt.fillMaxHeight$default(companion, 0.0f, 1, null), false, null, 0.0f, 0.0f, null, null, 63, null);
            boolean zChangedInstance4 = composer.changedInstance(fxlVar);
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.oplus.aiunit.vision.axl
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return fxl.Z(this.i, (LazyListScope) obj);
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

    public static final Unit W(fxl fxlVar) {
        fxlVar.B(false);
        return Unit.INSTANCE;
    }

    public static final Unit X(fxl fxlVar) {
        fxlVar.B(true);
        return Unit.INSTANCE;
    }

    public static final Unit Y(fxl fxlVar) {
        fxlVar.E();
        return Unit.INSTANCE;
    }

    public static final Unit Z(final fxl fxlVar, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(17643308, true, new Function3() { // from class: com.oplus.aiunit.vision.bxl
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return fxl.a0(this.i, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit a0(fxl fxlVar, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(17643308, i, -1, "com.heytap.health.sunshine.ui.detail.SunshineYearView.createView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SunshineYearView.kt:80)");
            }
            fxlVar.n(composer, 0);
            k5l.k(dv0.c(Modifier.INSTANCE), 7, fxlVar.mStatFragmentVM.G(), composer, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private final void b0() {
        getMViewModel().A().observe(this.fragment, new c(new Function1() { // from class: com.oplus.aiunit.vision.dxl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return fxl.c0(this.i, (List) obj);
            }
        }));
        this.mStatFragmentVM.H().observe(this.fragment, new c(new Function1() { // from class: com.oplus.aiunit.vision.exl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return fxl.d0(this.i, (Pair) obj);
            }
        }));
    }

    public static final Unit c0(fxl fxlVar, List list) throws NumberFormatException {
        Intrinsics.checkNotNull(list);
        List<SunshineStat> listT = fxlVar.T(list);
        fxlVar.h0(listT);
        fxlVar.i0(fxlVar.x(), listT);
        return Unit.INSTANCE;
    }

    public static final Unit d0(fxl fxlVar, Pair pair) throws NumberFormatException {
        Intrinsics.checkNotNull(pair);
        fxlVar.j0(pair);
        ztl ztlVar = ztl.a;
        LocalDate localDateO = z45.o(ztlVar.c(((Number) pair.getFirst()).longValue()));
        LocalDate localDateG = z45.g(ztlVar.c(((Number) pair.getSecond()).longValue()));
        List<SunshineStat> value = fxlVar.getMViewModel().A().getValue();
        if (value != null) {
            SunshineStatAnalyzeVM sunshineStatAnalyzeVM = fxlVar.mStatFragmentVM;
            String str = localDateO.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            int i = Integer.parseInt(str);
            String str2 = localDateG.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            sunshineStatAnalyzeVM.y(value, i, Integer.parseInt(str2), 7);
        }
        fxlVar.x().moveViewToX(fxlVar.H(((Number) pair.getFirst()).longValue()));
        long jX = z45.x(z45.o(ztlVar.c(((Number) pair.getFirst()).longValue())));
        long jX2 = z45.x(z45.g(ztlVar.c(((Number) pair.getSecond()).longValue())));
        fxlVar.J(((Number) pair.getFirst()).longValue(), ((Number) pair.getSecond()).longValue());
        fxlVar.I(jX, jX2);
        return Unit.INSTANCE;
    }

    public static final String f0(fxl fxlVar, int i, double d) {
        int i2 = (int) d;
        if (i2 < 0 || fxlVar.z().size() <= i2) {
            return "";
        }
        long timestamp = fxlVar.z().get(i2).getTimestamp();
        return i == 0 ? op9.d(timestamp, "MMM") : c3d.h(LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault()).toLocalDate().getMonthValue());
    }

    private final void g0() {
        b0();
    }

    private final void j0(Pair<Long, Long> rangePair) {
        String strD;
        String strD2;
        String str;
        ztl ztlVar = ztl.a;
        LocalDate localDateC = ztlVar.c(rangePair.getFirst().longValue());
        LocalDate localDateA = ztlVar.a();
        if (localDateC.getMonthValue() == 1) {
            strD = op9.d(rangePair.getFirst().longValue(), "yyyy");
            Intrinsics.checkNotNullExpressionValue(strD, "localeDateFormat(...)");
            strD2 = op9.d(rangePair.getSecond().longValue(), "yyyy");
            Intrinsics.checkNotNullExpressionValue(strD2, "localeDateFormat(...)");
        } else if (localDateC.getYear() == localDateA.getYear()) {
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
        MutableState<String> mutableState = this.mDateTitle;
        if (localDateC.getMonthValue() == 1) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            str = String.format("%1$s", Arrays.copyOf(new Object[]{strD}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            str = String.format("%1$s-%2$s", Arrays.copyOf(new Object[]{strD, strD2}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        mutableState.setValue(str);
    }

    public final List<SunshineStat> T(List<SunshineStat> dayStats) {
        Integer numValueOf;
        Object next;
        Integer numValueOf2;
        Object next2;
        String ssoid;
        String dataClient;
        if (dayStats.isEmpty()) {
            return new ArrayList();
        }
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("yyyyMMdd");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : dayStats) {
            LocalDate localDateWith = z45.t(h55.a(((SunshineStat) obj).getDate())).with(TemporalAdjusters.firstDayOfMonth());
            Object arrayList = linkedHashMap.get(localDateWith);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(localDateWith, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        SortedMap sortedMap = MapsKt.toSortedMap(linkedHashMap);
        ArrayList arrayList2 = new ArrayList(sortedMap.size());
        for (Map.Entry entry : sortedMap.entrySet()) {
            LocalDate localDate = (LocalDate) entry.getKey();
            List list = (List) entry.getValue();
            String str = localDate.format(dateTimeFormatterOfPattern);
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            SunshineStat sunshineStat = new SunshineStat(null, null, null, Integer.parseInt(str), 0, 0, 0, 0, 0L, 0, 0, 0, 0, 8183, null);
            Intrinsics.checkNotNull(list);
            List list2 = list;
            Iterator it = list2.iterator();
            int totalDuration = 0;
            while (it.hasNext()) {
                totalDuration += ((SunshineStat) it.next()).getTotalDuration();
            }
            sunshineStat.setTotalDuration(totalDuration);
            Iterator it2 = list2.iterator();
            Object obj2 = null;
            if (it2.hasNext()) {
                numValueOf = Integer.valueOf(((SunshineStat) it2.next()).getTargetDuration());
                while (it2.hasNext()) {
                    Integer numValueOf3 = Integer.valueOf(((SunshineStat) it2.next()).getTargetDuration());
                    if (numValueOf.compareTo(numValueOf3) < 0) {
                        numValueOf = numValueOf3;
                    }
                }
            } else {
                numValueOf = null;
            }
            sunshineStat.setTargetDuration(numValueOf != null ? numValueOf.intValue() : 0);
            Iterator it3 = list2.iterator();
            int vitaminD = 0;
            while (it3.hasNext()) {
                vitaminD += ((SunshineStat) it3.next()).getVitaminD();
            }
            sunshineStat.setVitaminD(vitaminD);
            Iterator it4 = list2.iterator();
            if (it4.hasNext()) {
                next = it4.next();
                if (it4.hasNext()) {
                    Long lValueOf = Long.valueOf(((SunshineStat) next).getVitaminDIngestionTime());
                    do {
                        Object next3 = it4.next();
                        Long lValueOf2 = Long.valueOf(((SunshineStat) next3).getVitaminDIngestionTime());
                        if (lValueOf.compareTo(lValueOf2) < 0) {
                            next = next3;
                            lValueOf = lValueOf2;
                        }
                    } while (it4.hasNext());
                }
            } else {
                next = null;
            }
            SunshineStat sunshineStat2 = (SunshineStat) next;
            sunshineStat.setVitaminDIngestion(sunshineStat2 != null ? sunshineStat2.getVitaminDIngestion() : 0);
            sunshineStat.setVitaminDIngestionTime(sunshineStat2 != null ? sunshineStat2.getVitaminDIngestionTime() : 0L);
            Iterator it5 = list2.iterator();
            if (it5.hasNext()) {
                numValueOf2 = Integer.valueOf(((SunshineStat) it5.next()).getGoalComplete());
                while (it5.hasNext()) {
                    Integer numValueOf4 = Integer.valueOf(((SunshineStat) it5.next()).getGoalComplete());
                    if (numValueOf2.compareTo(numValueOf4) < 0) {
                        numValueOf2 = numValueOf4;
                    }
                }
            } else {
                numValueOf2 = null;
            }
            sunshineStat.setGoalComplete(numValueOf2 != null ? numValueOf2.intValue() : 0);
            Iterator it6 = list2.iterator();
            while (true) {
                if (!it6.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it6.next();
                if (((SunshineStat) next2).getSsoid().length() > 0) {
                    break;
                }
            }
            SunshineStat sunshineStat3 = (SunshineStat) next2;
            String str2 = "";
            if (sunshineStat3 == null || (ssoid = sunshineStat3.getSsoid()) == null) {
                ssoid = "";
            }
            sunshineStat.setSsoid(ssoid);
            Iterator it7 = list2.iterator();
            while (true) {
                if (!it7.hasNext()) {
                    break;
                }
                Object next4 = it7.next();
                if (((SunshineStat) next4).getDataClient().length() > 0) {
                    obj2 = next4;
                    break;
                }
            }
            SunshineStat sunshineStat4 = (SunshineStat) obj2;
            if (sunshineStat4 != null && (dataClient = sunshineStat4.getDataClient()) != null) {
                str2 = dataClient;
            }
            sunshineStat.setDataClient(str2);
            arrayList2.add(sunshineStat);
        }
        return CollectionsKt.toMutableList((Collection) arrayList2);
    }

    @NotNull
    public View U() {
        Context contextRequireContext = this.fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-1179152522, true, new Function2() { // from class: com.oplus.aiunit.vision.wwl
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return fxl.V(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        return composeView;
    }

    @Override // com.oplus.aiunit.vision.ww9
    public void a(@NotNull BaseChart chart) {
        Intrinsics.checkNotNullParameter(chart, "chart");
        chart.getXAxis().setLabelCount(12);
        chart.setExtraSpace(0.5f);
        CommonMarkerView commonMarkerView = new CommonMarkerView(chart.getContext(), new b());
        chart.setMarker(commonMarkerView);
        commonMarkerView.setChartView(chart);
        chart.setXAxisValueFormatter(new AxisValueFormatter() { // from class: com.oplus.aiunit.vision.cxl
            @Override // com.heytap.health.core.widget.charts.formatter.AxisValueFormatter
            public final String getAxisLabel(int i, double d) {
                return fxl.f0(this.a, i, d);
            }
        });
        BaseFragment baseFragment = this.fragment;
        BaseChart baseChartX = x();
        ViewPortHandler viewPortHandler = x().getViewPortHandler();
        chart.setOnTouchListener(new HChartTouchListener(baseFragment, baseChartX, viewPortHandler != null ? viewPortHandler.getMatrixTouch() : null, 3.0f, 2, 0, 32, null));
        g0();
    }

    @NotNull
    /* renamed from: e0, reason: from getter */
    public final BaseFragment getFragment() {
        return this.fragment;
    }

    public final void h0(List<SunshineStat> list) {
        if (list.isEmpty()) {
            return;
        }
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("yyyyMMdd");
        LocalDate localDateT = z45.t(h55.a(((SunshineStat) CollectionsKt.last((List) list)).getDate()));
        int monthValue = 12 - localDateT.getMonthValue();
        int i = 1;
        if (1 > monthValue) {
            return;
        }
        while (true) {
            String str = localDateT.plusMonths(i).format(dateTimeFormatterOfPattern);
            Intrinsics.checkNotNull(str);
            list.add(new SunshineStat(null, null, null, Integer.parseInt(str), 0, 0, 0, 0, 0L, 0, 0, 0, 0, 8183, null));
            if (i == monthValue) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void i0(BaseChart chart, List<SunshineStat> list) throws NumberFormatException {
        int i;
        long jT;
        f2b.o("SunshineYearView", "updateChartData list:" + list);
        if (list.isEmpty()) {
            return;
        }
        long jA = h55.a(((SunshineStat) CollectionsKt.first((List) list)).getDate());
        ztl ztlVar = ztl.a;
        long jBetween = ChronoUnit.MONTHS.between(ztlVar.c(jA), ztlVar.c(ztlVar.b(h55.a(((SunshineStat) CollectionsKt.last((List) list)).getDate()))));
        chart.setTimeXAxisMinimum(0L);
        chart.setTimeXAxisMaximum(jBetween);
        chart.setVisibleXRange(12.0f, 12.0f);
        z().clear();
        z().addAll(CollectionsKt.toMutableList((Collection) v(list)));
        chart.setBarEntryDataYear(z());
        if (getInitedTime()) {
            Pair<Long, Long> value = this.mStatFragmentVM.H().getValue();
            if (value != null) {
                LocalDate localDateO = z45.o(ztlVar.c(value.getFirst().longValue()));
                LocalDate localDateG = z45.g(ztlVar.c(value.getSecond().longValue()));
                List<SunshineStat> value2 = getMViewModel().A().getValue();
                if (value2 != null) {
                    SunshineStatAnalyzeVM sunshineStatAnalyzeVM = this.mStatFragmentVM;
                    String str = localDateO.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    int i2 = Integer.parseInt(str);
                    String str2 = localDateG.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    sunshineStatAnalyzeVM.y(value2, i2, Integer.parseInt(str2), 7);
                    return;
                }
                return;
            }
            return;
        }
        C(true);
        long j = this.locationTime;
        if (j > 0) {
            LocalDate localDatePlusMonths = z45.t(j).plusMonths(11L);
            Intrinsics.checkNotNullExpressionValue(localDatePlusMonths, "plusMonths(...)");
            jT = z45.x(localDatePlusMonths);
        } else {
            int size = list.size() - 1;
            while (true) {
                if (-1 >= size) {
                    i = 0;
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
                int size2 = list.size() - 1;
                while (true) {
                    if (-1 >= size2) {
                        break;
                    }
                    SunshineStat sunshineStat2 = list.get(size2);
                    if (sunshineStat2.getSsoid().length() > 0) {
                        i = sunshineStat2.getDate();
                        break;
                    }
                    size2--;
                }
            }
            if (i == 0) {
                SunshineStat sunshineStat3 = (SunshineStat) CollectionsKt.lastOrNull((List) list);
                i = sunshineStat3 != null ? sunshineStat3.getDate() : 0;
            }
            if (i == 0) {
                i = h55.i(System.currentTimeMillis());
            }
            wv8 wv8Var = wv8.a;
            long jF = wv8Var.f(i);
            f2b.c("SunshineYearView", "lastValidTime:" + jF);
            long jU = wv8Var.u(jF);
            jT = wv8Var.t(jF);
            j = jU;
        }
        this.mStatFragmentVM.K(new Pair<>(Long.valueOf(j), Long.valueOf(jT)));
    }

    @Override // com.oplus.aiunit.vision.ww9
    @NotNull
    public ChartType type() {
        return ChartType.YEAR;
    }
}
