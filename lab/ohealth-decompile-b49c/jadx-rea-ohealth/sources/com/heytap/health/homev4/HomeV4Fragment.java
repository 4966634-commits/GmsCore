package com.heytap.health.homev4;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.common.C;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.heytap.health.base.R$string;
import com.heytap.health.base.base.BaseReportFragment;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.base.view.refreshlayout.PullRefreshLayout;
import com.heytap.health.base.view.refreshlayout.header.RefreshHeaderView;
import com.heytap.health.device_data_sync.IDataSyncService;
import com.heytap.health.health.cervicalspine.CervicalSpineHistoryService;
import com.heytap.health.home.avatar.AvatarLayout;
import com.heytap.health.home.impl.R$id;
import com.heytap.health.home.impl.R$layout;
import com.heytap.health.home.impl.R$menu;
import com.heytap.health.homev4.HomeV4Fragment;
import com.heytap.health.homev4.cards.timeline.TimelineCard;
import com.heytap.health.operations.router.MedalPublicService;
import com.heytap.health.sport.services.StartVo2MaxService;
import com.heytap.sporthealth.blib.behavior.PrimaryTitleBehavior;
import com.oplus.aiunit.vision.a58;
import com.oplus.aiunit.vision.af9;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.k48;
import com.oplus.aiunit.vision.kf9;
import com.oplus.aiunit.vision.m4f;
import com.oplus.aiunit.vision.n4f;
import com.oplus.aiunit.vision.og9;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pf9;
import com.oplus.aiunit.vision.q8a;
import com.oplus.aiunit.vision.qf9;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.wz8;
import com.oplus.aiunit.vision.xs9;
import com.platform.account.webview.constant.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 a2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001bB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u0019\u0010\u0012\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00110\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\nJ\u000f\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u0005J!\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001f\u0010\u0005J\u0017\u0010\"\u001a\u00020\b2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\b2\u0006\u0010$\u001a\u00020 H\u0014¢\u0006\u0004\b%\u0010#J\u000f\u0010&\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010\u0005J\u000f\u0010'\u001a\u00020\bH\u0016¢\u0006\u0004\b'\u0010\u0005J\u000f\u0010(\u001a\u00020\bH\u0016¢\u0006\u0004\b(\u0010\u0005J\u000f\u0010)\u001a\u00020\bH\u0016¢\u0006\u0004\b)\u0010\u0005J\u0017\u0010,\u001a\u00020\b2\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\bH\u0016¢\u0006\u0004\b.\u0010\u0005J\u000f\u0010/\u001a\u00020\bH\u0016¢\u0006\u0004\b/\u0010\u0005J\u000f\u00100\u001a\u00020\bH\u0016¢\u0006\u0004\b0\u0010\u0005J\u000f\u00101\u001a\u00020\bH\u0016¢\u0006\u0004\b1\u0010\u0005J\u0019\u00104\u001a\u00020\b2\b\u00103\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b4\u00105R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010I\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010M\u001a\u00020J8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bK\u0010LR\u001e\u0010Q\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00110N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010T\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010SR#\u0010[\u001a\n V*\u0004\u0018\u00010U0U8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u001b\u0010`\u001a\u00020\\8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b]\u0010X\u001a\u0004\b^\u0010_¨\u0006c"}, d2 = {"Lcom/heytap/health/homev4/HomeV4Fragment;", "Lcom/heytap/health/base/base/BaseReportFragment;", "Lcom/oplus/aiunit/vision/qf9;", "Lcom/oplus/aiunit/vision/xs9;", "<init>", "()V", "Landroid/view/View;", "root", "", "S0", "(Landroid/view/View;)V", "e1", "R0", "Q0", "I0", "H0", "", "Lcom/oplus/aiunit/vision/af9;", "G0", "()Ljava/util/List;", "Z0", "", "h0", "()I", "view", "initView", "initData", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "", "isVisibleToUser", "setUserVisibleHint", "(Z)V", "visible", "j0", Constants.JS_ACTION_ON_RESUME, "onPause", "onStop", "onDestroy", "Lcom/oplus/aiunit/vision/pf9;", "presenter", "c1", "(Lcom/oplus/aiunit/vision/pf9;)V", "Q6", "onLogout", "Z5", "M5", "", NotificationCompat.CATEGORY_MESSAGE, "G1", "(Ljava/lang/String;)V", "Lcom/oplus/aiunit/vision/kf9;", "r", "Lcom/oplus/aiunit/vision/kf9;", "homeCardHelper", "Landroidx/recyclerview/widget/RecyclerView;", CmcdData.STREAMING_FORMAT_SS, "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/heytap/health/homev4/HomeCardAdapter;", "t", "Lcom/heytap/health/homev4/HomeCardAdapter;", "adapter", "Lcom/heytap/health/base/view/refreshlayout/PullRefreshLayout;", "u", "Lcom/heytap/health/base/view/refreshlayout/PullRefreshLayout;", "mRefreshLayout", "Lcom/heytap/health/home/avatar/AvatarLayout;", "v", "Lcom/heytap/health/home/avatar/AvatarLayout;", "mAvatarLayout", "Lcom/heytap/sporthealth/blib/behavior/PrimaryTitleBehavior;", "w", "Lcom/heytap/sporthealth/blib/behavior/PrimaryTitleBehavior;", "mBehavior", "", "x", "Ljava/util/List;", "cardList", "y", "Lcom/oplus/aiunit/vision/pf9;", "mPresenter", "Lcom/heytap/health/device_data_sync/IDataSyncService;", "kotlin.jvm.PlatformType", "z", "Lkotlin/Lazy;", "M0", "()Lcom/heytap/health/device_data_sync/IDataSyncService;", "mDataSyncService", "Lcom/heytap/health/health/cervicalspine/CervicalSpineHistoryService;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "L0", "()Lcom/heytap/health/health/cervicalspine/CervicalSpineHistoryService;", "mCervicalSpineHistoryService", "B", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HomeV4Fragment extends BaseReportFragment implements qf9, xs9 {
    public static final int C = 8;

    /* renamed from: r, reason: from kotlin metadata */
    public kf9 homeCardHelper;

    /* renamed from: s, reason: from kotlin metadata */
    public RecyclerView recyclerView;

    /* renamed from: t, reason: from kotlin metadata */
    public HomeCardAdapter adapter;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public PullRefreshLayout mRefreshLayout;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public AvatarLayout mAvatarLayout;

    /* renamed from: w, reason: from kotlin metadata */
    public PrimaryTitleBehavior mBehavior;

    /* renamed from: y, reason: from kotlin metadata */
    public pf9 mPresenter;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final List<af9<?>> cardList = new ArrayList();

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final Lazy mDataSyncService = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.zg9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HomeV4Fragment.U0();
        }
    });

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final Lazy mCervicalSpineHistoryService = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ah9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HomeV4Fragment.T0();
        }
    });

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/heytap/health/homev4/HomeV4Fragment$b", "Lcom/oplus/aiunit/vision/m4f;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements m4f {
        public final /* synthetic */ PullRefreshLayout b;

        public b(PullRefreshLayout pullRefreshLayout) {
            this.b = pullRefreshLayout;
        }

        public static final void c(HomeV4Fragment homeV4Fragment) {
            PullRefreshLayout pullRefreshLayout = homeV4Fragment.mRefreshLayout;
            if (pullRefreshLayout != null) {
                pullRefreshLayout.k();
            }
        }

        @Override // com.oplus.aiunit.vision.m4f
        public void a() {
            PullRefreshLayout pullRefreshLayout = HomeV4Fragment.this.mRefreshLayout;
            if (pullRefreshLayout != null) {
                final HomeV4Fragment homeV4Fragment = HomeV4Fragment.this;
                pullRefreshLayout.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.gh9
                    @Override // java.lang.Runnable
                    public final void run() {
                        HomeV4Fragment.b.c(homeV4Fragment);
                    }
                }, 1200L);
            }
            f2b.o("HomeV4Fragment", "Sync all when home tab pull to refresh");
            Iterator it = HomeV4Fragment.this.cardList.iterator();
            while (it.hasNext()) {
                ((af9) it.next()).onRefresh();
            }
            HomeV4Fragment.this.M0().e3(1);
            Object objNavigation = u1.c().a("/sports/vo2Max").navigation();
            Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.sport.services.StartVo2MaxService");
            ((StartVo2MaxService) objNavigation).s1(HomeV4Fragment.this.getActivity());
            pf9 pf9Var = HomeV4Fragment.this.mPresenter;
            if (pf9Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
                pf9Var = null;
            }
            pf9Var.i0();
            HomeV4Fragment.this.H0();
            Intent intent = new Intent("SPORT_STEP_DATA_DETAILS_REFRESH");
            intent.setPackage(this.b.getContext().getPackageName());
            Context context = HomeV4Fragment.this.i;
            Intrinsics.checkNotNull(context);
            context.sendBroadcast(intent);
        }
    }

    public static final void P0() {
        hnh.m("steps_calories_threshold").z("invalid_step_prompt_manual_close_key", 0);
    }

    public static final CervicalSpineHistoryService T0() {
        Object objNavigation = u1.c().a("/cervicalspine/CervicalSpineService").navigation();
        Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.health.cervicalspine.CervicalSpineHistoryService");
        return (CervicalSpineHistoryService) objNavigation;
    }

    public static final IDataSyncService U0() {
        return (IDataSyncService) u1.c().g(IDataSyncService.class);
    }

    public static final void V0(HomeV4Fragment homeV4Fragment) {
        AvatarLayout avatarLayout;
        FragmentActivity activity = homeV4Fragment.getActivity();
        if (activity == null || activity.isFinishing() || activity.isDestroyed() || (avatarLayout = homeV4Fragment.mAvatarLayout) == null) {
            return;
        }
        avatarLayout.c();
    }

    public static final void W0(HomeV4Fragment homeV4Fragment) {
        AvatarLayout avatarLayout;
        FragmentActivity activity = homeV4Fragment.getActivity();
        if (activity == null || activity.isFinishing() || activity.isDestroyed() || (avatarLayout = homeV4Fragment.mAvatarLayout) == null) {
            return;
        }
        avatarLayout.c();
    }

    public static final void X0(HomeV4Fragment homeV4Fragment) {
        AvatarLayout avatarLayout;
        FragmentActivity activity = homeV4Fragment.getActivity();
        if (activity == null || activity.isFinishing() || activity.isDestroyed() || (avatarLayout = homeV4Fragment.mAvatarLayout) == null) {
            return;
        }
        avatarLayout.c();
    }

    public static final void a1(HomeV4Fragment homeV4Fragment) {
        homeV4Fragment.I0();
        homeV4Fragment.H0();
    }

    public static final void b1() {
        ((MedalPublicService) u1.c().g(MedalPublicService.class)).p2(false);
    }

    public static final void f1(HomeV4Fragment homeV4Fragment) {
        PrimaryTitleBehavior primaryTitleBehavior = homeV4Fragment.mBehavior;
        if (primaryTitleBehavior == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBehavior");
            primaryTitleBehavior = null;
        }
        primaryTitleBehavior.W();
    }

    public final List<af9<?>> G0() {
        HomeCardAdapter homeCardAdapter = this.adapter;
        HomeCardAdapter homeCardAdapter2 = null;
        if (homeCardAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            homeCardAdapter = null;
        }
        q8a q8aVar = new q8a(4, homeCardAdapter);
        HomeCardAdapter homeCardAdapter3 = this.adapter;
        if (homeCardAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            homeCardAdapter3 = null;
        }
        TimelineCard timelineCard = new TimelineCard(5, this, homeCardAdapter3);
        HomeCardAdapter homeCardAdapter4 = this.adapter;
        if (homeCardAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            homeCardAdapter2 = homeCardAdapter4;
        }
        return CollectionsKt.listOf((Object[]) new af9[]{q8aVar, timelineCard, new wz8(6, this, homeCardAdapter2)});
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void G1(@Nullable String msg) {
    }

    public final void H0() {
        f2b.o("HomeV4Fragment", "fetchCervicalSpineHistoryData when home tab visible");
        if (L0() != null) {
            L0().s3();
        }
    }

    public final void I0() {
        f2b.o("HomeV4Fragment", "Sync data by types when home tab visible");
        M0().h3(1);
    }

    public final CervicalSpineHistoryService L0() {
        return (CervicalSpineHistoryService) this.mCervicalSpineHistoryService.getValue();
    }

    public final IDataSyncService M0() {
        return (IDataSyncService) this.mDataSyncService.getValue();
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void M5() {
    }

    public final void Q0() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 1, false);
        RecyclerView recyclerView = this.recyclerView;
        HomeCardAdapter homeCardAdapter = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.heytap.health.homev4.HomeV4Fragment$initRecyclerView$1
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                Object tag = view.getTag(R$id.home_v4_tag_bottom_decoration);
                if (Intrinsics.areEqual(tag instanceof Boolean ? (Boolean) tag : null, Boolean.FALSE)) {
                    outRect.bottom = 0;
                } else {
                    outRect.bottom = oth.a(view.getContext(), 16.0f);
                }
            }
        });
        this.adapter = new HomeCardAdapter(this);
        RecyclerView recyclerView3 = this.recyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        HomeCardAdapter homeCardAdapter2 = this.adapter;
        if (homeCardAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            homeCardAdapter2 = null;
        }
        recyclerView3.setAdapter(homeCardAdapter2);
        RecyclerView recyclerView4 = this.recyclerView;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView4 = null;
        }
        HomeCardAdapter homeCardAdapter3 = this.adapter;
        if (homeCardAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            homeCardAdapter = homeCardAdapter3;
        }
        this.homeCardHelper = new kf9(recyclerView4, homeCardAdapter);
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void Q6() {
        f2b.c("HomeV4Fragment", "onLoginSuccess() called");
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.eh9
            @Override // java.lang.Runnable
            public final void run() {
                HomeV4Fragment.V0(this.i);
            }
        }, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
    }

    public final void R0() {
        PullRefreshLayout pullRefreshLayout = (PullRefreshLayout) g0(R$id.home_srl);
        pullRefreshLayout.j(new n4f(), pullRefreshLayout.getChildAt(0));
        pullRefreshLayout.setEventForwardingHelper(new a58());
        pullRefreshLayout.i(new RefreshHeaderView(pullRefreshLayout.getContext()), (ViewGroup) getView());
        pullRefreshLayout.setBounceCallBack(new b(pullRefreshLayout));
        this.mRefreshLayout = pullRefreshLayout;
    }

    public final void S0(View root) {
        RecyclerView recyclerView;
        COUIToolbar cOUIToolbar = (COUIToolbar) g0(R$id.home_toolbar);
        cOUIToolbar.setTitleMarginStart(0);
        cOUIToolbar.setIsTitleCenterStyle(false);
        cOUIToolbar.inflateMenu(R$menu.home_app_menu);
        int i = R$string.lib_base_main_health_tab;
        cOUIToolbar.setTitle(getString(i));
        Menu menu = cOUIToolbar.getMenu();
        if (menu != null) {
            MenuItem menuItemFindItem = menu.findItem(R$id.menu_icon);
            menuItemFindItem.setActionView(R$layout.home_toolbar_menu);
            View actionView = menuItemFindItem.getActionView();
            this.mAvatarLayout = actionView != null ? (AvatarLayout) actionView.findViewById(com.heytap.health.ui.R$id.prompt_iv) : null;
        }
        AppBarLayout appBarLayout = (AppBarLayout) g0(R$id.appBarLayout);
        appBarLayout.setPaddingRelative(appBarLayout.getPaddingStart(), appBarLayout.getPaddingTop() + oth.g(), appBarLayout.getPaddingEnd(), appBarLayout.getPaddingBottom());
        TextView textView = (TextView) g0(R$id.home_toolbar_title);
        View viewG0 = g0(R$id.divider_line);
        ViewGroup.LayoutParams layoutParams = appBarLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
        Intrinsics.checkNotNull(behavior, "null cannot be cast to non-null type com.heytap.sporthealth.blib.behavior.PrimaryTitleBehavior");
        this.mBehavior = (PrimaryTitleBehavior) behavior;
        textView.setText(i);
        LinearLayout linearLayout = (LinearLayout) root.findViewById(R$id.content);
        PrimaryTitleBehavior primaryTitleBehavior = this.mBehavior;
        if (primaryTitleBehavior == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBehavior");
            primaryTitleBehavior = null;
        }
        Intrinsics.checkNotNull(appBarLayout);
        Intrinsics.checkNotNull(linearLayout);
        Intrinsics.checkNotNull(viewG0);
        Intrinsics.checkNotNull(cOUIToolbar);
        Intrinsics.checkNotNull(textView);
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        } else {
            recyclerView = recyclerView2;
        }
        primaryTitleBehavior.M(appBarLayout, linearLayout, viewG0, cOUIToolbar, textView, null, recyclerView);
        e1();
    }

    public final void Z0() {
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.bh9
            @Override // java.lang.Runnable
            public final void run() {
                HomeV4Fragment.a1(this.i);
            }
        });
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.ch9
            @Override // java.lang.Runnable
            public final void run() {
                HomeV4Fragment.b1();
            }
        }, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void Z5() {
        f2b.c("HomeV4Fragment", "onUCNameRefreshed() called");
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.fh9
            @Override // java.lang.Runnable
            public final void run() {
                HomeV4Fragment.X0(this.i);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.pf1
    /* renamed from: c1, reason: merged with bridge method [inline-methods] */
    public void setPresenter(@NotNull pf9 presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        this.mPresenter = presenter;
    }

    public final void e1() {
        PrimaryTitleBehavior primaryTitleBehavior = this.mBehavior;
        RecyclerView recyclerView = null;
        if (primaryTitleBehavior == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBehavior");
            primaryTitleBehavior = null;
        }
        primaryTitleBehavior.P(false);
        PrimaryTitleBehavior primaryTitleBehavior2 = this.mBehavior;
        if (primaryTitleBehavior2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBehavior");
            primaryTitleBehavior2 = null;
        }
        primaryTitleBehavior2.V();
        PrimaryTitleBehavior primaryTitleBehavior3 = this.mBehavior;
        if (primaryTitleBehavior3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBehavior");
            primaryTitleBehavior3 = null;
        }
        int mTargetViewInitY = primaryTitleBehavior3.getMTargetViewInitY();
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        RecyclerView recyclerView3 = this.recyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        int paddingStart = recyclerView3.getPaddingStart();
        RecyclerView recyclerView4 = this.recyclerView;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView4 = null;
        }
        int paddingEnd = recyclerView4.getPaddingEnd();
        RecyclerView recyclerView5 = this.recyclerView;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView5 = null;
        }
        recyclerView2.setPaddingRelative(paddingStart, mTargetViewInitY, paddingEnd, recyclerView5.getPaddingBottom());
        RecyclerView recyclerView6 = this.recyclerView;
        if (recyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView6 = null;
        }
        recyclerView6.scrollTo(0, 0);
        RecyclerView recyclerView7 = this.recyclerView;
        if (recyclerView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        } else {
            recyclerView = recyclerView7;
        }
        recyclerView.post(new Runnable() { // from class: com.oplus.aiunit.vision.dh9
            @Override // java.lang.Runnable
            public final void run() {
                HomeV4Fragment.f1(this.i);
            }
        });
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.homev4_fragment;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.cardList.addAll(G0());
        HomeCardAdapter homeCardAdapter = this.adapter;
        pf9 pf9Var = null;
        if (homeCardAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            homeCardAdapter = null;
        }
        homeCardAdapter.N(this.cardList);
        pf9 pf9Var2 = this.mPresenter;
        if (pf9Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
        } else {
            pf9Var = pf9Var2;
        }
        pf9Var.start();
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.yg9
            @Override // java.lang.Runnable
            public final void run() {
                HomeV4Fragment.P0();
            }
        });
        f2b.c("HomeV4Fragment", "initData: cost time is " + (System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        I0();
        View viewFindViewById = view.findViewById(R$id.recyclerView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.recyclerView = (RecyclerView) viewFindViewById;
        S0(view);
        R0();
        Q0();
        Context context = this.i;
        Intrinsics.checkNotNull(context);
        this.mPresenter = new og9(context, this);
        bm.a().w(this);
    }

    @Override // com.heytap.health.base.base.BaseReportFragment, com.heytap.health.base.base.BaseFragment
    public void j0(boolean visible) {
        super.j0(visible);
        f2b.c("HomeV4Fragment", "onVisibleChange() called with: visible = " + visible);
        Iterator<af9<?>> it = this.cardList.iterator();
        while (it.hasNext()) {
            it.next().k(!visible);
        }
        if (visible) {
            Z0();
            f2b.o("HomeV4Fragment", "setUserVisibleHint show now!");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        f2b.c("HomeV4Fragment", "onDestroy");
        PullRefreshLayout pullRefreshLayout = this.mRefreshLayout;
        if (pullRefreshLayout != null) {
            pullRefreshLayout.h();
        }
        Iterator<af9<?>> it = this.cardList.iterator();
        while (it.hasNext()) {
            it.next().onDestroy();
        }
        bm.a().t(this);
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void onLogout() {
        f2b.c("HomeV4Fragment", "onLogout() called");
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.xg9
            @Override // java.lang.Runnable
            public final void run() {
                HomeV4Fragment.W0(this.i);
            }
        }, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        f2b.c("HomeV4Fragment", "onPause");
        Iterator<af9<?>> it = this.cardList.iterator();
        while (it.hasNext()) {
            it.next().onPause();
        }
    }

    @Override // com.heytap.health.base.base.BaseReportFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        f2b.c("HomeV4Fragment", Constants.JS_ACTION_ON_RESUME);
        Iterator<af9<?>> it = this.cardList.iterator();
        while (it.hasNext()) {
            it.next().onResume();
        }
        I0();
    }

    @Override // com.heytap.health.base.base.BaseReportFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        f2b.c("HomeV4Fragment", "onStart");
        Iterator<af9<?>> it = this.cardList.iterator();
        while (it.hasNext()) {
            it.next().onStart();
        }
        if ((k48.k().n() || !isHidden()) && getUserVisibleHint()) {
            f2b.o("HomeV4Fragment", "onStart isGoBackFore");
            Z0();
        }
    }

    @Override // com.heytap.health.base.base.BaseReportFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        f2b.c("HomeV4Fragment", "onStop");
        Iterator<af9<?>> it = this.cardList.iterator();
        while (it.hasNext()) {
            it.next().onStop();
        }
    }

    @Override // com.heytap.health.base.base.BaseReportFragment, com.heytap.health.base.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        f2b.c("HomeV4Fragment", "onViewCreated");
        Iterator<af9<?>> it = this.cardList.iterator();
        while (it.hasNext()) {
            it.next().onCreate();
        }
    }

    @Override // com.heytap.health.base.base.BaseReportFragment, androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
    }
}
