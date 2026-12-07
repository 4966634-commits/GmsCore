package com.heytap.health.hrv.ui.achievement;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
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
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalAchievement;
import com.heytap.health.base.R$color;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.hrv.R$id;
import com.heytap.health.hrv.R$layout;
import com.heytap.health.hrv.ui.achievement.AchMonthDetailFragment;
import com.heytap.health.hrv.ui.achievement.AchievementMonthFragment;
import com.heytap.health.hrv.ui.achievement.e;
import com.heytap.health.hrv.viewmodel.AchievementVM;
import com.oplus.aiunit.vision.dq3;
import com.oplus.aiunit.vision.dv0;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gm8;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.hrh;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.z45;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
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
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\b\u0007\u0018\u0000 /2\u00020\u00012\u00020\u0002:\u000201B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0004J\u0017\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR&\u0010$\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"0!0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001fR\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u001d\u0010.\u001a\u0004\u0018\u00010)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-¨\u00062"}, d2 = {"Lcom/heytap/health/hrv/ui/achievement/AchievementMonthFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "Lcom/heytap/health/hrv/ui/achievement/e;", "<init>", "()V", "", "H0", "M0", "", "h0", "()I", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "initData", "Lcom/heytap/health/hrv/ui/achievement/e$a;", "listener", "getScreenShot", "(Lcom/heytap/health/hrv/ui/achievement/e$a;)V", "Lcom/heytap/health/hrv/viewmodel/AchievementVM;", "n", "Lcom/heytap/health/hrv/viewmodel/AchievementVM;", "mViewModel", "Landroidx/viewpager/widget/ViewPager;", "o", "Landroidx/viewpager/widget/ViewPager;", "mViewPager", "Landroidx/compose/runtime/MutableState;", "", TtmlNode.TAG_P, "Landroidx/compose/runtime/MutableState;", "mDateTitle", "Lkotlin/Pair;", "", "q", "mDateStepPair", "Ljava/time/LocalDate;", "r", "Ljava/time/LocalDate;", "mLocalDate", "", CmcdData.STREAMING_FORMAT_SS, "Lkotlin/Lazy;", "A0", "()Ljava/lang/Long;", "jumpDefaultTime", "t", "PagerAdapter", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAchievementMonthFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AchievementMonthFragment.kt\ncom/heytap/health/hrv/ui/achievement/AchievementMonthFragment\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,200:1\n68#2,6:201\n74#2:235\n78#2:258\n78#3,11:207\n91#3:257\n456#4,8:218\n464#4,3:232\n467#4,3:254\n3737#5,6:226\n1225#6,6:236\n1225#6,6:242\n1225#6,6:248\n*S KotlinDebug\n*F\n+ 1 AchievementMonthFragment.kt\ncom/heytap/health/hrv/ui/achievement/AchievementMonthFragment\n*L\n71#1:201,6\n71#1:235\n71#1:258\n71#1:207,11\n71#1:257\n71#1:218,8\n71#1:232,3\n71#1:254,3\n71#1:226,6\n78#1:236,6\n79#1:242,6\n81#1:248,6\n*E\n"})
/* loaded from: classes10.dex */
public final class AchievementMonthFragment extends BaseFragment implements e {
    public static final int u = 8;

    /* renamed from: n, reason: from kotlin metadata */
    public AchievementVM mViewModel;

