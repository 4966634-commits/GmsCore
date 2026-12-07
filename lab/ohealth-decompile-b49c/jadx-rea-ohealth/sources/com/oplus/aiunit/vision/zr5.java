package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.jq9;
import com.oplus.aiunit.vision.wx5;
import com.oplus.wearable.linkservice.common.parcel.DeviceInfo;
import com.oplus.wearable.linkservice.sdk.OnResultCallback;
import com.oplus.wearable.linkservice.sdk.common.IRemoveBoundCallback;
import com.oplus.wearable.linkservice.sdk.common.ModuleInfo;
import com.oplus.wearable.linkservice.transport.gms.GMSProxy;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes12.dex */
public class zr5 implements hr9 {
    public static final zr5 i = new zr5();
    public jr9 c;
    public ir9 e;
    public Set<sy3> a = new CopyOnWriteArraySet();
    public Set<yw1> b = new CopyOnWriteArraySet();
    public sy3 f = new a();
    public xq9 g = new b();
    public wx5.b h = new c();
    public j0f d = j0f.a();

    public class a extends sy3 {

        /* renamed from: com.oplus.aiunit.vision.zr5$a$a, reason: collision with other inner class name */
        public class C0591a implements jq9.a {
            public final /* synthetic */ DeviceInfo a;

            public C0591a(DeviceInfo deviceInfo) {
                this.a = deviceInfo;
            }

            @Override // com.oplus.aiunit.vision.jq9.a
            public void a(int i) {
                r6p.b("DeviceConnectionManager2", "consult onFailed: " + i);
                zr5.this.disconnectDevice(this.a);
            }

            @Override // com.oplus.aiunit.vision.jq9.a
            public void b(ModuleInfo moduleInfo, ysn ysnVar) {
                r6p.a("DeviceConnectionManager2", "onSuccess: moduleInfo " + moduleInfo + ",transferConfig " + ysnVar);
                zr5.this.l(this.a);
            }
        }

        public a() {
        }

        @Override // com.oplus.aiunit.vision.sy3
        public void a(@NonNull DeviceInfo deviceInfo) {
            super.a(deviceInfo);
            jq9 jq9VarG = wz3.f().g(deviceInfo.getConnectedModuleInfo());
            if (jq9VarG == null) {
                zr5.this.l(deviceInfo);
            } else {
                jq9VarG.f(new C0591a(deviceInfo));
            }
        }

        @Override // com.oplus.aiunit.vision.sy3
        public void d(@NonNull DeviceInfo deviceInfo, int i) {
            super.d(deviceInfo, i);
            zr5.this.m(deviceInfo, i);
        }
    }

    public class b implements xq9 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.xq9
        public void a(@NonNull ModuleInfo moduleInfo, byte[] bArr, wo2<Void> wo2Var) {
            zr5.this.c.b(moduleInfo, bArr, wo2Var);
        }

        @Override // com.oplus.aiunit.vision.xq9
        public void b(@NonNull ModuleInfo moduleInfo, kz0 kz0Var) {
            Iterator it = zr5.this.b.iterator();
            while (it.hasNext()) {
                ((yw1) it.next()).a(moduleInfo, kz0Var);
            }
        }

        @Override // com.oplus.aiunit.vision.xq9
        public void c(@NonNull ModuleInfo moduleInfo, byte[] bArr, wo2<Void> wo2Var) {
            zr5.this.c.a(moduleInfo, bArr, wo2Var);
        }

