package com.heytap.health.sunshine.ui.detail;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.pager.PagerKt;
import androidx.compose.foundation.pager.PagerScope;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.foundation.pager.PagerStateKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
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
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.heytap.databaseengine.model.sunshine.SunshineStat;
import com.heytap.health.base.R$color;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.protocol.familydevice.FamilyDeviceProto$SID;
import com.heytap.health.sunshine.R$id;
import com.heytap.health.sunshine.R$layout;
import com.heytap.health.sunshine.ui.compose.DayDetailKt;
import com.heytap.health.sunshine.ui.detail.SunshineDayFragment;
import com.heytap.health.sunshine.ui.view.SunshineCalendarPanelFragment;
import com.heytap.health.sunshine.viewmodel.SunshineStatChartVM;
import com.heytap.sporthealth.blib.compose.modifier.OverScrollModifierKt;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.dv0;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.h9o;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.ms9;
import com.oplus.aiunit.vision.s45;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.z45;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R&\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0\u001b0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0019R\u001e\u0010#\u001a\n  *\u0004\u0018\u00010\u001f0\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\b0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u0019R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020&0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0019R\u0016\u0010+\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u001b\u00101\u001a\u00020,8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100¨\u00062"}, d2 = {"Lcom/heytap/health/sunshine/ui/detail/SunshineDayFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "Lcom/oplus/aiunit/vision/ms9;", "<init>", "()V", "", "Q0", "X0", "", "h0", "()I", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "initData", "x0", "(Landroidx/compose/runtime/Composer;I)V", "Lcom/heytap/health/sunshine/viewmodel/SunshineStatChartVM;", "n", "Lcom/heytap/health/sunshine/viewmodel/SunshineStatChartVM;", "mStatViewModel", "Landroidx/compose/runtime/MutableState;", "", "o", "Landroidx/compose/runtime/MutableState;", "mDateTitle", "Lkotlin/Pair;", "", TtmlNode.TAG_P, "mDateStepPair", "Ljava/time/LocalDate;", "kotlin.jvm.PlatformType", "q", "Ljava/time/LocalDate;", "mLocalDate", "r", "mCurrentPageIndex", "Lcom/heytap/databaseengine/model/sunshine/SunshineStat;", CmcdData.STREAMING_FORMAT_SS, "mCurrentStat", "t", "Z", "hasAppliedInitialLocation", "", "u", "Lkotlin/Lazy;", "P0", "()J", "locationTime", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSunshineDayFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SunshineDayFragment.kt\ncom/heytap/health/sunshine/ui/detail/SunshineDayFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,229:1\n1193#2,2:230\n1267#2,4:232\n543#2,6:400\n1225#3,6:236\n1225#3,6:242\n1225#3,6:248\n1225#3,6:326\n1225#3,6:332\n1225#3,6:338\n1225#3,6:384\n154#4:254\n73#5,7:255\n80#5:290\n74#5,6:349\n80#5:383\n84#5:394\n84#5:399\n78#6,11:262\n78#6,11:297\n91#6:347\n78#6,11:355\n91#6:393\n91#6:398\n78#6,11:411\n91#6:443\n456#7,8:273\n464#7,3:287\n456#7,8:308\n464#7,3:322\n467#7,3:344\n456#7,8:366\n464#7,3:380\n467#7,3:390\n467#7,3:395\n456#7,8:422\n464#7,3:436\n467#7,3:440\n3737#8,6:281\n3737#8,6:316\n3737#8,6:374\n3737#8,6:430\n68#9,6:291\n74#9:325\n78#9:348\n69#9,5:406\n74#9:439\n78#9:444\n*S KotlinDebug\n*F\n+ 1 SunshineDayFragment.kt\ncom/heytap/health/sunshine/ui/detail/SunshineDayFragment\n*L\n148#1:230,2\n148#1:232,4\n122#1:400,6\n182#1:236,6\n186#1:242,6\n194#1:248,6\n80#1:326,6\n81#1:332,6\n83#1:338,6\n96#1:384,6\n213#1:254\n72#1:255,7\n72#1:290\n89#1:349,6\n89#1:383\n89#1:394\n72#1:399\n72#1:262,11\n73#1:297,11\n73#1:347\n89#1:355,11\n89#1:393\n72#1:398\n217#1:411,11\n217#1:443\n72#1:273,8\n72#1:287,3\n73#1:308,8\n73#1:322,3\n73#1:344,3\n89#1:366,8\n89#1:380,3\n89#1:390,3\n72#1:395,3\n217#1:422,8\n217#1:436,3\n217#1:440,3\n72#1:281,6\n73#1:316,6\n89#1:374,6\n217#1:430,6\n73#1:291,6\n73#1:325\n73#1:348\n217#1:406,5\n217#1:439\n217#1:444\n*E\n"})
/* loaded from: classes11.dex */
public final class SunshineDayFragment extends BaseFragment implements ms9 {

