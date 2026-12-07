package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.oplus.wearable.linkservice.common.parcel.DeviceInfo;
import com.oplus.wearable.linkservice.sdk.common.ModuleInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes12.dex */
public class wz3 {
    public static volatile wz3 d;
    public kq9 b;
    public List<Integer> c = new ArrayList();
    public Map<String, Map<String, jq9>> a = new ConcurrentHashMap();

    public wz3() {
        this.c.add(1);
        this.c.add(21);
        this.c.add(22);
        this.c.add(21);
        this.c.add(24);
        this.c.add(25);
        this.c.add(36);
        this.c.add(37);
    }

    public static wz3 f() {
        if (d == null) {
            synchronized (wz3.class) {
                try {
                    if (d == null) {
                        d = new wz3();
                    }
                } finally {
                }
            }
        }
        return d;
    }

    public void a(ModuleInfo moduleInfo, jq9 jq9Var) {
        if (moduleInfo == null) {
            r6p.d("ConsultHelperManager", "addIConsultHelper: moduleInfo == null");
            return;
        }
        Map<String, jq9> concurrentHashMap = this.a.get(moduleInfo.getNodeId());
        if (concurrentHashMap == null) {
            concurrentHashMap = new ConcurrentHashMap<>();
        }
        concurrentHashMap.put(moduleInfo.getKey(), jq9Var);
        this.a.put(moduleInfo.getNodeId(), concurrentHashMap);
    }

    public boolean b(ModuleInfo moduleInfo, kz0 kz0Var) {
        if (kz0Var == null || moduleInfo == null || kz0Var.f()) {
            return false;
        }
        byte[] bArrC = kz0Var.c();
        if (bArrC.length >= 2) {
            byte b = bArrC[0];
            int i = bArrC[1] & 127;
            r6p.a("ConsultHelperManager", "checkDataIsConsultData: serviceId " + ((int) b) + ",commandId" + i);
            if (b == 1 && this.c.contains(Integer.valueOf(i))) {
                r6p.d("ConsultHelperManager", "checkDataIsConsultData internal command: serviceId " + ((int) b) + ",commandId" + i);
                jq9 jq9VarE = e(moduleInfo);
                if (jq9VarE == null || !jq9VarE.e()) {
                    r6p.b("ConsultHelperManager", "checkDataIsConsultData: consultHelper " + jq9VarE);
                } else {
                    jq9VarE.a(bArrC);
                }
                return true;
            }
        }
        return false;
    }

    public final synchronized void c(String str) {
        if (TextUtils.isEmpty(str)) {
            r6p.b("ConsultHelperManager", "clearConsultHelper: nodeId == null");
        } else {
            d(this.a.get(str));
            this.a.remove(str);
        }
    }

    public final synchronized void d(Map<String, jq9> map) {
        if (map == null) {
            return;
        }
        try {
            Iterator<Map.Entry<String, jq9>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().b();
            }
            map.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized jq9 e(ModuleInfo moduleInfo) {
        if (moduleInfo == null) {
            return null;
        }
        Map<String, jq9> map = this.a.get(moduleInfo.getNodeId());
        if (map == null) {
            return null;
        }
        return map.get(moduleInfo.getKey());
    }

    public synchronized jq9 g(ModuleInfo moduleInfo) {
        jq9 jq9VarE = e(moduleInfo);
        if (jq9VarE == null) {
            kq9 kq9Var = this.b;
            if (kq9Var == null) {
                r6p.k("ConsultHelperManager", "getOrCreateConsultHelper: mIConsultHelperFactory == null");
                return null;
            }
            jq9VarE = kq9Var.a(moduleInfo);
            a(moduleInfo, jq9VarE);
        }
        return jq9VarE;
    }

    public synchronized void h(kq9 kq9Var) {
        this.b = kq9Var;
    }

    public synchronized jq9 i(ModuleInfo moduleInfo) {
        if (moduleInfo == null) {
            r6p.d("ConsultHelperManager", "removeIConsultHelper: moduleInfo == null");
            return null;
        }
        Map<String, jq9> map = this.a.get(moduleInfo.getNodeId());
        if (map == null) {
            return null;
        }
        jq9 jq9VarRemove = map.remove(moduleInfo.getKey());
        if (map.size() == 0) {
            this.a.remove(moduleInfo.getNodeId());
        }
        return jq9VarRemove;
    }

    public synchronized void j(DeviceInfo deviceInfo, boolean z, byte[] bArr) {
        if (deviceInfo == null) {
            r6p.d("ConsultHelperManager", "setConsultHelperBondAndKey: deviceInfo == null");
            return;
        }
        ModuleInfo mainModuleInfo = deviceInfo.getMainModuleInfo();
        jq9 jq9VarE = e(mainModuleInfo);
        jq9 jq9VarE2 = e(deviceInfo.getStubModuleInfo());
        if ((jq9VarE == null || !jq9VarE.e()) && (jq9VarE2 == null || !jq9VarE2.e())) {
            c(deviceInfo.getNodeId());
        } else {
            r6p.k("ConsultHelperManager", "setConsultHelperBondAndKey: consulting not clear");
        }
        if (mainModuleInfo != null) {
            jq9 jq9VarG = g(mainModuleInfo);
            if (jq9VarG != null) {
                jq9VarG.c(z);
                jq9VarG.d(bArr);
            } else {
                r6p.d("ConsultHelperManager", "setConsultHelperBondAndKey: consultHelper == null");
            }
        } else {
            r6p.d("ConsultHelperManager", "setConsultHelperBondAndKey: mainModuleInfo == null");
        }
        ModuleInfo stubModuleInfo = deviceInfo.getStubModuleInfo();
        if (stubModuleInfo != null) {
            jq9 jq9VarG2 = g(stubModuleInfo);
            if (jq9VarG2 != null) {
                jq9VarG2.c(z);
                jq9VarG2.d(bArr);
            } else {
                r6p.d("ConsultHelperManager", "setConsultHelperBondAndKey:stub consultHelper == null");
            }
        } else {
            r6p.d("ConsultHelperManager", "setConsultHelperBondAndKey: stubModuleInfo == null");
        }
    }

    public synchronized void k(DeviceInfo deviceInfo) {
        r6p.a("ConsultHelperManager", "stopConsult: ");
        if (deviceInfo == null) {
            r6p.k("ConsultHelperManager", "stopConsult: deviceInfo == null");
        } else {
            c(deviceInfo.getNodeId());
        }
    }

    public synchronized void l(ModuleInfo moduleInfo) {
        if (moduleInfo == null) {
            return;
        }
        if (moduleInfo.getState() != 3) {
            return;
        }
        jq9 jq9VarE = e(moduleInfo);
        if (jq9VarE != null) {
            r6p.d("ConsultHelperManager", "stopConsult: " + d7b.a(moduleInfo.getMacAddress()));
            jq9VarE.b();
            i(moduleInfo);
        }
    }
}
