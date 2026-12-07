package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import com.heytap.health.base.ui.dialog.HealthAlertDialogBuilder;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.bean.WfDownloadInfoBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.bean.WfStatusBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.exception.WfInstallExceptionType;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.theme.watch.domain.dto.response.DownloadDto;
import com.heytap.theme.watch.domain.dto.response.common.ResponsesBody;
import com.oplus.aiunit.vision.xmp;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public abstract class ab1<T> extends oa1<T, ka1> {
    public xmp w;

    public static /* synthetic */ void f0(Throwable th) {
        hnp.g("BaseInstallStatusPresenter", "installNewWf throwable" + th);
        iin.e(jf8.a().getString(com.heytap.health.watch.watchface.R$string.watch_face_store_no_network_tips));
    }

    public static /* synthetic */ void k0(DialogInterface dialogInterface, int i) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A0(final int i) {
        final ja1 ja1Var = (ja1) j();
        if (ja1Var != 0) {
            ((Activity) ja1Var).runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.xa1
                @Override // java.lang.Runnable
                public final void run() {
                    ja1Var.L7(i);
                }
            });
        }
    }

    public void B0(WfStatusBean wfStatusBean) {
        int iP0 = p0(o0(), wfStatusBean.getUniqueId());
        if (iP0 != -1) {
            H0(iP0);
        }
    }

    @Override // com.oplus.aiunit.vision.oa1, com.oplus.aiunit.vision.wg1
    public void C(Bundle bundle) {
        super.C(bundle);
        q0();
    }

    public final void C0(final int i, final int i2, final f7l f7lVar) {
        hnp.d("BaseInstallStatusPresenter", "setOrInstallWf currentPos " + i + ",position " + i2 + ",info " + f7lVar);
        final String strS = f7lVar.s();
        final BaseWatchFaceBean baseWatchFaceBeanA = nto.a(this.q, strS);
        if (baseWatchFaceBeanA == null) {
            r0(i, i2, f7lVar);
        } else {
            final k22 k22VarB = f7lVar.b();
            iop.x(strS, baseWatchFaceBeanA.getCurrentStyleIndex(), null).D0(pz8.a()).h0(pz8.a()).d(new a04() { // from class: com.oplus.aiunit.vision.ra1
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.w0(strS, baseWatchFaceBeanA, k22VarB, i2, i, f7lVar, (Boolean) obj);
                }
            });
        }
    }

    public final void D0(final int i, final int i2, final f7l f7lVar) {
        Context contextI = i();
        if (contextI == null) {
            hnp.g("BaseInstallStatusPresenter", "showCancelTaskDialog context=null.");
        } else {
            new HealthAlertDialogBuilder(contextI, com.support.dialog.R$style.COUIAlertDialog_Custom).setTitle(com.heytap.health.watch.watchface.R$string.watch_face_my_cancle_title).setMessage(f7lVar.d() == 12 ? contextI.getString(com.heytap.health.watch.watchface.R$string.watch_face_my_cancle_msg, f7lVar.r()) : "").setNegativeButton(com.heytap.health.watch.watchface.R$string.watch_face_my_continue_task, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.ua1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i3) {
                    ab1.k0(dialogInterface, i3);
                }
            }).setPositiveButton(com.heytap.health.watch.watchface.R$string.watch_face_my_cancle_task, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.va1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i3) {
                    this.i.x0(f7lVar, i, i2, dialogInterface, i3);
                }
            }).H(true).setCancelable(false).show();
        }
    }

    public final void E0(f7l f7lVar, WfDownloadInfoBean wfDownloadInfoBean, int i, int i2) {
        this.w.N(this.q.k(), wfDownloadInfoBean, new xmp.c() { // from class: com.oplus.aiunit.vision.qa1
            @Override // com.oplus.aiunit.vision.xmp.c
            public final void a(int i3, WfStatusBean wfStatusBean) {
                hnp.a("BaseInstallStatusPresenter", "install resultCode " + i3 + " wfStatusBean " + wfStatusBean);
            }
        });
    }

    public void F0(int i, int i2, f7l f7lVar) {
        z0(i);
        H0(i2);
    }

    public void G0(f7l f7lVar, WfStatusBean wfStatusBean, int i, int i2) {
        k22 k22VarB = f7lVar.b();
        int status = wfStatusBean.getStatus();
        String strS = f7lVar.s();
        k22VarB.h(wfStatusBean.getProcess());
        f7lVar.C(upl.c(f7lVar.n()));
        if (status == 5) {
            k22VarB.i(2);
            k22VarB.g(com.heytap.health.watch.watchface.R$string.watch_face_store_installing);
            k22VarB.f(true);
        } else if (status == 6) {
            if (s0(strS)) {
                k22VarB.i(4);
                k22VarB.g(com.heytap.health.watch.watchface.R$string.watch_face_install_had_apply);
                k22VarB.f(false);
            } else {
                k22VarB.i(0);
                k22VarB.g(com.heytap.health.watch.watchface.R$string.watch_face_install_apply);
                k22VarB.f(true);
            }
        } else if (status == 7) {
            k22VarB.i(4);
            k22VarB.g(com.heytap.health.watch.watchface.R$string.watch_face_install_had_apply);
            k22VarB.f(false);
            I0(f7lVar);
            H0(i);
        } else {
            if (this.w.a0(wfStatusBean.getUniqueId())) {
                f7lVar.C(upl.d(wfStatusBean.getProcess(), f7lVar.n()));
            }
            k22VarB.i(5);
            k22VarB.g(com.heytap.health.watch.watchface.R$string.watch_face_store_cancel);
            k22VarB.f(true);
        }
        z0(i2);
    }

    public void H0(int i) {
        if (i == -1) {
            hnp.g("BaseInstallStatusPresenter", "updateLastCurrentItemView not last current");
            return;
        }
        List<ka1> listO0 = o0();
        if (listO0 == null) {
            hnp.g("BaseInstallStatusPresenter", "updateLastCurrentItemView = null failed.");
            return;
        }
        ka1 ka1Var = listO0.get(i);
        if (ka1Var == null || !(ka1Var instanceof f7l)) {
            return;
        }
        f7l f7lVar = (f7l) ka1Var;
        k22 k22VarB = f7lVar.b();
        k22 k22VarN0 = n0(f7lVar);
        k22VarB.i(k22VarN0.c());
        k22VarB.g(k22VarN0.a());
        k22VarB.f(k22VarN0.d());
        k22VarB.h(0);
        I0(f7lVar);
        z0(i);
    }

    public void I0(f7l f7lVar) {
        f7lVar.C(upl.c(f7lVar.n()));
    }

    @Override // com.oplus.aiunit.vision.ia1
    public void Q(int i, int i2, f7l f7lVar) {
        hnp.a("BaseInstallStatusPresenter", "onItemClick position " + i2 + " info " + f7lVar);
        if (f7lVar == null) {
            hnp.g("BaseInstallStatusPresenter", "onItemClick position " + i2 + " infoItem == null and return.");
            return;
        }
        k22 k22VarB = f7lVar.b();
        if (k22VarB.c() == 0) {
            if (f7lVar.t()) {
                return;
            }
            C0(i, i2, f7lVar);
        } else if (k22VarB.c() == 1) {
            r0(i, i2, f7lVar);
        } else if (k22VarB.c() == 5) {
            D0(i, i2, f7lVar);
        }
    }

    @Override // com.oplus.aiunit.vision.ia1
    public void R() {
    }

    @Override // com.oplus.aiunit.vision.rg1
    public void h() {
        super.h();
        xmp xmpVar = this.w;
        if (xmpVar != null) {
            xmpVar.w0(this);
        }
    }

    public void m0(int i, int i2, f7l f7lVar) {
        H0(i2);
    }

    public k22 n0(f7l f7lVar) {
        return new k22(0, com.heytap.health.watch.watchface.R$string.watch_face_install_apply);
    }

    public List<ka1> o0() {
        ja1 ja1Var = (ja1) j();
        if (ja1Var != null) {
            return ja1Var.Y9();
        }
        return null;
    }

    public final int p0(List<ka1> list, String str) {
        if (list == null) {
            return -1;
        }
        for (int i = 0; i < list.size(); i++) {
            ka1 ka1Var = list.get(i);
            if ((ka1Var instanceof f7l) && TextUtils.equals(((f7l) ka1Var).s(), str)) {
                return i;
            }
        }
        return -1;
    }

    public final void q0() {
        xmp xmpVarQ = xmp.Q();
        this.w = xmpVarQ;
        xmpVarQ.E0(ufl.d);
        this.w.F0(tkp.a(this.q.i()).d1());
        this.w.G0(new p84());
        this.w.E(this, new xmp.c() { // from class: com.oplus.aiunit.vision.pa1
            @Override // com.oplus.aiunit.vision.xmp.c
            public final void a(int i, WfStatusBean wfStatusBean) {
                this.i.t0(i, wfStatusBean);
            }
        });
    }

    public final void r0(final int i, final int i2, final f7l f7lVar) {
        hnp.a("BaseInstallStatusPresenter", "[installNewWf] currentPos " + i + " position " + i2 + " info " + f7lVar);
        Context contextI = i();
        if (contextI == null || !br3.a.a(contextI)) {
            return;
        }
        this.q.g().c(f7lVar.q(), null).b(new a04() { // from class: com.oplus.aiunit.vision.sa1
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.u0(f7lVar, i, i2, (ResponsesBody) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.ta1
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                ab1.f0((Throwable) obj);
            }
        });
    }

    public boolean s0(String str) {
        BaseWatchFaceBean baseWatchFaceBeanA = nto.a(this.q, str);
        if (baseWatchFaceBeanA != null) {
            return baseWatchFaceBeanA.isCurrent();
        }
        return false;
    }

    public final /* synthetic */ void t0(int i, WfStatusBean wfStatusBean) {
        hnp.a("BaseInstallStatusPresenter", "addStatusListener resultCode " + i + " wfStatusBean " + wfStatusBean);
        if (wfStatusBean == null || wfStatusBean.getStatus() == 8) {
            hnp.g("BaseInstallStatusPresenter", "not exist wfStatusBean " + wfStatusBean);
            return;
        }
        if (i != WfInstallExceptionType.NORMAL.getValue()) {
            if (i == WfInstallExceptionType.EXCEPTION_INSTALL_STACK_MAX_LIMIT.getValue()) {
                iin.e(WfInstallExceptionType.getTips(WfInstallExceptionType.forNumber(i), String.valueOf(tkp.a(this.l.getDeviceMac()).d1())));
            } else {
                iin.e(WfInstallExceptionType.getTips(i));
            }
            B0(wfStatusBean);
            return;
        }
        if (wfStatusBean.getStatus() == 9) {
            B0(wfStatusBean);
        } else {
            y0(wfStatusBean);
        }
    }

    public final /* synthetic */ void u0(f7l f7lVar, int i, int i2, ResponsesBody responsesBody) throws Throwable {
        hnp.a("BaseInstallStatusPresenter", "[installNewWf] downloadDto " + responsesBody);
        if (responsesBody == null || responsesBody.getErrorCode() != 0) {
            iin.e(jf8.a().getString(com.heytap.health.base.R$string.lib_base_server_error));
            return;
        }
        DownloadDto downloadDto = (DownloadDto) responsesBody.getBody();
        WfDownloadInfoBean wfDownloadInfoBean = new WfDownloadInfoBean(downloadDto.getPkgNameMd5());
        wfDownloadInfoBean.setVersionId(downloadDto.getVersionId());
        wfDownloadInfoBean.setMasterId(downloadDto.getMasterId());
        wfDownloadInfoBean.setVersion(f7lVar.p() + "");
        wfDownloadInfoBean.setPreviewUrl(f7lVar.i());
        wfDownloadInfoBean.setPayStatus(f7lVar.h());
        wfDownloadInfoBean.setVersion(f7lVar.p() + "");
        wfDownloadInfoBean.setWfName(f7lVar.r());
        wfDownloadInfoBean.setKey(downloadDto.getKey());
        Proto.DeviceInfo deviceInfoH = this.q.h();
        wfDownloadInfoBean.setWatchKey(deviceInfoH.getSecretKey());
        wfDownloadInfoBean.setWatch3(((Boolean) ur5.d(deviceInfoH.getDeviceMac()).a(new Function1() { // from class: com.oplus.aiunit.vision.za1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((uv5) obj).getWatch3());
            }
        })).booleanValue());
        if (!downloadDto.getFileUrl().isEmpty()) {
            wfDownloadInfoBean.setDownUrl(downloadDto.getFileUrl().get(0));
        }
        wfDownloadInfoBean.setSize((int) downloadDto.getFileSize());
        wfDownloadInfoBean.setScreenInfo(new WfDownloadInfoBean.a(deviceInfoH.getScreenWidth(), deviceInfoH.getScreenHeight()));
        E0(f7lVar, wfDownloadInfoBean, i, i2);
    }

    public final /* synthetic */ void v0(WfStatusBean wfStatusBean, vki vkiVar) throws Throwable {
        int i;
        if (j() == 0) {
            vkiVar.onSuccess(Boolean.FALSE);
            return;
        }
        String uniqueId = wfStatusBean.getUniqueId();
        List<ka1> listO0 = o0();
        int i2 = -1;
        f7l f7lVar = null;
        if (listO0 != null) {
            f7l f7lVar2 = null;
            int i3 = -1;
            for (int i4 = 0; i4 < listO0.size(); i4++) {
                ka1 ka1Var = listO0.get(i4);
                hnp.a("BaseInstallStatusPresenter", "item " + ka1Var);
                if (ka1Var instanceof f7l) {
                    f7l f7lVar3 = (f7l) ka1Var;
                    if (TextUtils.equals(uniqueId, f7lVar3.s())) {
                        i2 = i4;
                        f7lVar2 = f7lVar3;
                    }
                    k22 k22VarB = f7lVar3.b();
                    if (k22VarB != null && k22VarB.c() == 4) {
                        i3 = i4;
                    }
                }
            }
            i = i2;
            i2 = i3;
            f7lVar = f7lVar2;
        } else {
            i = -1;
        }
        hnp.a("BaseInstallStatusPresenter", " wfStatusBean " + wfStatusBean + " lastCurrentPos " + i2 + " pos " + i + " updateInfo " + f7lVar);
        if (f7lVar != null) {
            G0(f7lVar, wfStatusBean, i2, i);
        }
        vkiVar.onSuccess(Boolean.TRUE);
    }

    @Override // com.oplus.aiunit.vision.ia1
    public void v7(rh1 rh1Var) {
        if (rh1Var.b() == -1) {
            rh1Var.a();
        }
    }

    public final /* synthetic */ void w0(String str, BaseWatchFaceBean baseWatchFaceBean, k22 k22Var, int i, int i2, f7l f7lVar, Boolean bool) throws Throwable {
        oop.b(this.q, str, baseWatchFaceBean.getCurrentStyleIndex());
        h7l.a(-1, 4);
        cxe.e().h();
        k22Var.i(4);
        k22Var.g(com.heytap.health.watch.watchface.R$string.watch_face_install_had_apply);
        k22Var.f(false);
        F0(i, i2, f7lVar);
    }

    public final /* synthetic */ void x0(f7l f7lVar, int i, int i2, DialogInterface dialogInterface, int i3) {
        this.w.H(f7lVar.s());
        m0(i, i2, f7lVar);
    }

    public final void y0(final WfStatusBean wfStatusBean) {
        lki.f(new gli() { // from class: com.oplus.aiunit.vision.ya1
            @Override // com.oplus.aiunit.vision.gli
            public final void a(vki vkiVar) throws Throwable {
                this.a.v0(wfStatusBean, vkiVar);
            }
        }).t(pz8.a()).y(pz8.a()).v();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void z0(final int i) {
        final ja1 ja1Var = (ja1) j();
        if (ja1Var != 0) {
            ((Activity) ja1Var).runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.wa1
                @Override // java.lang.Runnable
                public final void run() {
                    ja1Var.z8(i);
                }
            });
        }
    }
}