    /* renamed from: n, reason: from kotlin metadata */
    public SunshineStatChartVM mStatViewModel;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final MutableState<String> mDateTitle = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Pair<Boolean, Boolean>> mDateStepPair;

    /* renamed from: q, reason: from kotlin metadata */
    public LocalDate mLocalDate;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Integer> mCurrentPageIndex;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final MutableState<SunshineStat> mCurrentStat;

    /* renamed from: t, reason: from kotlin metadata */
    public boolean hasAppliedInitialLocation;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final Lazy locationTime;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public a(Function1 function) {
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

    public SunshineDayFragment() {
        Boolean bool = Boolean.TRUE;
        this.mDateStepPair = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new Pair(bool, bool), null, 2, null);
        this.mLocalDate = LocalDate.now();
        this.mCurrentPageIndex = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
        this.mCurrentStat = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new SunshineStat(null, null, null, 0, 0, 0, 0, 0, 0L, 0, 0, 0, 0, 8191, null), null, 2, null);
        this.locationTime = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.aul
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(SunshineDayFragment.W0(this.i));
            }
        });
    }

    public static final int A0(int i) {
        return i;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit B0(List list, PagerScope HorizontalPager, int i, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(HorizontalPager, "$this$HorizontalPager");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1152904243, i2, -1, "com.heytap.health.sunshine.ui.detail.SunshineDayFragment.SunshineHorizontalPager.<anonymous> (SunshineDayFragment.kt:215)");
        }
        SunshineStat sunshineStat = (SunshineStat) CollectionsKt.getOrNull(list, i);
        Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
        Alignment center = Alignment.INSTANCE.getCenter();
        composer.startReplaceableGroup(733328855);
        MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(center, false, composer, 6);
        composer.startReplaceableGroup(-1323940314);
        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
        Function0<ComposeUiNode> constructor = companion.getConstructor();
        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierFillMaxSize$default);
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
        Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyRememberBoxMeasurePolicy, companion.getSetMeasurePolicy());
        Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
        if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
            composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
            composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
        }
        function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
        composer.startReplaceableGroup(2058660585);
        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
        DayDetailKt.G(sunshineStat != null ? sunshineStat.getTotalDuration() : 0, sunshineStat != null ? sunshineStat.getTargetDuration() : 0, sunshineStat != null && h9o.a.a(sunshineStat), composer, 0, 0);
        composer.endReplaceableGroup();
        composer.endNode();
        composer.endReplaceableGroup();
        composer.endReplaceableGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    public static final Unit D0(SunshineDayFragment sunshineDayFragment, int i, Composer composer, int i2) {
        sunshineDayFragment.x0(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    private final void Q0() {
        SunshineStatChartVM sunshineStatChartVM = this.mStatViewModel;
        if (sunshineStatChartVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStatViewModel");
            sunshineStatChartVM = null;
        }
        sunshineStatChartVM.A().observe(getViewLifecycleOwner(), new a(new Function1() { // from class: com.oplus.aiunit.vision.dul
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SunshineDayFragment.R0(this.i, (List) obj);
            }
        }));
    }

    public static final Unit R0(SunshineDayFragment sunshineDayFragment, List list) {
        Object objPrevious;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            MutableState<String> mutableState = sunshineDayFragment.mDateTitle;
            String strS = i55.s(sunshineDayFragment.mLocalDate);
            Intrinsics.checkNotNullExpressionValue(strS, "toDateWithWeek(...)");
            mutableState.setValue(strS);
            sunshineDayFragment.mDateStepPair.setValue(new Pair<>(Boolean.TRUE, Boolean.valueOf(!Intrinsics.areEqual(sunshineDayFragment.mLocalDate, LocalDate.now()))));
            return Unit.INSTANCE;
        }
        if (!sunshineDayFragment.hasAppliedInitialLocation) {
            sunshineDayFragment.hasAppliedInitialLocation = true;
            ListIterator listIterator = list.listIterator(list.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
                if (h9o.a.a((SunshineStat) objPrevious)) {
                    break;
                }
            }
            SunshineStat sunshineStat = (SunshineStat) objPrevious;
            sunshineDayFragment.mLocalDate = sunshineDayFragment.P0() > 0 ? z45.t(sunshineDayFragment.P0()) : sunshineStat != null ? z45.t(h55.a(sunshineStat.getDate())) : LocalDate.now();
        }
        MutableState<String> mutableState2 = sunshineDayFragment.mDateTitle;
        String strS2 = i55.s(sunshineDayFragment.mLocalDate);
        Intrinsics.checkNotNullExpressionValue(strS2, "toDateWithWeek(...)");
        mutableState2.setValue(strS2);
        sunshineDayFragment.mDateStepPair.setValue(new Pair<>(Boolean.TRUE, Boolean.valueOf(true ^ Intrinsics.areEqual(sunshineDayFragment.mLocalDate, LocalDate.now()))));
        sunshineDayFragment.mCurrentPageIndex.setValue(Integer.valueOf(RangesKt.coerceAtLeast((int) ChronoUnit.DAYS.between(z45.t(h55.a(((SunshineStat) list.get(0)).getDate())), sunshineDayFragment.mLocalDate), 0)));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit S0(final SunshineDayFragment sunshineDayFragment, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1086789748, i, -1, "com.heytap.health.sunshine.ui.detail.SunshineDayFragment.initView.<anonymous>.<anonymous> (SunshineDayFragment.kt:71)");
            }
            composer.startReplaceableGroup(-483455358);
            Modifier.Companion companion = Modifier.INSTANCE;
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical top = arrangement.getTop();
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
            Modifier modifierC = dv0.c(BackgroundKt.m202backgroundbw27NRU$default(companion, ColorResources_androidKt.colorResource(R$color.lib_base_card_white_bg, composer, 0), null, 2, null));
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
            MutableState<String> mutableState = sunshineDayFragment.mDateTitle;
            boolean zChangedInstance = composer.changedInstance(sunshineDayFragment);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.eul
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SunshineDayFragment.T0(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            boolean zChangedInstance2 = composer.changedInstance(sunshineDayFragment);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.ful
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SunshineDayFragment.U0(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            Function0 function02 = (Function0) objRememberedValue2;
            MutableState<Pair<Boolean, Boolean>> mutableState2 = sunshineDayFragment.mDateStepPair;
            boolean zChangedInstance3 = composer.changedInstance(sunshineDayFragment);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.gul
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SunshineDayFragment.V0(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            s45.e(mutableState, function0, function02, mutableState2, (Function0) objRememberedValue3, composer, 0, 0);
            composer.endReplaceableGroup();
            composer.endNode();
            composer.endReplaceableGroup();
            composer.endReplaceableGroup();
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(OverScrollModifierKt.g(SizeKt.fillMaxSize$default(companion, 0.0f, 1, null), false, null, 0.0f, 0.0f, null, null, 63, null), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
            composer.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor3 = companion3.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierVerticalScroll$default);
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor3);
            } else {
                composer.useNode();
            }
            Composer composerM1583constructorimpl3 = Updater.m1583constructorimpl(composer);
            Updater.m1590setimpl(composerM1583constructorimpl3, measurePolicyColumnMeasurePolicy2, companion3.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl3, currentCompositionLocalMap3, companion3.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = companion3.getSetCompositeKeyHash();
            if (composerM1583constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composerM1583constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composerM1583constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            sunshineDayFragment.x0(composer, 0);
            Object objRememberedValue4 = composer.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = sunshineDayFragment.mCurrentStat;
                composer.updateRememberedValue(objRememberedValue4);
            }
            DayDetailKt.z((SunshineStat) ((MutableState) objRememberedValue4).getValue(), composer, 0);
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

    public static final Unit T0(SunshineDayFragment sunshineDayFragment) {
        if (sunshineDayFragment.mCurrentPageIndex.getValue().intValue() > 0) {
            sunshineDayFragment.mCurrentPageIndex.setValue(Integer.valueOf(r1.getValue().intValue() - 1));
        }
        return Unit.INSTANCE;
    }

    public static final Unit U0(SunshineDayFragment sunshineDayFragment) {
        MutableState<Integer> mutableState = sunshineDayFragment.mCurrentPageIndex;
        mutableState.setValue(Integer.valueOf(mutableState.getValue().intValue() + 1));
        return Unit.INSTANCE;
    }

    public static final Unit V0(SunshineDayFragment sunshineDayFragment) {
        sunshineDayFragment.X0();
        return Unit.INSTANCE;
    }

    public static final long W0(SunshineDayFragment sunshineDayFragment) {
        Bundle arguments = sunshineDayFragment.getArguments();
        if (arguments != null) {
            return sunshineDayFragment.L(arguments);
        }
        return 0L;
    }

    private final void X0() {
        Map mapEmptyMap;
        final COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = new COUIBottomSheetDialogFragment();
        final LocalDate localDate = this.mLocalDate;
        SunshineStatChartVM sunshineStatChartVM = this.mStatViewModel;
        if (sunshineStatChartVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStatViewModel");
            sunshineStatChartVM = null;
        }
        List<SunshineStat> value = sunshineStatChartVM.A().getValue();
        List<SunshineStat> list = value;
        long jCurrentTimeMillis = (list == null || list.isEmpty()) ? System.currentTimeMillis() - 2592000000L : h55.a(value.get(0).getDate());
        if (value != null) {
            List<SunshineStat> list2 = value;
            mapEmptyMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                Pair pair = TuplesKt.to(z45.t(h55.a(((SunshineStat) it.next()).getDate())), Float.valueOf(r5.getTotalDuration() / RangesKt.coerceAtLeast(r5.getTargetDuration(), 1.0f)));
                mapEmptyMap.put(pair.getFirst(), pair.getSecond());
            }
        } else {
            mapEmptyMap = MapsKt.emptyMap();
        }
        cOUIBottomSheetDialogFragment.setMainPanelFragment(new SunshineCalendarPanelFragment(localDate, Long.valueOf(jCurrentTimeMillis), mapEmptyMap, w0h.e(com.heytap.health.sunshine.R$color.health_sunshine_FF266BF5), new Function1() { // from class: com.oplus.aiunit.vision.hul
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SunshineDayFragment.Z0(localDate, this, cOUIBottomSheetDialogFragment, (LocalDate) obj);
            }
        }));
        cOUIBottomSheetDialogFragment.show(getChildFragmentManager(), getTag());
    }

    public static final Unit Z0(LocalDate localDate, SunshineDayFragment sunshineDayFragment, COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment, LocalDate selectDate) {
        Intrinsics.checkNotNullParameter(selectDate, "selectDate");
        long jBetween = ChronoUnit.DAYS.between(localDate, selectDate);
        MutableState<Integer> mutableState = sunshineDayFragment.mCurrentPageIndex;
        mutableState.setValue(Integer.valueOf(mutableState.getValue().intValue() + ((int) jBetween)));
        sunshineDayFragment.mLocalDate = selectDate;
        MutableState<String> mutableState2 = sunshineDayFragment.mDateTitle;
        String strS = i55.s(selectDate);
        Intrinsics.checkNotNullExpressionValue(strS, "toDateWithWeek(...)");
        mutableState2.setValue(strS);
        cOUIBottomSheetDialogFragment.dismiss();
        return Unit.INSTANCE;
    }

    public static final Unit y0(SunshineDayFragment sunshineDayFragment, int i, Composer composer, int i2) {
        sunshineDayFragment.x0(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.ms9
    public long L(@Nullable Bundle bundle) {
        return super.L(bundle);
    }

    public long P0() {
        return ((Number) this.locationTime.getValue()).longValue();
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.health_sunshine_day_fragment;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        SunshineStatChartVM sunshineStatChartVM = (SunshineStatChartVM) new ViewModelProvider(fragmentActivityRequireActivity).get(SunshineStatChartVM.class);
        this.mStatViewModel = sunshineStatChartVM;
        if (sunshineStatChartVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStatViewModel");
            sunshineStatChartVM = null;
        }
        String ssoid = bm.a().getSsoid();
        if (ssoid == null) {
            ssoid = "";
        }
        sunshineStatChartVM.C(ssoid);
        Q0();
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) {
        LinearLayout linearLayout = (LinearLayout) g0(R$id.fl_day_data_container);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-1086789748, true, new Function2() { // from class: com.oplus.aiunit.vision.cul
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SunshineDayFragment.S0(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        linearLayout.addView(composeView);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void x0(Composer composer, final int i) {
        int i2;
        final int iMax;
        Composer composer2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-798334992);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-798334992, i2, -1, "com.heytap.health.sunshine.ui.detail.SunshineDayFragment.SunshineHorizontalPager (SunshineDayFragment.kt:169)");
            }
            SunshineStatChartVM sunshineStatChartVM = this.mStatViewModel;
            if (sunshineStatChartVM == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mStatViewModel");
                sunshineStatChartVM = null;
            }
            final List list = (List) LiveDataAdapterKt.observeAsState(sunshineStatChartVM.A(), composerStartRestartGroup, 0).getValue();
            if (list == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    function2 = new Function2() { // from class: com.oplus.aiunit.vision.iul
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SunshineDayFragment.y0(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    scopeUpdateScopeEndRestartGroup.updateScope(function2);
                }
                return;
            }
            LocalDate localDateNow = LocalDate.now();
            if (list.isEmpty()) {
                iMax = 1;
            } else {
                LocalDate localDateT = z45.t(h55.a(((SunshineStat) CollectionsKt.first(list)).getDate()));
                LocalDate localDateT2 = z45.t(h55.a(((SunshineStat) CollectionsKt.last(list)).getDate()));
                Intrinsics.checkNotNull(localDateNow);
                iMax = Math.max(((int) ChronoUnit.DAYS.between(localDateT, (LocalDate) ComparisonsKt.maxOf(localDateT2, localDateNow))) + 1, 1);
            }
            int iCoerceIn = RangesKt.coerceIn(this.mCurrentPageIndex.getValue().intValue(), 0, iMax - 1);
            boolean zChanged = composerStartRestartGroup.changed(iMax);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.jul
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(SunshineDayFragment.A0(iMax));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            PagerState pagerStateRememberPagerState = PagerStateKt.rememberPagerState(iCoerceIn, 0.0f, (Function0) objRememberedValue, composerStartRestartGroup, 0, 2);
            Integer value = this.mCurrentPageIndex.getValue();
            Integer numValueOf = Integer.valueOf(iMax);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(this) | composerStartRestartGroup.changed(iMax) | composerStartRestartGroup.changed(pagerStateRememberPagerState);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new SunshineDayFragment$SunshineHorizontalPager$1$1(this, iMax, pagerStateRememberPagerState, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            EffectsKt.LaunchedEffect(value, numValueOf, (Function2) objRememberedValue2, composerStartRestartGroup, 0);
            Integer numValueOf2 = Integer.valueOf(pagerStateRememberPagerState.getSettledPage());
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(list) | composerStartRestartGroup.changed(pagerStateRememberPagerState) | composerStartRestartGroup.changed(iMax) | composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                Object sunshineDayFragment$SunshineHorizontalPager$2$1 = new SunshineDayFragment$SunshineHorizontalPager$2$1(list, pagerStateRememberPagerState, iMax, this, null);
                composerStartRestartGroup.updateRememberedValue(sunshineDayFragment$SunshineHorizontalPager$2$1);
                objRememberedValue3 = sunshineDayFragment$SunshineHorizontalPager$2$1;
            }
            EffectsKt.LaunchedEffect(numValueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue3, composerStartRestartGroup, 0);
            composer2 = composerStartRestartGroup;
            PagerKt.m781HorizontalPagerxYaah8o(pagerStateRememberPagerState, BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m4370constructorimpl(FamilyDeviceProto$SID.SID_FAMILY_DEVICE_VALUE)), ColorResources_androidKt.colorResource(R$color.lib_base_card_white_bg, composerStartRestartGroup, 0), null, 2, null), null, null, 0, 0.0f, null, null, false, false, null, null, ComposableLambdaKt.rememberComposableLambda(-1152904243, true, new Function4() { // from class: com.oplus.aiunit.vision.kul
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return SunshineDayFragment.B0(list, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, 0, RendererCapabilities.DECODER_SUPPORT_MASK, 4092);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.bul
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SunshineDayFragment.D0(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }
}
