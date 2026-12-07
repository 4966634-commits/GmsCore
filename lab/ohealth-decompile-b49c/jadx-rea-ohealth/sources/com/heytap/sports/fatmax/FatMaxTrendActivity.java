package com.heytap.sports.fatmax;

import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.appbar.COUICollapsableAppBarLayout;
import com.google.android.material.appbar.COUICollapsingToolbarLayout;
import com.heytap.health.base.R$color;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.ui.widget.HealthSegmentButtonLayout;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$string;
import com.heytap.sports.fatmax.FatMaxTrendActivity;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ffi;
import com.oplus.aiunit.vision.o84;
import com.oplus.aiunit.vision.r45;
import com.oplus.aiunit.vision.ssj;
import com.platform.account.webview.constant.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/sports/FatMaxTrendActivity")
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 ^2\u00020\u0001:\u0002_`B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\rJ\u000f\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u0019\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ7\u0010\"\u001a\u00020\u00042\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u001e2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\u001e¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\n¢\u0006\u0004\b$\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u001d\u0010<\u001a\b\u0012\u0004\u0012\u000207068\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R)\u0010@\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0=068\u0006¢\u0006\f\n\u0004\b>\u00109\u001a\u0004\b?\u0010;R\u0017\u0010F\u001a\u00020A8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u001c\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00040\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u001c\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00040\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010HR\u001c\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00040\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010HR\u0016\u0010P\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u001b\u0010V\u001a\u00020Q8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u001b\u0010[\u001a\u00020W8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u0010S\u001a\u0004\bY\u0010ZR\u0011\u0010]\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\\\u0010%¨\u0006a"}, d2 = {"Lcom/heytap/sports/fatmax/FatMaxTrendActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "initView", "Landroidx/compose/ui/platform/ComposeView;", "dateBar", "Ua", "(Landroidx/compose/ui/platform/ComposeView;)V", "", "position", "Ba", "(I)V", "Lcom/oplus/aiunit/vision/ffi;", "Ha", "(I)Lcom/oplus/aiunit/vision/ffi;", "appBarHeight", "Ca", "Qa", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", Constants.JS_ACTION_ON_RESUME, "onDestroy", "", "isFullScreen", "()Z", "allowViewSizeControl", "Lkotlin/Function0;", "onClickLast", "onClickNext", "onClickDate", "Da", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Ia", "()I", "Lcom/coui/appcompat/toolbar/COUIToolbar;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/coui/appcompat/toolbar/COUIToolbar;", "toolbar", "Lcom/google/android/material/appbar/COUICollapsingToolbarLayout;", "j", "Lcom/google/android/material/appbar/COUICollapsingToolbarLayout;", "collapsingToolbar", "Lcom/oplus/aiunit/vision/ssj;", "k", "Lcom/oplus/aiunit/vision/ssj;", "appBarDelegate", "Lcom/heytap/sports/fatmax/FatMaxTrendActivity$b;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/sports/fatmax/FatMaxTrendActivity$b;", "viewPagerAdapter", "Landroidx/compose/runtime/MutableState;", "", CmcdData.OBJECT_TYPE_MANIFEST, "Landroidx/compose/runtime/MutableState;", "La", "()Landroidx/compose/runtime/MutableState;", "dateBarTitle", "Lkotlin/Pair;", "n", "Ka", "dateBarIcons", "Landroidx/compose/runtime/MutableIntState;", "o", "Landroidx/compose/runtime/MutableIntState;", "Na", "()Landroidx/compose/runtime/MutableIntState;", "pagerPosition", TtmlNode.TAG_P, "Lkotlin/jvm/functions/Function0;", "dateBarOnClickLast", "q", "dateBarOnClickNext", "r", "dateBarOnClickDate", CmcdData.STREAMING_FORMAT_SS, "I", "mDefaultTabIndex", "Lcom/heytap/health/base/ui/widget/HealthSegmentButtonLayout;", "t", "Lkotlin/Lazy;", "Oa", "()Lcom/heytap/health/base/ui/widget/HealthSegmentButtonLayout;", "segmentLayout", "Landroidx/viewpager2/widget/ViewPager2;", "u", "Ma", "()Landroidx/viewpager2/widget/ViewPager2;", "mViewPager", "Ja", "currentPagerPosition", "v", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFatMaxTrendActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FatMaxTrendActivity.kt\ncom/heytap/sports/fatmax/FatMaxTrendActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,241:1\n808#2,11:242\n295#2,2:253\n808#2,11:256\n1869#2,2:267\n1#3:255\n11228#4:269\n11563#4,3:270\n37#5:273\n36#5,3:274\n1225#6,6:277\n1225#6,6:283\n1225#6,6:289\n*S KotlinDebug\n*F\n+ 1 FatMaxTrendActivity.kt\ncom/heytap/sports/fatmax/FatMaxTrendActivity\n*L\n151#1:242,11\n152#1:253,2\n160#1:256,11\n160#1:267,2\n173#1:269\n173#1:270,3\n173#1:273\n173#1:274,3\n123#1:277,6\n124#1:283,6\n127#1:289,6\n*E\n"})
/* loaded from: classes7.dex */
public final class FatMaxTrendActivity extends BaseActivity {
    public static final int w = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public COUIToolbar toolbar;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public COUICollapsingToolbarLayout collapsingToolbar;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public ssj appBarDelegate;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public b viewPagerAdapter;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final MutableState<String> dateBarTitle = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Pair<Boolean, Boolean>> dateBarIcons;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final MutableIntState pagerPosition;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public Function0<Unit> dateBarOnClickLast;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public Function0<Unit> dateBarOnClickNext;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public Function0<Unit> dateBarOnClickDate;

    /* renamed from: s, reason: from kotlin metadata */
    public int mDefaultTabIndex;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final Lazy segmentLayout;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final Lazy mViewPager;

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R \u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/heytap/sports/fatmax/FatMaxTrendActivity$b;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Landroidx/lifecycle/Lifecycle;", "lifecycle", "<init>", "(Landroidx/fragment/app/FragmentManager;Landroidx/lifecycle/Lifecycle;)V", "", "position", "Landroidx/fragment/app/Fragment;", "createFragment", "(I)Landroidx/fragment/app/Fragment;", "getItemCount", "()I", "", "getItemId", "(I)J", "itemId", "", "containsItem", "(J)Z", CmcdData.STREAMING_FORMAT_SS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroidx/fragment/app/FragmentManager;", "", "j", "Ljava/util/Map;", "createdFragments", "", "Lcom/heytap/sports/fatmax/FatMaxTrendPage;", "k", "[Lcom/heytap/sports/fatmax/FatMaxTrendPage;", "pages", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFatMaxTrendActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FatMaxTrendActivity.kt\ncom/heytap/sports/fatmax/FatMaxTrendActivity$FatMaxTrendPagerAdapter\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,241:1\n12637#2,2:242\n1#3:244\n*S KotlinDebug\n*F\n+ 1 FatMaxTrendActivity.kt\ncom/heytap/sports/fatmax/FatMaxTrendActivity$FatMaxTrendPagerAdapter\n*L\n223#1:242,2\n*E\n"})
    public static final class b extends FragmentStateAdapter {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final FragmentManager fragmentManager;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final Map<Integer, Fragment> createdFragments;

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public final FatMaxTrendPage[] pages;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull FragmentManager fragmentManager, @NotNull Lifecycle lifecycle) {
            super(fragmentManager, lifecycle);
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
            this.fragmentManager = fragmentManager;
            this.createdFragments = new LinkedHashMap();
            this.pages = FatMaxTrendPage.values();
        }

        @Override // androidx.viewpager2.adapter.FragmentStateAdapter
        public boolean containsItem(long itemId) {
            int length = this.pages.length;
            for (int i = 0; i < length; i++) {
                if (r5[i].getIndex() == itemId) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.viewpager2.adapter.FragmentStateAdapter
        @NotNull
        public Fragment createFragment(int position) {
            FatMaxTrendFragment fatMaxTrendFragmentA = FatMaxTrendFragment.INSTANCE.a(this.pages[position]);
            this.createdFragments.put(Integer.valueOf(position), fatMaxTrendFragmentA);
            return fatMaxTrendFragmentA;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getJ() {
            return this.pages.length;
        }

        @Override // androidx.viewpager2.adapter.FragmentStateAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
        public long getItemId(int position) {
            return this.pages[position].getIndex();
        }

        @Nullable
        public final Fragment s(int position) {
            if (position < 0 || position >= getJ()) {
                return null;
            }
            Fragment fragment = this.createdFragments.get(Integer.valueOf(position));
            if (fragment != null) {
                Fragment fragment2 = fragment.isAdded() ? fragment : null;
                if (fragment2 != null) {
                    return fragment2;
                }
            }
            Fragment fragmentFindFragmentByTag = this.fragmentManager.findFragmentByTag("f" + getItemId(position));
            if (fragmentFindFragmentByTag == null) {
                return this.createdFragments.get(Integer.valueOf(position));
            }
            this.createdFragments.put(Integer.valueOf(position), fragmentFindFragmentByTag);
            return fragmentFindFragmentByTag;
        }
    }

    public FatMaxTrendActivity() {
        Boolean bool = Boolean.FALSE;
        this.dateBarIcons = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new Pair(bool, bool), null, 2, null);
        this.pagerPosition = SnapshotIntStateKt.mutableIntStateOf(0);
        this.dateBarOnClickLast = new Function0() { // from class: com.oplus.aiunit.vision.bh7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FatMaxTrendActivity.Fa();
            }
        };
        this.dateBarOnClickNext = new Function0() { // from class: com.oplus.aiunit.vision.ch7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FatMaxTrendActivity.Ga();
            }
        };
        this.dateBarOnClickDate = new Function0() { // from class: com.oplus.aiunit.vision.dh7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FatMaxTrendActivity.Ea();
            }
        };
        this.segmentLayout = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.eh7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FatMaxTrendActivity.Ta(this.i);
            }
        });
        this.mViewPager = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.fh7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FatMaxTrendActivity.Sa(this.i);
            }
        });
    }

    public static final Unit Ea() {
        return Unit.INSTANCE;
    }

    public static final Unit Fa() {
        return Unit.INSTANCE;
    }

    public static final Unit Ga() {
        return Unit.INSTANCE;
    }

    public static final void Pa(FatMaxTrendActivity fatMaxTrendActivity, int i) {
        fatMaxTrendActivity.Ca(i);
    }

    private final void Qa() {
        Integer intOrNull;
        Integer[] numArr = {Integer.valueOf(R$string.sports_stat_tab_day), Integer.valueOf(R$string.sports_stat_tab_week), Integer.valueOf(R$string.sports_stat_tab_month), Integer.valueOf(R$string.sports_stat_tab_year)};
        ArrayList arrayList = new ArrayList(4);
        for (int i = 0; i < 4; i++) {
            arrayList.add(getString(numArr[i].intValue()));
        }
        final String[] strArr = (String[]) arrayList.toArray(new String[0]);
        Oa().setSegmentButtons(strArr);
        int intExtra = getIntent().getIntExtra("key_intent_default_tab", this.mDefaultTabIndex);
        this.mDefaultTabIndex = intExtra;
        if (intExtra == 0) {
            String stringExtra = getIntent().getStringExtra("key_intent_default_tab");
            this.mDefaultTabIndex = (stringExtra == null || (intOrNull = StringsKt.toIntOrNull(stringExtra)) == null) ? 0 : intOrNull.intValue();
        }
        Ma().setUserInputEnabled(true);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        b bVar = new b(supportFragmentManager, getLifecycle());
        this.viewPagerAdapter = bVar;
        Ma().setAdapter(bVar);
        Ma().setOffscreenPageLimit(strArr.length);
        Ma().registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.heytap.sports.fatmax.FatMaxTrendActivity$initViewPager$1
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                f2b.o("FatMaxTrendActivity", "page: " + ArraysKt.getOrNull(strArr, position));
                this.getPagerPosition().setIntValue(position);
                this.Ba(position);
                FatMaxTrendActivity fatMaxTrendActivity = this;
                fatMaxTrendActivity.Ca(fatMaxTrendActivity.Ia());
            }
        });
        ViewPager2 viewPager2Ma = Ma();
        int length = strArr.length;
        int i2 = this.mDefaultTabIndex;
        if (i2 < 0 || i2 >= length) {
            i2 = 0;
        }
        viewPager2Ma.setCurrentItem(i2, false);
        this.pagerPosition.setIntValue(Ma().getCurrentItem());
        Ma().post(new Runnable() { // from class: com.oplus.aiunit.vision.gh7
            @Override // java.lang.Runnable
            public final void run() {
                FatMaxTrendActivity.Ra(this.i);
            }
        });
    }

    public static final void Ra(FatMaxTrendActivity fatMaxTrendActivity) {
        fatMaxTrendActivity.pagerPosition.setIntValue(fatMaxTrendActivity.Ma().getCurrentItem());
        fatMaxTrendActivity.Ba(fatMaxTrendActivity.Ma().getCurrentItem());
        fatMaxTrendActivity.Ca(fatMaxTrendActivity.Ia());
    }

    public static final ViewPager2 Sa(FatMaxTrendActivity fatMaxTrendActivity) {
        return (ViewPager2) fatMaxTrendActivity.findViewById(R$id.viewpager2);
    }

    public static final HealthSegmentButtonLayout Ta(FatMaxTrendActivity fatMaxTrendActivity) {
        return (HealthSegmentButtonLayout) fatMaxTrendActivity.findViewById(R$id.segment_fat_max);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Va(final FatMaxTrendActivity fatMaxTrendActivity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1923073900, i, -1, "com.heytap.sports.fatmax.FatMaxTrendActivity.setupDateBarContent.<anonymous> (FatMaxTrendActivity.kt:120)");
            }
            MutableState<String> mutableState = fatMaxTrendActivity.dateBarTitle;
            boolean zChangedInstance = composer.changedInstance(fatMaxTrendActivity);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.ih7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FatMaxTrendActivity.Ya(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            boolean zChangedInstance2 = composer.changedInstance(fatMaxTrendActivity);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.jh7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FatMaxTrendActivity.Wa(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            Function0 function02 = (Function0) objRememberedValue2;
            MutableState<Pair<Boolean, Boolean>> mutableState2 = fatMaxTrendActivity.dateBarIcons;
            long jM2094getTransparent0d7_KjU = Color.INSTANCE.m2094getTransparent0d7_KjU();
            boolean zChangedInstance3 = composer.changedInstance(fatMaxTrendActivity);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.oplus.aiunit.vision.ah7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FatMaxTrendActivity.Xa(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            r45.e(mutableState, function0, function02, mutableState2, jM2094getTransparent0d7_KjU, (Function0) objRememberedValue3, composer, 24576, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit Wa(FatMaxTrendActivity fatMaxTrendActivity) {
        fatMaxTrendActivity.dateBarOnClickNext.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit Xa(FatMaxTrendActivity fatMaxTrendActivity) {
        fatMaxTrendActivity.dateBarOnClickDate.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit Ya(FatMaxTrendActivity fatMaxTrendActivity) {
        fatMaxTrendActivity.dateBarOnClickLast.invoke();
        return Unit.INSTANCE;
    }

    private final void initView() {
        this.toolbar = (COUIToolbar) findViewById(com.heytap.health.base.R$id.lib_base_toolbar);
        this.collapsingToolbar = (COUICollapsingToolbarLayout) findViewById(com.heytap.health.base.R$id.lib_base_collapsing_toolbar_layout);
        String string = getString(R$string.sports_fat_max);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        COUIToolbar cOUIToolbar = this.toolbar;
        if (cOUIToolbar != null) {
            cOUIToolbar.setTitle(string);
        }
        COUICollapsingToolbarLayout cOUICollapsingToolbarLayout = this.collapsingToolbar;
        if (cOUICollapsingToolbarLayout != null) {
            cOUICollapsingToolbarLayout.setTitle(string);
        }
        initToolbar(this, this.toolbar, true);
        COUICollapsableAppBarLayout cOUICollapsableAppBarLayout = (COUICollapsableAppBarLayout) findViewById(R$id.appbar_layout);
        ComposeView composeView = (ComposeView) findViewById(R$id.compose_date_bar);
        Intrinsics.checkNotNull(cOUICollapsableAppBarLayout);
        ssj ssjVar = new ssj(cOUICollapsableAppBarLayout, this.collapsingToolbar, Oa(), composeView, Ma(), null, 32, null);
        ssjVar.setOnInsetChangedListener(new ssj.a() { // from class: com.oplus.aiunit.vision.zg7
            @Override // com.oplus.aiunit.vision.ssj.a
            public final void a(int i) {
                FatMaxTrendActivity.Pa(this.a, i);
            }
        });
        ssjVar.x();
        this.appBarDelegate = ssjVar;
        Intrinsics.checkNotNull(composeView);
        Ua(composeView);
        try {
            HealthSegmentButtonLayout.class.getMethod("setMaterialEffectEnabled", Boolean.TYPE).invoke(Oa(), Boolean.FALSE);
        } catch (Throwable unused) {
        }
        Qa();
    }

    public final void Ba(int position) {
        ffi ffiVarHa = Ha(position);
        if (ffiVarHa != null) {
            ffiVarHa.u();
        }
    }

    public final void Ca(int appBarHeight) {
        if (appBarHeight <= 0) {
            return;
        }
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : fragments) {
            if (obj instanceof FatMaxTrendFragment) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((FatMaxTrendFragment) it.next()).U0(appBarHeight);
        }
    }

    public final void Da(@NotNull Function0<Unit> onClickLast, @NotNull Function0<Unit> onClickNext, @NotNull Function0<Unit> onClickDate) {
        Intrinsics.checkNotNullParameter(onClickLast, "onClickLast");
        Intrinsics.checkNotNullParameter(onClickNext, "onClickNext");
        Intrinsics.checkNotNullParameter(onClickDate, "onClickDate");
        this.dateBarOnClickLast = onClickLast;
        this.dateBarOnClickNext = onClickNext;
        this.dateBarOnClickDate = onClickDate;
    }

    public final ffi Ha(int position) {
        Object next;
        ActivityResultCaller activityResultCallerS;
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : fragments) {
            if (obj instanceof FatMaxTrendFragment) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            FatMaxTrendFragment fatMaxTrendFragment = (FatMaxTrendFragment) next;
            if (fatMaxTrendFragment.n1() == position && fatMaxTrendFragment.isAdded()) {
                break;
            }
        }
        FatMaxTrendFragment fatMaxTrendFragment2 = (FatMaxTrendFragment) next;
        if (fatMaxTrendFragment2 != null) {
            return fatMaxTrendFragment2;
        }
        b bVar = this.viewPagerAdapter;
        if (bVar != null && (activityResultCallerS = bVar.s(position)) != null) {
            if (activityResultCallerS instanceof ffi) {
                return (ffi) activityResultCallerS;
            }
            return null;
        }
        ActivityResultCaller activityResultCallerFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("f" + position);
        if (activityResultCallerFindFragmentByTag instanceof ffi) {
            return (ffi) activityResultCallerFindFragmentByTag;
        }
        return null;
    }

    public final int Ia() {
        ssj ssjVar = this.appBarDelegate;
        if (ssjVar != null) {
            return ssjVar.l();
        }
        return 0;
    }

    public final int Ja() {
        return this.pagerPosition.getIntValue();
    }

    @NotNull
    public final MutableState<Pair<Boolean, Boolean>> Ka() {
        return this.dateBarIcons;
    }

    @NotNull
    public final MutableState<String> La() {
        return this.dateBarTitle;
    }

    public final ViewPager2 Ma() {
        Object value = this.mViewPager.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewPager2) value;
    }

    @NotNull
    /* renamed from: Na, reason: from getter */
    public final MutableIntState getPagerPosition() {
        return this.pagerPosition;
    }

    public final HealthSegmentButtonLayout Oa() {
        Object value = this.segmentLayout.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (HealthSegmentButtonLayout) value;
    }

    public final void Ua(ComposeView dateBar) {
        dateBar.setContent(ComposableLambdaKt.composableLambdaInstance(-1923073900, true, new Function2() { // from class: com.oplus.aiunit.vision.hh7
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return FatMaxTrendActivity.Va(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isFullScreen() {
        return true;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.sports_fat_max_trend_activity);
        o84.h(this);
        getWindow().getDecorView().setBackgroundColor(o84.r(this));
        getWindow().setNavigationBarColor(getColor(R$color.lib_base_common_background_color));
        ((FatMaxTrendSharedViewModel) new ViewModelProvider(this).get(FatMaxTrendSharedViewModel.class)).u();
        initView();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        ssj ssjVar = this.appBarDelegate;
        if (ssjVar != null) {
            ssjVar.w();
        }
        this.appBarDelegate = null;
        super.onDestroy();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ssj ssjVar = this.appBarDelegate;
        if (ssjVar != null) {
            ssjVar.h();
        }
    }
}
