package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.oplus.wearable.linkservice.common.parcel.DeviceInfo;
import com.oplus.wearable.linkservice.sdk.common.ModuleInfo;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes12.dex */
public class wx5 extends f61 {
    public final Context c;
    public b d;
    public px3 f;
    public final Map<String, px3> e = new ConcurrentHashMap();
    public final Map<Integer, l2i> g = new ConcurrentHashMap();
    public gdc h = new a();

    public class a implements gdc {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.gdc
        public void a(DeviceInfo deviceInfo) {
            wx5.this.y(deviceInfo);
        }

        @Override // com.oplus.aiunit.vision.gdc
        public void b(ModuleInfo moduleInfo, byte[] bArr) {
            if (wx5.this.d != null) {
                wx5.this.d.a(moduleInfo, bArr);
            }
        }

        @Override // com.oplus.aiunit.vision.gdc
        public void c(ModuleInfo moduleInfo, byte[] bArr) {
            if (wx5.this.d != null) {
                wx5.this.d.b(moduleInfo, bArr);
            }
        }

        @Override // com.oplus.aiunit.vision.gdc
        public void d(DeviceInfo deviceInfo, int i) {
            wx5.this.q(deviceInfo, i);
        }

        @Override // com.oplus.aiunit.vision.gdc
        public void e(DeviceInfo deviceInfo) {
            wx5.this.p(deviceInfo);
        }
    }

    public interface b {
        void a(ModuleInfo moduleInfo, byte[] bArr);

        void b(ModuleInfo moduleInfo, byte[] bArr);
    }

    public wx5(Context context, b bVar) {
        this.c = context;
        this.d = bVar;
    }

    @Override // com.oplus.aiunit.vision.jr9
    public int a(ModuleInfo moduleInfo, byte[] bArr, wo2<Void> wo2Var) {
        if (moduleInfo == null) {
            r6p.b("DeviceInteractionImpl", "sendMessage deviceInfo == null ");
            return 200;
        }
        px3 px3VarV = v(moduleInfo);
        if (px3VarV != null) {
            return px3VarV.y(moduleInfo, bArr, wo2Var);
        }
        l2i l2iVarX = x(moduleInfo);
        if (l2iVarX == null) {
            r6p.b("DeviceInteractionImpl", "sendMessage: serverConnectionModule is null");
        } else {
            if (l2iVarX.a(moduleInfo)) {
                l2iVarX.f(moduleInfo, bArr, wo2Var);
                return 200;
            }
            r6p.b("DeviceInteractionImpl", "sendMessage: serverConnectionModule checkModule error " + moduleInfo);
        }
        r6p.a("DeviceInteractionImpl", "sendMessage device not find " + moduleInfo);
        return 200;
    }

    @Override // com.oplus.aiunit.vision.jr9
    public int b(ModuleInfo moduleInfo, byte[] bArr, wo2<Void> wo2Var) {
        if (moduleInfo == null) {
            r6p.a("DeviceInteractionImpl", "unpack deviceInfo == null ");
            return 200;
        }
        px3 px3VarV = v(moduleInfo);
        if (px3VarV != null) {
            return px3VarV.x(moduleInfo, bArr, wo2Var);
        }
        l2i l2iVarX = x(moduleInfo);
        if (l2iVarX != null && l2iVarX.a(moduleInfo)) {
            l2iVarX.e(moduleInfo, bArr, wo2Var);
        }
        return 200;
    }

    @Override // com.oplus.aiunit.vision.jr9
    public void c(DeviceInfo deviceInfo, boolean z) {
        if (deviceInfo == null) {
            r6p.b("DeviceInteractionImpl", "connectDevice: deviceInfo == null");
            return;
        }
        r6p.a("DeviceInteractionImpl", "connectDevice " + deviceInfo.getNodeId());
        px3 px3VarW = w(deviceInfo);
        px3VarW.z(z);
        px3VarW.B(deviceInfo);
        px3VarW.g();
        this.f = px3VarW;
    }

    @Override // com.oplus.aiunit.vision.jr9
    public void disconnectDevice(DeviceInfo deviceInfo) {
        if (deviceInfo == null) {
            r6p.a("DeviceInteractionImpl", "disconnectDevice deviceInfo == null ");
            return;
        }
        px3 px3VarU = u(deviceInfo);
        if (px3VarU != null) {
            px3VarU.i();
        }
    }

    @Override // com.oplus.aiunit.vision.jr9
    public DeviceInfo getDeviceInfoByNodeId(String str) {
        px3 px3Var = this.e.get(str);
        if (px3Var != null) {
            return px3Var.o();
        }
        Iterator<Map.Entry<Integer, l2i>> it = this.g.entrySet().iterator();
        while (it.hasNext()) {
            DeviceInfo deviceInfoC = it.next().getValue().c();
            if (deviceInfoC != null && TextUtils.equals(str, deviceInfoC.getNodeId())) {
                return deviceInfoC;
            }
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.f61, com.oplus.aiunit.vision.jr9
    public void release() {
        super.release();
        if (this.e.size() > 0) {
            Iterator<Map.Entry<String, px3>> it = this.e.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().w();
            }
            this.e.clear();
        }
        if (this.g.size() > 0) {
            Iterator<Map.Entry<Integer, l2i>> it2 = this.g.entrySet().iterator();
            while (it2.hasNext()) {
                it2.next().getValue().d();
            }
            this.g.clear();
        }
    }

    public final px3 t(DeviceInfo deviceInfo) {
        if (deviceInfo == null) {
            return null;
        }
        return new px3(this.c, deviceInfo);
    }

    public final px3 u(DeviceInfo deviceInfo) {
        if (deviceInfo == null) {
            return null;
        }
        return this.e.get(deviceInfo.getNodeId());
    }

    public final px3 v(ModuleInfo moduleInfo) {
        if (moduleInfo == null) {
            return null;
        }
        return this.e.get(moduleInfo.getNodeId());
    }

    @NonNull
    public final px3 w(@NonNull DeviceInfo deviceInfo) {
        px3 px3VarU;
        synchronized (this.e) {
            try {
                px3VarU = u(deviceInfo);
                if (px3VarU == null) {
                    px3VarU = t(deviceInfo);
                    this.e.put(deviceInfo.getNodeId(), px3VarU);
                    px3VarU.v(this.h);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return px3VarU;
    }

    public final l2i x(ModuleInfo moduleInfo) {
        return this.g.get(Integer.valueOf(moduleInfo.getConnectionType()));
    }

    public final void y(DeviceInfo deviceInfo) {
        o(deviceInfo);
    }
}
