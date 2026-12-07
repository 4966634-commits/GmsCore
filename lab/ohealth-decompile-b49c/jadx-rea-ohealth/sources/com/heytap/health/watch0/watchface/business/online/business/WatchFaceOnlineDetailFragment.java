package com.heytap.health.watch0.watchface.business.online.business;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.heytap.health.base.view.exceptionview.DevicePageLayout;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.watch0.watchface.R$id;
import com.heytap.health.watch0.watchface.R$layout;
import com.heytap.health.watch0.watchface.R$string;
import com.heytap.health.watch0.watchface.base.BaseWatchFaceFragment;
import com.heytap.health.watch0.watchface.business.online.business.WatchFaceOnlineAdapter;
import com.heytap.health.watch0.watchface.business.online.local.LocalWatchFaceManager;
import com.heytap.health.watch0.watchface.datamanager.common.ConfigHolder;
import com.heytap.health.watch0.watchface.datamanager.rswatch.bean.DialOnlineBean;
import com.heytap.health.watch0.watchface.view.GItemDecoration;
import com.oplus.aiunit.vision.eli;
import com.oplus.aiunit.vision.gli;
import com.oplus.aiunit.vision.gvo;
import com.oplus.aiunit.vision.hgd;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.lki;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.mto;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.qh6;
import com.oplus.aiunit.vision.rnp;
import com.oplus.aiunit.vision.t51;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.vki;
import com.oplus.aiunit.vision.xim;
import com.oplus.aiunit.vision.zv4;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes2.dex */
public class WatchFaceOnlineDetailFragment extends BaseWatchFaceFragment implements WatchFaceOnlineAdapter.b, zv4, hgd {
    public WatchFaceOnlineAdapter n;
    public GridLayoutManager o;
    public RecyclerView p;
    public DevicePageLayout q;
    public String r;
    public int s;
    public int t = 1;
    public boolean u = true;
    public GridLayoutManager.SpanSizeLookup v = new a();

