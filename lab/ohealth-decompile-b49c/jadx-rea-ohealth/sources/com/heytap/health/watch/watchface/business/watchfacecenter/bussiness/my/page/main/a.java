package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.main;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.mine.DownloadInfoActivity;
import com.heytap.health.watch.watchface.business.mine.UpdateListActivity;
import com.heytap.health.watch.watchface.business.mine.sharecode.ShareCodeListActivity;
import com.heytap.health.watch.watchface.business.mine.sharecode.redeem.RedeemActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.bean.WfDownloadInfoBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.bean.WfStatusBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.exception.WfInstallExceptionType;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.utils.BiEventUtil;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.pz8;
import com.oplus.aiunit.vision.q2o;
import com.oplus.aiunit.vision.qh1;
import com.oplus.aiunit.vision.s2o;
import com.oplus.aiunit.vision.sra;
import com.oplus.aiunit.vision.tkp;
import com.oplus.aiunit.vision.u51;
import com.oplus.aiunit.vision.vkp;
import com.oplus.aiunit.vision.xmp;
import com.oplus.aiunit.vision.yqc;
import com.oplus.aiunit.vision.zkp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/* loaded from: classes2.dex */
public class a {
    public final b a;
    public final InterfaceC0425a b;
    public final List<qh1> c = new ArrayList();
    public final Set<String> d = ConcurrentHashMap.newKeySet();
    public xmp e;
    public zkp f;
    public int g;
    public boolean h;
    public volatile int i;
    public io.reactivex.rxjava3.disposables.a j;

    /* renamed from: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.main.a$a, reason: collision with other inner class name */
    public interface InterfaceC0425a {
        void T5();

        void Y2(qh1 qh1Var);
    }

    public interface b {
        Proto.DeviceInfo getDeviceInfo();

        String getDeviceMac();

        Context getHostContext();
    }

    public a(b bVar, InterfaceC0425a interfaceC0425a) {
        this.a = bVar;
        this.b = interfaceC0425a;
    }

    public static /* synthetic */ boolean e(WfDownloadInfoBean wfDownloadInfoBean) {
        String downUrl = wfDownloadInfoBean.getDownUrl();
        return (downUrl != null && yqc.a(downUrl)) || (wfDownloadInfoBean.getCreationType() == 12 && wfDownloadInfoBean.getSource() != 1);
    }

