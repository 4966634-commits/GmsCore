package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.oplus.wearable.linkservice.common.parcel.DeviceInfo;
import com.oplus.wearable.linkservice.sdk.common.ModuleInfo;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public class j0f {
    public static volatile j0f c;
    public final Map<String, h0f> a = new HashMap();
    public HashMap<String, xq9> b = new HashMap<>();

    public static j0f a() {
        if (c == null) {
            synchronized (j0f.class) {
                try {
                    if (c == null) {
                        c = new j0f();
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public final h0f b(ModuleInfo moduleInfo) {
        h0f h0fVar;
        if (moduleInfo == null) {
            r6p.b("ProcessorManager", "getProcessor: moduleInfo == null");
            return null;
        }
        String key = moduleInfo.getKey();
        h0f h0fVar2 = this.a.get(key);
        if (h0fVar2 != null) {
            return h0fVar2;
        }
        synchronized (this.a) {
            try {
                h0fVar = this.a.get(key);
                if (h0fVar == null) {
                    h0fVar = new h0f(moduleInfo);
                    this.a.put(key, h0fVar);
                    h0fVar.h(this.b.get(key));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return h0fVar;
    }

    public void c(DeviceInfo deviceInfo) {
        ModuleInfo mainModuleInfo = deviceInfo.getMainModuleInfo();
        if (mainModuleInfo != null) {
            g(mainModuleInfo.getKey());
        }
        ModuleInfo stubModuleInfo = deviceInfo.getStubModuleInfo();
        if (stubModuleInfo != null) {
            g(stubModuleInfo.getKey());
        }
    }

    public void d(int i, ModuleInfo moduleInfo, byte[] bArr) {
        h0f h0fVarB = b(moduleInfo);
        if (h0fVarB != null) {
            h0fVarB.f(i, bArr);
        }
    }

    public void e(String str, @NonNull xq9 xq9Var) {
        this.b.put(str, xq9Var);
    }

    public void f(ModuleInfo moduleInfo) {
        if (moduleInfo != null) {
            g(moduleInfo.getKey());
        }
    }

    public final void g(String str) {
        h0f h0fVar = this.a.get(str);
        if (h0fVar != null) {
            h0fVar.g();
            this.a.remove(str);
        }
    }

    public boolean h(int i, ModuleInfo moduleInfo, kz0 kz0Var) {
        h0f h0fVarB = b(moduleInfo);
        if (h0fVarB != null) {
            return h0fVarB.i(i, kz0Var);
        }
        r6p.b("ProcessorManager", "unpack: processor is null:" + moduleInfo);
        kz0Var.a(new Throwable(), -1, "processor is null");
        return false;
    }

    public void i(String str) {
        this.b.remove(str);
    }
}
