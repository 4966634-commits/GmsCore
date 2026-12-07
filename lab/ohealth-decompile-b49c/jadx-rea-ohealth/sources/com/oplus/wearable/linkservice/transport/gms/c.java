package com.oplus.wearable.linkservice.transport.gms;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.kz0;
import com.oplus.aiunit.vision.nb8;
import com.oplus.aiunit.vision.r6p;
import com.oplus.aiunit.vision.rp5;
import com.oplus.aiunit.vision.we5;
import com.oplus.aiunit.vision.xs3;
import com.oplus.aiunit.vision.yv9;
import com.oplus.wearable.linkservice.common.parcel.DeviceInfo;
import com.oplus.wearable.linkservice.sdk.common.ModuleInfo;
import com.oplus.wearable.linkservice.transport.gms.GMSProxy;

/* loaded from: classes12.dex */
public class c {
    public String a;
    public GMSProxy.d b;
    public GMSProxy.c c;
    public com.oplus.wearable.linkservice.transport.gms.a d;
    public com.oplus.wearable.linkservice.transport.gms.b e;
    public DeviceInfo f;
    public Context g;
    public we5 j;
    public we5 k;
    public boolean h = false;
    public boolean i = true;
    public boolean l = false;
    public f m = new a();
    public e n = new b();

    public class a implements f {
        public a() {
        }

        @Override // com.oplus.wearable.linkservice.transport.gms.c.f
        public void a(@NonNull ModuleInfo moduleInfo, @NonNull kz0 kz0Var) {
            if (c.this.f == null) {
                r6p.b(c.this.a, "onMessageReceived: DeviceInfo is Null] ");
            } else {
                c.this.b.a(moduleInfo, kz0Var);
            }
        }

        @Override // com.oplus.wearable.linkservice.transport.gms.c.f
        public void b(@NonNull ModuleInfo moduleInfo, @NonNull kz0 kz0Var) {
            if (c.this.f == null) {
                r6p.b(c.this.a, "onFileReceived: DeviceInfo is Null] ");
            } else {
                c.this.b.b(moduleInfo, kz0Var);
            }
        }
    }

    public class b implements e {
        public b() {
        }

        @Override // com.oplus.wearable.linkservice.transport.gms.c.e
        public void a(@NonNull ModuleInfo moduleInfo, int i) {
            if (c.this.f == null) {
                r6p.b(c.this.a, "onDisconnected: DeviceInfo is Null");
                return;
            }
            ModuleInfo stubModuleInfo = c.this.f.getStubModuleInfo();
            if (xs3.e(i)) {
                ModuleInfo mainModuleInfo = c.this.f.getMainModuleInfo();
                mainModuleInfo.setState(3);
                Bundle extra = mainModuleInfo.getExtra();
                if (extra == null) {
                    extra = new Bundle();
                }
                extra.putString("WearOsNodeId", com.oplus.wearable.linkservice.transport.gms.e.d().g(mainModuleInfo.getMacAddress()));
                mainModuleInfo.setExtra(extra);
                c.this.d.t(c.this.i);
                if (!c.this.i) {
                    c.this.j.b(null, -1);
                }
            } else {
                stubModuleInfo.setState(3);
                if (!c.this.i) {
                    c.this.k.b(null, -1);
                }
            }
            boolean z = c.this.f.getMainModuleInfo().getState() != 2;
            if (stubModuleInfo != null) {
                z &= stubModuleInfo.getState() != 2;
            }
            r6p.d(c.this.a, "onDisconnected: mRetryHasStart=" + c.this.l + " isActiveDisconnect=" + c.this.i + " disconnect=" + z);
            if (!c.this.l && !c.this.i && z) {
                c.this.l = true;
                c.this.j.g();
                c.this.k.g();
            }
            c.this.s();
        }

