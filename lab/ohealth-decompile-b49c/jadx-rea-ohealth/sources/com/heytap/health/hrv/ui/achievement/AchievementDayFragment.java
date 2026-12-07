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
import com.heytap.health.hrv.ui.achievement.AchDayDetailFragment;
import com.heytap.health.hrv.ui.achievement.AchievementDayFragment;
import com.heytap.health.hrv.ui.achievement.e;
import com.heytap.health.hrv.viewmodel.AchievementVM;
import com.oplus.aiunit.vision.dq3;
import com.oplus.aiunit.vision.dv0;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gm8;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.hrh;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.z45;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\t\b\u0007\u0018\u0000 <2\u00020\u00012\u00020\u0002:\u0002=>B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0004J\u0017\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R&\u0010'\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020%0$0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\"R\u0016\u0010*\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010,\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010)R\u0016\u0010/\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\"\u00105\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010.\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001d\u0010;\u001a\u0004\u0018\u0001068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:¨\u0006?"}, d2 = {"Lcom/heytap/health/hrv/ui/achievement/AchievementDayFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "Lcom/heytap/health/hrv/ui/achievement/e;", "<init>", "()V", "", "I0", "P0", "", "h0", "()I", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "initData", "Lcom/heytap/health/hrv/ui/achievement/e$a;", "listener", "getScreenShot", "(Lcom/heytap/health/hrv/ui/achievement/e$a;)V", "Ljava/time/LocalDate;", "A0", "()Ljava/time/LocalDate;", "Lcom/heytap/health/hrv/viewmodel/AchievementVM;", "n", "Lcom/heytap/health/hrv/viewmodel/AchievementVM;", "mViewModel", "Landroidx/viewpager/widget/ViewPager;", "o", "Landroidx/viewpager/widget/ViewPager;", "mViewPager", "Landroidx/compose/runtime/MutableState;", "", TtmlNode.TAG_P, "Landroidx/compose/runtime/MutableState;", "mDateTitle", "Lkotlin/Pair;", "", "q", "mDateStepPair", "r", "Ljava/time/LocalDate;", "mLocalDate", CmcdData.STREAMING_FORMAT_SS, "mLastDate", "t", "Z", "isSupportAchSkipToday", "u", "getForcedToday", "()Z", "M0", "(Z)V", "forcedToday", "", "v", "Lkotlin/Lazy;", "B0", "()Ljava/lang/Long;", "jumpDefaultTime", "w", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAchievementDayFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AchievementDayFragment.kt\ncom/heytap/health/hrv/ui/achievement/AchievementDayFragment\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,195:1\n68#2,6:196\n74#2:230\n78#2:253\n78#3,11:202\n91#3:252\n456#4,8:213\n464#4,3:227\n467#4,3:249\n3737#5,6:221\n1225#6,6:231\n1225#6,6:237\n1225#6,6:243\n*S KotlinDebug\n*F\n+ 1 AchievementDayFragment.kt\ncom/heytap/health/hrv/ui/achievement/AchievementDayFragment\n*L\n70#1:196,6\n70#1:230\n70#1:253\n70#1:202,11\n70#1:252\n70#1:213,8\n70#1:227,3\n70#1:249,3\n70#1:221,6\n77#1:231,6\n78#1:237,6\n80#1:243,6\n*E\n"})
/* loaded from: classes10.dex */
public final class AchievementDayFragment extends BaseFragment implements e {
    public static final int x = 8;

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
    public final LocalDate mLastDate;

    /* renamed from: t, reason: from kotlin metadata */
    public boolean isSupportAchSkipToday;

