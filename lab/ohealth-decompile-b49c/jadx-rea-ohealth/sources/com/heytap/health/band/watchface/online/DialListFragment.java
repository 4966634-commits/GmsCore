package com.heytap.health.band.watchface.online;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.band.R$id;
import com.heytap.health.band.R$layout;
import com.heytap.health.band.R$string;
import com.heytap.health.band.bean.DialOnlineBean;
import com.heytap.health.band.watchface.edit.EditWatchFacesActivity;
import com.heytap.health.band.watchface.online.DialDetailDialog;
import com.heytap.health.band.watchface.online.DialOnlineAdapter;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.e86;
import com.oplus.aiunit.vision.ed7;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.inp;
import com.oplus.aiunit.vision.lx5;
import com.oplus.aiunit.vision.n86;
import com.oplus.aiunit.vision.u11;
import com.oplus.aiunit.vision.xv5;
import java.util.List;

/* loaded from: classes8.dex */
public class DialListFragment extends BaseFragment implements DialOnlineAdapter.b, DialDetailDialog.f {
    public static final String A = "DialListFragment";
    public DialOnlineAdapter n;
    public GridLayoutManager o;
    public View p;
    public RecyclerView q;
    public String r;
    public DialDetailDialog u;
    public String v;
    public int x;
    public DialOnlineBean y;
    public boolean z;
    public int s = 1;
    public boolean t = true;
    public GridLayoutManager.SpanSizeLookup w = new a();

    public class a extends GridLayoutManager.SpanSizeLookup {
        public a() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int i) {
            if (DialListFragment.this.n.w(i)) {
                return DialListFragment.this.o.getSpanCount();
            }
            return 1;
        }
    }

    public class b extends RecyclerView.OnScrollListener {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
            if (DialListFragment.this.n.x() || i != 0 || DialListFragment.this.o.findLastCompletelyVisibleItemPosition() < DialListFragment.this.o.getItemCount() - 2) {
                return;
            }
            DialListFragment.this.n.A();
            if (DialListFragment.this.n.v() == 1) {
                DialListFragment.this.n.y(false, false, null);
            } else if (DialListFragment.this.n.v() == 2) {
                DialListFragment.this.n.z(true);
                DialListFragment.this.u0();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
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

    public class d implements DialogInterface.OnClickListener {
        public d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dxg.f("1001313");
            DialListFragment dialListFragment = DialListFragment.this;
            dialListFragment.startActivity(EditWatchFacesActivity.ya(dialListFragment.i, DialListFragment.this.v));
            dialogInterface.dismiss();
        }
    }

    public class e implements xv5 {
        public e() {
        }

        @Override // com.oplus.aiunit.vision.xv5
        public void a(DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
            if (dMProto$ConnectDeviceInfo != null) {
                DialListFragment.this.w0(dMProto$ConnectDeviceInfo);
            }
        }
    }

    public class f implements n86 {
        public f() {
        }

        @Override // com.oplus.aiunit.vision.n86
        public void a() {
            DialListFragment.this.n.z(false);
        }

        @Override // com.oplus.aiunit.vision.n86
        public void b(List<? extends DialOnlineBean> list, boolean z) {
            DialListFragment.this.n.z(false);
            if (z) {
                DialListFragment.this.n.y(false, true, list);
            } else {
                if (list == null || list.isEmpty()) {
                    DialListFragment.this.t = false;
                } else {
                    DialListFragment.this.t = list.size() >= 16;
                    DialListFragment.this.s++;
                }
                DialListFragment.this.n.y(false, !DialListFragment.this.t, list);
            }
            if (DialListFragment.this.s > 1 || list == null || !list.isEmpty()) {
                DialListFragment.this.p.setVisibility(8);
                DialListFragment.this.q.setVisibility(0);
            } else {
                DialListFragment.this.p.setVisibility(0);
                DialListFragment.this.q.setVisibility(8);
            }
        }
    }

    public static DialListFragment x0(String str, String str2) {
        DialListFragment dialListFragment = new DialListFragment();
        Bundle bundle = new Bundle();
        String str3 = A;
        bundle.putString(str3, str);
        bundle.putString(IDeviceEvent.FLAG_MAC, str2);
        dialListFragment.setArguments(bundle);
        inp.a(str3, "newInstance() called with: dialType = [" + str + "], mac = [" + str2 + "]");
        return dialListFragment;
    }

    private void y0() {
        new AlertDismissDialog.Builder(getActivity()).setTitle(getString(R$string.band_face_maxcount_title)).setMessage(getString(R$string.band_face_max_message)).setPositiveButton(getString(R$string.band_face_sure_edit), new d()).setNegativeButton(getString(R$string.band_oobe_phone_wear_cancle), new c()).create().show();
    }

    public void A0() {
        if (!isResumed()) {
            this.z = true;
            return;
        }
        DialOnlineAdapter dialOnlineAdapter = this.n;
        if (dialOnlineAdapter != null) {
            dialOnlineAdapter.B();
        }
    }

    @Override // com.heytap.health.band.watchface.online.DialOnlineAdapter.b
    public void D(int i, DialOnlineBean dialOnlineBean, Drawable drawable) {
        dxg.h("1001309", String.valueOf(dialOnlineBean.dialKey));
        this.x = i;
        if (this.u == null) {
            DialDetailDialog dialDetailDialog = new DialDetailDialog(getActivity());
            this.u = dialDetailDialog;
            dialDetailDialog.q(this);
        }
        if (dialOnlineBean.hasChoosed) {
            iin.e(ed7.c(R$string.band_face_exist));
            return;
        }
        this.y = dialOnlineBean;
        if (!u11.v(this.v).E()) {
            this.u.r(this.y, this.v, drawable);
        } else {
            dxg.f("1001312");
            y0();
        }
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.band_face_online_page;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.r = arguments.getString(A);
            String string = arguments.getString(IDeviceEvent.FLAG_MAC);
            this.v = string;
            DialOnlineAdapter dialOnlineAdapter = new DialOnlineAdapter(string, getContext());
            this.n = dialOnlineAdapter;
            dialOnlineAdapter.setOnItemClickListener(this);
            this.q.setAdapter(this.n);
            u0();
        }
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(View view) {
        this.p = view.findViewById(R$id.ll_empty);
        this.q = (RecyclerView) view.findViewById(R$id.rv_watch_face);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 4);
        this.o = gridLayoutManager;
        gridLayoutManager.setSpanSizeLookup(this.w);
        this.q.setLayoutManager(this.o);
        this.q.addOnScrollListener(new b());
    }

    @Override // com.heytap.health.base.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.z) {
            this.z = false;
            DialOnlineAdapter dialOnlineAdapter = this.n;
            if (dialOnlineAdapter != null) {
                dialOnlineAdapter.B();
            }
        }
    }

    public void u0() {
        if (this.t) {
            lx5.z(this.v).A(new e());
        }
    }

    public void w0(DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
        if (this.t) {
            e86.a().e(this.r, this.s, 16, this, dMProto$ConnectDeviceInfo, new f());
        }
    }

    @Override // com.heytap.health.band.watchface.online.DialDetailDialog.f
    public void y() {
        inp.a(u11.m, "onInstallSuccess = " + this.x);
        this.n.B();
    }
}