    /* renamed from: o, reason: from kotlin metadata */
    public ViewPager mViewPager;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final MutableState<String> mDateTitle = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Pair<Boolean, Boolean>> mDateStepPair;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public LocalDate mLocalDate;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Lazy jumpDefaultTime;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/hrv/ui/achievement/AchievementMonthFragment$PagerAdapter;", "Landroidx/fragment/app/FragmentStatePagerAdapter;", "Landroidx/fragment/app/FragmentManager;", "fm", "Landroidx/fragment/app/FragmentActivity;", "fragmentActivity", "<init>", "(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/FragmentActivity;)V", "", "getCount", "()I", "position", "Landroidx/fragment/app/Fragment;", "getItem", "(I)Landroidx/fragment/app/Fragment;", "Lcom/heytap/health/hrv/viewmodel/AchievementVM;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/hrv/viewmodel/AchievementVM;", "mViewModel", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PagerAdapter extends FragmentStatePagerAdapter {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final AchievementVM mViewModel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PagerAdapter(@NotNull FragmentManager fm, @NotNull FragmentActivity fragmentActivity) {
            super(fm);
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
            this.mViewModel = (AchievementVM) new ViewModelProvider(fragmentActivity).get(AchievementVM.class);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            List<PhysicalMentalAchievement> value = this.mViewModel.N().getValue();
            List<PhysicalMentalAchievement> list = value;
            if (list == null || list.isEmpty()) {
                return 1;
            }
            gm8.Companion companion = gm8.INSTANCE;
            return Math.max(((int) ChronoUnit.MONTHS.between(z45.o(companion.g(h55.a(((PhysicalMentalAchievement) CollectionsKt.first((List) value)).getDate()))), z45.o(companion.g(h55.a(((PhysicalMentalAchievement) CollectionsKt.last((List) value)).getDate()))))) + 1, 1);
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        @NotNull
        public Fragment getItem(int position) {
            int count = (position + 1) - getCount();
            AchMonthDetailFragment.Companion companion = AchMonthDetailFragment.INSTANCE;
            LocalDate localDatePlusMonths = gm8.INSTANCE.a().plusMonths(count);
            Intrinsics.checkNotNullExpressionValue(localDatePlusMonths, "plusMonths(...)");
            return companion.a(localDatePlusMonths);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public b(Function1 function) {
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

    public AchievementMonthFragment() {
        Boolean bool = Boolean.TRUE;
        this.mDateStepPair = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new Pair(bool, bool), null, 2, null);
        this.mLocalDate = gm8.INSTANCE.a();
        this.jumpDefaultTime = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.rq
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AchievementMonthFragment.L0(this.i);
            }
        });
    }

    private final Long A0() {
        return (Long) this.jumpDefaultTime.getValue();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit B0(final AchievementMonthFragment achievementMonthFragment, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1566717901, i, -1, "com.heytap.health.hrv.ui.achievement.AchievementMonthFragment.initView.<anonymous>.<anonymous> (AchievementMonthFragment.kt:70)");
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
            MutableState<String> mutableState = achievementMonthFragment.mDateTitle;
            boolean zChangedInstance = composer.changedInstance(achievementMonthFragment);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.uq
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AchievementMonthFragment.D0(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            boolean zChangedInstance2 = composer.changedInstance(achievementMonthFragment);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.vq
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AchievementMonthFragment.F0(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            Function0 function02 = (Function0) objRememberedValue2;
            MutableState<Pair<Boolean, Boolean>> mutableState2 = achievementMonthFragment.mDateStepPair;
            boolean zChangedInstance3 = composer.changedInstance(achievementMonthFragment);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.wq
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AchievementMonthFragment.G0(this.i);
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

    public static final Unit D0(AchievementMonthFragment achievementMonthFragment) throws Resources.NotFoundException {
        ViewPager viewPager = achievementMonthFragment.mViewPager;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            viewPager = null;
        }
        viewPager.setCurrentItem(viewPager.getCurrentItem() - 1);
        return Unit.INSTANCE;
    }

    public static final Unit F0(AchievementMonthFragment achievementMonthFragment) throws Resources.NotFoundException {
        ViewPager viewPager = achievementMonthFragment.mViewPager;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            viewPager = null;
        }
        viewPager.setCurrentItem(viewPager.getCurrentItem() + 1);
        return Unit.INSTANCE;
    }

    public static final Unit G0(AchievementMonthFragment achievementMonthFragment) {
        achievementMonthFragment.M0();
        return Unit.INSTANCE;
    }

    private final void H0() throws Resources.NotFoundException {
        View viewG0 = g0(R$id.hrv_ach_data_viewpager);
        Intrinsics.checkNotNullExpressionValue(viewG0, "findViewById(...)");
        ViewPager viewPager = (ViewPager) viewG0;
        this.mViewPager = viewPager;
        AchievementVM achievementVM = null;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            viewPager = null;
        }
        rlo.d(this, viewPager);
        ViewPager viewPager2 = this.mViewPager;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            viewPager2 = null;
        }
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        viewPager2.setAdapter(new PagerAdapter(childFragmentManager, fragmentActivityRequireActivity));
        ViewPager viewPager3 = this.mViewPager;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            viewPager3 = null;
        }
        viewPager3.setOffscreenPageLimit(1);
        AchievementVM achievementVM2 = this.mViewModel;
        if (achievementVM2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
        } else {
            achievementVM = achievementVM2;
        }
        achievementVM.N().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.sq
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AchievementMonthFragment.I0(this.i, (List) obj);
            }
        }));
    }

    public static final Unit I0(final AchievementMonthFragment achievementMonthFragment, List list) throws Resources.NotFoundException {
        long jBetween;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return Unit.INSTANCE;
        }
        ViewPager viewPager = achievementMonthFragment.mViewPager;
        ViewPager viewPager2 = null;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            viewPager = null;
        }
        androidx.viewpager.widget.PagerAdapter adapter = viewPager.getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.heytap.health.hrv.ui.achievement.AchievementMonthFragment.PagerAdapter");
        ((PagerAdapter) adapter).notifyDataSetChanged();
        LocalDate localDateG = gm8.INSTANCE.g(h55.a(((PhysicalMentalAchievement) list.get(0)).getDate()));
        ViewPager viewPager3 = achievementMonthFragment.mViewPager;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            viewPager3 = null;
        }
        viewPager3.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.heytap.health.hrv.ui.achievement.AchievementMonthFragment$initViewPage$1$1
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
                AchievementVM achievementVM = null;
                if (viewPager4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
                    viewPager4 = null;
                }
                PagerAdapter adapter2 = viewPager4.getAdapter();
                Intrinsics.checkNotNull(adapter2, "null cannot be cast to non-null type com.heytap.health.hrv.ui.achievement.AchievementMonthFragment.PagerAdapter");
                int count = i - ((AchievementMonthFragment.PagerAdapter) adapter2).getCount();
                AchievementVM achievementVM2 = this.i.mViewModel;
                if (achievementVM2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                } else {
                    achievementVM = achievementVM2;
                }
                achievementVM.Q().postValue(this.i.mLocalDate);
                AchievementMonthFragment achievementMonthFragment2 = this.i;
                LocalDate localDatePlusMonths = gm8.INSTANCE.a().plusMonths(count);
                Intrinsics.checkNotNullExpressionValue(localDatePlusMonths, "plusMonths(...)");
                achievementMonthFragment2.mLocalDate = z45.o(localDatePlusMonths);
                String strD = op9.d(z45.x(this.i.mLocalDate), "yyyyMMM");
                Intrinsics.checkNotNullExpressionValue(strD, "localeDateFormat(...)");
                this.i.mDateTitle.setValue(strD);
                this.i.mDateStepPair.setValue(new Pair(Boolean.valueOf(position != 0), Boolean.valueOf(count != 0)));
            }
        });
        if (achievementMonthFragment.A0() == null) {
            ChronoUnit chronoUnit = ChronoUnit.MONTHS;
            LocalDate localDateO = z45.o(localDateG);
            LocalDate localDateNow = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
            jBetween = chronoUnit.between(localDateO, z45.o(localDateNow));
        } else {
            ChronoUnit chronoUnit2 = ChronoUnit.MONTHS;
            LocalDate localDateO2 = z45.o(localDateG);
            Long lA0 = achievementMonthFragment.A0();
            Intrinsics.checkNotNull(lA0);
            jBetween = chronoUnit2.between(localDateO2, z45.o(z45.t(lA0.longValue())));
        }
        int i = (int) jBetween;
        ViewPager viewPager4 = achievementMonthFragment.mViewPager;
        if (viewPager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
        } else {
            viewPager2 = viewPager4;
        }
        viewPager2.setCurrentItem(i, false);
        return Unit.INSTANCE;
    }

    public static final Long L0(AchievementMonthFragment achievementMonthFragment) {
        return hrh.a.b(achievementMonthFragment.getArguments());
    }

    private final void M0() {
        long jK;
        final COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = new COUIBottomSheetDialogFragment();
        final LocalDate localDate = this.mLocalDate;
        AchievementVM achievementVM = this.mViewModel;
        if (achievementVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            achievementVM = null;
        }
        List<PhysicalMentalAchievement> value = achievementVM.N().getValue();
        List<PhysicalMentalAchievement> list = value;
        if (list == null || list.isEmpty()) {
            gm8.Companion companion = gm8.INSTANCE;
            jK = companion.k(companion.e());
        } else {
            jK = h55.a(value.get(0).getDate());
        }
        cOUIBottomSheetDialogFragment.setMainPanelFragment(new AchievementCalendarFragment(localDate, Long.valueOf(jK), new Function1() { // from class: com.oplus.aiunit.vision.xq
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AchievementMonthFragment.P0(localDate, this, cOUIBottomSheetDialogFragment, (LocalDate) obj);
            }
        }));
        cOUIBottomSheetDialogFragment.show(getChildFragmentManager(), getTag());
    }

    public static final Unit P0(LocalDate localDate, AchievementMonthFragment achievementMonthFragment, COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment, LocalDate selectDate) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(selectDate, "selectDate");
        long jBetween = ChronoUnit.MONTHS.between(z45.o(localDate), z45.o(selectDate));
        ViewPager viewPager = achievementMonthFragment.mViewPager;
        ViewPager viewPager2 = null;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            viewPager = null;
        }
        ViewPager viewPager3 = achievementMonthFragment.mViewPager;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
        } else {
            viewPager2 = viewPager3;
        }
        viewPager.setCurrentItem(viewPager2.getCurrentItem() + ((int) jBetween), false);
        cOUIBottomSheetDialogFragment.dismiss();
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.hrv.ui.achievement.e
    @NotNull
    public Bitmap e0(@NotNull View view) {
        return super.e0(view);
    }

    @Override // com.heytap.health.hrv.ui.achievement.e
    public void getScreenShot(@NotNull e.a listener) {
        ViewPager viewPager;
        Object next;
        Intrinsics.checkNotNullParameter(listener, "listener");
        List<Fragment> fragments = getChildFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        Iterator<T> it = fragments.iterator();
        while (true) {
            viewPager = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Bundle arguments = ((Fragment) next).getArguments();
            Serializable serializable = arguments != null ? arguments.getSerializable("LOCAL_DATE") : null;
            LocalDate localDate = serializable instanceof LocalDate ? (LocalDate) serializable : null;
            if (localDate != null && z45.j(localDate, this.mLocalDate)) {
                break;
            }
        }
        ActivityResultCaller activityResultCaller = (Fragment) next;
        if (activityResultCaller != null) {
            ((e) activityResultCaller).getScreenShot(listener);
            return;
        }
        f2b.g("AchievementMonthFragmen", "getScreenShotView fragment is null. localDate=" + this.mLocalDate);
        ViewPager viewPager2 = this.mViewPager;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
        } else {
            viewPager = viewPager2;
        }
        listener.a(e0(viewPager));
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.health_hrv_ach_common_fragment;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() throws Resources.NotFoundException {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.mViewModel = (AchievementVM) new ViewModelProvider(fragmentActivityRequireActivity).get(AchievementVM.class);
        H0();
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) {
        ((ComposeView) g0(R$id.hrv_ach_date_title)).setContent(ComposableLambdaKt.composableLambdaInstance(1566717901, true, new Function2() { // from class: com.oplus.aiunit.vision.tq
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AchievementMonthFragment.B0(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }
}
