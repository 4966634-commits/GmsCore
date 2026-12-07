package com.oplus.aiunit.vision;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import androidx.annotation.NonNull;
import com.heytap.accessory.utils.XmlReader;
import com.oplus.aiunit.vision.xv9;
import com.oplus.wearable.linkservice.common.parcel.DeviceInfo;
import com.oplus.wearable.linkservice.sdk.common.ModuleInfo;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes12.dex */
public class px3 {
    public final Context a;
    public DeviceInfo b;
    public volatile boolean f;
    public volatile boolean g;
    public volatile boolean h;
    public volatile boolean i;
    public Set<gdc> c = new CopyOnWriteArraySet();
    public Map<String, rp5> d = new ConcurrentHashMap();
    public Map<String, xv9> e = new ConcurrentHashMap();
    public oy5 j = new a();
    public xv9.a k = new b();

    public class a implements oy5 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.oy5
        public void a(rp5 rp5Var, int i) {
            r6p.a("ConnectionModule", "onDisconnected: device=" + rp5Var + " reason=" + i);
            xv9 xv9VarP = px3.this.p(rp5Var.l());
            if (xv9VarP != null) {
                xv9VarP.a(rp5Var, i);
            } else {
                px3.this.s(rp5Var, i);
            }
        }

        @Override // com.oplus.aiunit.vision.oy5
        public void b(rp5 rp5Var) {
            r6p.a("ConnectionModule", "onConnected: device=" + rp5Var);
            xv9 xv9VarP = px3.this.p(rp5Var.l());
            if (xv9VarP != null) {
                xv9VarP.b(rp5Var);
            } else {
                px3.this.q(rp5Var);
            }
        }

        @Override // com.oplus.aiunit.vision.oy5
        public void c(rp5 rp5Var) {
            r6p.a("ConnectionModule", "onConnecting: device=" + rp5Var);
            px3.this.r(rp5Var);
        }

        @Override // com.oplus.aiunit.vision.oy5
        public void d(rp5 rp5Var, byte[] bArr) {
            Iterator it = px3.this.c.iterator();
            while (it.hasNext()) {
                ((gdc) it.next()).b(rp5Var.l(), bArr);
            }
        }

