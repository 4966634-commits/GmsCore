package com.oplus.aiunit.vision;

import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.devicemanager.client.params.DMPairParams;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicemanagerimpl.processor.DMLocalDeviceManager;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* loaded from: classes8.dex */
public class qzn implements gzn {
    public izn i;
    public BaseActivity j;
    public String k;
    public int l;
    public j11 m = k11.a();

    public class a extends yb1<Object> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable th, String str) {
            f2b.c("UnbindPresenter", " unbind device from cloud fail");
            qzn.this.t0();
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void d(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            f2b.c("UnbindPresenter", " unbind device from cloud success");
            qzn qznVar = qzn.this;
            qznVar.r0(qznVar.k);
            qzn qznVar2 = qzn.this;
            qznVar2.u0(qznVar2.k);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public qzn(izn iznVar, String str) {
        this.i = iznVar;
        this.j = (BaseActivity) iznVar;
        this.k = str;
        p0();
    }

    public static /* synthetic */ Boolean b(z2h z2hVar) {
        return (Boolean) z2hVar.a(Boolean.FALSE);
    }

    private void s0() {
    }

    @Override // com.oplus.aiunit.vision.gzn
    public void h() {
    }

    @Override // com.oplus.aiunit.vision.gzn
    public List<String> i() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.gzn
    public void j() {
    }

    @Override // com.oplus.aiunit.vision.gzn
    public void p(int i) {
        this.l = i;
        f2b.c("UnbindPresenter", " handleUserChoice, mUserChoice = " + this.l);
        int i2 = this.l;
        if ((i2 & 64) == 64) {
            this.l = i2 & (-65);
            dxg.f("1001205");
            j();
        } else if ((i2 & 32) == 32) {
            this.l = i2 & (-33);
            dxg.f("1001204");
            s0();
        } else if ((i2 & 8) == 8) {
            this.l = i2 & (-9);
            dxg.f("1001203");
            v0();
        }
    }

    public final void p0() {
    }

    public final void q0() {
        this.i.F();
        u1.c().a("/app/MainActivity").withFlags(67108864).addFlags(268435456).withString("unbind_mac", this.k).navigation();
    }

    public final void r0(String str) {
        ((wdd) DMLocalDeviceManager.a.z(str).n().e0(new g98() { // from class: com.oplus.aiunit.vision.mzn
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return qzn.b((z2h) obj);
            }
        }).D0(mqh.d()).h0(oc0.b()).P0(kfh.b(this.j))).c();
    }

    public final void t0() {
        this.i.F();
        iin.d(this.j.getString(com.heytap.health.band.R$string.band_settings_unbind_device_fail_new));
        this.i.R();
    }

    public final void u0(String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        f2b.c("UnbindPresenter", "sendResetMessageAndDeletePairedRelation");
        ip4 ip4Var = lo4.managerApi;
        UserDeviceInfo boundDeviceInfoByMac = ip4Var.getBoundDeviceInfoByMac(str);
        if (boundDeviceInfoByMac == null) {
            f2b.g("UnbindPresenter", "sendResetMessageAndDeletePairedRelation device is null");
            yx1.a.m(str);
            q0();
        } else {
            String model = boundDeviceInfoByMac.getModel();
            ip4Var.disconnectDeviceByMac(new DMPairParams(str, model, "unbind"));
            ip4Var.w(str, model, "unbind");
            ip4Var.deleteDeviceByMac(str);
            yx1.a.m(str);
            q0();
        }
    }

    public final void v0() {
        qec.b(this.j, new a(), this.k);
    }
}