    public final void A() {
        this.e = xmp.Q();
        List list = (List) new ArrayList(this.e.R()).stream().filter(new Predicate() { // from class: com.oplus.aiunit.vision.oto
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.main.a.e((WfDownloadInfoBean) obj);
            }
        }).collect(Collectors.toList());
        this.d.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.d.add(((WfDownloadInfoBean) it.next()).getUniqueId());
        }
        this.i = this.d.size();
        this.e.E(this, new xmp.c() { // from class: com.oplus.aiunit.vision.pto
            @Override // com.oplus.aiunit.vision.xmp.c
            public final void a(int i, WfStatusBean wfStatusBean) {
                this.i.t(i, wfStatusBean);
            }
        });
    }

    public final void h(List<vkp> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (size == 1) {
                list.get(i).n(0);
            } else if (i == 0) {
                list.get(i).n(1);
            } else if (i == size - 1) {
                list.get(i).n(3);
            } else {
                list.get(i).n(2);
            }
        }
    }

    public final void i() {
        u51 u51VarK = onp.l().k(this.a.getDeviceMac());
        if (u51VarK == null) {
            return;
        }
        io.reactivex.rxjava3.disposables.a aVar = this.j;
        if (aVar != null && !aVar.isDisposed()) {
            this.j.dispose();
        }
        this.j = q2o.e(u51VarK).D0(pz8.a()).h0(oc0.b()).p0().b(new a04() { // from class: com.oplus.aiunit.vision.qto
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.q((s2o) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.rto
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                hnp.g("WatchFaceFeatureListController", "[checkUpdate] " + ((Throwable) obj));
            }
        });
    }

    public final vkp j(int i, String str, int i2, String str2, sra sraVar, View.OnClickListener onClickListener) {
        vkp vkpVarL = l(str);
        if (vkpVarL == null) {
            vkpVarL = new vkp(i, str);
        }
        vkpVarL.o(i2);
        vkpVarL.r(str2);
        vkpVarL.p(sraVar);
        vkpVarL.setOnClickListener(onClickListener);
        return vkpVarL;
    }

    public void k() {
        io.reactivex.rxjava3.disposables.a aVar = this.j;
        if (aVar != null && !aVar.isDisposed()) {
            this.j.dispose();
            this.j = null;
        }
        xmp xmpVar = this.e;
        if (xmpVar != null) {
            xmpVar.w0(this);
        }
    }

    public final vkp l(String str) {
        for (qh1 qh1Var : this.c) {
            if (qh1Var instanceof vkp) {
                vkp vkpVar = (vkp) qh1Var;
                if (TextUtils.equals(vkpVar.g(), str)) {
                    return vkpVar;
                }
            }
        }
        return null;
    }

    public List<qh1> m() {
        return this.c;
    }

    public void n() {
        A();
        z(false);
        i();
    }

    public final void o(final int i) {
        this.i = i;
        Context hostContext = this.a.getHostContext();
        if (hostContext instanceof Activity) {
            ((Activity) hostContext).runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.uto
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.r(i);
                }
            });
        }
    }

    public final void p(int i, boolean z) {
        boolean z2 = false;
        if ((this.g > 0) != (i > 0) || (this.f == null && i > 0)) {
            z2 = true;
        }
        this.g = i;
        this.h = z;
        if (z2) {
            y();
            return;
        }
        zkp zkpVar = this.f;
        if (zkpVar != null) {
            zkpVar.h(i);
            this.f.i(z);
            v(this.f);
        }
    }

    public final /* synthetic */ void q(s2o s2oVar) throws Throwable {
        p(s2oVar.a(), s2oVar.b());
    }

    public final /* synthetic */ void r(int i) {
        vkp vkpVarL = l("feature_download");
        if (vkpVarL == null || vkpVarL.j() == i) {
            return;
        }
        vkpVarL.q(i);
        v(vkpVarL);
    }

    public final /* synthetic */ void s(qh1 qh1Var) {
        InterfaceC0425a interfaceC0425a = this.b;
        if (interfaceC0425a != null) {
            interfaceC0425a.Y2(qh1Var);
        }
    }

    public final /* synthetic */ void t(int i, WfStatusBean wfStatusBean) {
        if (wfStatusBean == null) {
            return;
        }
        final String uniqueId = wfStatusBean.getUniqueId();
        if (i != WfInstallExceptionType.NORMAL.getValue() || wfStatusBean.getStatus() < 1 || wfStatusBean.getStatus() >= 6) {
            if (this.d.contains(uniqueId)) {
                this.d.remove(uniqueId);
                o(this.d.size());
            }
            i();
            return;
        }
        List list = (List) this.e.R().stream().filter(new Predicate() { // from class: com.oplus.aiunit.vision.tto
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return Objects.equals(((WfDownloadInfoBean) obj).getUniqueId(), uniqueId);
            }
        }).collect(Collectors.toList());
        if (this.d.contains(uniqueId) || list.isEmpty() || ((WfDownloadInfoBean) list.get(0)).getSource() == 1) {
            return;
        }
        this.d.add(uniqueId);
        o(this.d.size());
    }

    public final void u(sra sraVar) {
        Context hostContext = this.a.getHostContext();
        if (hostContext == null || sraVar == null || sraVar.c() == null) {
            return;
        }
        Intent intent = new Intent(hostContext, sraVar.c());
        if (!TextUtils.isEmpty(sraVar.a())) {
            intent.putExtra(sraVar.a(), sraVar.b());
        }
        hostContext.startActivity(intent);
    }

    public final void v(final qh1 qh1Var) {
        Context hostContext = this.a.getHostContext();
        if (hostContext instanceof Activity) {
            ((Activity) hostContext).runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.sto
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.s(qh1Var);
                }
            });
            return;
        }
        InterfaceC0425a interfaceC0425a = this.b;
        if (interfaceC0425a != null) {
            interfaceC0425a.Y2(qh1Var);
        }
    }

    public void w(qh1 qh1Var) {
        hnp.a("WatchFaceFeatureListController", "onItemClick " + qh1Var);
        Context hostContext = this.a.getHostContext();
        if (hostContext == null || qh1Var == null) {
            return;
        }
        if (qh1Var instanceof zkp) {
            u(((zkp) qh1Var).d());
            BiEventUtil.a(qh1Var);
            return;
        }
        if (qh1Var instanceof vkp) {
            vkp vkpVar = (vkp) qh1Var;
            View.OnClickListener onClickListenerI = vkpVar.i();
            if (onClickListenerI != null) {
                onClickListenerI.onClick(null);
                BiEventUtil.a(vkpVar);
                return;
            }
            int iD = vkpVar.d();
            if ((iD != 8 && iD != 9) || bm.a().isLogin()) {
                u(vkpVar.h());
                BiEventUtil.a(vkpVar);
            } else if (hostContext instanceof Activity) {
                bm.a().k((Activity) hostContext);
            }
        }
    }

    public void x() {
        i();
    }

    public final void y() {
        z(true);
    }

    public final void z(boolean z) {
        a aVar;
        InterfaceC0425a interfaceC0425a;
        Context hostContext = this.a.getHostContext();
        Proto.DeviceInfo deviceInfo = this.a.getDeviceInfo();
        if (hostContext == null || deviceInfo == null) {
            hnp.g("WatchFaceFeatureListController", "[rebuildFeatureItems] context or deviceInfo is null");
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (this.g > 0) {
            if (this.f == null) {
                zkp zkpVar = new zkp();
                this.f = zkpVar;
                zkpVar.g(new sra(UpdateListActivity.class));
            }
            this.f.h(this.g);
            this.f.i(this.h);
            arrayList.add(this.f);
        }
        boolean zU6 = tkp.a(deviceInfo.getDeviceMac()).u6();
        ArrayList<List<vkp>> arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (zU6) {
            aVar = this;
            arrayList3.add(aVar.j(9, "feature_redeem", R$drawable.watch_face_icon_redeem, hostContext.getString(R$string.watch_face_share_code_get_watch_face), new sra(RedeemActivity.class), null));
            arrayList3.add(aVar.j(8, "feature_share_code", R$drawable.watch_face_icon_my_share_codes, hostContext.getString(R$string.watch_face_share_code_entry), new sra(ShareCodeListActivity.class), null));
            arrayList2.add(arrayList3);
        } else {
            aVar = this;
        }
        ArrayList arrayList4 = new ArrayList();
        vkp vkpVarJ = aVar.j(2, "feature_download", R$drawable.watch_face_icon_download_24dp, hostContext.getString(R$string.watch_face_my_downloading_list), new sra(DownloadInfoActivity.class), null);
        vkpVarJ.q(aVar.i);
        arrayList4.add(vkpVarJ);
        arrayList2.add(arrayList4);
        for (List<vkp> list : arrayList2) {
            aVar.h(list);
            arrayList.addAll(list);
        }
        aVar.c.clear();
        aVar.c.addAll(arrayList);
        if (!z || (interfaceC0425a = aVar.b) == null) {
            return;
        }
        interfaceC0425a.T5();
    }
}
