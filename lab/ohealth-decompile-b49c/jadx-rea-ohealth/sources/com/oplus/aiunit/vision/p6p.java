package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.oplus.wearable.linkservice.common.parcel.DeviceInfo;
import com.oplus.wearable.linkservice.sdk.common.ModuleInfo;
import java.io.PrintWriter;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes12.dex */
public class p6p {
    public static p6p f;
    public Context b;
    public Handler c;
    public final HashMap<String, DeviceInfo> a = new HashMap<>();
    public Set<String> d = new HashSet();
    public final sy3 e = new a();

    public class a extends sy3 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.sy3
        public void a(@NonNull DeviceInfo deviceInfo) {
            p6p.this.m(deviceInfo);
        }

        @Override // com.oplus.aiunit.vision.sy3
        public void d(@NonNull DeviceInfo deviceInfo, int i) {
            p6p.this.n(deviceInfo, i);
        }
    }

    public static p6p k() {
        p6p p6pVar;
        synchronized (p6p.class) {
            try {
                if (f == null) {
                    f = new p6p();
                }
                p6pVar = f;
            } catch (Throwable th) {
                throw th;
            }
        }
        return p6pVar;
    }

    public final void c(@NonNull DeviceInfo deviceInfo) {
        synchronized (this.a) {
            try {
                if (e(deviceInfo.getMainModuleInfo()) || e(deviceInfo.getStubModuleInfo())) {
                    this.a.put(deviceInfo.getNodeId(), deviceInfo);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean d(ModuleInfo moduleInfo, String str) {
        if (moduleInfo == null) {
            return false;
        }
        return TextUtils.equals(moduleInfo.getMacAddress(), str);
    }

    public final boolean e(ModuleInfo moduleInfo) {
        return moduleInfo != null && moduleInfo.getState() == 2;
    }

    public void f(DeviceInfo deviceInfo) {
        this.d.remove(deviceInfo.getNodeId());
    }

    public void g(PrintWriter printWriter, String[] strArr) {
        synchronized (this.a) {
            try {
                printWriter.println("WearableDeviceManager:");
                printWriter.println("  mDeviceMap:" + this.a.size());
                for (Map.Entry<String, DeviceInfo> entry : this.a.entrySet()) {
                    printWriter.println("    " + entry.getKey() + " -> " + entry.getValue().dump());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ModuleInfo h(String str) {
        DeviceInfo deviceInfoI;
        if (TextUtils.isEmpty(str) || (deviceInfoI = i(str)) == null) {
            return null;
        }
        ModuleInfo stubModuleInfo = deviceInfoI.getStubModuleInfo();
        ModuleInfo mainModuleInfo = deviceInfoI.getMainModuleInfo();
        if (stubModuleInfo != null && (TextUtils.equals(stubModuleInfo.getMacAddress(), str) || (stubModuleInfo.getState() == 2 && mainModuleInfo != null && TextUtils.equals(mainModuleInfo.getMacAddress(), str)))) {
            return stubModuleInfo;
        }
        if (mainModuleInfo == null || !TextUtils.equals(mainModuleInfo.getMacAddress(), str)) {
            return null;
        }
        return mainModuleInfo;
    }

    public final DeviceInfo i(@NonNull String str) {
        synchronized (this.a) {
            try {
                if (this.a.containsKey(str)) {
                    return this.a.get(str);
                }
                Iterator<Map.Entry<String, DeviceInfo>> it = this.a.entrySet().iterator();
                while (it.hasNext()) {
                    DeviceInfo value = it.next().getValue();
                    if (d(value.getMainModuleInfo(), str) || d(value.getStubModuleInfo(), str)) {
                        return value;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Collection<DeviceInfo> j() {
        Collection<DeviceInfo> collectionValues;
        synchronized (this.a) {
            collectionValues = this.a.values();
        }
        return collectionValues;
    }

    public void l(Context context) {
        this.b = context;
        if (this.c == null) {
            this.c = new Handler(context.getMainLooper());
        }
        p();
        ive.c(context, "connected_device_info");
    }

    public final void m(DeviceInfo deviceInfo) {
        r6p.d("WearableDeviceManager", "onDeviceConnected: DEVICE-CONNECT " + d7b.a(deviceInfo.getNodeId()));
        c(deviceInfo);
        h46.h().l(deviceInfo.getNodeId());
        t6p.l().r(deviceInfo);
    }

    public final void n(DeviceInfo deviceInfo, int i) {
        r6p.d("WearableDeviceManager", "onDeviceConnected: DEVICE-DISCONNECT " + d7b.a(deviceInfo.getNodeId()));
        r(deviceInfo);
        h46.h().m(deviceInfo.getNodeId());
        t6p.l().s(deviceInfo, i);
    }

    public void o(DeviceInfo deviceInfo) {
        this.d.add(deviceInfo.getNodeId());
    }

    public final void p() {
        zr5.k().b(this.e);
    }

    public void q() {
        synchronized (this.a) {
            this.a.clear();
        }
        synchronized (p6p.class) {
            f = null;
        }
        s();
        this.c = null;
    }

    public final void r(@NonNull DeviceInfo deviceInfo) {
        synchronized (this.a) {
            try {
                if (!e(deviceInfo.getMainModuleInfo()) && !e(deviceInfo.getStubModuleInfo())) {
                    this.a.remove(deviceInfo.getNodeId());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void s() {
        zr5.k().c(this.e);
    }
}
