package com.oplus.aiunit.vision;

import android.app.Activity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.bean.WfDownloadInfoBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.bean.WfStatusBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.net.bean.WatchFaceHomeInfoResp;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/* loaded from: classes2.dex */
public class rj6 extends ab1<WatchFaceHomeInfoResp> {
    public static /* synthetic */ void J0(List list, ka1 ka1Var, ja1 ja1Var, int i) {
        list.remove(ka1Var);
        ja1Var.L7(i);
    }

    public static /* synthetic */ boolean K0(WfDownloadInfoBean wfDownloadInfoBean) {
        String downUrl = wfDownloadInfoBean.getDownUrl();
        return (downUrl != null && yqc.a(downUrl)) || (wfDownloadInfoBean.getCreationType() == 12 && wfDownloadInfoBean.getSource() != 1);
    }

    @Override // com.oplus.aiunit.vision.ab1
    public void G0(f7l f7lVar, WfStatusBean wfStatusBean, int i, int i2) {
        hnp.a("DownloadInfoPresenter", "currentPos " + i + " position " + i2 + " info " + f7lVar);
        k22 k22VarB = f7lVar.b();
        int status = wfStatusBean.getStatus();
        k22VarB.h(wfStatusBean.getProcess());
        if (status == 7) {
            M0(i2);
        } else {
            super.G0(f7lVar, wfStatusBean, i, i2);
        }
    }

    @Override // com.oplus.aiunit.vision.oa1
    /* renamed from: L0, reason: merged with bridge method [inline-methods] */
    public f2h<ka1> W(WatchFaceHomeInfoResp watchFaceHomeInfoResp) {
        if (watchFaceHomeInfoResp == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        List<WfDownloadInfoBean> list = (List) new ArrayList(this.w.R()).stream().filter(new Predicate() { // from class: com.oplus.aiunit.vision.qj6
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return rj6.K0((WfDownloadInfoBean) obj);
            }
        }).collect(Collectors.toList());
        hnp.a("DownloadInfoPresenter", "fetchDataList " + list);
        if (!list.isEmpty()) {
            for (WfDownloadInfoBean wfDownloadInfoBean : list) {
                f7l f7lVar = new f7l();
                String uniqueId = wfDownloadInfoBean.getUniqueId();
                f7lVar.A(wfDownloadInfoBean.getPreviewUrl());
                f7lVar.G(uniqueId);
                f7lVar.F(wfDownloadInfoBean.getWfName());
                WfStatusBean wfStatusBeanT = this.w.T(uniqueId);
                if (wfStatusBeanT == null || wfStatusBeanT.getStatus() != 1) {
                    f7lVar.C(upl.c(wfDownloadInfoBean.getSize()));
                } else if (i() != null) {
                    f7lVar.C(i().getString(com.heytap.health.watch.watchface.R$string.watch_face_store_waiting));
                }
                f7lVar.B(wfDownloadInfoBean.getSize());
                f7lVar.w(wfDownloadInfoBean.getJumpUrl());
                f7lVar.x(wfDownloadInfoBean.getMasterId());
                f7lVar.v(wfDownloadInfoBean.getCreationType());
                f7lVar.y(wfDownloadInfoBean.getPackageName());
                k22 k22Var = new k22(5, com.heytap.health.watch.watchface.R$string.watch_face_store_cancel);
                k22Var.f(true);
                f7lVar.u(k22Var);
                arrayList.add(f7lVar);
            }
        }
        return new f2h<>(watchFaceHomeInfoResp.getIsEnd(), arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M0(final int i) {
        final List<ka1> listO0 = o0();
        if (listO0 == null || i < 0 || i >= listO0.size()) {
            return;
        }
        final ka1 ka1Var = listO0.get(i);
        final ja1 ja1Var = (ja1) j();
        if (ja1Var != 0) {
            ((Activity) ja1Var).runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.pj6
                @Override // java.lang.Runnable
                public final void run() {
                    rj6.J0(listO0, ka1Var, ja1Var, i);
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.oa1
    public ocd<WatchFaceHomeInfoResp> b0(sq9 sq9Var, int i, int i2) {
        WatchFaceHomeInfoResp watchFaceHomeInfoResp = new WatchFaceHomeInfoResp();
        watchFaceHomeInfoResp.setIsEnd(true);
        return ocd.d0(watchFaceHomeInfoResp).D0(pz8.a()).U0(pz8.a()).h0(oc0.b());
    }

    @Override // com.oplus.aiunit.vision.ab1
    public void m0(int i, int i2, f7l f7lVar) {
        M0(i2);
    }
}
