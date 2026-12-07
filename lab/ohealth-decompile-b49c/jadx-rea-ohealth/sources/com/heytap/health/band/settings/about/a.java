package com.heytap.health.band.settings.about;

import com.heytap.health.band.settings.about.AboutBandAdapter;
import com.heytap.health.devicemanager.processor.bean.AboutDeviceInfo;
import com.heytap.health.devicemanagerimpl.processor.DMLocalDeviceManager;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import com.op.proto.AboutWatchProto;
import com.oplus.aiunit.vision.bd1;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.e5;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.f5;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.kfh;
import com.oplus.aiunit.vision.lx5;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.nl0;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.t5c;
import com.oplus.aiunit.vision.wdd;
import com.oplus.aiunit.vision.xv5;
import com.oplus.aiunit.vision.yv0;
import com.oplus.aiunit.vision.z2h;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class a implements bd1 {
    public f5 i;
    public AboutBandActivity j;
    public String k;
    public int l = 1;
    public int m = 5;
    public t5c n = new b();

    /* renamed from: com.heytap.health.band.settings.about.a$a, reason: collision with other inner class name */
    public class C0316a implements xv5 {
        public C0316a() {
        }

        @Override // com.oplus.aiunit.vision.xv5
        public void a(DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
            e5 e5Var = new e5();
            if (dMProto$ConnectDeviceInfo != null) {
                e5Var.p(dMProto$ConnectDeviceInfo.getDeviceBtMac());
                e5Var.n(dMProto$ConnectDeviceInfo.getDeviceSn());
                e5Var.j(dMProto$ConnectDeviceInfo.getDeviceModel());
            }
            a.this.i.H7(e5Var);
        }
    }

    public class b extends t5c {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.t5c, com.oplus.aiunit.vision.agd
        public void b(int i, int i2, byte[] bArr) {
            if (i == a.this.l && i2 == 8) {
                f2b.c("AboutWatchPresenter", " AboutWatchInfo message time out ");
                a.this.j.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.i5
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.i.t();
                    }
                });
            }
        }

        @Override // com.oplus.aiunit.vision.t5c
        public void d(final AboutWatchProto.AboutWatchInfo aboutWatchInfo) {
            f2b.c("AboutWatchPresenter", " received AboutWatchInfo message");
            a.this.j.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.h5
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.s(aboutWatchInfo);
                }
            });
        }

        public final /* synthetic */ void s(AboutWatchProto.AboutWatchInfo aboutWatchInfo) {
            a.this.i.a0();
            a.this.u0(aboutWatchInfo);
        }

        public final /* synthetic */ void t() {
            a.this.r0();
        }
    }

    public class c extends yv0<List<AboutDeviceInfo>> {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.yv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void next(List<AboutDeviceInfo> list) {
            if (bwa.a(list)) {
                a.this.i.a0();
                f2b.c("AboutWatchPresenter", " getAboutWatchInfoFromDb device is empty");
                return;
            }
            for (AboutDeviceInfo aboutDeviceInfo : list) {
                if (a.this.k.equals(aboutDeviceInfo.getDeviceUniqueId())) {
                    f2b.c("AboutWatchPresenter", " UserBoundDevice:" + aboutDeviceInfo.toString());
                    a.this.t0(aboutDeviceInfo);
                }
            }
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            super.onError(th);
            a.this.i.a0();
            f2b.g("AboutWatchPresenter", "getAboutWatchInfoFromDb error!!!" + th.getMessage());
        }
    }

    public a(f5 f5Var, String str) {
        this.i = f5Var;
        this.j = (AboutBandActivity) f5Var;
        this.k = str;
    }

    public static /* synthetic */ List b(z2h z2hVar) {
        return (List) z2hVar.a(new ArrayList());
    }

    public List<AboutBandAdapter.a> N() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new AboutBandAdapter.a(0));
        arrayList.add(new AboutBandAdapter.a(1));
        arrayList.add(new AboutBandAdapter.a(3));
        if (nl0.f()) {
            return arrayList;
        }
        arrayList.add(new AboutBandAdapter.a(2));
        return arrayList;
    }

    public void f0() {
    }

    public final void r0() {
        ((wdd) DMLocalDeviceManager.a.E().n().e0(new g98() { // from class: com.oplus.aiunit.vision.g5
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return com.heytap.health.band.settings.about.a.b((z2h) obj);
            }
        }).D0(mqh.d()).h0(oc0.b()).P0(kfh.b(this.j))).subscribe(new c());
    }

    public void s0() {
        r0();
        lx5.z(this.k).A(new C0316a());
    }

    public final void t0(AboutDeviceInfo aboutDeviceInfo) {
        if (aboutDeviceInfo == null) {
            return;
        }
        f2b.c("AboutWatchPresenter", " updateAboutWatchFromDb");
        e5 e5Var = new e5();
        e5Var.g(aboutDeviceInfo.getDeviceName());
        e5Var.j(aboutDeviceInfo.getModel());
        e5Var.l(aboutDeviceInfo.getOsVersion());
        e5Var.o(aboutDeviceInfo.getVersionNumber());
        e5Var.i(aboutDeviceInfo.getKernelVersion());
        e5Var.d(aboutDeviceInfo.getAndroidVersion());
        e5Var.e(aboutDeviceInfo.getBasebandVersion());
        e5Var.m(aboutDeviceInfo.getRom());
        e5Var.k(aboutDeviceInfo.getOperator());
        e5Var.h(aboutDeviceInfo.getImei());
        e5Var.n(aboutDeviceInfo.getSerialNumber());
        e5Var.p(aboutDeviceInfo.getWirelessLanAddress());
        e5Var.f(aboutDeviceInfo.getDeviceUniqueId());
        this.i.a0();
        this.i.H7(e5Var);
    }

    public final void u0(AboutWatchProto.AboutWatchInfo aboutWatchInfo) {
        if (aboutWatchInfo == null) {
            return;
        }
        f2b.c("AboutWatchPresenter", " updateAboutWatchFromMessage");
        e5 e5Var = new e5();
        e5Var.g(aboutWatchInfo.getName());
        e5Var.j(aboutWatchInfo.getModel());
        e5Var.l(aboutWatchInfo.getOsVersion());
        e5Var.o(aboutWatchInfo.getSystemVersion());
        e5Var.i(aboutWatchInfo.getInternalVersion());
        e5Var.d(aboutWatchInfo.getAndroidVersion());
        e5Var.e(aboutWatchInfo.getBaseBandVersion());
        e5Var.m(aboutWatchInfo.getStorageSize());
        e5Var.k(aboutWatchInfo.getOperator());
        e5Var.h(aboutWatchInfo.getRm());
        e5Var.n(aboutWatchInfo.getSerial());
        e5Var.p(aboutWatchInfo.getMacAddress());
        e5Var.f(aboutWatchInfo.getBtAddress());
        this.i.a0();
        this.i.H7(e5Var);
    }
}
