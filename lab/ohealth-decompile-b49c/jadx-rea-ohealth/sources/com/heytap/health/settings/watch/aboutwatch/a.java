package com.heytap.health.settings.watch.aboutwatch;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.processor.bean.AboutDeviceInfo;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicemanagerimpl.processor.DMLocalDeviceManager;
import com.heytap.health.settings.watch.aboutwatch.AboutWatchAdapter;
import com.op.proto.AboutWatchProto;
import com.oplus.aiunit.vision.bd1;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.d5c;
import com.oplus.aiunit.vision.es5;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.kfh;
import com.oplus.aiunit.vision.kp4;
import com.oplus.aiunit.vision.kq4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.mz0;
import com.oplus.aiunit.vision.o5;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.p5;
import com.oplus.aiunit.vision.pn4;
import com.oplus.aiunit.vision.s5c;
import com.oplus.aiunit.vision.tq5;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.wdd;
import com.oplus.aiunit.vision.yv0;
import com.oplus.aiunit.vision.z2h;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class a implements bd1 {
    public p5 i;
    public AboutWatchActivity j;
    public mz0 k;
    public String l;
    public String m;
    public final s5c n;

    /* renamed from: com.heytap.health.settings.watch.aboutwatch.a$a, reason: collision with other inner class name */
    public class C0380a implements kp4 {
        public C0380a() {
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void a(@NonNull String str, @NonNull MessageEvent messageEvent) {
            try {
                final AboutWatchProto.AboutWatchInfo from = AboutWatchProto.AboutWatchInfo.parseFrom(messageEvent.getData());
                f2b.c("AboutWatchPresenter", " received AboutWatchInfo message:" + from);
                a.this.v0(from);
                a.this.j.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.s5
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.i.d(from);
                    }
                });
            } catch (Exception e) {
                gp4.b("AboutWatchPresenter", "parse error " + e.getMessage());
                a.this.t0();
            }
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void b(@NonNull DMCallException dMCallException) {
            gp4.b("AboutWatchPresenter", "onError " + dMCallException.getMessage());
            a.this.t0();
        }

        public final /* synthetic */ void d(AboutWatchProto.AboutWatchInfo aboutWatchInfo) {
            String btAddress = aboutWatchInfo.getBtAddress();
            if (btAddress == null || !TextUtils.equals(btAddress.toUpperCase(), a.this.l.toUpperCase())) {
                return;
            }
            a.this.i.a0();
            a.this.y0(aboutWatchInfo);
        }
    }

    public class b extends s5c {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.s5c, com.oplus.aiunit.vision.zfd
        public void b(int i, int i2, byte[] bArr) {
            if (i == 1 && i2 == 20) {
                f2b.c("AboutWatchPresenter", " AboutWatchInfo message time out ");
                a.this.j.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.u5
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.i.w();
                    }
                });
            }
        }

        @Override // com.oplus.aiunit.vision.s5c
        public void d(final AboutWatchProto.AboutWatchInfo aboutWatchInfo) {
            if (aboutWatchInfo == null) {
                f2b.v("AboutWatchPresenter", "notifyAboutWatchInfoReceived null");
                return;
            }
            f2b.c("AboutWatchPresenter", " received AboutWatchInfo message " + aboutWatchInfo.toString());
            a.this.j.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.t5
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.v(aboutWatchInfo);
                }
            });
        }

        public final /* synthetic */ void v(AboutWatchProto.AboutWatchInfo aboutWatchInfo) {
            String btAddress = aboutWatchInfo.getBtAddress();
            if (btAddress == null || !TextUtils.equals(btAddress.toUpperCase(), a.this.l.toUpperCase())) {
                a.this.t0();
                return;
            }
            a.this.i.a0();
            a.this.y0(aboutWatchInfo);
            a.this.v0(aboutWatchInfo);
        }

        public final /* synthetic */ void w() {
            a.this.t0();
        }
    }

    public class c extends yv0<List<AboutDeviceInfo>> {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.yv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void next(List<AboutDeviceInfo> list) {
            f2b.c("AboutWatchPresenter", " db result size:" + list.size());
            if (bwa.a(list)) {
                a.this.i.a0();
                return;
            }
            for (AboutDeviceInfo aboutDeviceInfo : list) {
                if (TextUtils.equals(a.this.l, aboutDeviceInfo.getDeviceUniqueId())) {
                    f2b.c("AboutWatchPresenter", " UserBoundDevice:" + aboutDeviceInfo.toString());
                    a.this.x0(aboutDeviceInfo);
                }
            }
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            super.onError(th);
            f2b.g("AboutWatchPresenter", "getAboutWatchInfoFromDb error!!!" + th.getMessage());
            a.this.i.a0();
        }
    }

    public a(p5 p5Var, Bundle bundle) {
        b bVar = new b();
        this.n = bVar;
        this.i = p5Var;
        this.j = (AboutWatchActivity) p5Var;
        this.m = bundle.getString("settingsDeviceMacType");
        this.l = bundle.getString("settingsDeviceMac");
        mz0 mz0VarH = mz0.h();
        this.k = mz0VarH;
        mz0VarH.k(this.j);
        this.k.l(1, bVar);
    }

    public static /* synthetic */ List b(DeviceModel deviceModel) {
        ArrayList arrayList = new ArrayList();
        if (deviceModel.J7()) {
            arrayList.add(new AboutWatchAdapter.b(0));
            arrayList.add(new AboutWatchAdapter.b(1));
            arrayList.add(new AboutWatchAdapter.b(2));
            arrayList.add(new AboutWatchAdapter.b(12));
            arrayList.add(new AboutWatchAdapter.b(4));
            arrayList.add(new AboutWatchAdapter.b(11));
        } else if (deviceModel.j8() || deviceModel.I7() || deviceModel.D8(es5.BaseDevice.a.b.c)) {
            arrayList.add(new AboutWatchAdapter.b(0));
            if (deviceModel.D8(es5.BaseDevice.a.b.c)) {
                arrayList.add(new AboutWatchAdapter.b(2));
                arrayList.add(new AboutWatchAdapter.b(3));
                arrayList.add(new AboutWatchAdapter.b(4));
            }
            arrayList.add(new AboutWatchAdapter.b(16));
            arrayList.add(new AboutWatchAdapter.b(12));
        } else {
            arrayList.add(new AboutWatchAdapter.b(0));
            arrayList.add(new AboutWatchAdapter.b(1));
            arrayList.add(new AboutWatchAdapter.b(2));
            arrayList.add(new AboutWatchAdapter.b(3));
            arrayList.add(new AboutWatchAdapter.b(4));
            arrayList.add(new AboutWatchAdapter.b(5));
            arrayList.add(new AboutWatchAdapter.b(6));
            if (deviceModel.S7()) {
                arrayList.add(new AboutWatchAdapter.b(7));
            }
            arrayList.add(new AboutWatchAdapter.b(8));
            arrayList.add(new AboutWatchAdapter.b(10));
            arrayList.add(new AboutWatchAdapter.b(11));
            arrayList.add(new AboutWatchAdapter.b(12));
        }
        arrayList.add(new AboutWatchAdapter.b(13));
        if (deviceModel.R7()) {
            arrayList.add(new AboutWatchAdapter.b(17));
            arrayList.add(new AboutWatchAdapter.b(18));
        }
        arrayList.add(new AboutWatchAdapter.b(14));
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t0() {
        ((wdd) DMLocalDeviceManager.a.E().n().e0(new g98() { // from class: com.oplus.aiunit.vision.q5
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return com.heytap.health.settings.watch.aboutwatch.a.u((z2h) obj);
            }
        }).D0(mqh.d()).h0(oc0.b()).P0(kfh.b(this.j))).subscribe(new c());
    }

    public static /* synthetic */ List u(z2h z2hVar) {
        return (List) z2hVar.a(new ArrayList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x0(AboutDeviceInfo aboutDeviceInfo) {
        if (aboutDeviceInfo == null) {
            return;
        }
        f2b.c("AboutWatchPresenter", " updateAboutWatchFromDb");
        o5 o5Var = new o5();
        o5Var.p(aboutDeviceInfo.getDeviceName());
        o5Var.s(aboutDeviceInfo.getModel());
        o5Var.u(aboutDeviceInfo.getOsVersion());
        o5Var.x(aboutDeviceInfo.getVersionNumber());
        o5Var.r(aboutDeviceInfo.getKernelVersion());
        o5Var.m(aboutDeviceInfo.getAndroidVersion());
        o5Var.n(aboutDeviceInfo.getBasebandVersion());
        o5Var.v(aboutDeviceInfo.getRom());
        o5Var.t(aboutDeviceInfo.getOperator());
        o5Var.q(aboutDeviceInfo.getImei());
        o5Var.w(aboutDeviceInfo.getSerialNumber());
        o5Var.z(aboutDeviceInfo.getWirelessLanAddress());
        o5Var.o(aboutDeviceInfo.getBluetoothAddress());
        o5Var.y("OPPO Watch");
        this.i.a0();
        this.i.X3(o5Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y0(AboutWatchProto.AboutWatchInfo aboutWatchInfo) {
        if (aboutWatchInfo == null) {
            return;
        }
        f2b.c("AboutWatchPresenter", " updateAboutWatchFromMessage");
        o5 o5Var = new o5();
        o5Var.p(aboutWatchInfo.getName());
        o5Var.s(aboutWatchInfo.getModel());
        o5Var.u(aboutWatchInfo.getOsVersion());
        o5Var.x(aboutWatchInfo.getSystemVersion());
        o5Var.r(aboutWatchInfo.getInternalVersion());
        o5Var.m(aboutWatchInfo.getAndroidVersion());
        o5Var.n(aboutWatchInfo.getBaseBandVersion());
        if (TextUtils.isEmpty(aboutWatchInfo.getUsingSpace())) {
            o5Var.v(aboutWatchInfo.getStorageSize());
        } else {
            o5Var.v(aboutWatchInfo.getStorageSize() + "-" + aboutWatchInfo.getUsingSpace());
        }
        o5Var.t(aboutWatchInfo.getOperator());
        o5Var.q(aboutWatchInfo.getRm());
        o5Var.w(aboutWatchInfo.getSerial());
        o5Var.z(aboutWatchInfo.getMacAddress());
        o5Var.o(aboutWatchInfo.getBtAddress());
        o5Var.y(aboutWatchInfo.getWatchModel());
        this.i.a0();
        this.i.X3(o5Var);
    }

    public List<AboutWatchAdapter.b> N() {
        return (List) ur5.e(this.m).a(new Function1() { // from class: com.oplus.aiunit.vision.r5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return com.heytap.health.settings.watch.aboutwatch.a.b((DeviceModel) obj);
            }
        });
    }

    public void f0() {
        this.k.B(1, this.n);
    }

    public final boolean u0() {
        UserDeviceInfo userDeviceInfoF;
        return (this.l == null || (userDeviceInfoF = lo4.managerApi.f(tq5.a.c)) == null || !UserDeviceInfo.isSameDevice(userDeviceInfoF, this.l) || !userDeviceInfoF.isConnect() || userDeviceInfoF.isConnectBLE()) ? false : true;
    }

    public final void v0(AboutWatchProto.AboutWatchInfo aboutWatchInfo) {
        if (aboutWatchInfo == null) {
            return;
        }
        AboutDeviceInfo aboutDeviceInfo = new AboutDeviceInfo();
        aboutDeviceInfo.setDeviceUniqueId(this.l);
        aboutDeviceInfo.setDeviceName(aboutWatchInfo.getName());
        aboutDeviceInfo.setModel(aboutWatchInfo.getModel());
        aboutDeviceInfo.setOsVersion(aboutWatchInfo.getOsVersion());
        aboutDeviceInfo.setVersionNumber(aboutWatchInfo.getSystemVersion());
        aboutDeviceInfo.setKernelVersion(aboutWatchInfo.getInternalVersion());
        aboutDeviceInfo.setAndroidVersion(aboutWatchInfo.getAndroidVersion());
        aboutDeviceInfo.setBasebandVersion(aboutWatchInfo.getBaseBandVersion());
        if (TextUtils.isEmpty(aboutWatchInfo.getUsingSpace())) {
            aboutDeviceInfo.setRom(aboutWatchInfo.getStorageSize());
        } else {
            aboutDeviceInfo.setRom(aboutWatchInfo.getStorageSize() + "-" + aboutWatchInfo.getUsingSpace());
        }
        aboutDeviceInfo.setOperator(aboutWatchInfo.getOperator());
        aboutDeviceInfo.setImei(aboutWatchInfo.getRm());
        aboutDeviceInfo.setSerialNumber(aboutWatchInfo.getSerial());
        aboutDeviceInfo.setWirelessLanAddress(aboutWatchInfo.getMacAddress());
        aboutDeviceInfo.setBluetoothAddress(aboutWatchInfo.getBtAddress());
        aboutDeviceInfo.setNodeId(this.k.j(aboutWatchInfo.getBtAddress()));
        DMLocalDeviceManager.a.M(aboutDeviceInfo);
    }

    public void w0() {
        this.i.Y();
        if (!u0()) {
            t0();
            return;
        }
        MessageEvent messageEventB = d5c.b(this.l);
        pn4 pn4Var = lo4.deviceMultiple.callApi;
        tq5.a aVar = tq5.a.c;
        pn4Var.i(aVar, lo4.managerApi.p(aVar), messageEventB, new C0380a(), kq4.c.a, 10000L, 0);
    }
}
