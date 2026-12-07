package com.heytap.health.hrv.ui.detail;

import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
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
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.heytap.health.base.R$color;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.hrv.R$id;
import com.heytap.health.hrv.R$layout;
import com.heytap.health.hrv.ui.detail.StressDataChartFragment;
import com.heytap.health.hrv.ui.detail.StressDetailDataFragment;
import com.heytap.health.hrv.ui.item.CalendarPanelFragment;
import com.heytap.health.hrv.viewmodel.StressDataAnalyzeVM;
import com.heytap.health.hrv.viewmodel.StressStatChartVM;
import com.oplus.aiunit.vision.dq3;
import com.oplus.aiunit.vision.dv0;
import com.oplus.aiunit.vision.gm8;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.rjl;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.z45;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u0003R\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR&\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!0 0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001eR\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006."}, d2 = {"Lcom/heytap/health/hrv/ui/detail/StressDetailDataFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "<init>", "()V", "", "L0", "P0", "", "h0", "()I", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "initData", "Lcom/heytap/health/hrv/viewmodel/StressDataAnalyzeVM;", "n", "Lcom/heytap/health/hrv/viewmodel/StressDataAnalyzeVM;", "mViewModel", "Lcom/heytap/health/hrv/viewmodel/StressStatChartVM;", "o", "Lcom/heytap/health/hrv/viewmodel/StressStatChartVM;", "mStatViewModel", "Landroidx/viewpager/widget/ViewPager;", TtmlNode.TAG_P, "Landroidx/viewpager/widget/ViewPager;", "mViewPager", "Landroidx/compose/runtime/MutableState;", "", "q", "Landroidx/compose/runtime/MutableState;", "mDateTitle", "Lkotlin/Pair;", "", "r", "mDateStepPair", "Ljava/time/LocalDate;", CmcdData.STREAMING_FORMAT_SS, "Ljava/time/LocalDate;", "mLocalDate", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "t", "Landroidx/activity/result/ActivityResultLauncher;", "achievementHistoryLauncher", "ChartPagerAdapter", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStressDetailDataFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StressDetailDataFragment.kt\ncom/heytap/health/hrv/ui/detail/StressDetailDataFragment\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,196:1\n68#2,6:197\n74#2:231\n78#2:254\n78#3,11:203\n91#3:253\n456#4,8:214\n464#4,3:228\n467#4,3:250\n3737#5,6:222\n1225#6,6:232\n1225#6,6:238\n1225#6,6:244\n774#7:255\n865#7,2:256\n*S KotlinDebug\n*F\n+ 1 StressDetailDataFragment.kt\ncom/heytap/health/hrv/ui/detail/StressDetailDataFragment\n*L\n78#1:197,6\n78#1:231\n78#1:254\n78#1:203,11\n78#1:253\n78#1:214,8\n78#1:228,3\n78#1:250,3\n78#1:222,6\n81#1:232,6\n82#1:238,6\n84#1:244,6\n115#1:255\n115#1:256,2\n*E\n"})
/* loaded from: classes10.dex */
public final class StressDetailDataFragment extends BaseFragment {

    /* renamed from: n, reason: from kotlin metadata */
    public StressDataAnalyzeVM mViewModel;

    /* renamed from: o, reason: from kotlin metadata */
    public StressStatChartVM mStatViewModel;

