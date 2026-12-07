package com.heytap.health.hrv.ui.achievement;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.ScrollView;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.State;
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
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalAchievement;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.hrv.R$id;
import com.heytap.health.hrv.R$layout;
import com.heytap.health.hrv.constant.HrvConstant;
import com.heytap.health.hrv.ui.achievement.AchMonthDetailFragment;
import com.heytap.health.hrv.ui.achievement.e;
import com.heytap.health.hrv.viewmodel.AchievementVM;
import com.heytap.sporthealth.blib.compose.modifier.OverScrollModifierKt;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gm8;
import com.oplus.aiunit.vision.gr;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.hrh;
import com.oplus.aiunit.vision.z45;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u0000 /2\u00020\u00012\u00020\u0002:\u00010B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u00020\u000b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u001d\u0010)\u001a\u0004\u0018\u00010$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R \u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\u00050*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u00061"}, d2 = {"Lcom/heytap/health/hrv/ui/achievement/AchMonthDetailFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "Lcom/heytap/health/hrv/ui/achievement/e;", "<init>", "()V", "", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalAchievement;", "achList", "", "startDate", "endDate", "", "o0", "(Ljava/util/List;II)V", "h0", "()I", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "initData", "Lcom/heytap/health/hrv/ui/achievement/e$a;", "listener", "getScreenShot", "(Lcom/heytap/health/hrv/ui/achievement/e$a;)V", "Lcom/heytap/health/hrv/viewmodel/AchievementVM;", "n", "Lcom/heytap/health/hrv/viewmodel/AchievementVM;", "mViewModel", "o", "Landroid/view/View;", "composeView", "Ljava/time/LocalDate;", TtmlNode.TAG_P, "Ljava/time/LocalDate;", "mLocalDate", "", "q", "Lkotlin/Lazy;", "p0", "()Ljava/lang/Long;", "jumpDefaultTime", "Landroidx/lifecycle/MutableLiveData;", "", "r", "Landroidx/lifecycle/MutableLiveData;", "achListLD", CmcdData.STREAMING_FORMAT_SS, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAchMonthDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AchMonthDetailFragment.kt\ncom/heytap/health/hrv/ui/achievement/AchMonthDetailFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,149:1\n774#2:150\n865#2,2:151\n774#2:153\n865#2,2:154\n774#2:156\n865#2,2:157\n1563#2:159\n1634#2,3:160\n74#3,6:163\n80#3:197\n84#3:208\n78#4,11:169\n91#4:207\n456#5,8:180\n464#5,3:194\n467#5,3:204\n3737#6,6:188\n1225#7,6:198\n*S KotlinDebug\n*F\n+ 1 AchMonthDetailFragment.kt\ncom/heytap/health/hrv/ui/achievement/AchMonthDetailFragment\n*L\n132#1:150\n132#1:151,2\n134#1:153\n134#1:154,2\n137#1:156\n137#1:157,2\n139#1:159\n139#1:160,3\n94#1:163,6\n94#1:197\n94#1:208\n94#1:169,11\n94#1:207\n94#1:180,8\n94#1:194,3\n94#1:204,3\n94#1:188,6\n100#1:198,6\n*E\n"})
/* loaded from: classes10.dex */
public final class AchMonthDetailFragment extends BaseFragment implements e {

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int t = 8;

    /* renamed from: n, reason: from kotlin metadata */
    public AchievementVM mViewModel;