        @Override // com.oplus.wearable.linkservice.transport.gms.c.e
        public void b(@NonNull ModuleInfo moduleInfo, int i) {
            if (c.this.f == null) {
                r6p.b(c.this.a, "onConnected: DeviceInfo is Null");
                return;
            }
            r6p.b(c.this.a, "OnBleConnectionChangedListener onConnected");
            if (xs3.e(i)) {
                ModuleInfo mainModuleInfo = c.this.f.getMainModuleInfo();
                mainModuleInfo.setState(2);
                Bundle extra = mainModuleInfo.getExtra();
                if (extra == null) {
                    extra = new Bundle();
                }
                extra.putString("WearOsNodeId", com.oplus.wearable.linkservice.transport.gms.e.d().g(mainModuleInfo.getMacAddress()));
                mainModuleInfo.setExtra(extra);
                c.this.d.l();
                ModuleInfo stubModuleInfo = c.this.f.getStubModuleInfo();
                if (stubModuleInfo != null) {
                    stubModuleInfo.setState(3);
                }
                c.this.e.C();
            } else {
                c.this.f.getStubModuleInfo().setState(2);
                c.this.e.r();
                c.this.f.getMainModuleInfo().setState(3);
            }
            c.this.j.i();
            c.this.k.i();
            c.this.l = false;
            c.this.r();
        }
    }

    /* renamed from: com.oplus.wearable.linkservice.transport.gms.c$c, reason: collision with other inner class name */
    public class C0605c implements yv9.a {
        public C0605c() {
        }

        @Override // com.oplus.aiunit.vision.yv9.a
        public void a(rp5 rp5Var, int i) {
            c.this.j.g();
        }
    }

    public class d implements yv9.a {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.yv9.a
        public void a(rp5 rp5Var, int i) {
            c.this.k.g();
        }
    }

    public interface e {
        void a(@NonNull ModuleInfo moduleInfo, int i);

        void b(@NonNull ModuleInfo moduleInfo, int i);
    }

    public interface f {
        void a(@NonNull ModuleInfo moduleInfo, @NonNull kz0 kz0Var);

        void b(@NonNull ModuleInfo moduleInfo, @NonNull kz0 kz0Var);
    }

    public c(@NonNull Context context, @NonNull DeviceInfo deviceInfo) {
        this.a = "DCWrapper";
        this.g = context;
        this.f = deviceInfo;
        String nodeId = deviceInfo.getNodeId();
        this.a += ":" + (nodeId != null ? nodeId.substring(nodeId.length() - 5) : nodeId);
        String str = this.a + "#" + Integer.toHexString(hashCode());
        this.a = str;
        r6p.d(str, "create DeviceConnectionWrapper " + deviceInfo.dump() + " " + deviceInfo.getMainModuleInfo() + " " + deviceInfo.getStubModuleInfo());
    }

    public void m(boolean z, boolean z2) {
        if (this.f == null || this.g == null) {
            r6p.b(this.a, "connectDevice deviceInfo is Null");
            return;
        }
        if (!this.h) {
            this.i = false;
            if (!this.l) {
                this.e.q(z);
                this.d.k(z);
                return;
            }
            this.k.i();
            this.j.i();
            this.d.t(this.i);
            this.k.g();
            this.j.g();
            return;
        }
        r6p.d(this.a, "connect: Device is also Connected");
        r6p.a(this.a, "connect: " + this.e);
        r6p.a(this.a, "connect: " + this.d);
    }

    public void n() {
        if (this.f == null || this.g == null) {
            r6p.b(this.a, "connectDevice deviceInfo is Null");
            return;
        }
        this.i = true;
        this.l = false;
        this.e.r();
        this.d.l();
    }

    public void o() {
        this.h = false;
        r6p.d(this.a, "forgetDevice: mIsConnected=" + this.h);
        this.k.i();
        this.j.i();
    }

    public DeviceInfo p() {
        return this.f;
    }

    public void q() {
        this.j = new we5("GMS@" + Integer.toHexString(hashCode()));
        this.k = new we5("BLE@" + Integer.toHexString(hashCode()));
        com.oplus.wearable.linkservice.transport.gms.b bVar = new com.oplus.wearable.linkservice.transport.gms.b(this.g, this.f.getMainModuleInfo());
        this.e = bVar;
        bVar.E(this.m);
        this.e.registerConnectionChangedListener(this.n);
        this.e.t();
        this.j.f(this.e);
        this.j.setOnConnectChangeHoldListener(new C0605c());
        com.oplus.wearable.linkservice.transport.gms.a aVar = new com.oplus.wearable.linkservice.transport.gms.a(this.g, this.f.getNodeId(), this.f.getStubModuleInfo());
        this.d = aVar;
        aVar.p(this.m);
        this.d.registerConnectionChangedListener(this.n);
        this.d.m();
        this.k.f(this.d);
        this.k.setOnConnectChangeHoldListener(new d());
    }