    /* renamed from: p, reason: from kotlin metadata */
    public ViewPager mViewPager;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final MutableState<String> mDateTitle = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Pair<Boolean, Boolean>> mDateStepPair;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public LocalDate mLocalDate;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<Intent> achievementHistoryLauncher;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/hrv/ui/detail/StressDetailDataFragment$ChartPagerAdapter;", "Landroidx/fragment/app/FragmentStatePagerAdapter;", "Landroidx/fragment/app/FragmentManager;", "fm", "Landroidx/fragment/app/FragmentActivity;", "fragmentActivity", "<init>", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/FragmentActivity;)V", "", "getCount", "()I", "position", "Landroidx/fragment/app/Fragment;", "getItem", "(I)Landroidx/fragment/app/Fragment;", "Lcom/heytap/health/hrv/viewmodel/StressStatChartVM;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/hrv/viewmodel/StressStatChartVM;", "mStatViewModel", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ChartPagerAdapter extends FragmentStatePagerAdapter {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final StressStatChartVM mStatViewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChartPagerAdapter(@NotNull FragmentManager fm, @NotNull FragmentActivity fragmentActivity) {
            super(fm);
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
            this.mStatViewModel = (StressStatChartVM) new ViewModelProvider(fragmentActivity).get(StressStatChartVM.class);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            List<PhysicalMentalStat> value = this.mStatViewModel.A().getValue();
            List<PhysicalMentalStat> list = value;
            if (list == null || list.isEmpty()) {
                return 1;
            }
            gm8.Companion companion = gm8.INSTANCE;
            return Math.max(((int) ChronoUnit.DAYS.between(companion.g(h55.a(((PhysicalMentalStat) CollectionsKt.first((List) value)).getDate())), companion.g(h55.a(((PhysicalMentalStat) CollectionsKt.last((List) value)).getDate())))) + 1, 1);
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        @NotNull
        public Fragment getItem(int position) {
            int count = (position + 1) - getCount();
            StressDataChartFragment.Companion companion = StressDataChartFragment.INSTANCE;
            LocalDate localDatePlusDays = gm8.INSTANCE.a().plusDays(count);
            Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
            return companion.a(localDatePlusDays);
        }
    }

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

    public StressDetailDataFragment() {
        Boolean bool = Boolean.TRUE;
        this.mDateStepPair = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new Pair(bool, bool), null, 2, null);
        this.mLocalDate = gm8.INSTANCE.a();
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.zkl
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                StressDetailDataFragment.B0(this.a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.achievementHistoryLauncher = activityResultLauncherRegisterForActivityResult;
    }

    public static final void B0(StressDetailDataFragment stressDetailDataFragment, ActivityResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        StressDataAnalyzeVM stressDataAnalyzeVM = stressDetailDataFragment.mViewModel;
        if (stressDataAnalyzeVM != null) {
            LocalDate localDate = stressDetailDataFragment.mLocalDate;
            if (stressDataAnalyzeVM == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                stressDataAnalyzeVM = null;
            }
            long jX = z45.x(localDate);
            LocalDate localDatePlusDays = localDate.plusDays(1L);
            Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
            stressDataAnalyzeVM.C(jX, z45.x(localDatePlusDays) - 1);
        }
    }

    public static final Unit D0(StressDetailDataFragment stressDetailDataFragment, Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        stressDetailDataFragment.achievementHistoryLauncher.launch(intent);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit F0(final StressDetailDataFragment stressDetailDataFragment, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-775407265, i, -1, "com.heytap.health.hrv.ui.detail.StressDetailDataFragment.initView.<anonymous>.<anonymous> (StressDetailDataFragment.kt:77)");
            }
            Modifier modifierC = dv0.c(BackgroundKt.m202backgroundbw27NRU$default(Modifier.INSTANCE, ColorResources_androidKt.colorResource(R$color.lib_base_card_white_bg, composer, 0), null, 2, null));
            composer.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false, composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierC);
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
            MutableState<String> mutableState = stressDetailDataFragment.mDateTitle;
            boolean zChangedInstance = composer.changedInstance(stressDetailDataFragment);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.dll
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return StressDetailDataFragment.G0(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            boolean zChangedInstance2 = composer.changedInstance(stressDetailDataFragment);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.ell
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return StressDetailDataFragment.H0(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            Function0 function02 = (Function0) objRememberedValue2;
            MutableState<Pair<Boolean, Boolean>> mutableState2 = stressDetailDataFragment.mDateStepPair;
            boolean zChangedInstance3 = composer.changedInstance(stressDetailDataFragment);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.fll
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return StressDetailDataFragment.I0(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            dq3.g(mutableState, function0, function02, mutableState2, (Function0) objRememberedValue3, composer, 0, 0);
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

    public static final Unit G0(StressDetailDataFragment stressDetailDataFragment) throws Resources.NotFoundException {
        ViewPager viewPager = stressDetailDataFragment.mViewPager;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            viewPager = null;
        }
        viewPager.setCurrentItem(viewPager.getCurrentItem() - 1);
        return Unit.INSTANCE;
    }

    public static final Unit H0(StressDetailDataFragment stressDetailDataFragment) throws Resources.NotFoundException {
        ViewPager viewPager = stressDetailDataFragment.mViewPager;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            viewPager = null;
        }
        viewPager.setCurrentItem(viewPager.getCurrentItem() + 1);
        return Unit.INSTANCE;
    }

    public static final Unit I0(StressDetailDataFragment stressDetailDataFragment) {
        stressDetailDataFragment.P0();
        return Unit.INSTANCE;
    }

    private final void L0() throws Resources.NotFoundException {
        View viewG0 = g0(R$id.hrv_day_chart_viewpager);
        Intrinsics.checkNotNullExpressionValue(viewG0, "findViewById(...)");
        ViewPager viewPager = (ViewPager) viewG0;
        this.mViewPager = viewPager;
        StressStatChartVM stressStatChartVM = null;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            viewPager = null;
        }
        FragmentManager fragmentManagerRequireFragmentManager = requireFragmentManager();
        Intrinsics.checkNotNullExpressionValue(fragmentManagerRequireFragmentManager, "requireFragmentManager(...)");
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        viewPager.setAdapter(new ChartPagerAdapter(fragmentManagerRequireFragmentManager, fragmentActivityRequireActivity));
        StressStatChartVM stressStatChartVM2 = this.mStatViewModel;
        if (stressStatChartVM2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStatViewModel");
        } else {
            stressStatChartVM = stressStatChartVM2;
        }
        stressStatChartVM.A().observe(this, new a(new Function1() { // from class: com.oplus.aiunit.vision.cll
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StressDetailDataFragment.M0(this.i, (List) obj);
            }
        }));
    }

    public static final Unit M0(final StressDetailDataFragment stressDetailDataFragment, List list) throws Resources.NotFoundException {
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return Unit.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((PhysicalMentalStat) obj).getAvgStress() > 0) {
                arrayList.add(obj);
            }
        }
        PhysicalMentalStat physicalMentalStat = (PhysicalMentalStat) CollectionsKt.lastOrNull((List) arrayList);
        if (physicalMentalStat != null && Intrinsics.areEqual(stressDetailDataFragment.mLocalDate, LocalDate.now())) {
            stressDetailDataFragment.mLocalDate = z45.t(h55.a(physicalMentalStat.getDate()));
        }
        MutableState<String> mutableState = stressDetailDataFragment.mDateTitle;
        String strS = i55.s(stressDetailDataFragment.mLocalDate);
        Intrinsics.checkNotNullExpressionValue(strS, "toDateWithWeek(...)");
        mutableState.setValue(strS);
        stressDetailDataFragment.mDateStepPair.setValue(new Pair<>(Boolean.TRUE, Boolean.valueOf(!Intrinsics.areEqual(stressDetailDataFragment.mLocalDate, LocalDate.now()))));
        ViewPager viewPager = stressDetailDataFragment.mViewPager;
        ViewPager viewPager2 = null;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            viewPager = null;
        }
        PagerAdapter adapter = viewPager.getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.heytap.health.hrv.ui.detail.StressDetailDataFragment.ChartPagerAdapter");
        ((ChartPagerAdapter) adapter).notifyDataSetChanged();
        int iBetween = (int) ChronoUnit.DAYS.between(gm8.INSTANCE.g(h55.a(((PhysicalMentalStat) list.get(0)).getDate())), stressDetailDataFragment.mLocalDate);
        ViewPager viewPager3 = stressDetailDataFragment.mViewPager;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            viewPager3 = null;
        }
        viewPager3.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.heytap.health.hrv.ui.detail.StressDetailDataFragment$initViewPage$1$1
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int state) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int position) {
                int i = position + 1;
                ViewPager viewPager4 = this.i.mViewPager;
                StressDataAnalyzeVM stressDataAnalyzeVM = null;
                if (viewPager4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
                    viewPager4 = null;
                }
                PagerAdapter adapter2 = viewPager4.getAdapter();
                Intrinsics.checkNotNull(adapter2, "null cannot be cast to non-null type com.heytap.health.hrv.ui.detail.StressDetailDataFragment.ChartPagerAdapter");
                int count = i - ((StressDetailDataFragment.ChartPagerAdapter) adapter2).getCount();
                StressDetailDataFragment stressDetailDataFragment2 = this.i;
                LocalDate localDatePlusDays = gm8.INSTANCE.a().plusDays(count);
                Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
                stressDetailDataFragment2.mLocalDate = localDatePlusDays;
                LocalDate localDate = this.i.mLocalDate;
                StressDataAnalyzeVM stressDataAnalyzeVM2 = this.i.mViewModel;
                if (stressDataAnalyzeVM2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                } else {
                    stressDataAnalyzeVM = stressDataAnalyzeVM2;
                }
                long jX = z45.x(localDate);
                LocalDate localDatePlusDays2 = localDate.plusDays(1L);
                Intrinsics.checkNotNullExpressionValue(localDatePlusDays2, "plusDays(...)");
                stressDataAnalyzeVM.C(jX, z45.x(localDatePlusDays2) - 1);
                MutableState mutableState2 = this.i.mDateTitle;
                String strS2 = i55.s(localDate);
                Intrinsics.checkNotNullExpressionValue(strS2, "toDateWithWeek(...)");
                mutableState2.setValue(strS2);
                this.i.mDateStepPair.setValue(new Pair(Boolean.valueOf(position != 0), Boolean.valueOf(count != 0)));
            }
        });
        ViewPager viewPager4 = stressDetailDataFragment.mViewPager;
        if (viewPager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
        } else {
            viewPager2 = viewPager4;
        }
        viewPager2.setCurrentItem(iBetween, false);
        return Unit.INSTANCE;
    }

    private final void P0() {
        long jK;
        final COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = new COUIBottomSheetDialogFragment();
        final LocalDate localDate = this.mLocalDate;
        StressStatChartVM stressStatChartVM = this.mStatViewModel;
        if (stressStatChartVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStatViewModel");
            stressStatChartVM = null;
        }
        List<PhysicalMentalStat> value = stressStatChartVM.A().getValue();
        List<PhysicalMentalStat> list = value;
        if (list == null || list.isEmpty()) {
            gm8.Companion companion = gm8.INSTANCE;
            jK = companion.k(companion.e());
        } else {
            jK = h55.a(value.get(0).getDate());
        }
        cOUIBottomSheetDialogFragment.setMainPanelFragment(new CalendarPanelFragment(localDate, Long.valueOf(jK), new Function1() { // from class: com.oplus.aiunit.vision.gll
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StressDetailDataFragment.Q0(localDate, this, cOUIBottomSheetDialogFragment, (LocalDate) obj);
            }
        }));
        cOUIBottomSheetDialogFragment.show(getChildFragmentManager(), getTag());
    }

    public static final Unit Q0(LocalDate localDate, StressDetailDataFragment stressDetailDataFragment, COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment, LocalDate selectDate) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(selectDate, "selectDate");
        long jBetween = ChronoUnit.DAYS.between(localDate, selectDate);
        ViewPager viewPager = stressDetailDataFragment.mViewPager;
        ViewPager viewPager2 = null;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            viewPager = null;
        }
        ViewPager viewPager3 = stressDetailDataFragment.mViewPager;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
        } else {
            viewPager2 = viewPager3;
        }
        viewPager.setCurrentItem(viewPager2.getCurrentItem() + ((int) jBetween), false);
        cOUIBottomSheetDialogFragment.dismiss();
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.health_hrv_day_data_fragment;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() throws Resources.NotFoundException {
        this.mViewModel = (StressDataAnalyzeVM) new ViewModelProvider(this).get(StressDataAnalyzeVM.class);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.mStatViewModel = (StressStatChartVM) new ViewModelProvider(fragmentActivityRequireActivity).get(StressStatChartVM.class);
        L0();
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) {
        ((ComposeView) g0(R$id.hrv_day_date_title)).setContent(ComposableLambdaKt.composableLambdaInstance(-775407265, true, new Function2() { // from class: com.oplus.aiunit.vision.all
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return StressDetailDataFragment.F0(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        int i = R$id.fl_day_data_content;
        FrameLayout frameLayout = (FrameLayout) g0(i);
        if (frameLayout != null) {
            frameLayout.addView(new rjl(this).b(new Function1() { // from class: com.oplus.aiunit.vision.bll
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StressDetailDataFragment.D0(this.i, (Intent) obj);
                }
            }));
        }
        rlo.d(this, g0(i));
    }
}
