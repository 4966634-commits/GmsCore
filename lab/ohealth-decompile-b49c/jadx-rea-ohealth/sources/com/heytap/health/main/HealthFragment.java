package com.heytap.health.main;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.media3.exoplayer.ExoPlayer;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.step.StepService;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.base.view.refreshlayout.PullRefreshLayout;
import com.heytap.health.base.view.refreshlayout.header.RefreshHeaderView;
import com.heytap.health.device_data_sync.IDataSyncService;
import com.heytap.health.device_data_sync.IWsportService;
import com.heytap.health.health.impl.R$id;
import com.heytap.health.health.impl.R$string;
import com.heytap.health.home.PrivacyStateSyncService;
import com.heytap.health.home.avatar.AvatarLayout;
import com.heytap.health.home.impl.R$layout;
import com.heytap.health.home.impl.R$menu;
import com.heytap.health.homecard.HomeCardEditActivity;
import com.heytap.health.main.HealthFragment;
import com.heytap.health.main.viewmodel.HealthViewModel;
import com.heytap.sporthealth.blib.behavior.PrimaryTitleBehavior;
import com.oplus.aiunit.vision.a58;
import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.e3h;
import com.oplus.aiunit.vision.er5;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.i1f;
import com.oplus.aiunit.vision.k48;
import com.oplus.aiunit.vision.m4f;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.n4f;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.orf;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.v9k;
import com.oplus.aiunit.vision.xs9;
import com.oplus.aiunit.vision.ys8;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