    public final void r() {
        r6p.d(this.a, "notifyConnected: ");
        this.h = true;
        r6p.d(this.a, "notifyConnected: mIsConnected=" + this.h);
        this.c.a(this.f);
    }

    public void registerDeviceConnectionChangedListener(@NonNull GMSProxy.c cVar) {
        this.c = cVar;
    }

    public final void s() {
        ModuleInfo mainModuleInfo = this.f.getMainModuleInfo();
        ModuleInfo stubModuleInfo = this.f.getStubModuleInfo();
        if (mainModuleInfo.getState() != 3) {
            r6p.k(this.a, "notifyDisconnected: main is " + mainModuleInfo.getState());
            return;
        }
        if (stubModuleInfo == null) {
            this.h = false;
            this.c.b(this.f);
            r6p.d(this.a, "notifyDisconnected: sub=null mIsConnected=" + this.h);
            return;
        }
        if (!(stubModuleInfo.getState() == 3) && !(stubModuleInfo.getState() == 0)) {
            r6p.b(this.a, "notifyDisconnected: sub state " + stubModuleInfo.getState());
            return;
        }
        this.h = false;
        this.c.b(this.f);
        r6p.d(this.a, "notifyDisconnected: sub!=null mIsConnected=" + this.h);
    }

    public void t(@NonNull GMSProxy.d dVar) {
        this.b = dVar;
    }

    public void u() {
        r6p.d(this.a, "release: " + d7b.a(p().getNodeId()));
        this.e.F();
        this.e.N();
        this.e.M();
        this.j.c();
        this.d.q();
        this.d.x();
        this.d.w();
        this.k.c();
    }

    public void v(@NonNull ModuleInfo moduleInfo, @NonNull kz0 kz0Var) {
        int connectionType = moduleInfo.getConnectionType();
        if (xs3.e(connectionType)) {
            r6p.d(this.a, "sendData: to Br");
            this.e.H(moduleInfo, kz0Var);
        }
        if (xs3.b(connectionType)) {
            r6p.d(this.a, "sendData: to Ble");
            this.d.r(moduleInfo, kz0Var);
        }
    }

    public boolean w(@NonNull ModuleInfo moduleInfo, @NonNull kz0 kz0Var) {
        int connectionType = moduleInfo.getConnectionType();
        if (xs3.e(connectionType)) {
            r6p.d(this.a, "sendData: to Br");
            return this.e.I(moduleInfo, kz0Var);
        }
        if (!xs3.b(connectionType)) {
            return false;
        }
        r6p.d(this.a, "[sendData] to Ble");
        return this.d.s(moduleInfo, kz0Var);
    }

    public void x() {
        this.b = null;
    }

    public void y() {
        this.c = null;
    }

    public synchronized void z(DeviceInfo deviceInfo) {
        if (deviceInfo == null) {
            r6p.d(this.a, "updateDeviceInfo: deviceInfo is Null");
            return;
        }
        if (!nb8.a(this.f.getMainModuleInfo(), deviceInfo.getMainModuleInfo())) {
            this.e.K(deviceInfo.getMainModuleInfo());
            this.f.setMainModuleInfo(deviceInfo.getMainModuleInfo());
        }
        if (!nb8.a(this.f.getStubModuleInfo(), deviceInfo.getStubModuleInfo())) {
            this.d.u(deviceInfo.getStubModuleInfo());
            this.f.setStubModuleInfo(deviceInfo.getStubModuleInfo());
        }
        ModuleInfo mainModuleInfo = this.f.getMainModuleInfo();
        ModuleInfo stubModuleInfo = this.f.getStubModuleInfo();
        r6p.a(this.a, "updateDeviceInfo: mDeviceInfo:" + mainModuleInfo + " " + stubModuleInfo);
    }
}
