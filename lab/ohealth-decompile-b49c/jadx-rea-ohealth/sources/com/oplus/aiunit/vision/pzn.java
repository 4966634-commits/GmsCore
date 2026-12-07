package com.oplus.aiunit.vision;

import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.devicemanager.client.params.DMPairParams;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanagerimpl.processor.DMLocalDeviceManager;
import com.op.proto.HealthGoalResult;
import com.oplus.aiunit.vision.mvc;
import com.oplus.wearable.linkservice.sdk.Node;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class pzn implements fzn {
    public hzn i;
    public BaseActivity j;
    public String k;
    public String l;
    public int m;
    public mz0 n;
    public s5c o = new c();

    public class a extends yb1<Object> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable th, String str) {
            f2b.c("UnbindPresenter", " unbind device from cloud fail");
            pzn.this.A0();
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void d(Object obj) {
            f2b.c("UnbindPresenter", " unbind device from cloud success");
            pzn pznVar = pzn.this;
            pznVar.w0(pznVar.k);
        }
    }

    public class b extends yv0<Boolean> {
        public final /* synthetic */ String i;

        public b(String str) {
            this.i = str;
        }

        @Override // com.oplus.aiunit.vision.yv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void next(Boolean bool) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            mz0.s(pzn.this.j, pzn.this.k);
            zl.a().a(pzn.this.j, pzn.this.k);
            if (pyn.a(pzn.this.k).J0()) {
                pzn.this.C0(this.i);
                return;
            }
            pzn pznVar = pzn.this;
            pznVar.z0(pznVar.l, pzn.this.k);
            pzn.this.v0();
        }
    }

    public class c extends s5c {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.s5c, com.oplus.aiunit.vision.zfd
        public void b(int i, int i2, byte[] bArr) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            if (i == 1 && i2 == 18) {
                f2b.c("UnbindPresenter", " reset message result time out ");
                pzn pznVar = pzn.this;
                pznVar.z0(pznVar.l, pzn.this.k);
                pzn.this.v0();
            }
        }

        @Override // com.oplus.aiunit.vision.s5c
        public void o(HealthGoalResult.HealthGoalResultData healthGoalResultData) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            f2b.c("UnbindPresenter", " get reset message result from watch");
            pzn pznVar = pzn.this;
            pznVar.z0(pznVar.l, pzn.this.k);
            pzn.this.v0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public pzn(hzn hznVar, String str, String str2) {
        this.i = hznVar;
        this.j = (BaseActivity) hznVar;
        this.k = str;
        this.l = str2;
        u0();
        mz0 mz0VarH = mz0.h();
        this.n = mz0VarH;
        mz0VarH.k(this.j);
        this.n.l(1, this.o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0() {
        this.i.F();
        iin.d(this.j.getString(com.heytap.health.device_settings.impl.R$string.settings_unbind_device_fail_new));
        this.i.R();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C0(String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        List<String> listE = this.n.e();
        if (listE == null || !listE.contains(str)) {
            z0(this.l, this.k);
            v0();
        } else {
            f2b.c("UnbindPresenter", " start send reset message to watch");
            ((wdd) ocd.q(new odd() { // from class: com.oplus.aiunit.vision.ozn
                @Override // com.oplus.aiunit.vision.odd
                public final void a(add addVar) throws Throwable {
                    this.a.B0(addVar);
                }
            }).D0(mqh.d()).h0(oc0.b()).P0(kfh.b(this.j))).c();
        }
    }

    private void D0() {
        zl.a().b(this.j, new a(), this.k);
    }

    public static /* synthetic */ Boolean b(z2h z2hVar) {
        return (Boolean) z2hVar.a(Boolean.FALSE);
    }

    private void u0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v0() {
        this.i.F();
        u1.c().a("/app/MainActivity").withFlags(67108864).addFlags(268435456).withString("unbinded_node_id", this.k).navigation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w0(String str) {
        ((wdd) DMLocalDeviceManager.a.z(str).n().e0(new g98() { // from class: com.oplus.aiunit.vision.lzn
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return pzn.b((z2h) obj);
            }
        }).D0(mqh.d()).h0(oc0.b()).P0(kfh.b(this.j))).subscribe(new b(str));
    }

    private void x0() {
    }

    private void y0() {
    }

    public final /* synthetic */ void B0(add addVar) throws Throwable {
        this.n.w();
    }

    @Override // com.oplus.aiunit.vision.fzn
    public void h() {
        this.n.B(1, this.o);
    }

    @Override // com.oplus.aiunit.vision.fzn
    public List<String> i() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.fzn
    public void j() {
    }

    @Override // com.oplus.aiunit.vision.fzn
    public void p(int i) {
        this.m = i;
        f2b.c("UnbindPresenter", " handleUserChoice, mUserChoice = " + this.m);
        int i2 = this.m;
        if ((i2 & 4) == 4) {
            this.m = i2 & (-5);
            x0();
        } else if ((i2 & 32) == 32) {
            this.m = i2 & (-33);
            y0();
        } else if ((i2 & 8) == 8) {
            this.m = i2 & (-9);
            D0();
        }
    }

    public final void z0(String str, String str2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ip4 ip4Var = lo4.managerApi;
        ip4Var.disconnectDeviceByMac(new DMPairParams(str2, str, "unbind"));
        ip4Var.deleteDeviceByMac(str2);
        Node nodeByMac = ip4Var.getNodeByMac(str2);
        if (nodeByMac != null) {
            ip4Var.a("unBond", nodeByMac, mvc.j.e);
        }
        f2b.c("UnbindPresenter", "disableUnbindDeviceTryConnect, mac: " + str2);
        kk3 kk3VarE = ur5.e(this.l);
        if (((Boolean) kk3VarE.a(new Function1() { // from class: com.oplus.aiunit.vision.nzn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((DeviceModel) obj).B4());
            }
        })).booleanValue()) {
            return;
        }
        f2b.c("UnbindPresenter", "removeDeviceBond and deletePairedInPhone");
        ip4Var.w(str2, str, "unbind");
        if (((Boolean) kk3VarE.a(new fsa())).booleanValue()) {
            return;
        }
        yx1.a.m(str2);
    }
}