@Route(path = "/health/HealthFragment")
/* loaded from: classes10.dex */
public class HealthFragment extends BaseFragment implements xs9 {
    public static final String Y = "HealthFragment";
    public CoordinatorLayout.LayoutParams A;
    public PrimaryTitleBehavior B;
    public COUIToolbar C;
    public TextView D;
    public View E;
    public LinearLayout F;
    public NestedScrollView G;
    public TextView H;
    public LinearLayout I;
    public AvatarLayout L;
    public ActivityResultLauncher<Integer> M;
    public io.reactivex.rxjava3.disposables.a X;
    public LinearLayout n;
    public PullRefreshLayout o;
    public IDataSyncService p;
    public ys8 q;
    public HealthViewModel r;
    public j s;
    public i t;
    public RefreshHeaderView u;
    public String v;
    public String x;
    public e3h y;
    public AppBarLayout z;
    public boolean w = false;
    public final BroadcastReceiver Q = new e();
    public BroadcastReceiver R = new f();
    public final BroadcastReceiver W = new g();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HealthFragment.this.B.W();
        }
    }

    public class b extends ActivityResultContract<Integer, Object> {
        public b() {
        }

        @Override // androidx.activity.result.contract.ActivityResultContract
        @NonNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Intent createIntent(@NonNull Context context, Integer num) {
            return new Intent(HealthFragment.this.getActivity(), (Class<?>) HomeCardEditActivity.class);
        }

        @Override // androidx.activity.result.contract.ActivityResultContract
        public Object parseResult(int i, @Nullable Intent intent) {
            if (i == -1) {
                f2b.o(HealthFragment.Y, "Card editing receives callback");
                ys8 ys8Var = HealthFragment.this.q;
                HealthFragment healthFragment = HealthFragment.this;
                ys8Var.b(healthFragment, healthFragment.n);
            }
            return Boolean.FALSE;
        }
    }

    public class c extends a58 {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.a58
        public boolean a(float f, float f2, float f3, float f4) {
            return super.a(f, f2, f3, f4);
        }
    }

    public class d implements m4f {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.m4f
        public void a() {
            f2b.o(HealthFragment.Y, "try connect device and sync data from device");
            if (HealthFragment.this.w) {
                er5.a.i("HealthFragment refresh");
            }
            HealthFragment.this.q1();
            HealthFragment.this.q.i(0);
            ((StepService) u1.c().a("/sports/step").navigation()).O3();
            ((PrivacyStateSyncService) u1.c().a("/home/privacyStateSync").navigation()).y3();
            HealthFragment.this.o.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.rw8
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.c();
                }
            }, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        }

        public final /* synthetic */ void c() {
            if (HealthFragment.this.v == null || !HealthFragment.this.v.equalsIgnoreCase("WS_SYNC_SUCCEED")) {
                f2b.o(HealthFragment.Y, "sync watch data fail, device disconnect or bluetooth disconnect or have no more data 2");
                HealthFragment.this.x = v9k.a().getString(R$string.health_sync_data_no_more_data);
            } else {
                f2b.o(HealthFragment.Y, "sync watch data success");
                HealthFragment.this.x = v9k.a().getString(R$string.health_sync_data_success);
            }
            HealthFragment.this.u.setRefreshCompleteString(HealthFragment.this.x);
            HealthFragment.this.o.k();
        }
    }

    public class e extends BroadcastReceiver {
        public e() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (Objects.equals(intent.getAction(), "android.intent.action.DATE_CHANGED")) {
                HealthFragment.this.q.i(0);
            }
        }
    }

    public class f extends BroadcastReceiver {
        public f() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            action.getClass();
            if (action.equals("com.heytap.health.action_data_refresh")) {
                int intExtra = intent.getIntExtra("refresh_type", 3);
                f2b.o(HealthFragment.Y, "broadcast receiver type:" + intExtra);
                if (intExtra == 0) {
                    HealthFragment.this.q.i(0);
                    return;
                }
                if (intExtra == 3) {
                    HealthFragment.this.q.i(5);
                    return;
                }
                if (intExtra == 9) {
                    HealthFragment.this.q.i(4);
                    return;
                }
                if (intExtra == 1) {
                    HealthFragment.this.j1();
                    return;
                }
                if (intExtra == 10) {
                    HealthFragment.this.q.i(6);
                    return;
                }
                if (intExtra == 15) {
                    HealthFragment.this.q.i(15);
                    return;
                }
                if (intExtra == 11) {
                    HealthFragment.this.q.i(9);
                    return;
                }
                if (intExtra == 17) {
                    HealthFragment.this.q.i(17);
                    return;
                }
                if (intExtra == 19) {
                    HealthFragment.this.q.i(20);
                    return;
                }
                if (intExtra == 16) {
                    HealthFragment.this.q.i(16);
                    return;
                }
                if (intExtra == 23) {
                    HealthFragment.this.q.i(21);
                } else if (intExtra == 20) {
                    HealthFragment.this.q.i(22);
                } else if (intExtra == 27) {
                    HealthFragment.this.q.i(23);
                }
            }
        }
    }

    public class g extends BroadcastReceiver {
        public g() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            f2b.o(HealthFragment.Y, "unit broadcast receiver");
            HealthFragment.this.q.i(2, 3, 1);
        }
    }

    public class h implements bed<Long> {
        public h() {
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(Long l) {
            f2b.c(HealthFragment.Y, "onNext");
            HealthFragment.this.q.i(2, 3, 1);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            f2b.c(HealthFragment.Y, "onComplete");
            HealthFragment.this.T0();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            f2b.g(HealthFragment.Y, "onError");
            HealthFragment.this.T0();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            f2b.c(HealthFragment.Y, "onSubscribe");
            HealthFragment.this.X = aVar;
        }
    }

    public class i implements Observer<Pair<Boolean, Boolean>> {
        public final /* synthetic */ void b(Integer num) {
            if (HealthFragment.this.u.b()) {
                f2b.o(HealthFragment.Y, "page are refreshing, cancel fitness data update");
            } else {
                f2b.o(HealthFragment.Y, "observe fitness data update");
                HealthFragment.this.q.i(2, 3);
            }
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onChanged(Pair<Boolean, Boolean> pair) {
            f2b.o(HealthFragment.Y, "device bind state is : " + pair.first + " supportBloodOxygen=" + pair.second);
            HealthFragment.this.w = ((Boolean) pair.first).booleanValue();
            HealthFragment.this.U0(((Boolean) pair.first).booleanValue());
            HealthFragment.this.k1();
            HealthFragment.this.n1();
            if (((Boolean) pair.first).booleanValue()) {
                er5.a.i("HealthFragment onChanged");
                if (i1f.c()) {
                    return;
                }
                ((IWsportService) u1.c().g(IWsportService.class)).l1().observe((LifecycleOwner) HealthFragment.this.i, new Observer() { // from class: com.oplus.aiunit.vision.sw8
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        this.i.b((Integer) obj);
                    }
                });
            }
        }

        public i() {
        }
    }

    public class j implements Observer<String> {
        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(String str) {
            f2b.o(HealthFragment.Y, "sync watch data observe --> " + str);
            HealthFragment.this.v = str;
        }

        public j() {
        }
    }

    private void Z0() {
        COUIToolbar cOUIToolbar = (COUIToolbar) g0(R$id.home_toolbar);
        this.C = cOUIToolbar;
        cOUIToolbar.setTitleMarginStart(0);
        this.C.setIsTitleCenterStyle(false);
        this.C.inflateMenu(R$menu.home_app_menu);
        Menu menu = this.C.getMenu();
        if (menu != null) {
            MenuItem menuItemFindItem = menu.findItem(com.heytap.health.home.impl.R$id.menu_icon);
            View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.home_toolbar_menu, (ViewGroup) null);
            this.L = (AvatarLayout) viewInflate.findViewById(com.heytap.health.ui.R$id.prompt_iv);
            menuItemFindItem.setActionView(viewInflate);
        }
        AppBarLayout appBarLayout = (AppBarLayout) g0(R$id.appBarLayout);
        this.z = appBarLayout;
        appBarLayout.setPaddingRelative(appBarLayout.getPaddingStart(), this.z.getPaddingTop() + oth.g(), this.z.getPaddingEnd(), this.z.getPaddingBottom());
        this.D = (TextView) g0(R$id.home_toolbar_title);
        this.E = g0(R$id.divider_line);
        CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) this.z.getLayoutParams();
        this.A = layoutParams;
        this.B = (PrimaryTitleBehavior) layoutParams.getBehavior();
        this.z.post(new Runnable() { // from class: com.oplus.aiunit.vision.lw8
            @Override // java.lang.Runnable
            public final void run() {
                this.i.a1();
            }
        });
        this.H.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.mw8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.b1(view);
            }
        });
        this.I.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.nw8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.c1(view);
            }
        });
    }

    public static /* synthetic */ void p0(Object obj) {
    }

    private void r1() {
        this.B.P(false);
        this.B.V();
        int iC = this.B.getMTargetViewInitY();
        NestedScrollView nestedScrollView = this.G;
        nestedScrollView.setPaddingRelative(nestedScrollView.getPaddingStart(), iC, this.G.getPaddingEnd(), this.G.getPaddingBottom());
        this.G.scrollTo(0, 0);
        this.G.post(new a());
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void G1(String str) {
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void M5() {
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void Q6() {
        f2b.c(Y, "onLoginSuccess() called");
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.ow8
            @Override // java.lang.Runnable
            public final void run() {
                this.i.e1();
            }
        }, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
    }

    public void T0() {
        io.reactivex.rxjava3.disposables.a aVar = this.X;
        if (aVar == null || aVar.isDisposed()) {
            return;
        }
        this.X.dispose();
    }

    public final void U0(boolean z) {
        if (hnh.l().h("open_phone_step_counter", true) == (!z)) {
            return;
        }
        long jR = h55.r(System.currentTimeMillis());
        long jR2 = hnh.l().r("open_phone_step_counter_date", jR);
        String str = Y;
        f2b.o(str, "changeStepCounterState recordTime = " + jR + " ; lastRecordTime = " + jR2);
        if (z) {
            hnh.l().D("open_phone_step_counter", false);
            ((StepService) u1.c().a("/sports/step").navigation()).O3();
            return;
        }
        if (!hnh.l().h("open_phone_step_counter", true)) {
            hnh.l().A("open_phone_step_counter_date", jR);
        }
        if (jR2 >= jR) {
            f2b.g(str, "changeStepCounterState today have bind band");
        } else {
            hnh.l().D("open_phone_step_counter", true);
            ((StepService) u1.c().a("/sports/step").navigation()).O3();
        }
    }

    public final void V0() {
        this.p.h3(1);
    }

    public final void W0() {
        this.o.j(new n4f(), this.o.getChildAt(0));
        if (this.u == null) {
            this.u = new RefreshHeaderView(this.i);
        }
        this.u.setRefreshingString(this.i.getResources().getString(R$string.health_sync_data_refresh_hint));
        this.o.i(this.u, (ViewGroup) this.j);
        this.o.setEventForwardingHelper(new c());
        this.o.setBounceCallBack(new d());
    }

    public final void X0() {
        if (this.i != null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.heytap.health.action_data_refresh");
            orf.a(this.i, this.R, intentFilter, 4);
            orf.a(this.i, this.W, new IntentFilter("ACTION_UNIT_CHANGE"), 4);
            IntentFilter intentFilter2 = new IntentFilter();
            intentFilter2.addAction("android.intent.action.DATE_CHANGED");
            orf.a(this.i, this.Q, intentFilter2, 4);
        }
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void Z5() {
        f2b.c(Y, "onUCNameRefreshed() called");
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.qw8
            @Override // java.lang.Runnable
            public final void run() {
                this.i.i1();
            }
        });
    }

    public final /* synthetic */ void a1() {
        this.B.M(this.z, this.F, this.E, this.C, this.D, null, this.G);
        r1();
        COUIToolbar cOUIToolbar = this.C;
        int i2 = com.heytap.health.base.R$string.lib_base_main_health_tab;
        cOUIToolbar.setTitle(i2);
        this.D.setText(i2);
    }

    public final /* synthetic */ void b1(View view) {
        this.M.launch(1);
    }

    public final /* synthetic */ void c1(View view) {
        this.M.launch(1);
    }

    public final /* synthetic */ void e1() {
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        this.q.b(this, this.n);
        AvatarLayout avatarLayout = this.L;
        if (avatarLayout != null) {
            avatarLayout.c();
        }
    }

    public final /* synthetic */ void f1() {
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        this.q.b(this, this.n);
        AvatarLayout avatarLayout = this.L;
        if (avatarLayout != null) {
            avatarLayout.c();
        }
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return com.heytap.health.health.impl.R$layout.health_fragment;
    }

    public final /* synthetic */ void i1() {
        AvatarLayout avatarLayout;
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isFinishing() || activity.isDestroyed() || (avatarLayout = this.L) == null) {
            return;
        }
        avatarLayout.c();
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        ys8 ys8Var = new ys8();
        this.q = ys8Var;
        ys8Var.b(this, this.n);
        HealthViewModel healthViewModel = (HealthViewModel) ViewModelProviders.of(this).get(HealthViewModel.class);
        this.r = healthViewModel;
        healthViewModel.o().observe((LifecycleOwner) this.i, this.t);
        e3h e3hVar = new e3h(getContext(), this);
        this.y = e3hVar;
        e3hVar.o();
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(View view) {
        this.F = (LinearLayout) g0(R$id.content);
        this.s = new j();
        this.t = new i();
        this.p = (IDataSyncService) u1.c().g(IDataSyncService.class);
        this.n = (LinearLayout) g0(R$id.health_card_root_layout);
        this.o = (PullRefreshLayout) g0(R$id.health_srl);
        this.G = (NestedScrollView) g0(R$id.sv_card_root);
        this.H = (TextView) g0(R$id.lin_all_data);
        this.I = (LinearLayout) g0(R$id.lin_no_card);
        Z0();
        W0();
        o1();
        X0();
        bm.a().w(this);
    }

    @SuppressLint({"AutoDispose"})
    public final void j1() {
        T0();
        f2b.c(Y, "refreshSportCardView");
        ocd.N0(500L, TimeUnit.MILLISECONDS).D0(mqh.d()).h0(oc0.b()).subscribe(new h());
    }

    public final void k1() {
        f2b.c(Y, "reportBi isDeviceBind=" + this.w);
        dxg.h("69100", this.w ? "0" : "1");
    }

    public final void n1() {
        f2b.c(Y, "requestOperationData() called");
    }

    public final void o1() {
        this.M = registerForActivityResult(new b(), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.pw8
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                HealthFragment.p0(obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.q.c();
        Context context = this.i;
        if (context != null) {
            try {
                context.unregisterReceiver(this.R);
                this.i.unregisterReceiver(this.W);
            } catch (Exception e2) {
                f2b.g(Y, "onDestroy:" + e2.getMessage());
            }
        }
        bm.a().t(this);
    }

    @Override // com.heytap.health.base.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        f2b.o(Y, "onDestroyView()");
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        f2b.o(Y, "onHiddenChanged(),hidden is " + z);
        if (!z) {
            V0();
            this.r.o().observe((LifecycleOwner) this.i, this.t);
        }
        this.q.d(z);
    }

    @Override // com.oplus.aiunit.vision.xs9
    public void onLogout() {
        f2b.c(Y, "onLogout() called");
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.kw8
            @Override // java.lang.Runnable
            public final void run() {
                this.i.f1();
            }
        }, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        f2b.o(Y, "onPause()");
        this.q.e();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        String str = Y;
        f2b.o(str, "onResume()");
        if (hnh.l().q("open_phone_step_counter_date") < h55.r(System.currentTimeMillis())) {
            this.r.o().observe((LifecycleOwner) this.i, this.t);
        }
        if (k48.k().n() && !isHidden()) {
            f2b.o(str, "onResume isGoBackFore");
            er5.a.i("HealthFragment onresume");
        }
        if (k48.k().n() || !isHidden()) {
            V0();
        }
        this.q.f();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        f2b.o(Y, "onStop()");
        this.q.g();
    }

    @Override // com.heytap.health.base.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        f2b.o(Y, "onViewCreated()");
    }

    public final void q1() {
        this.p.e3(1).observe(this, this.s);
    }
}