        @Override // com.oplus.aiunit.vision.xq9
        public void d(@NonNull ModuleInfo moduleInfo, kz0 kz0Var) {
            if (wz3.f().b(moduleInfo, kz0Var)) {
                return;
            }
            Iterator it = zr5.this.b.iterator();
            while (it.hasNext()) {
                ((yw1) it.next()).b(moduleInfo, kz0Var);
            }
        }
    }

    public class c implements wx5.b {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.wx5.b
        public void a(ModuleInfo moduleInfo, byte[] bArr) {
            zr5.this.d.d(1, moduleInfo, bArr);
        }

        @Override // com.oplus.aiunit.vision.wx5.b
        public void b(ModuleInfo moduleInfo, byte[] bArr) {
            zr5.this.d.d(2, moduleInfo, bArr);
        }
    }

    public static hr9 k() {
        return i;
    }

    @Override // com.oplus.aiunit.vision.hr9
    public void a(yw1 yw1Var) {
        this.b.remove(yw1Var);
    }

    @Override // com.oplus.aiunit.vision.hr9
    public void b(sy3 sy3Var) {
        this.a.add(sy3Var);
    }

    @Override // com.oplus.aiunit.vision.hr9
    public void c(sy3 sy3Var) {
        this.a.remove(sy3Var);
    }

    @Override // com.oplus.aiunit.vision.ir9
    public void connectDevice(DeviceInfo deviceInfo, boolean z, boolean z2, byte[] bArr) {
        if (deviceInfo == null) {
            r6p.b("DeviceConnectionManager2", "enableDeviceConnection deviceInfo == null");
            return;
        }
        ModuleInfo mainModuleInfo = deviceInfo.getMainModuleInfo();
        if (xs3.e(mainModuleInfo.getConnectionType())) {
            ir9 ir9VarJ = j();
            if (ir9VarJ != null) {
                ir9VarJ.connectDevice(deviceInfo, z, z2, bArr);
                return;
            } else {
                r6p.d("DeviceConnectionManager2", "connectDevice: not support gms");
                return;
            }
        }
        if (z2) {
            wz3.f().j(deviceInfo, z2, bArr);
        }
        this.d.e(mainModuleInfo.getKey(), this.g);
        ModuleInfo stubModuleInfo = deviceInfo.getStubModuleInfo();
        if (stubModuleInfo != null) {
            this.d.e(stubModuleInfo.getKey(), this.g);
        }
        this.c.d(this.f);
        this.c.c(deviceInfo, z);
    }

    @Override // com.oplus.aiunit.vision.hr9
    public void d(yw1 yw1Var) {
        this.b.add(yw1Var);
    }

    @Override // com.oplus.aiunit.vision.ir9
    public void disconnectDevice(DeviceInfo deviceInfo) {
        if (deviceInfo == null) {
            r6p.b("DeviceConnectionManager2", "disconnectDevice deviceInfo == null");
            return;
        }
        ModuleInfo mainModuleInfo = deviceInfo.getMainModuleInfo();
        if (xs3.e(mainModuleInfo.getConnectionType())) {
            ir9 ir9VarJ = j();
            if (ir9VarJ != null) {
                ir9VarJ.disconnectDevice(deviceInfo);
                return;
            } else {
                r6p.d("DeviceConnectionManager2", "disconnectDevice: not support gms");
                return;
            }
        }
        this.c.disconnectDevice(deviceInfo);
        this.d.i(mainModuleInfo.getKey());
        ModuleInfo stubModuleInfo = deviceInfo.getStubModuleInfo();
        if (stubModuleInfo != null) {
            this.d.i(stubModuleInfo.getKey());
        }
    }

    @Override // com.oplus.aiunit.vision.ir9
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("DeviceConnectionManager2:");
        printWriter.println(" mConnectionStateListeners: " + this.a.size());
        printWriter.println(" mBtDataReceivingCallbacks: " + this.b.size());
        ir9 ir9VarJ = j();
        printWriter.println(" mGmsProxy: " + ir9VarJ);
        if (ir9VarJ != null) {
            ir9VarJ.dump(printWriter, strArr);
        }
    }

    @Override // com.oplus.aiunit.vision.ir9
    public void forgetDevice(DeviceInfo deviceInfo, IRemoveBoundCallback iRemoveBoundCallback) {
        ir9 ir9VarJ = j();
        if (ir9VarJ != null) {
            ir9VarJ.forgetDevice(deviceInfo, iRemoveBoundCallback);
            return;
        }
        r6p.d("DeviceConnectionManager2", "forgetDevice: not support gms");
        if (iRemoveBoundCallback != null) {
            try {
                iRemoveBoundCallback.onDeviceRemovalFailed("not support gms", -100);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ir9
    public void getBondNodesOfWearOS(OnResultCallback onResultCallback) {
        ir9 ir9VarJ = j();
        if (ir9VarJ != null) {
            ir9VarJ.getBondNodesOfWearOS(onResultCallback);
            return;
        }
        r6p.d("DeviceConnectionManager2", "getBondNodesOfWearOS: not support gms");
        try {
            onResultCallback.onFailure("not support gms");
        } catch (RemoteException unused) {
        }
    }

    @Override // com.oplus.aiunit.vision.ir9
    public void getConnectedNodesOfWearOS(OnResultCallback onResultCallback) {
        ir9 ir9VarJ = j();
        if (ir9VarJ != null) {
            ir9VarJ.getConnectedNodesOfWearOS(onResultCallback);
            return;
        }
        r6p.d("DeviceConnectionManager2", "getConnectedNodesOfWearOS: not support gms");
        try {
            onResultCallback.onFailure("not support");
        } catch (RemoteException unused) {
        }
    }

    @Override // com.oplus.aiunit.vision.ir9
    public DeviceInfo getDeviceInfoByNodeId(String str) {
        jr9 jr9Var = this.c;
        DeviceInfo deviceInfoByNodeId = jr9Var != null ? jr9Var.getDeviceInfoByNodeId(str) : null;
        if (deviceInfoByNodeId != null) {
            return deviceInfoByNodeId;
        }
        ir9 ir9VarJ = j();
        if (ir9VarJ != null) {
            return ir9VarJ.getDeviceInfoByNodeId(str);
        }
        r6p.d("DeviceConnectionManager2", "getDeviceInfoByNodeId: not support gms");
        return null;
    }

    @Override // com.oplus.aiunit.vision.ir9
    public String getNodeIdByMacCached(String str) {
        ir9 ir9VarJ = j();
        if (ir9VarJ != null) {
            return ir9VarJ.getNodeIdByMacCached(str);
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.ir9
    public void initialize(@NonNull Context context) {
        r6p.d("DeviceConnectionManager2", "initialize enter");
        if (this.c == null) {
            this.c = new wx5(context.getApplicationContext(), this.h);
        }
        nx1.i().l(context);
        ir9 ir9VarJ = j();
        if (ir9VarJ == null) {
            r6p.d("DeviceConnectionManager2", "initialize: not support gms");
        } else {
            r6p.d("DeviceConnectionManager2", "initialize: support gms");
            ir9VarJ.initialize(context);
        }
    }

    @Nullable
    public final synchronized ir9 j() {
        if (!nb8.b()) {
            return null;
        }
        if (this.e == null) {
            try {
                this.e = (ir9) GMSProxy.class.getConstructor(Set.class, Set.class).newInstance(this.a, this.b);
            } catch (ClassNotFoundException unused) {
                throw new RuntimeException("not found GMSProxy build config error?");
            } catch (Exception e) {
                r6p.b("DeviceConnectionManager2", "getGmsProxy: failed " + e);
            }
        }
        return this.e;
    }

    public final void l(DeviceInfo deviceInfo) {
        Iterator<sy3> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(deviceInfo);
        }
    }

    public final void m(DeviceInfo deviceInfo, int i2) {
        wz3.f().k(deviceInfo);
        zsn.e().h(deviceInfo);
        this.d.c(deviceInfo);
        Iterator<sy3> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().d(deviceInfo, i2);
        }
    }

    @Override // com.oplus.aiunit.vision.ir9
    public void release(@NonNull Context context) {
        ir9 ir9VarJ = j();
        if (ir9VarJ != null) {
            ir9VarJ.release(context);
        }
        this.c.release();
        nx1.i().p(context);
        nx1.h();
    }

    @Override // com.oplus.aiunit.vision.ir9
    public void sendData(ModuleInfo moduleInfo, kz0 kz0Var) {
        if (!xs3.e(moduleInfo.getConnectionType())) {
            this.d.h(1, moduleInfo, kz0Var);
            return;
        }
        ir9 ir9VarJ = j();
        if (ir9VarJ != null) {
            ir9VarJ.sendData(moduleInfo, kz0Var);
        } else {
            r6p.d("DeviceConnectionManager2", "sendData: not support gms");
        }
    }

    @Override // com.oplus.aiunit.vision.ir9
    public boolean sendMessage(ModuleInfo moduleInfo, kz0 kz0Var) {
        if (!xs3.e(moduleInfo.getConnectionType())) {
            return this.d.h(2, moduleInfo, kz0Var);
        }
        ir9 ir9VarJ = j();
        if (ir9VarJ != null) {
            return ir9VarJ.sendMessage(moduleInfo, kz0Var);
        }
        r6p.d("DeviceConnectionManager2", "sendMessage: not support gms");
        return false;
    }
}
