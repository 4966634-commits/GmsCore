package com.heytap.sports.home;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Looper;
import android.os.MessageQueue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.ScrollView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.ScrollingView;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import androidx.viewpager2.widget.ViewPager2;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.COUICollapsableAppBarLayout;
import com.google.android.material.appbar.COUICollapsingToolbarLayout;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBAssessmentRecord;
import com.heytap.health.base.R$string;
import com.heytap.health.base.base.BaseReportFragment;
import com.heytap.health.base.ui.ViewPager2Helper;
import com.heytap.health.sport.services.StartVo2MaxService;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.home.SportsHomeFragment;
import com.heytap.sports.home.frag.SportsBaseFragment;
import com.heytap.sports.tabEdit.SportsTabEditViewModel;
import com.oplus.aiunit.vision.SportsTabEnum;
import com.oplus.aiunit.vision.d3l;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.hji;
import com.oplus.aiunit.vision.iln;
import com.oplus.aiunit.vision.orf;
import com.oplus.aiunit.vision.p1l;
import com.oplus.aiunit.vision.rfa;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.yh3;
import com.oplus.wearable.linkservice.sdk.Node;
import com.platform.account.webview.constant.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "com.heytap.sports.home.SportsHomeFragment")
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0002t{\b\u0007\u0018\u0000 \u0082\u00012\u00020\u0001:\u0002\u0083\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0014¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\u0003J\u001d\u0010%\u001a\u00020\u00062\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001f0#H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\tH\u0002¢\u0006\u0004\b(\u0010\u0014J\u000f\u0010)\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010\u0003J\u0017\u0010,\u001a\u00020\u00062\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0006H\u0002¢\u0006\u0004\b.\u0010\u0003J\u000f\u0010/\u001a\u00020\u0006H\u0002¢\u0006\u0004\b/\u0010\u0003J\u001b\u00101\u001a\u00020\u00062\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0006H\u0002¢\u0006\u0004\b3\u0010\u0003J\u0017\u00106\u001a\u00020\u00062\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b6\u00107R\u001b\u0010=\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001b\u0010B\u001a\u00020>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010:\u001a\u0004\b@\u0010AR\u001b\u0010G\u001a\u00020C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010:\u001a\u0004\bE\u0010FR\u001b\u0010L\u001a\u00020H8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010:\u001a\u0004\bJ\u0010KR\u001b\u0010Q\u001a\u00020M8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u0010:\u001a\u0004\bO\u0010PR\u001b\u0010V\u001a\u00020R8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bS\u0010:\u001a\u0004\bT\u0010UR\u0018\u0010Z\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010]\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010a\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R8\u0010f\u001a&\u0012\f\u0012\n c*\u0004\u0018\u00010\u001f0\u001f c*\u0012\u0012\f\u0012\n c*\u0004\u0018\u00010\u001f0\u001f\u0018\u00010#0b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010h\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010\\R\u0016\u0010j\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010\\R \u0010o\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020l0k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\u0018\u0010s\u001a\u0004\u0018\u00010p8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0014\u0010w\u001a\u00020t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010vR\u0016\u0010z\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0014\u0010~\u001a\u00020{8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010}R\u0016\u0010\u0081\u0001\u001a\u00020\u007f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\by\u0010\u0080\u0001¨\u0006\u0084\u0001"}, d2 = {"Lcom/heytap/sports/home/SportsHomeFragment;", "Lcom/heytap/health/base/base/BaseReportFragment;", "<init>", "()V", "Landroid/content/Context;", "context", "", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "initView", "(Landroid/view/View;)V", "initData", Constants.JS_ACTION_ON_RESUME, "onStop", "onPause", "onStart", "onDestroyView", "", "hidden", "onHiddenChanged", "(Z)V", "", "h0", "()I", "Z0", "", "tabResult", "q1", "(Ljava/util/List;)V", "root", "v1", "X0", "Lcom/heytap/sports/home/frag/SportsBaseFragment;", "fragment", "a1", "(Lcom/heytap/sports/home/frag/SportsBaseFragment;)V", "k1", "h2", "tabKey", "S1", "(Ljava/lang/Integer;)V", "L1", "", DBAssessmentRecord.EXTRA, Node.I_TAG, "(Ljava/lang/String;)V", "Lcom/heytap/sports/home/SportsHomeViewModel;", "r", "Lkotlin/Lazy;", "c1", "()Lcom/heytap/sports/home/SportsHomeViewModel;", "mViewModel", "Lcom/heytap/sports/tabEdit/SportsTabEditViewModel;", CmcdData.STREAMING_FORMAT_SS, "e1", "()Lcom/heytap/sports/tabEdit/SportsTabEditViewModel;", "sportTabViewModel", "Lcom/heytap/sports/home/SportViewModel;", "t", "f1", "()Lcom/heytap/sports/home/SportViewModel;", "sportViewModel", "Lcom/coui/appcompat/toolbar/COUIToolbar;", "u", "b1", "()Lcom/coui/appcompat/toolbar/COUIToolbar;", "mToolbar", "Landroidx/viewpager2/widget/ViewPager2;", "v", "j1", "()Landroidx/viewpager2/widget/ViewPager2;", "viewPager2", "Lcom/google/android/material/tabs/TabLayout;", "w", "i1", "()Lcom/google/android/material/tabs/TabLayout;", "tabLayout", "Lcom/google/android/material/tabs/TabLayoutMediator;", "x", "Lcom/google/android/material/tabs/TabLayoutMediator;", "tabLayoutMediator", "y", "Z", "isInitialized", "Lcom/heytap/sports/home/RecordDataUpdateReceiver;", "z", "Lcom/heytap/sports/home/RecordDataUpdateReceiver;", "mReceiver", "", "kotlin.jvm.PlatformType", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Ljava/util/List;", "tabList", "B", "containsKeepTab", "C", "hasAppBarExpended", "", "Landroidx/fragment/app/Fragment;", "D", "Ljava/util/Map;", "mFragmentCacheMap", "Lcom/heytap/health/base/ui/ViewPager2Helper;", ExifInterface.LONGITUDE_EAST, "Lcom/heytap/health/base/ui/ViewPager2Helper;", "viewPager2Helper", "com/heytap/sports/home/SportsHomeFragment$mViewPagerPageCallback$1", UserInfo.SEX_FEMALE, "Lcom/heytap/sports/home/SportsHomeFragment$mViewPagerPageCallback$1;", "mViewPagerPageCallback", "G", "I", "mLastTabKey", "com/heytap/sports/home/SportsHomeFragment$b", "H", "Lcom/heytap/sports/home/SportsHomeFragment$b;", "mTabLayoutListener", "Landroid/content/BroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "mUnitReceiver", "L", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportsHomeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportsHomeFragment.kt\ncom/heytap/sports/home/SportsHomeFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,585:1\n1#2:586\n1869#3,2:587\n*S KotlinDebug\n*F\n+ 1 SportsHomeFragment.kt\ncom/heytap/sports/home/SportsHomeFragment\n*L\n360#1:587,2\n*E\n"})
/* loaded from: classes7.dex */
public final class SportsHomeFragment extends BaseReportFragment {
    public static final int M = 8;

    /* renamed from: E, reason: from kotlin metadata */
    @Nullable
    public ViewPager2Helper viewPager2Helper;

    /* renamed from: G, reason: from kotlin metadata */
    public int mLastTabKey;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public TabLayoutMediator tabLayoutMediator;

    /* renamed from: y, reason: from kotlin metadata */
    public boolean isInitialized;

    /* renamed from: z, reason: from kotlin metadata */
    @Nullable
    public RecordDataUpdateReceiver mReceiver;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Lazy mViewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.j0l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SportsHomeFragment.C1(this.i);
        }
    });

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Lazy sportTabViewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.p0l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SportsHomeFragment.X1(this.i);
        }
    });

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final Lazy sportViewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.q0l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SportsHomeFragment.Y1(this.i);
        }
    });

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final Lazy mToolbar = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.r0l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SportsHomeFragment.B1(this.i);
        }
    });

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewPager2 = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.s0l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SportsHomeFragment.m2(this.i);
        }
    });

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final Lazy tabLayout = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.t0l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SportsHomeFragment.Z1(this.i);
        }
    });

    /* renamed from: A, reason: from kotlin metadata */
    public final List<Integer> tabList = Collections.synchronizedList(new ArrayList());

    /* renamed from: B, reason: from kotlin metadata */
    public boolean containsKeepTab = true;

    /* renamed from: C, reason: from kotlin metadata */
    public boolean hasAppBarExpended = true;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final Map<Integer, Fragment> mFragmentCacheMap = new LinkedHashMap();

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public final SportsHomeFragment$mViewPagerPageCallback$1 mViewPagerPageCallback = new SportsHomeFragment$mViewPagerPageCallback$1(this);

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public final b mTabLayoutListener = new b();

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public final BroadcastReceiver mUnitReceiver = new BroadcastReceiver() { // from class: com.heytap.sports.home.SportsHomeFragment$mUnitReceiver$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            f2b.o("SportsHomeFragment", "broadcast receiver unit change");
            SportsHomeViewModel sportsHomeViewModelC1 = this.a.c1();
            if (sportsHomeViewModelC1 != null) {
                sportsHomeViewModelC1.T0();
            }
        }
    };

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"com/heytap/sports/home/SportsHomeFragment$b", "Lcom/google/android/material/tabs/TabLayout$OnTabSelectedListener;", "Lcom/google/android/material/tabs/TabLayout$Tab;", "tab", "", "onTabSelected", "(Lcom/google/android/material/tabs/TabLayout$Tab;)V", "onTabUnselected", "onTabReselected", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements TabLayout.OnTabSelectedListener {
        public b() {
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabReselected(TabLayout.Tab tab) {
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabSelected(TabLayout.Tab tab) {
            if (tab == null) {
                f2b.g("SportsHomeFragment", "onTabSelected tab is null");
                return;
            }
            f2b.c("SportsHomeFragment", "onTabSelected tabPosition = " + tab.getPosition() + "; viewPager2Position = " + SportsHomeFragment.this.j1().getCurrentItem());
            if (SportsHomeFragment.this.j1().getCurrentItem() != tab.getPosition()) {
                boolean z = Math.abs(SportsHomeFragment.this.j1().getCurrentItem() - tab.getPosition()) <= 2;
                SportsHomeFragment.this.j1().endFakeDrag();
                SportsHomeFragment.this.j1().setCurrentItem(tab.getPosition(), z);
            }
            if ((tab.getTag() instanceof Integer) && !Intrinsics.areEqual(tab.getTag(), Integer.valueOf(SportsHomeFragment.this.mLastTabKey))) {
                SportsHomeFragment sportsHomeFragment = SportsHomeFragment.this;
                Object tag = tab.getTag();
                Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
                sportsHomeFragment.mLastTabKey = ((Integer) tag).intValue();
                f2b.c("SportsHomeFragment", "onTabSelected save = " + SportsHomeFragment.this.mLastTabKey);
                p1l.j(SportsHomeFragment.this.mLastTabKey);
            }
            f2b.c("SportsHomeFragment", "onTabSelected tab = " + tab);
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabUnselected(TabLayout.Tab tab) {
        }
    }

    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/heytap/sports/home/SportsHomeFragment$c", "Lcom/oplus/aiunit/vision/hji;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends hji {
        public final /* synthetic */ String b;

        public c(String str) {
            this.b = str;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public d(Function1 function) {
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

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.sports.home.SportsHomeFragment$initData$1", f = "SportsHomeFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.sports.home.SportsHomeFragment$initData$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SportsHomeFragment.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SportsHomeFragment.this.k1();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.sports.home.SportsHomeFragment$onResume$1", f = "SportsHomeFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.sports.home.SportsHomeFragment$onResume$1, reason: invalid class name and case insensitive filesystem */
    public static final class C11471 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C11471(Continuation<? super C11471> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SportsHomeFragment.this.new C11471(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SportsHomeFragment.this.h2();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11471) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.sports.home.SportsHomeFragment$onResume$2", f = "SportsHomeFragment.kt", i = {}, l = {TypedValues.CycleType.TYPE_WAVE_PHASE, 427}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.sports.home.SportsHomeFragment$onResume$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SportsHomeFragment.this.new AnonymousClass2(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003f, code lost:
        
            if (r7.P(r6) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(250L, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                SportsHomeFragment.U1(SportsHomeFragment.this, null, 1, null);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            f2b.o("SportsHomeFragment", "onResume() initTabAndViewpager()");
            SportsTabEditViewModel sportsTabEditViewModelE1 = SportsHomeFragment.this.e1();
            this.label = 2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final Unit A1(SportsHomeFragment sportsHomeFragment, List list) {
        f2b.o("SportsHomeFragment", "tabListLiveData initTabAndViewpager()");
        Intrinsics.checkNotNull(list);
        sportsHomeFragment.q1(list);
        return Unit.INSTANCE;
    }

    public static final COUIToolbar B1(SportsHomeFragment sportsHomeFragment) {
        return (COUIToolbar) sportsHomeFragment.g0(R$id.toolbar);
    }

    public static final SportsHomeViewModel C1(SportsHomeFragment sportsHomeFragment) {
        FragmentActivity fragmentActivityRequireActivity = sportsHomeFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return (SportsHomeViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(SportsHomeViewModel.class);
    }

    public static final Unit N1(SportsHomeFragment sportsHomeFragment) {
        sportsHomeFragment.h2();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void U1(SportsHomeFragment sportsHomeFragment, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        sportsHomeFragment.S1(num);
    }

    public static final SportsTabEditViewModel X1(SportsHomeFragment sportsHomeFragment) {
        FragmentActivity fragmentActivityRequireActivity = sportsHomeFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return (SportsTabEditViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(SportsTabEditViewModel.class);
    }

    public static final SportViewModel Y1(SportsHomeFragment sportsHomeFragment) {
        FragmentActivity fragmentActivityRequireActivity = sportsHomeFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return (SportViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(SportViewModel.class);
    }

    public static final TabLayout Z1(SportsHomeFragment sportsHomeFragment) {
        return (TabLayout) sportsHomeFragment.g0(R$id.sports_tablayout);
    }

    private final COUIToolbar b1() {
        Object value = this.mToolbar.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (COUIToolbar) value;
    }

    public static final ViewPager2 m2(SportsHomeFragment sportsHomeFragment) {
        return (ViewPager2) sportsHomeFragment.g0(R$id.sports_viewpager);
    }

    public static final Unit n1(SportsHomeFragment sportsHomeFragment, Boolean bool) {
        f2b.o("SportsHomeFragment", "keepTabSwitch off");
        sportsHomeFragment.containsKeepTab = true;
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(sportsHomeFragment), fw8.a.c("SportsHome"), null, new SportsHomeFragment$initIfNeed$2$1(sportsHomeFragment, null), 2, null);
        return Unit.INSTANCE;
    }

    public static final boolean o1() {
        f2b.o("SportsHomeFragment", "initBaiduSDK ========  initBaiduSDK ");
        return false;
    }

    public static final CharSequence r1(Integer num) {
        return String.valueOf(num);
    }

    public static final void s1(SportsHomeFragment sportsHomeFragment, TabLayout.Tab tab, int i) {
        Integer sportName;
        Intrinsics.checkNotNullParameter(tab, "tab");
        List<Integer> tabList = sportsHomeFragment.tabList;
        Intrinsics.checkNotNullExpressionValue(tabList, "tabList");
        tab.setTag(CollectionsKt.getOrNull(tabList, i));
        List<Integer> tabList2 = sportsHomeFragment.tabList;
        Intrinsics.checkNotNullExpressionValue(tabList2, "tabList");
        SportsTabEnum sportsTabEnumC = d3l.c((Integer) CollectionsKt.getOrNull(tabList2, i));
        tab.setText((sportsTabEnumC == null || (sportName = sportsTabEnumC.getSportName()) == null) ? null : sportsHomeFragment.requireContext().getString(sportName.intValue()));
        tab.view.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.oplus.aiunit.vision.o0l
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return SportsHomeFragment.t1(view);
            }
        });
        tab.view.setTooltipText(null);
    }

    public static final boolean t1(View view) {
        return true;
    }

    public static final CharSequence u1(int i) {
        return String.valueOf(i);
    }

    private final void v1(View root) throws Resources.NotFoundException {
        View viewFindViewById = root.findViewById(R$id.appBarLayout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        COUICollapsableAppBarLayout cOUICollapsableAppBarLayout = (COUICollapsableAppBarLayout) viewFindViewById;
        View viewFindViewById2 = root.findViewById(R$id.collapsingToolbarLayout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        cOUICollapsableAppBarLayout.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: com.oplus.aiunit.vision.n0l
            @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
            public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
                SportsHomeFragment.z1(this.a, appBarLayout, i);
            }
        });
        cOUICollapsableAppBarLayout.enableAutoExpand(false);
        yh3 yh3Var = new yh3(cOUICollapsableAppBarLayout, (COUICollapsingToolbarLayout) viewFindViewById2, b1());
        yh3Var.c();
        String string = getString(R$string.lib_base_main_sport_tab);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        yh3Var.h(string, null);
        ViewGroup viewGroup = (ViewGroup) root;
        Intrinsics.checkNotNull(viewGroup);
        yh3Var.g(viewGroup);
        rfa.a().o(b1());
    }

    public static final void z1(SportsHomeFragment sportsHomeFragment, AppBarLayout appBarLayout, int i) {
        f2b.c("SportsHomeFragment", "appBarLayout OnOffsetChanged totalRange = " + appBarLayout.getTotalScrollRange() + " | verticalOffset=" + i);
        if (i == 0) {
            if (!sportsHomeFragment.hasAppBarExpended) {
                sportsHomeFragment.X0();
            }
            sportsHomeFragment.hasAppBarExpended = true;
        } else if (Math.abs(i) == appBarLayout.getTotalScrollRange()) {
            f2b.c("SportsHomeFragment", "appBarLayout OnOffsetChanged fully collapsed");
            sportsHomeFragment.hasAppBarExpended = false;
        }
    }

    public final void L1() {
        String stringExtra;
        Intent intent = requireActivity().getIntent();
        if (intent == null || intent.getIntExtra("launchType", -1) != 15 || (stringExtra = intent.getStringExtra(DBAssessmentRecord.EXTRA)) == null) {
            return;
        }
        f2b.o("SportsHomeFragment", "miniAppContinue");
        if (iln.b()) {
            R1(stringExtra);
        } else {
            iln.a(new c(stringExtra));
        }
        intent.removeExtra(DBAssessmentRecord.EXTRA);
    }

    public final void R1(String extra) {
        f2b.o("SportsHomeFragment", "processContinue");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), fw8.a.c("SportsHome"), null, new SportsHomeFragment$processContinue$1(extra, this, null), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S1(Integer tabKey) {
        int iIndexOf;
        f2b.o("SportsHomeFragment", "showSubTab tabKey=" + tabKey);
        if (tabKey != null) {
            iIndexOf = this.tabList.indexOf(tabKey);
        } else {
            Bundle arguments = getArguments();
            if (arguments != null) {
                int i = arguments.getInt("subTab", -1);
                f2b.o("SportsHomeFragment", "[getIntent] subTab = " + i);
                List<Integer> tabList = this.tabList;
                Intrinsics.checkNotNullExpressionValue(tabList, "tabList");
                if (!tabList.isEmpty()) {
                    arguments.putInt("subTab", -1);
                }
                switch (i) {
                    case 0:
                        iIndexOf = this.tabList.indexOf(1);
                        break;
                    case 1:
                        iIndexOf = this.tabList.indexOf(4);
                        break;
                    case 2:
                        iIndexOf = this.tabList.indexOf(3);
                        break;
                    case 3:
                        iIndexOf = this.tabList.indexOf(2);
                        break;
                    case 4:
                        iIndexOf = this.tabList.indexOf(5);
                        break;
                    case 5:
                        iIndexOf = this.tabList.indexOf(6);
                        break;
                    case 6:
                        iIndexOf = this.tabList.indexOf(7);
                        break;
                    case 7:
                        iIndexOf = this.tabList.indexOf(8);
                        break;
                    case 8:
                        iIndexOf = this.tabList.indexOf(9);
                        break;
                    case 9:
                        iIndexOf = this.tabList.indexOf(10);
                        break;
                    case 10:
                        iIndexOf = this.tabList.indexOf(11);
                        break;
                    case 11:
                        iIndexOf = this.tabList.indexOf(12);
                        break;
                    case 12:
                        iIndexOf = this.tabList.indexOf(13);
                        break;
                    default:
                        iIndexOf = -1;
                        break;
                }
            }
        }
        f2b.o("SportsHomeFragment", "showSubTab page=" + iIndexOf);
        if (iIndexOf != -1) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), fw8.a.c("SportsHome"), null, new SportsHomeFragment$showSubTab$1(this, iIndexOf, null), 2, null);
        }
    }

    public final void X0() {
        f2b.c("SportsHomeFragment", "fragmentsScrollTopTop() size = " + this.mFragmentCacheMap.size());
        for (Fragment fragment : this.mFragmentCacheMap.values()) {
            if (fragment instanceof SportsBaseFragment) {
                a1((SportsBaseFragment) fragment);
            }
        }
    }

    public final void Z0() {
        TabLayout.TabView tabView;
        TabLayout.TabView tabView2;
        int tabCount = i1().getTabCount();
        for (int i = 0; i < tabCount; i++) {
            TabLayout.Tab tabAt = i1().getTabAt(i);
            if (tabAt != null && (tabView2 = tabAt.view) != null) {
                tabView2.setClickable(true);
            }
            if (tabAt != null && (tabView = tabAt.view) != null) {
                tabView.setEnabled(true);
            }
        }
        f2b.c("SportsHomeFragment", "enableTabLayout() called with: enable = true");
    }

    public final void a1(SportsBaseFragment fragment) {
        if (!fragment.n0()) {
            f2b.c("SportsHomeFragment", "fragmentsScrollTopTop() content not fill fr = " + fragment);
            return;
        }
        View viewO0 = fragment.o0();
        f2b.c("SportsHomeFragment", "fragmentsScrollTopTop() | fr = " + fragment + " | v = " + viewO0);
        if (viewO0 instanceof ScrollView) {
            ((ScrollView) viewO0).scrollTo(0, 0);
        } else if (viewO0 instanceof RecyclerView) {
            ((RecyclerView) viewO0).scrollToPosition(0);
        } else if (viewO0 instanceof ScrollingView) {
            viewO0.scrollTo(0, 0);
        }
    }

    public final SportsHomeViewModel c1() {
        return (SportsHomeViewModel) this.mViewModel.getValue();
    }

    public final SportsTabEditViewModel e1() {
        return (SportsTabEditViewModel) this.sportTabViewModel.getValue();
    }

    public final SportViewModel f1() {
        return (SportViewModel) this.sportViewModel.getValue();
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getLayout() {
        return R$layout.sports_home_fragment;
    }

    public final void h2() {
        f2b.c("SportsHomeFragment", "updateCardData() " + c1());
        c1().G0();
        c1().I0();
        c1().H0();
        if (iln.d()) {
            return;
        }
        c1().S0();
    }

    public final TabLayout i1() {
        Object value = this.tabLayout.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TabLayout) value;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        f2b.c("SportsHomeFragment", "initData isInitialized:" + this.isInitialized);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), fw8.a.c("SportsHome"), null, new AnonymousClass1(null), 2, null);
        c1().B0();
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@NotNull View view) throws Resources.NotFoundException {
        Window window;
        View decorView;
        Intrinsics.checkNotNullParameter(view, "view");
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null && (decorView = window.getDecorView()) != null) {
            ViewTreeLifecycleOwner.set(decorView, this);
            ViewTreeViewModelStoreOwner.set(decorView, this);
            ViewTreeSavedStateRegistryOwner.set(decorView, this);
        }
        this.mLastTabKey = p1l.d();
        j1().registerOnPageChangeCallback(this.mViewPagerPageCallback);
        j1().setUserInputEnabled(true);
        j1().setOffscreenPageLimit(-1);
        v1(view);
        e1().F(true);
        e1().E().observe(this, new d(new Function1() { // from class: com.oplus.aiunit.vision.x0l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportsHomeFragment.A1(this.i, (List) obj);
            }
        }));
    }

    public final ViewPager2 j1() {
        Object value = this.viewPager2.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewPager2) value;
    }

    public final void k1() {
        f2b.c("SportsHomeFragment", "initIfNeed isInitialized:" + this.isInitialized);
        if (this.isInitialized) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), fw8.a.b("SportsHome"), null, new SportsHomeFragment$initIfNeed$1(this, null), 2, null);
            return;
        }
        c1().M().observe(this, new d(new Function1() { // from class: com.oplus.aiunit.vision.v0l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportsHomeFragment.n1(this.i, (Boolean) obj);
            }
        }));
        Looper.getMainLooper().getQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.oplus.aiunit.vision.w0l
            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                return SportsHomeFragment.o1();
            }
        });
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), fw8.a.b("SportsHome"), null, new SportsHomeFragment$initIfNeed$4(this, null), 2, null);
        this.isInitialized = true;
    }

    @Override // com.heytap.health.base.base.BaseReportFragment, com.heytap.health.base.base.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Object objNavigation = u1.c().a("/sports/vo2Max").navigation();
        Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.sport.services.StartVo2MaxService");
        ((StartVo2MaxService) objNavigation).s1(getActivity());
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        ViewPager2Helper viewPager2Helper = this.viewPager2Helper;
        if (viewPager2Helper != null) {
            viewPager2Helper.e(newConfig);
        }
    }

    @Override // com.heytap.health.base.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        RecordDataUpdateReceiver recordDataUpdateReceiver = this.mReceiver;
        if (recordDataUpdateReceiver != null) {
            recordDataUpdateReceiver.b(getActivity());
        }
        this.mFragmentCacheMap.clear();
        i1().removeOnTabSelectedListener((TabLayout.OnTabSelectedListener) this.mTabLayoutListener);
        TabLayoutMediator tabLayoutMediator = this.tabLayoutMediator;
        if (tabLayoutMediator != null) {
            tabLayoutMediator.detach();
        }
    }

    @Override // com.heytap.health.base.base.BaseReportFragment, androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        f2b.c("SportsHomeFragment", "onHiddenChanged hidden is " + hidden);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        f2b.c("SportsHomeFragment", "onPause");
    }

    @Override // com.heytap.health.base.base.BaseReportFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        f2b.c("SportsHomeFragment", "onResume()");
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
        fw8 fw8Var = fw8.a;
        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, fw8Var.b("SportsHome"), null, new C11471(null), 2, null);
        L1();
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), fw8Var.c("SportsHome"), null, new AnonymousClass2(null), 2, null);
        ((ImageView) g0(R$id.app_red_dot_main_tab)).setVisibility(c1().A0() ? 8 : 0);
    }

    @Override // com.heytap.health.base.base.BaseReportFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        f2b.c("SportsHomeFragment", "onStart");
    }

    @Override // com.heytap.health.base.base.BaseReportFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        f2b.c("SportsHomeFragment", "onStop");
    }

    @Override // com.heytap.health.base.base.BaseReportFragment, com.heytap.health.base.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        if (getActivity() != null) {
            f2b.o("SportsHomeFragment", "registerReceiver");
            RecordDataUpdateReceiver recordDataUpdateReceiver = new RecordDataUpdateReceiver(new Function0() { // from class: com.oplus.aiunit.vision.u0l
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SportsHomeFragment.N1(this.i);
                }
            });
            this.mReceiver = recordDataUpdateReceiver;
            Intrinsics.checkNotNull(recordDataUpdateReceiver);
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            recordDataUpdateReceiver.a(fragmentActivityRequireActivity);
            orf.a(requireActivity(), this.mUnitReceiver, new IntentFilter("ACTION_UNIT_CHANGE"), 4);
        }
        ViewPager2Helper viewPager2Helper = new ViewPager2Helper(j1());
        this.viewPager2Helper = viewPager2Helper;
        Intrinsics.checkNotNull(viewPager2Helper);
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
        viewPager2Helper.c(fragmentActivityRequireActivity2, this);
    }

    public final void q1(List<Integer> tabResult) {
        f2b.o("SportsHomeFragment", "initTabAndViewpager tabResult:" + CollectionsKt.joinToString$default(tabResult, null, null, null, 0, null, new Function1() { // from class: com.oplus.aiunit.vision.k0l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SportsHomeFragment.u1(((Integer) obj).intValue());
            }
        }, 31, null));
        if (Intrinsics.areEqual(tabResult, this.tabList)) {
            List<Integer> tabList = this.tabList;
            Intrinsics.checkNotNullExpressionValue(tabList, "tabList");
            f2b.o("SportsHomeFragment", "initTabAndViewpager tabList:" + CollectionsKt.joinToString$default(tabList, null, null, null, 0, null, new Function1() { // from class: com.oplus.aiunit.vision.l0l
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SportsHomeFragment.r1((Integer) obj);
                }
            }, 31, null));
            return;
        }
        j1().setAdapter(null);
        i1().removeOnTabSelectedListener((TabLayout.OnTabSelectedListener) this.mTabLayoutListener);
        TabLayoutMediator tabLayoutMediator = this.tabLayoutMediator;
        if (tabLayoutMediator != null) {
            tabLayoutMediator.detach();
        }
        this.tabList.clear();
        this.tabList.addAll(tabResult);
        j1().setAdapter(new SportsHomeFragment$initTabAndViewpager$3(this));
        TabLayoutMediator tabLayoutMediator2 = new TabLayoutMediator(i1(), j1(), new TabLayoutMediator.TabConfigurationStrategy() { // from class: com.oplus.aiunit.vision.m0l
            @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
            public final void onConfigureTab(TabLayout.Tab tab, int i) {
                SportsHomeFragment.s1(this.a, tab, i);
            }
        });
        this.tabLayoutMediator = tabLayoutMediator2;
        tabLayoutMediator2.attach();
        int iIndexOf = this.tabList.indexOf(Integer.valueOf(this.mLastTabKey));
        if (iIndexOf == -1) {
            iIndexOf = 0;
        }
        f2b.o("SportsHomeFragment", "initTabLayout lastIndex: " + iIndexOf);
        j1().endFakeDrag();
        j1().setCurrentItem(iIndexOf, false);
        i1().addOnTabSelectedListener((TabLayout.OnTabSelectedListener) this.mTabLayoutListener);
    }
}