    public class a extends GridLayoutManager.SpanSizeLookup {
        public a() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int i) {
            if (WatchFaceOnlineDetailFragment.this.n.w(i)) {
                return WatchFaceOnlineDetailFragment.this.o.getSpanCount();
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
            hnp.a("WatchFaceOnlineDetailFragment", "[setRvScrollListener] mAdapter.isLoading() " + WatchFaceOnlineDetailFragment.this.n.x() + " newState " + i + " " + WatchFaceOnlineDetailFragment.this.n.v());
            if (WatchFaceOnlineDetailFragment.this.n.x() || i != 0) {
                return;
            }
            int iFindLastCompletelyVisibleItemPosition = WatchFaceOnlineDetailFragment.this.o.findLastCompletelyVisibleItemPosition();
            int itemCount = WatchFaceOnlineDetailFragment.this.o.getItemCount();
            hnp.a("WatchFaceOnlineDetailFragment", "[setRvScrollListener] lastItemPosition " + iFindLastCompletelyVisibleItemPosition + " itemCount " + itemCount + " " + WatchFaceOnlineDetailFragment.this.n.v());
            if (iFindLastCompletelyVisibleItemPosition >= itemCount - 2) {
                WatchFaceOnlineDetailFragment.this.n.A();
                if (WatchFaceOnlineDetailFragment.this.n.v() == 1) {
                    WatchFaceOnlineDetailFragment.this.n.y(false, false, null);
                    return;
                }
                if (WatchFaceOnlineDetailFragment.this.n.v() == 3) {
                    WatchFaceOnlineDetailFragment.this.n.y(false, true, null);
                } else if (WatchFaceOnlineDetailFragment.this.n.v() == 2) {
                    WatchFaceOnlineDetailFragment.this.n.z(true);
                    WatchFaceOnlineDetailFragment.this.A0();
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
        }
    }

    public class c implements eli<List<DialOnlineBean>> {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.eli
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(@NonNull List<DialOnlineBean> list) {
            WatchFaceOnlineDetailFragment.this.n.z(false);
            WatchFaceOnlineDetailFragment.this.u = false;
            WatchFaceOnlineDetailFragment.this.q.setCurrentPageType(DevicePageType.NORMAL);
            WatchFaceOnlineDetailFragment.this.n.y(false, !WatchFaceOnlineDetailFragment.this.u, list);
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(@NonNull Throwable th) {
            hnp.b("WatchFaceOnlineDetailFragment", "[requestRsWatchFaceCategory] onFailure " + th.toString());
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(@NonNull io.reactivex.rxjava3.disposables.a aVar) {
        }
    }

    public class d implements DialogInterface.OnClickListener {
        public d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
        }
    }

    public class e implements DialogInterface.OnClickListener {
        public e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            u1.c().a("/watch_face_oplus/main/edit/EditWatchPanelActivity").navigation(WatchFaceOnlineDetailFragment.this.getActivity(), 2);
            dialogInterface.dismiss();
        }
    }

    public static BaseWatchFaceFragment x0(String str) {
        WatchFaceOnlineDetailFragment watchFaceOnlineDetailFragment = new WatchFaceOnlineDetailFragment();
        Bundle bundle = new Bundle();
        bundle.putString("tag_dial_type", str);
        watchFaceOnlineDetailFragment.setArguments(bundle);
        return watchFaceOnlineDetailFragment;
    }

    @SuppressLint({"AutoDispose"})
    public final void A0() {
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.cxo
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.u0(vkiVar);
            }
        }).y(mqh.d()).t(oc0.b()).a(new c());
    }

    public final void B0() {
        this.p.addOnScrollListener(new b());
    }

    @Override // com.heytap.health.watch0.watchface.business.online.business.WatchFaceOnlineAdapter.b
    public void C(int i, DialOnlineBean dialOnlineBean, Drawable drawable) {
        hnp.a("WatchFaceOnlineDetailFragment", "[onItemClickListener] position " + i + " bean " + dialOnlineBean);
        if (qh6.c()) {
            return;
        }
        if (mto.a(dialOnlineBean)) {
            iin.e(getContext().getString(R$string.watch_face_online_have_added_tips));
            return;
        }
        t51 t51VarD = rnp.j().d();
        if (t51VarD != null) {
            if (t51VarD.c().checkSelectCount(dialOnlineBean.getDialKey())) {
                F0(dialOnlineBean);
            } else {
                D0(t51VarD.c().getMaxCount());
            }
        }
    }

    public void D0(int i) {
        new AlertDismissDialog.Builder(getActivity()).setTitle(getResources().getString(R$string.watch_face_watch_face_count_touch_max)).setMessage(String.format(Locale.getDefault(), getString(R$string.watch_face_watch_face_count_touch_max_tips), Integer.valueOf(i))).setPositiveButton(getString(R$string.watch_face_remove_form_my), new e()).setNegativeButton(getString(R$string.watch_face_cancel), new d()).create().show();
    }

    public final void F0(DialOnlineBean dialOnlineBean) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        new WatchFaceOnlineDetailDialog(activity, dialOnlineBean).show();
        qh6.b();
    }

    public final void G0() {
        if (getActivity() != null) {
            getActivity().runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.dxo
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.w0();
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.hgd
    public boolean e3(DevicePageLayout devicePageLayout) {
        this.t = 1;
        A0();
        return false;
    }

    @Override // com.oplus.aiunit.vision.zv4
    public void g8(int i, int i2) {
        if (i == -1) {
            G0();
        }
    }

    @Override // com.oplus.aiunit.vision.zv4
    public String getDeviceMac() {
        return gvo.a();
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.watch_face_op_online_fragment_detail_page;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        String string = getArguments().getString("tag_dial_type");
        this.r = string;
        if ("sports".equals(string)) {
            this.s = 1;
        } else if ("concise".equals(this.r)) {
            this.s = 2;
        } else if ("dynamic".equals(this.r)) {
            this.s = 3;
        } else if ("functional".equals(this.r)) {
            this.s = 4;
        } else if ("classic".equals(this.r)) {
            this.s = 5;
        } else if ("interest".equals(this.r)) {
            this.s = 6;
        }
        hnp.a("WatchFaceOnlineDetailFragment", "[initData] mDialType " + this.r);
        WatchFaceOnlineAdapter watchFaceOnlineAdapter = new WatchFaceOnlineAdapter(getContext(), "");
        this.n = watchFaceOnlineAdapter;
        watchFaceOnlineAdapter.setOnItemClickListener(this);
        this.p.setAdapter(this.n);
        y0();
        A0();
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(View view) {
        this.q = (DevicePageLayout) g0(R$id.dpl_layout);
        RecyclerView recyclerView = (RecyclerView) g0(R$id.rv_watch_face);
        this.p = recyclerView;
        recyclerView.setHasFixedSize(true);
        if (xim.D()) {
            this.p.setOverScrollMode(2);
        }
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 3);
        this.o = gridLayoutManager;
        gridLayoutManager.setSpanSizeLookup(this.v);
        this.p.addItemDecoration(new GItemDecoration());
        this.p.setLayoutManager(this.o);
        B0();
        this.q.setCurrentPageType(DevicePageType.NORMAL);
        this.q.setOnRetryListener(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        rnp.j().m(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        rnp.j().n(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        hnp.a("WatchFaceOnlineDetailFragment", "[onHiddenChanged]" + z + " mDialType " + this.r);
    }

    public final void t0(List<DialOnlineBean> list) {
        t51 t51VarD = rnp.j().d();
        ConfigHolder configHolderC = t51VarD != null ? t51VarD.c() : null;
        if (configHolderC == null) {
            hnp.b("WatchFaceOnlineDetailFragment", "[filter] --> error: configHolder==null");
            return;
        }
        if (list == null) {
            hnp.b("WatchFaceOnlineDetailFragment", "[filter] --> dialOnlineBeans == null");
            return;
        }
        String outfitWfUnique = configHolderC.getOutfitWfUnique();
        String albumWfUnique = configHolderC.getAlbumWfUnique();
        Iterator<DialOnlineBean> it = list.iterator();
        while (it.hasNext()) {
            DialOnlineBean next = it.next();
            if (TextUtils.equals(next.getDialKey(), outfitWfUnique) || TextUtils.equals(next.getDialKey(), albumWfUnique)) {
                it.remove();
            }
        }
    }

    public final /* synthetic */ void u0(vki vkiVar) throws Throwable {
        List<DialOnlineBean> listD = LocalWatchFaceManager.e().d(this.r);
        t0(listD);
        vkiVar.onSuccess(listD);
    }

    public final /* synthetic */ void w0() {
        WatchFaceOnlineAdapter watchFaceOnlineAdapter = this.n;
        if (watchFaceOnlineAdapter != null) {
            watchFaceOnlineAdapter.notifyDataSetChanged();
        }
    }

    public void y0() {
        this.q.setCurrentPageType(DevicePageType.LOADING);
        this.q.setLoadingTips(getString(R$string.watch_face_main_loading_resource));
    }
}