    /* renamed from: o, reason: from kotlin metadata */
    public View composeView;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public LocalDate mLocalDate = gm8.INSTANCE.a();

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Lazy jumpDefaultTime = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.jn
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AchMonthDetailFragment.s0(this.i);
        }
    });

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<List<Boolean>> achListLD = new MutableLiveData<>();

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/heytap/health/hrv/ui/achievement/AchMonthDetailFragment$a;", "", "<init>", "()V", "Ljava/time/LocalDate;", "localDate", "Lcom/heytap/health/hrv/ui/achievement/AchMonthDetailFragment;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/time/LocalDate;)Lcom/heytap/health/hrv/ui/achievement/AchMonthDetailFragment;", "", "LOCAL_DATE", "Ljava/lang/String;", "TAG", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.hrv.ui.achievement.AchMonthDetailFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final AchMonthDetailFragment a(@NotNull LocalDate localDate) {
            Intrinsics.checkNotNullParameter(localDate, "localDate");
            Bundle bundle = new Bundle();
            bundle.putSerializable("LOCAL_DATE", localDate);
            AchMonthDetailFragment achMonthDetailFragment = new AchMonthDetailFragment();
            achMonthDetailFragment.setArguments(bundle);
            return achMonthDetailFragment;
        }

        public Companion() {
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

    private final void o0(List<PhysicalMentalAchievement> achList, int startDate, int endDate) {
        int i = h55.i(System.currentTimeMillis());
        ArrayList arrayList = new ArrayList();
        for (Object obj : achList) {
            int date = ((PhysicalMentalAchievement) obj).getDate();
            if (startDate <= date && date <= endDate) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            PhysicalMentalAchievement physicalMentalAchievement = (PhysicalMentalAchievement) obj2;
            if (physicalMentalAchievement.getLevel() == HrvConstant.AchievementLevel.PERFECT.getValue() || physicalMentalAchievement.getLevel() == HrvConstant.AchievementLevel.GOOD.getValue()) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : arrayList2) {
            if (((PhysicalMentalAchievement) obj3).getDate() != i || LocalDateTime.now().getHour() >= 22) {
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            arrayList4.add(Boolean.valueOf(((PhysicalMentalAchievement) it.next()).getLevel() == HrvConstant.AchievementLevel.PERFECT.getValue()));
        }
        f2b.o("AchMonthDetailFragment", "countAchievement: " + arrayList4);
        this.achListLD.postValue(arrayList4);
    }

    public static final Unit q0(AchMonthDetailFragment achMonthDetailFragment, List list) {
        YearMonth yearMonthFrom = YearMonth.from(achMonthDetailFragment.mLocalDate);
        LocalDate localDateAtDay = yearMonthFrom.atDay(1);
        LocalDate localDateAtEndOfMonth = yearMonthFrom.atEndOfMonth();
        Intrinsics.checkNotNull(list);
        Intrinsics.checkNotNull(localDateAtDay);
        int i = h55.i(z45.x(localDateAtDay));
        Intrinsics.checkNotNull(localDateAtEndOfMonth);
        achMonthDetailFragment.o0(list, i, h55.i(z45.x(localDateAtEndOfMonth)));
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit r0(AchMonthDetailFragment achMonthDetailFragment, YearMonth yearMonth, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-32956193, i, -1, "com.heytap.health.hrv.ui.achievement.AchMonthDetailFragment.initView.<anonymous>.<anonymous> (AchMonthDetailFragment.kt:93)");
            }
            AchievementVM achievementVM = null;
            Modifier modifierG = OverScrollModifierKt.g(SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null), false, null, 0.0f, 0.0f, null, null, 63, null);
            composer.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            composer.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierG);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer)), composer, 0);
            composer.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            AchievementVM achievementVM2 = achMonthDetailFragment.mViewModel;
            if (achievementVM2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                achievementVM2 = null;
            }
            State stateObserveAsState = LiveDataAdapterKt.observeAsState(achievementVM2.Q(), composer, 0);
            if (composer.rememberedValue() == Composer.INSTANCE.getEmpty()) {
                composer.updateRememberedValue(stateObserveAsState);
            }
            Intrinsics.checkNotNull(yearMonth);
            AchievementVM achievementVM3 = achMonthDetailFragment.mViewModel;
            if (achievementVM3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
                achievementVM3 = null;
            }
            gr.i(yearMonth, achievementVM3.P(), composer, 0, 0);
            AchievementVM achievementVM4 = achMonthDetailFragment.mViewModel;
            if (achievementVM4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            } else {
                achievementVM = achievementVM4;
            }
            gr.n(yearMonth, achievementVM.P(), composer, 0, 0);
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

    public static final Long s0(AchMonthDetailFragment achMonthDetailFragment) {
        return hrh.a.b(achMonthDetailFragment.getArguments());
    }

    @Override // com.heytap.health.hrv.ui.achievement.e
    @NotNull
    public Bitmap e0(@NotNull View view) {
        return super.e0(view);
    }

    @Override // com.heytap.health.hrv.ui.achievement.e
    public void getScreenShot(@NotNull e.a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        View view = this.composeView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("composeView");
            view = null;
        }
        listener.a(e0(view));
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.health_hrv_base_fragment;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        AchievementVM achievementVM = this.mViewModel;
        if (achievementVM == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
            achievementVM = null;
        }
        achievementVM.N().observe(this, new b(new Function1() { // from class: com.oplus.aiunit.vision.hn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AchMonthDetailFragment.q0(this.i, (List) obj);
            }
        }));
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) {
        if (p0() != null) {
            Long lP0 = p0();
            Intrinsics.checkNotNull(lP0);
            this.mLocalDate = z45.t(lP0.longValue());
        }
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("LOCAL_DATE") : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type java.time.LocalDate");
        this.mLocalDate = (LocalDate) serializable;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.mViewModel = (AchievementVM) new ViewModelProvider(fragmentActivityRequireActivity).get(AchievementVM.class);
        final YearMonth yearMonthFrom = YearMonth.from(this.mLocalDate);
        ConstraintLayout constraintLayout = (ConstraintLayout) g0(R$id.hrv_base_fragment_view);
        ScrollView scrollView = new ScrollView(requireContext());
        scrollView.setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
        if (constraintLayout != null) {
            constraintLayout.addView(scrollView);
        }
        Intrinsics.checkNotNullExpressionValue(getChildFragmentManager(), "getChildFragmentManager(...)");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        this.composeView = composeView;
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-32956193, true, new Function2() { // from class: com.oplus.aiunit.vision.in
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AchMonthDetailFragment.r0(this.i, yearMonthFrom, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        scrollView.addView(composeView);
    }

    public final Long p0() {
        return (Long) this.jumpDefaultTime.getValue();
    }
}