    /* renamed from: u, reason: from kotlin metadata */
    public boolean forcedToday;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final Lazy jumpDefaultTime;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/heytap/health/hrv/ui/achievement/AchievementDayFragment$b;", "Landroidx/fragment/app/FragmentStatePagerAdapter;", "Landroidx/fragment/app/FragmentManager;", "fm", "<init>", "(Lcom/heytap/health/hrv/ui/achievement/AchievementDayFragment;Landroidx/fragment/app/FragmentManager;)V", "", "getCount", "()I", "position", "Landroidx/fragment/app/Fragment;", "getItem", "(I)Landroidx/fragment/app/Fragment;", "Ljava/time/LocalDate;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/time/LocalDate;", "mLastDate", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class b extends FragmentStatePagerAdapter {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final LocalDate mLastDate;
        public final /* synthetic */ AchievementDayFragment b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull AchievementDayFragment achievementDayFragment, FragmentManager fm) {
            super(fm, 1);
            Intrinsics.checkNotNullParameter(fm, "fm");
            this.b = achievementDayFragment;
            this.mLastDate = gm8.INSTANCE.a();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return ((int) ChronoUnit.DAYS.between(gm8.INSTANCE.e(), this.mLastDate)) + 1;
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        @NotNull
        public Fragment getItem(int position) {
            int count = (position + 1) - getCount();
            AchDayDetailFragment.Companion companion = AchDayDetailFragment.INSTANCE;
            LocalDate localDatePlusDays = this.mLastDate.plusDays(count);
            Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
            return companion.a(localDatePlusDays, this.b.isSupportAchSkipToday);
        }
    }

    public AchievementDayFragment() {
        Boolean bool = Boolean.TRUE;
        this.mDateStepPair = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new Pair(bool, bool), null, 2, null);
        gm8.Companion companion = gm8.INSTANCE;
        this.mLocalDate = companion.a();
        this.mLastDate = companion.a();
        this.jumpDefaultTime = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.lo
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AchievementDayFragment.L0(this.i);
            }
        });
    }

    private final Long B0() {
        return (Long) this.jumpDefaultTime.getValue();
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit D0(final AchievementDayFragment achievementDayFragment, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-572042803, i, -1, "com.heytap.health.hrv.ui.achievement.AchievementDayFragment.initView.<anonymous>.<anonymous> (AchievementDayFragment.kt:69)");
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
            MutableState<String> mutableState = achievementDayFragment.mDateTitle;
            boolean zChangedInstance = composer.changedInstance(achievementDayFragment);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.mo
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AchievementDayFragment.F0(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            boolean zChangedInstance2 = composer.changedInstance(achievementDayFragment);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.no
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AchievementDayFragment.G0(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            Function0 function02 = (Function0) objRememberedValue2;
            MutableState<Pair<Boolean, Boolean>> mutableState2 = achievementDayFragment.mDateStepPair;
            boolean zChangedInstance3 = composer.changedInstance(achievementDayFragment);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.oo
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AchievementDayFragment.H0(this.i);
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

    public static final Unit F0(AchievementDayFragment achievementDayFragment) throws Resources.NotFoundException {
        ViewPager viewPager = achievementDayFragment.mViewPager;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            viewPager = null;
        }
        viewPager.setCurrentItem(viewPager.getCurrentItem() - 1);
        return Unit.INSTANCE;
    }

    public static final Unit G0(AchievementDayFragment achievementDayFragment) throws Resources.NotFoundException {
        ViewPager viewPager = achievementDayFragment.mViewPager;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            viewPager = null;
        }
        viewPager.setCurrentItem(viewPager.getCurrentItem() + 1);
        return Unit.INSTANCE;
    }

    public static final Unit H0(AchievementDayFragment achievementDayFragment) {
        achievementDayFragment.P0();
        return Unit.INSTANCE;
    }

    private final void I0() throws Resources.NotFoundException {
        long jBetween;
        View viewG0 = g0(R$id.hrv_ach_data_viewpager);
        Intrinsics.checkNotNullExpressionValue(viewG0, "findViewById(...)");
        ViewPager viewPager = (ViewPager) viewG0;
        this.mViewPager = viewPager;
        ViewPager viewPager2 = null;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            viewPager = null;
        }
        rlo.d(this, viewPager);
        ViewPager viewPager3 = this.mViewPager;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            viewPager3 = null;
        }
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        viewPager3.setAdapter(new b(this, childFragmentManager));
        LocalDate localDateE = gm8.INSTANCE.e();
        ViewPager viewPager4 = this.mViewPager;
        if (viewPager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            viewPager4 = null;
        }
        viewPager4.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.heytap.health.hrv.ui.achievement.AchievementDayFragment$initViewPage$1
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int state) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int position) {
                int i = position + 1;
                ViewPager viewPager5 = this.i.mViewPager;
                if (viewPager5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
                    viewPager5 = null;
                }
                PagerAdapter adapter = viewPager5.getAdapter();
                Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.heytap.health.hrv.ui.achievement.AchievementDayFragment.PagerAdapter");
                int count = i - ((AchievementDayFragment.b) adapter).getCount();
                AchievementDayFragment achievementDayFragment = this.i;
                LocalDate localDatePlusDays = achievementDayFragment.mLastDate.plusDays(count);
                Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
                achievementDayFragment.mLocalDate = localDatePlusDays;
                LocalDate localDate = this.i.mLocalDate;
                f2b.o("AchievementDayFragment", "onPageSelected date:" + localDate);
                MutableState mutableState = this.i.mDateTitle;
                String strS = i55.s(localDate);
                Intrinsics.checkNotNullExpressionValue(strS, "toDateWithWeek(...)");
                mutableState.setValue(strS);
                this.i.mDateStepPair.setValue(new Pair(Boolean.valueOf(position != 0), Boolean.valueOf(count != 0)));
            }
        });
        if (B0() == null || this.forcedToday) {
            jBetween = ChronoUnit.DAYS.between(localDateE, LocalDate.now());
        } else {
            ChronoUnit chronoUnit = ChronoUnit.DAYS;
            Long lB0 = B0();
            Intrinsics.checkNotNull(lB0);
            jBetween = chronoUnit.between(localDateE, z45.t(lB0.longValue()));
        }
        int i = (int) jBetween;
        this.forcedToday = false;
        f2b.o("AchievementDayFragment", "initViewPage diff:" + i + ", firstDate:" + localDateE);
        ViewPager viewPager5 = this.mViewPager;
        if (viewPager5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
        } else {
            viewPager2 = viewPager5;
        }
        viewPager2.setCurrentItem(i, false);
    }

    public static final Long L0(AchievementDayFragment achievementDayFragment) {
        return hrh.a.b(achievementDayFragment.getArguments());
    }

    private final void P0() {
        long jK;
        final COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = new COUIBottomSheetDialogFragment();
        final LocalDate localDate = this.mLocalDate;
        AchievementVM achievementVM = this.mViewModel;
        if (achievementVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            achievementVM = null;
        }
        List<PhysicalMentalAchievement> listF = achievementVM.F();
        List<PhysicalMentalAchievement> list = listF;
        if (list == null || list.isEmpty()) {
            gm8.Companion companion = gm8.INSTANCE;
            jK = companion.k(companion.e());
        } else {
            jK = h55.a(listF.get(0).getDate());
        }
        cOUIBottomSheetDialogFragment.setMainPanelFragment(new AchievementCalendarFragment(localDate, Long.valueOf(jK), new Function1() { // from class: com.oplus.aiunit.vision.po
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AchievementDayFragment.Q0(localDate, this, cOUIBottomSheetDialogFragment, (LocalDate) obj);
            }
        }));
        cOUIBottomSheetDialogFragment.show(getChildFragmentManager(), getTag());
    }

    public static final Unit Q0(LocalDate localDate, AchievementDayFragment achievementDayFragment, COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment, LocalDate selectDate) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(selectDate, "selectDate");
        long jBetween = ChronoUnit.DAYS.between(localDate, selectDate);
        ViewPager viewPager = achievementDayFragment.mViewPager;
        ViewPager viewPager2 = null;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            viewPager = null;
        }
        ViewPager viewPager3 = achievementDayFragment.mViewPager;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
        } else {
            viewPager2 = viewPager3;
        }
        viewPager.setCurrentItem(viewPager2.getCurrentItem() + ((int) jBetween), false);
        cOUIBottomSheetDialogFragment.dismiss();
        return Unit.INSTANCE;
    }

    @NotNull
    /* renamed from: A0, reason: from getter */
    public final LocalDate getMLocalDate() {
        return this.mLocalDate;
    }

    public final void M0(boolean z) {
        this.forcedToday = z;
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
            if (Intrinsics.areEqual(serializable instanceof LocalDate ? (LocalDate) serializable : null, this.mLocalDate)) {
                break;
            }
        }
        ActivityResultCaller activityResultCaller = (Fragment) next;
        if (activityResultCaller != null) {
            ((e) activityResultCaller).getScreenShot(listener);
            return;
        }
        f2b.g("AchievementDayFragment", "getScreenShotView fragment is null. localDate=" + this.mLocalDate);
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
    public void initData() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.mViewModel = (AchievementVM) new ViewModelProvider(fragmentActivityRequireActivity).get(AchievementVM.class);
        Bundle arguments = getArguments();
        boolean z = false;
        if (arguments != null && arguments.getBoolean("isSupportAchSkipToday")) {
            z = true;
        }
        this.isSupportAchSkipToday = z;
        I0();
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) {
        ((ComposeView) g0(R$id.hrv_ach_date_title)).setContent(ComposableLambdaKt.composableLambdaInstance(-572042803, true, new Function2() { // from class: com.oplus.aiunit.vision.ko
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AchievementDayFragment.D0(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }
}
