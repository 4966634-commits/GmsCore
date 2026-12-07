package com.heytap.health.home;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.permission.PermissionsUtil;
import com.heytap.health.base.step.StepService;
import com.heytap.health.base.view.refreshlayout.PullRefreshLayout;
import com.heytap.health.base.view.refreshlayout.header.RefreshHeaderView;
import com.heytap.health.device_data_sync.IDataSyncService;
import com.heytap.health.menstrual.inter.MenstrualService;
import com.heytap.health.sport.services.StartVo2MaxService;
import com.oplus.aiunit.vision.a58;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.k48;
import com.oplus.aiunit.vision.lf9;
import com.oplus.aiunit.vision.m4f;
import com.oplus.aiunit.vision.n4f;
import com.oplus.aiunit.vision.nf9;
import com.oplus.aiunit.vision.og9;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pf9;
import com.oplus.aiunit.vision.qde;
import com.oplus.aiunit.vision.qf9;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.xv4;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes10.dex */
public class HomeFragment extends BaseFragment implements View.OnClickListener, qf9, xv4.b, PermissionsUtil.PermissionCallbacks {
    public static final String t = "com.heytap.health.home.HomeFragment";
    public static final String[] u = {"android.permission.ACCESS_FINE_LOCATION"};
    public pf9 n;
    public LinearLayout o;
    public lf9 p;
    public List<nf9> q;
    public IDataSyncService r;
    public boolean s;

    public class a extends a58 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.a58
        public boolean a(float f, float f2, float f3, float f4) {
            return super.a(f, f2, f3, f4);
        }
    }

    public class b implements m4f {
        public final /* synthetic */ PullRefreshLayout a;

        public b(PullRefreshLayout pullRefreshLayout) {
            this.a = pullRefreshLayout;
        }

        @Override // com.oplus.aiunit.vision.m4f
        public void a() {
            final PullRefreshLayout pullRefreshLayout = this.a;
            Objects.requireNonNull(pullRefreshLayout);
            pullRefreshLayout.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.vf9
                @Override // java.lang.Runnable
                public final void run() {
                    pullRefreshLayout.k();
                }
            }, 1200L);
            HomeFragment.this.p.f();
            HomeFragment.this.r.e3(1);
            ((StartVo2MaxService) u1.c().a("/sports/vo2Max").navigation()).s1(HomeFragment.this.getActivity());
            HomeFragment.this.n.i0();
            Intent intent = new Intent("SPORT_STEP_DATA_DETAILS_REFRESH");
            intent.setPackage(HomeFragment.this.getContext().getPackageName());
            HomeFragment.this.i.sendBroadcast(intent);
            ((MenstrualService) u1.c().g(MenstrualService.class)).a3();
        }
    }

    public class c implements DialogInterface.OnClickListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
        }
    }

    private void r0() {
        this.r.h3(1);
    }

    private void t0() {
        for (nf9 nf9Var : this.q) {
            if (nf9Var instanceof xv4) {
                ((xv4) nf9Var).setOnRankListClickListener(this);
            }
        }
    }

    private void w0() {
        PullRefreshLayout pullRefreshLayout = (PullRefreshLayout) g0(com.heytap.health.home.impl.R$id.home_srl);
        pullRefreshLayout.j(new n4f(), pullRefreshLayout.getChildAt(0));
        pullRefreshLayout.setEventForwardingHelper(new a());
        pullRefreshLayout.i(new RefreshHeaderView(this.i), (ViewGroup) this.j);
        pullRefreshLayout.setBounceCallBack(new b(pullRefreshLayout));
    }

    @Override // com.oplus.aiunit.vision.pf1
    /* renamed from: A0, reason: merged with bridge method [inline-methods] */
    public void setPresenter(pf9 pf9Var) {
        this.n = pf9Var;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return com.heytap.health.home.impl.R$layout.home_fragment;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        this.n = new og9(this.i, this);
        lf9 lf9Var = new lf9(this, (ViewGroup) this.j);
        this.p = lf9Var;
        this.q = lf9Var.b();
        q0((ViewGroup) this.j);
        t0();
        this.n.start();
        if (hnh.l().g("is_in_motion")) {
            this.n.T();
        }
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(View view) {
        view.setPadding(0, oth.g(), 0, 0);
        this.r = (IDataSyncService) u1.c().g(IDataSyncService.class);
        r0();
        this.o = (LinearLayout) view.findViewById(com.heytap.health.home.impl.R$id.card_root_layout);
        w0();
    }

    @Override // com.heytap.health.base.permission.PermissionsUtil.PermissionCallbacks
    public void l5(int i, @NonNull List<String> list) {
        f2b.o(t, "onPermissionsDenied");
        if (list.contains("android.permission.ACCESS_FINE_LOCATION")) {
            new COUIAlertDialogBuilder(this.i).setTitle(com.heytap.health.base.R$string.lib_base_location_permission_title).setMessage(((StepService) u1.c().a("/sports/step").navigation()).M(getActivity())).setNegativeButton(com.heytap.health.base.R$string.lib_base_share_dialog_cancel, new c()).setPositiveButton(com.heytap.health.base.R$string.lib_base_setting, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.uf9
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    this.i.x0(dialogInterface, i2);
                }
            }).create().show();
        }
    }

    @Override // com.heytap.health.base.permission.PermissionsUtil.PermissionCallbacks
    public void n9(int i, @NonNull List<String> list) {
        f2b.o(t, "onPermissionGranted");
    }

    @Override // com.oplus.aiunit.vision.xv4.b
    public void o() {
        f2b.o(t, "rank click, grant permission");
        u0();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        view.getId();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.heytap.health.base.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.p.c();
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        this.p.d(z);
        if (z) {
            return;
        }
        r0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.p.e();
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onRequestPermissionsResult(i, strArr, iArr);
        f2b.c(t, "onRequestPermissionsResult()");
        PermissionsUtil.e(i, strArr, iArr, this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (k48.k().n() || !isHidden()) {
            f2b.o(t, "onResume isGoBackFore");
            r0();
        }
        this.p.g();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.p.h();
    }

    @Override // com.heytap.health.base.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.p.i();
    }

    public final void q0(ViewGroup viewGroup) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.i);
        Iterator<nf9> it = this.q.iterator();
        while (it.hasNext()) {
            this.o.addView(it.next().onCreateView(layoutInflaterFrom, viewGroup));
        }
    }

    public final boolean s0() {
        return PermissionsUtil.b(this.i, u);
    }

    public final void u0() {
        if (!s0()) {
            qde.d(this).a(1, u);
            return;
        }
        f2b.o(t, "already grant permissions");
        this.s = true;
        y0();
    }

    public final /* synthetic */ void x0(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        Intent intent = new Intent();
        intent.addFlags(268435456);
        intent.addFlags(67108864);
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", this.i.getPackageName(), null));
        startActivity(intent);
    }

    public final void y0() {
        f2b.o(t, "permission grant, notify dataCard");
        for (nf9 nf9Var : this.q) {
            if (nf9Var instanceof xv4) {
                ((xv4) nf9Var).q(this.s);
            }
        }
    }
}
