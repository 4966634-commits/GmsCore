package com.heytap.health.sunshine.ui.detail;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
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
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.android.arouter.facade.callback.NavCallback;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengine.model.sunshine.SunshineStat;
import com.heytap.health.base.R$color;
import com.heytap.health.base.R$id;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.protocol.familydevice.FamilyDeviceProto$SID;
import com.heytap.health.sunshine.R$layout;
import com.heytap.health.sunshine.R$menu;
import com.heytap.health.sunshine.R$string;
import com.heytap.health.sunshine.ui.compose.VitaminDetailKt;
import com.heytap.health.sunshine.ui.detail.VitaminDRouteActivity;
import com.heytap.health.sunshine.ui.view.SunshineCalendarPanelFragment;
import com.heytap.health.sunshine.viewmodel.SunshineStatChartVM;
import com.heytap.sporthealth.blib.compose.modifier.OverScrollModifierKt;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.dv0;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.s45;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.wv8;
import com.oplus.aiunit.vision.z45;
import com.oplus.aiunit.vision.zx8;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/sunshine/VitaminDActivity")
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0007\b\u0007\u0018\u0000 62\u00020\u0001:\u00017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR&\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u001d0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001bR\u001e\u0010$\u001a\n !*\u0004\u0018\u00010 0 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020(0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u001bR\u001b\u00100\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001b\u00105\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u0010-\u001a\u0004\b3\u00104¨\u00068"}, d2 = {"Lcom/heytap/health/sunshine/ui/detail/VitaminDRouteActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "Na", "initView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "Oa", "Wa", "Ba", "(Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/MutableState;", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroidx/compose/runtime/MutableState;", "mDateTitle", "Lkotlin/Pair;", "j", "mDateStepPair", "Ljava/time/LocalDate;", "kotlin.jvm.PlatformType", "k", "Ljava/time/LocalDate;", "mLocalDate", CmcdData.STREAM_TYPE_LIVE, "Z", "mDateInit", "", CmcdData.OBJECT_TYPE_MANIFEST, "mCurrentPageIndex", "Lcom/heytap/health/sunshine/viewmodel/SunshineStatChartVM;", "n", "Lkotlin/Lazy;", "La", "()Lcom/heytap/health/sunshine/viewmodel/SunshineStatChartVM;", "mStatViewModel", "", "o", "Ma", "()J", "sourceLocationTime", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVitaminDRouteActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VitaminDRouteActivity.kt\ncom/heytap/health/sunshine/ui/detail/VitaminDRouteActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,300:1\n1193#2,2:301\n1267#2,4:303\n774#2:326\n865#2,2:327\n1225#3,6:307\n1225#3,6:313\n1225#3,6:319\n1225#3,6:400\n1225#3,6:406\n1225#3,6:412\n1225#3,6:458\n1225#3,6:464\n154#4:325\n73#5,7:329\n80#5:364\n74#5,6:423\n80#5:457\n84#5:474\n84#5:479\n78#6,11:336\n78#6,11:371\n91#6:421\n78#6,11:429\n91#6:473\n91#6:478\n78#6,11:485\n91#6:517\n456#7,8:347\n464#7,3:361\n456#7,8:382\n464#7,3:396\n467#7,3:418\n456#7,8:440\n464#7,3:454\n467#7,3:470\n467#7,3:475\n456#7,8:496\n464#7,3:510\n467#7,3:514\n3737#8,6:355\n3737#8,6:390\n3737#8,6:448\n3737#8,6:504\n68#9,6:365\n74#9:399\n78#9:422\n69#9,5:480\n74#9:513\n78#9:518\n*S KotlinDebug\n*F\n+ 1 VitaminDRouteActivity.kt\ncom/heytap/health/sunshine/ui/detail/VitaminDRouteActivity\n*L\n226#1:301,2\n226#1:303,4\n123#1:326\n123#1:327,2\n259#1:307,6\n262#1:313,6\n269#1:319,6\n167#1:400,6\n172#1:406,6\n176#1:412,6\n191#1:458,6\n197#1:464,6\n285#1:325\n159#1:329,7\n159#1:364\n182#1:423,6\n182#1:457\n182#1:474\n159#1:479\n159#1:336,11\n160#1:371,11\n160#1:421\n182#1:429,11\n182#1:473\n159#1:478\n290#1:485,11\n290#1:517\n159#1:347,8\n159#1:361,3\n160#1:382,8\n160#1:396,3\n160#1:418,3\n182#1:440,8\n182#1:454,3\n182#1:470,3\n159#1:475,3\n290#1:496,8\n290#1:510,3\n290#1:514,3\n159#1:355,6\n160#1:390,6\n182#1:448,6\n290#1:504,6\n160#1:365,6\n160#1:399\n160#1:422\n290#1:480,5\n290#1:513\n290#1:518\n*E\n"})
/* loaded from: classes11.dex */
public final class VitaminDRouteActivity extends BaseActivity {
    public static final int q = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final MutableState<String> mDateTitle = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Pair<Boolean, Boolean>> mDateStepPair;

    /* renamed from: k, reason: from kotlin metadata */
    public LocalDate mLocalDate;

    /* renamed from: l, reason: from kotlin metadata */
    public boolean mDateInit;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Integer> mCurrentPageIndex;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Lazy mStatViewModel;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Lazy sourceLocationTime;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/health/sunshine/ui/detail/VitaminDRouteActivity$b", "Lcom/alibaba/android/arouter/facade/callback/NavCallback;", "Lcom/alibaba/android/arouter/facade/Postcard;", "postcard", "", "onLost", "(Lcom/alibaba/android/arouter/facade/Postcard;)V", "onArrival", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends NavCallback {
        @Override // com.alibaba.android.arouter.facade.callback.NavCallback, com.alibaba.android.arouter.facade.callback.NavigationCallback
        public void onArrival(Postcard postcard) {
        }

        @Override // com.alibaba.android.arouter.facade.callback.NavCallback, com.alibaba.android.arouter.facade.callback.NavigationCallback
        public void onLost(Postcard postcard) {
            f2b.c("VitaminDRouteActivity", "Navigation to vitamin description failed");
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

    public VitaminDRouteActivity() {
        Boolean bool = Boolean.TRUE;
        this.mDateStepPair = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new Pair(bool, bool), null, 2, null);
        this.mLocalDate = LocalDate.now();
        this.mCurrentPageIndex = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
        this.mStatViewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.tmo
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VitaminDRouteActivity.Va(this.i);
            }
        });
        this.sourceLocationTime = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.umo
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(VitaminDRouteActivity.Ya(this.i));
            }
        });
    }

    public static final Unit Ca(VitaminDRouteActivity vitaminDRouteActivity, int i, Composer composer, int i2) {
        vitaminDRouteActivity.Ba(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final int Da(int i) {
        return i;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Ea(List list, PagerScope HorizontalPager, int i, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(HorizontalPager, "$this$HorizontalPager");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-695164296, i2, -1, "com.heytap.health.sunshine.ui.detail.VitaminDRouteActivity.VitaminHorizontalPager.<anonymous> (VitaminDRouteActivity.kt:288)");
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
        VitaminDetailKt.N(sunshineStat != null ? sunshineStat.getVitaminD() : 0, composer, 0, 0);
        composer.endReplaceableGroup();
        composer.endNode();
        composer.endReplaceableGroup();
        composer.endReplaceableGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    public static final Unit Fa(VitaminDRouteActivity vitaminDRouteActivity, int i, Composer composer, int i2) {
        vitaminDRouteActivity.Ba(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    private final SunshineStatChartVM La() {
        return (SunshineStatChartVM) this.mStatViewModel.getValue();
    }

    private final long Ma() {
        return ((Number) this.sourceLocationTime.getValue()).longValue();
    }

    private final void Na() {
        SunshineStatChartVM sunshineStatChartVMLa = La();
        String ssoid = bm.a().getSsoid();
        if (ssoid == null) {
            ssoid = "";
        }
        sunshineStatChartVMLa.C(ssoid);
        La().w("vitamin_activity", "vitamin_" + System.currentTimeMillis());
        Oa();
    }

    public static final Unit Pa(VitaminDRouteActivity vitaminDRouteActivity, List list) {
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            MutableState<String> mutableState = vitaminDRouteActivity.mDateTitle;
            String strS = i55.s(vitaminDRouteActivity.mLocalDate);
            Intrinsics.checkNotNullExpressionValue(strS, "toDateWithWeek(...)");
            mutableState.setValue(strS);
            MutableState<Pair<Boolean, Boolean>> mutableState2 = vitaminDRouteActivity.mDateStepPair;
            Boolean bool = Boolean.TRUE;
            mutableState2.setValue(new Pair<>(bool, bool));
            return Unit.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((SunshineStat) obj).getVitaminD() > 0) {
                arrayList.add(obj);
            }
        }
        SunshineStat sunshineStat = (SunshineStat) CollectionsKt.lastOrNull((List) arrayList);
        if (Intrinsics.areEqual(vitaminDRouteActivity.mLocalDate, LocalDate.now())) {
            if (sunshineStat == null) {
                vitaminDRouteActivity.mLocalDate = LocalDate.now();
            } else if (!vitaminDRouteActivity.mDateInit) {
                vitaminDRouteActivity.mLocalDate = vitaminDRouteActivity.Ma() > 0 ? z45.t(vitaminDRouteActivity.Ma()) : z45.t(h55.a(sunshineStat.getDate()));
                vitaminDRouteActivity.mDateInit = true;
            }
            vitaminDRouteActivity.mDateStepPair.setValue(new Pair<>(Boolean.TRUE, Boolean.FALSE));
        } else {
            MutableState<Pair<Boolean, Boolean>> mutableState3 = vitaminDRouteActivity.mDateStepPair;
            Boolean bool2 = Boolean.TRUE;
            mutableState3.setValue(new Pair<>(bool2, bool2));
        }
        MutableState<String> mutableState4 = vitaminDRouteActivity.mDateTitle;
        String strS2 = i55.s(vitaminDRouteActivity.mLocalDate);
        Intrinsics.checkNotNullExpressionValue(strS2, "toDateWithWeek(...)");
        mutableState4.setValue(strS2);
        if (!list2.isEmpty()) {
            vitaminDRouteActivity.mCurrentPageIndex.setValue(Integer.valueOf(RangesKt.coerceAtLeast((int) ChronoUnit.DAYS.between(z45.t(h55.a(((SunshineStat) CollectionsKt.first(list)).getDate())), vitaminDRouteActivity.mLocalDate), 0)));
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Qa(final VitaminDRouteActivity vitaminDRouteActivity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(157295253, i, -1, "com.heytap.health.sunshine.ui.detail.VitaminDRouteActivity.initView.<anonymous>.<anonymous> (VitaminDRouteActivity.kt:158)");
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
            MutableState<String> mutableState = vitaminDRouteActivity.mDateTitle;
            boolean zChangedInstance = composer.changedInstance(vitaminDRouteActivity);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.vmo
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VitaminDRouteActivity.Ra(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            boolean zChangedInstance2 = composer.changedInstance(vitaminDRouteActivity);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.wmo
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VitaminDRouteActivity.Sa(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            Function0 function02 = (Function0) objRememberedValue2;
            MutableState<Pair<Boolean, Boolean>> mutableState2 = vitaminDRouteActivity.mDateStepPair;
            boolean zChangedInstance3 = composer.changedInstance(vitaminDRouteActivity);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.xmo
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VitaminDRouteActivity.Ta(this.i);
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
            vitaminDRouteActivity.Ba(composer, 0);
            List list = (List) LiveDataAdapterKt.observeAsState(vitaminDRouteActivity.La().A(), composer, 0).getValue();
            List list2 = list;
            if (list2 == null || list2.isEmpty()) {
                composer.startReplaceGroup(846729857);
            } else {
                composer.startReplaceGroup(855053884);
                Object objRememberedValue4 = composer.rememberedValue();
                Composer.Companion companion4 = Composer.INSTANCE;
                if (objRememberedValue4 == companion4.getEmpty()) {
                    objRememberedValue4 = vitaminDRouteActivity.mCurrentPageIndex;
                    composer.updateRememberedValue(objRememberedValue4);
                }
                final LocalDate localDatePlusDays = z45.t(h55.a(((SunshineStat) CollectionsKt.first(list)).getDate())).plusDays(((Number) ((MutableState) objRememberedValue4).getValue()).intValue());
                Intrinsics.checkNotNull(localDatePlusDays);
                int i2 = h55.i(z45.x(localDatePlusDays));
                boolean zChangedInstance4 = composer.changedInstance(localDatePlusDays) | composer.changedInstance(vitaminDRouteActivity);
                Object objRememberedValue5 = composer.rememberedValue();
                if (zChangedInstance4 || objRememberedValue5 == companion4.getEmpty()) {
                    objRememberedValue5 = new Function1() { // from class: com.oplus.aiunit.vision.ymo
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VitaminDRouteActivity.Ua(localDatePlusDays, vitaminDRouteActivity, ((Integer) obj).intValue());
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue5);
                }
                VitaminDetailKt.Y(list, i2, (Function1) objRememberedValue5, composer, 0, 0);
            }
            composer.endReplaceGroup();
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

    public static final Unit Ra(VitaminDRouteActivity vitaminDRouteActivity) {
        if (vitaminDRouteActivity.mCurrentPageIndex.getValue().intValue() > 0) {
            vitaminDRouteActivity.mCurrentPageIndex.setValue(Integer.valueOf(r1.getValue().intValue() - 1));
        }
        return Unit.INSTANCE;
    }

    public static final Unit Sa(VitaminDRouteActivity vitaminDRouteActivity) {
        MutableState<Integer> mutableState = vitaminDRouteActivity.mCurrentPageIndex;
        mutableState.setValue(Integer.valueOf(mutableState.getValue().intValue() + 1));
        return Unit.INSTANCE;
    }

    public static final Unit Ta(VitaminDRouteActivity vitaminDRouteActivity) {
        vitaminDRouteActivity.Wa();
        return Unit.INSTANCE;
    }

    public static final Unit Ua(LocalDate localDate, VitaminDRouteActivity vitaminDRouteActivity, int i) {
        long jQ;
        if (Intrinsics.areEqual(localDate, LocalDate.now())) {
            jQ = System.currentTimeMillis();
        } else {
            Intrinsics.checkNotNull(localDate);
            jQ = z45.q(localDate);
        }
        vitaminDRouteActivity.La().B(i, jQ);
        return Unit.INSTANCE;
    }

    public static final SunshineStatChartVM Va(VitaminDRouteActivity vitaminDRouteActivity) {
        return (SunshineStatChartVM) new ViewModelProvider(vitaminDRouteActivity).get(SunshineStatChartVM.class);
    }

    public static final Unit Xa(LocalDate localDate, VitaminDRouteActivity vitaminDRouteActivity, COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment, LocalDate selectDate) {
        Intrinsics.checkNotNullParameter(selectDate, "selectDate");
        long jBetween = ChronoUnit.DAYS.between(localDate, selectDate);
        MutableState<Integer> mutableState = vitaminDRouteActivity.mCurrentPageIndex;
        mutableState.setValue(Integer.valueOf(mutableState.getValue().intValue() + ((int) jBetween)));
        vitaminDRouteActivity.mLocalDate = selectDate;
        MutableState<String> mutableState2 = vitaminDRouteActivity.mDateTitle;
        String strS = i55.s(selectDate);
        Intrinsics.checkNotNullExpressionValue(strS, "toDateWithWeek(...)");
        mutableState2.setValue(strS);
        cOUIBottomSheetDialogFragment.dismiss();
        return Unit.INSTANCE;
    }

    public static final long Ya(VitaminDRouteActivity vitaminDRouteActivity) {
        long jB = zx8.a.b(vitaminDRouteActivity.getIntent());
        if (jB > 0) {
            return wv8.a.b(jB);
        }
        return 0L;
    }

    private final void initView() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        cOUIToolbar.setTitle(R$string.health_sunshine_vitamin_d_title);
        cOUIToolbar.setBackgroundColor(getColor(R$color.lib_base_card_white_bg));
        initToolbar(this, cOUIToolbar, true);
        LinearLayout linearLayout = (LinearLayout) findViewById(com.heytap.health.sunshine.R$id.lib_base_vitamin_content_container);
        ComposeView composeView = new ComposeView(this, null, 0, 6, null);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(157295253, true, new Function2() { // from class: com.oplus.aiunit.vision.pmo
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return VitaminDRouteActivity.Qa(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        linearLayout.addView(composeView);
        MutableState<String> mutableState = this.mDateTitle;
        String strS = i55.s(this.mLocalDate);
        Intrinsics.checkNotNullExpressionValue(strS, "toDateWithWeek(...)");
        mutableState.setValue(strS);
        MutableState<Pair<Boolean, Boolean>> mutableState2 = this.mDateStepPair;
        Boolean bool = Boolean.TRUE;
        mutableState2.setValue(new Pair<>(bool, bool));
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void Ba(Composer composer, final int i) {
        int i2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        Composer composerStartRestartGroup = composer.startRestartGroup(952811381);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(952811381, i2, -1, "com.heytap.health.sunshine.ui.detail.VitaminDRouteActivity.VitaminHorizontalPager (VitaminDRouteActivity.kt:246)");
            }
            final List list = (List) LiveDataAdapterKt.observeAsState(La().A(), composerStartRestartGroup, 0).getValue();
            if (list == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    function2 = new Function2() { // from class: com.oplus.aiunit.vision.ano
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return VitaminDRouteActivity.Ca(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    scopeUpdateScopeEndRestartGroup.updateScope(function2);
                }
                return;
            }
            final int iMax = list.isEmpty() ? 1 : Math.max(((int) ChronoUnit.DAYS.between(z45.t(h55.a(((SunshineStat) CollectionsKt.first(list)).getDate())), z45.t(h55.a(((SunshineStat) CollectionsKt.last(list)).getDate())))) + 1, 1);
            int iCoerceIn = RangesKt.coerceIn(this.mCurrentPageIndex.getValue().intValue(), 0, iMax - 1);
            boolean zChanged = composerStartRestartGroup.changed(iMax);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.bno
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(VitaminDRouteActivity.Da(iMax));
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
                objRememberedValue2 = new VitaminDRouteActivity$VitaminHorizontalPager$1$1(this, iMax, pagerStateRememberPagerState, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            EffectsKt.LaunchedEffect(value, numValueOf, (Function2) objRememberedValue2, composerStartRestartGroup, 0);
            Integer numValueOf2 = Integer.valueOf(pagerStateRememberPagerState.getCurrentPage());
            Integer numValueOf3 = Integer.valueOf(iMax);
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(list) | composerStartRestartGroup.changedInstance(this) | composerStartRestartGroup.changed(pagerStateRememberPagerState) | composerStartRestartGroup.changed(iMax);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                VitaminDRouteActivity$VitaminHorizontalPager$2$1 vitaminDRouteActivity$VitaminHorizontalPager$2$1 = new VitaminDRouteActivity$VitaminHorizontalPager$2$1(list, this, pagerStateRememberPagerState, iMax, null);
                composerStartRestartGroup.updateRememberedValue(vitaminDRouteActivity$VitaminHorizontalPager$2$1);
                objRememberedValue3 = vitaminDRouteActivity$VitaminHorizontalPager$2$1;
            }
            EffectsKt.LaunchedEffect(numValueOf2, numValueOf3, list, (Function2) objRememberedValue3, composerStartRestartGroup, 0);
            PagerKt.m781HorizontalPagerxYaah8o(pagerStateRememberPagerState, dv0.c(BackgroundKt.m202backgroundbw27NRU$default(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m4370constructorimpl(FamilyDeviceProto$SID.SID_FAMILY_DEVICE_VALUE)), ColorResources_androidKt.colorResource(R$color.lib_base_card_white_bg, composerStartRestartGroup, 0), null, 2, null)), null, null, 0, 0.0f, null, null, false, false, null, null, ComposableLambdaKt.rememberComposableLambda(-695164296, true, new Function4() { // from class: com.oplus.aiunit.vision.qmo
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    return VitaminDRouteActivity.Ea(list, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 0, RendererCapabilities.DECODER_SUPPORT_MASK, 4092);
            composerStartRestartGroup = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.oplus.aiunit.vision.rmo
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VitaminDRouteActivity.Fa(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    public final void Oa() {
        La().A().observe(this, new c(new Function1() { // from class: com.oplus.aiunit.vision.zmo
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VitaminDRouteActivity.Pa(this.i, (List) obj);
            }
        }));
    }

    public final void Wa() {
        Map mapEmptyMap;
        final COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = new COUIBottomSheetDialogFragment();
        final LocalDate localDate = this.mLocalDate;
        List<SunshineStat> value = La().A().getValue();
        List<SunshineStat> list = value;
        long jCurrentTimeMillis = (list == null || list.isEmpty()) ? System.currentTimeMillis() - 2592000000L : h55.a(((SunshineStat) CollectionsKt.first((List) value)).getDate());
        if (value != null) {
            List<SunshineStat> list2 = value;
            mapEmptyMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                Pair pair = TuplesKt.to(z45.t(h55.a(((SunshineStat) it.next()).getDate())), Float.valueOf(r5.getVitaminD() / 100.0f));
                mapEmptyMap.put(pair.getFirst(), pair.getSecond());
            }
        } else {
            mapEmptyMap = MapsKt.emptyMap();
        }
        cOUIBottomSheetDialogFragment.setMainPanelFragment(new SunshineCalendarPanelFragment(localDate, Long.valueOf(jCurrentTimeMillis), mapEmptyMap, w0h.e(com.heytap.health.sunshine.R$color.health_sunshine_vitamin_calendar), new Function1() { // from class: com.oplus.aiunit.vision.smo
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VitaminDRouteActivity.Xa(localDate, this, cOUIBottomSheetDialogFragment, (LocalDate) obj);
            }
        }));
        cOUIBottomSheetDialogFragment.show(getSupportFragmentManager(), "VitaminDRouteActivity");
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        changeStatusBarStyle(ContextCompat.getColor(this, R$color.lib_base_card_white_bg));
        setContentView(R$layout.health_sunshine_vitamin_d_activity);
        initView();
        Na();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(@NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        getMenuInflater().inflate(R$menu.health_sunshine_menu_vitamin_record, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == com.heytap.health.sunshine.R$id.vitamin_description) {
            u1.c().a("/sunshine/VitaminDescriptionActivity").navigation(this, new b());
        }
        return super.onOptionsItemSelected(item);
    }
}