        @Override // com.oplus.aiunit.vision.oy5
        public void e(rp5 rp5Var, byte[] bArr) {
            Iterator it = px3.this.c.iterator();
            while (it.hasNext()) {
                ((gdc) it.next()).c(rp5Var.l(), bArr);
            }
        }
    }

    public class b implements xv9.a {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.xv9.a
        public void a(rp5 rp5Var, int i) {
            px3.this.s(rp5Var, i);
        }

        @Override // com.oplus.aiunit.vision.xv9.a
        public void b(rp5 rp5Var) {
            px3.this.q(rp5Var);
        }
    }

    public px3(Context context, @NonNull DeviceInfo deviceInfo) {
        this.a = context.getApplicationContext();
        this.b = deviceInfo;
    }

    public final void A(ModuleInfo moduleInfo, int i) {
        if (moduleInfo != null) {
            moduleInfo.setState(i);
        }
    }

    public synchronized void B(DeviceInfo deviceInfo) {
        if (deviceInfo == null) {
            return;
        }
        try {
            if (!k(deviceInfo.getMainModuleInfo(), this.b.getMainModuleInfo())) {
                f(this.b.getMainModuleInfo());
                this.b.setMainModuleInfo(deviceInfo.getMainModuleInfo());
                deviceInfo.getMainModuleInfo().setMainModule(true);
            }
            if (!k(deviceInfo.getStubModuleInfo(), this.b.getStubModuleInfo())) {
                f(this.b.getStubModuleInfo());
                this.b.setStubModuleInfo(deviceInfo.getStubModuleInfo());
                if (deviceInfo.getStubModuleInfo() != null) {
                    deviceInfo.getStubModuleInfo().setMainModule(false);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void f(ModuleInfo moduleInfo) {
        if (moduleInfo == null) {
            return;
        }
        try {
            rp5 rp5VarN = n(moduleInfo);
            if (rp5VarN != null) {
                rp5VarN.w();
                this.d.remove(moduleInfo.getKey());
            }
            xv9 xv9VarP = p(moduleInfo);
            if (xv9VarP != null) {
                xv9VarP.release();
                this.e.remove(moduleInfo.getKey());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void g() {
        this.i = false;
        u(this.b.getMainModuleInfo());
        u(this.b.getStubModuleInfo());
        if (l() == 2) {
            r6p.a("ConnectionModule", "connect: is connected ignore");
        } else {
            this.g = h(this.b.getStubModuleInfo());
            this.f = h(this.b.getMainModuleInfo());
        }
    }

    public final synchronized boolean h(ModuleInfo moduleInfo) {
        if (moduleInfo == null) {
            return false;
        }
        r6p.a("ConnectionModule", "connect: moduleInfo = " + moduleInfo);
        rp5 rp5VarN = n(moduleInfo);
        p(moduleInfo);
        if (rp5VarN == null) {
            r6p.a("ConnectionModule", "connect: device == null");
            return false;
        }
        rp5VarN.n = true;
        rp5VarN.g();
        return true;
    }

    public void i() {
        this.i = true;
        this.f = false;
        this.g = false;
        j(this.b.getMainModuleInfo());
        j(this.b.getStubModuleInfo());
    }

    public final void j(ModuleInfo moduleInfo) {
        if (moduleInfo == null) {
            return;
        }
        r6p.a("ConnectionModule", "disconnect: moduleInfo = " + moduleInfo);
        rp5 rp5VarN = n(moduleInfo);
        xv9 xv9VarP = p(moduleInfo);
        if (xv9VarP != null) {
            xv9VarP.stop();
        }
        if (rp5VarN != null) {
            rp5VarN.h();
        }
    }

    public final boolean k(ModuleInfo moduleInfo, ModuleInfo moduleInfo2) {
        if (moduleInfo == null || moduleInfo2 == null) {
            return false;
        }
        return moduleInfo.equals(moduleInfo2);
    }

    public int l() {
        int iM = m(this.b.getMainModuleInfo());
        int iM2 = m(this.b.getStubModuleInfo());
        int i = 2;
        if (iM != 2 && iM2 != 2) {
            i = 1;
            if (iM != 1 && iM2 != 1) {
                i = 4;
                if (iM != 4 && iM2 != 4) {
                    return 3;
                }
            }
        }
        return i;
    }

    public final int m(ModuleInfo moduleInfo) {
        rp5 rp5VarN = n(moduleInfo);
        if (rp5VarN != null) {
            return rp5VarN.k();
        }
        return 3;
    }

    public final synchronized rp5 n(ModuleInfo moduleInfo) {
        if (moduleInfo == null) {
            return null;
        }
        return this.d.get(moduleInfo.getKey());
    }

    public DeviceInfo o() {
        return this.b;
    }

    public final xv9 p(ModuleInfo moduleInfo) {
        if (moduleInfo == null) {
            return null;
        }
        String nodeId = moduleInfo.getNodeId();
        xv9 xe5Var = this.e.get(moduleInfo.getKey());
        if (xe5Var == null && t()) {
            xe5Var = xs3.c(moduleInfo.getConnectionType()) ? new xe5("BR", 0, true, nodeId) : new xe5(XmlReader.TRANSPORT_BLE, this.b.getBleRetryCount(), false, nodeId);
            this.e.put(moduleInfo.getKey(), xe5Var);
        }
        return xe5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a6 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(rp5 rp5Var) {
        boolean z;
        xv9 xv9VarP;
        r6p.a("ConnectionModule", "handleConnected: mIsLastStateConnected =" + rp5Var.m + ",mIsActiveConnect = " + rp5Var.n);
        this.f = false;
        this.g = false;
        if (k(rp5Var.l(), this.b.getMainModuleInfo())) {
            A(this.b.getMainModuleInfo(), 2);
            j(this.b.getStubModuleInfo());
        } else {
            if (!k(rp5Var.l(), this.b.getStubModuleInfo())) {
                z = false;
                xv9VarP = p(rp5Var.l());
                if (xv9VarP != null) {
                    xv9VarP.stop();
                }
                if (z) {
                    return;
                }
                if (rp5Var.n || !rp5Var.m) {
                    rp5Var.n = false;
                    rp5Var.m = true;
                    Iterator<gdc> it = this.c.iterator();
                    while (it.hasNext()) {
                        it.next().a(o());
                    }
                    return;
                }
                return;
            }
            A(this.b.getStubModuleInfo(), 2);
            j(this.b.getMainModuleInfo());
        }
        z = true;
        xv9VarP = p(rp5Var.l());
        if (xv9VarP != null) {
        }
        if (z) {
        }
    }

    public final void r(rp5 rp5Var) {
        r6p.a("ConnectionModule", "handleConnecting: mIsLastStateConnected =" + rp5Var.m + ",mIsActiveConnect = " + rp5Var.n);
        if (k(rp5Var.l(), this.b.getMainModuleInfo())) {
            A(this.b.getMainModuleInfo(), 1);
        } else if (k(rp5Var.l(), this.b.getStubModuleInfo())) {
            A(this.b.getStubModuleInfo(), 1);
        }
        if (rp5Var.n) {
            Iterator<gdc> it = this.c.iterator();
            while (it.hasNext()) {
                it.next().e(o());
            }
        }
    }

    public final void s(rp5 rp5Var, int i) {
        ModuleInfo mainModuleInfo;
        rp5 rp5VarN;
        r6p.a("ConnectionModule", "handleDisconnected: mIsLastStateConnected =" + rp5Var.m + ",mIsActiveConnect = " + rp5Var.n);
        int iM = 3;
        if (k(rp5Var.l(), this.b.getMainModuleInfo())) {
            this.f = false;
            A(this.b.getMainModuleInfo(), 3);
            iM = m(this.b.getStubModuleInfo());
            mainModuleInfo = this.b.getStubModuleInfo();
        } else if (k(rp5Var.l(), this.b.getStubModuleInfo())) {
            this.g = false;
            A(this.b.getStubModuleInfo(), 3);
            iM = m(this.b.getMainModuleInfo());
            mainModuleInfo = this.b.getMainModuleInfo();
        } else {
            mainModuleInfo = null;
        }
        r6p.a("ConnectionModule", "handleDisconnected: otherModuleState " + iM + " ,mIsActiveDisconnect " + this.i);
        if (iM == 2) {
            rp5Var.A(true);
            return;
        }
        xv9 xv9VarP = p(rp5Var.l());
        if (xv9VarP != null && t()) {
            xv9VarP.start();
        }
        if (!this.i && (rp5VarN = n(mainModuleInfo)) != null && rp5VarN.r()) {
            rp5VarN.A(false);
            xv9 xv9VarP2 = p(mainModuleInfo);
            r6p.a("ConnectionModule", "handleDisconnected: otherRetryStrategy =" + xv9VarP2 + ",otherModule = " + mainModuleInfo);
            if (xv9VarP2 != null && t()) {
                xv9VarP2.start();
            }
        }
        if (this.f || this.g) {
            return;
        }
        if (rp5Var.n || rp5Var.m) {
            rp5Var.n = false;
            rp5Var.m = false;
            Iterator<gdc> it = this.c.iterator();
            while (it.hasNext()) {
                it.next().d(o(), i);
            }
        }
    }

    public boolean t() {
        return this.h;
    }

    public final synchronized void u(ModuleInfo moduleInfo) {
        if (moduleInfo == null) {
            return;
        }
        r6p.a("ConnectionModule", "prepareConnect: moduleInfo = " + moduleInfo);
        if (!BluetoothAdapter.checkBluetoothAddress(moduleInfo.getMacAddress())) {
            r6p.a("ConnectionModule", "prepareConnect: error mac = " + moduleInfo.getMacAddress() + " , deviceInfo = " + this.b);
            return;
        }
        rp5 rp5VarN = n(moduleInfo);
        if (rp5VarN == null) {
            if (xs3.b(moduleInfo.getConnectionType())) {
                rp5VarN = new zb8(this.a, moduleInfo, this.b.getBleConnectTimeout());
                rp5VarN.v(this.j);
                this.d.put(moduleInfo.getKey(), rp5VarN);
            } else if (xs3.c(moduleInfo.getConnectionType())) {
                rp5VarN = new uy0(this.a, moduleInfo);
                rp5VarN.v(this.j);
                this.d.put(moduleInfo.getKey(), rp5VarN);
            }
        }
        xv9 xv9VarP = p(moduleInfo);
        if (xv9VarP != null) {
            xv9VarP.stop();
            xv9VarP.c(rp5VarN);
            xv9VarP.setOnConnectChangeHoldListener(this.k);
        }
    }

    public void v(gdc gdcVar) {
        this.c.add(gdcVar);
    }

    public synchronized void w() {
        try {
            this.c.clear();
            Iterator<Map.Entry<String, rp5>> it = this.d.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().w();
            }
            this.d.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    public int x(ModuleInfo moduleInfo, byte[] bArr, wo2<Void> wo2Var) {
        rp5 rp5VarN = n(moduleInfo);
        if (rp5VarN != null) {
            return rp5VarN.y(bArr, wo2Var);
        }
        return 200;
    }

    public int y(ModuleInfo moduleInfo, byte[] bArr, wo2<Void> wo2Var) {
        rp5 rp5VarN = n(moduleInfo);
        if (rp5VarN != null) {
            return rp5VarN.z(bArr, wo2Var);
        }
        return 200;
    }

    public synchronized void z(boolean z) {
        try {
            this.h = z;
            this.b.setAuto(z);
            if (!t()) {
                Iterator<Map.Entry<String, xv9>> it = this.e.entrySet().iterator();
                while (it.hasNext()) {
                    it.next().getValue().release();
                }
                this.e.clear();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
