package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.oplus.wearable.linkservice.common.parcel.DeviceInfo;
import com.oplus.wearable.linkservice.sdk.common.ModuleInfo;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes12.dex */
public class zsn {
    public static volatile zsn c;
    public final Map<String, ysn> a = new ConcurrentHashMap();
    public final Map<String, a> b = new ConcurrentHashMap();

    public interface a {
        void a(@NonNull ModuleInfo moduleInfo, ysn ysnVar);
    }

    public static zsn e() {
        if (c == null) {
            synchronized (zsn.class) {
                try {
                    if (c == null) {
                        c = new zsn();
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public synchronized void a(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            r6p.k("TransferConfigManager", "addConfig: mac == null");
            return;
        }
        r6p.a("TransferConfigManager", "updateConfig: " + d7b.a(str) + ",mtu = " + i);
        ysn ysnVar = this.a.get(str);
        if (ysnVar == null) {
            ysnVar = new ysn();
            ysnVar.f(10);
            ysnVar.h(i);
            ysnVar.g(i);
        } else {
            ysnVar.g(i);
            ysnVar.h(i);
        }
        this.a.put(str, ysnVar);
    }

    public synchronized ysn b(ModuleInfo moduleInfo) {
        jx6 jx6VarA;
        jx6 jx6VarA2;
        if (moduleInfo == null) {
            r6p.k("TransferConfigManager", "getConfig: moduleInfo == null");
            return null;
        }
        ysn ysnVar = this.a.get(moduleInfo.getMacAddress());
        if (ysnVar != null) {
            if (!moduleInfo.isMainModule() && (jx6VarA = ysnVar.a()) != null) {
                jx6VarA.e(yuh.g().i(moduleInfo.getNodeId()));
                r6p.a("TransferConfigManager", "getConfig: newKey");
            }
            return ysnVar;
        }
        ysn ysnVarC = c(moduleInfo);
        if (!moduleInfo.isMainModule() && (jx6VarA2 = ysnVarC.a()) != null) {
            jx6VarA2.e(yuh.g().i(moduleInfo.getNodeId()));
            r6p.a("TransferConfigManager", "getConfig: newKey with default config");
        }
        k(moduleInfo, ysnVarC);
        return ysnVarC;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005a A[Catch: all -> 0x0017, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x000c, B:10:0x0019, B:20:0x0046, B:21:0x0050, B:22:0x005a), top: B:27:0x0001 }] */
    @NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized ysn c(ModuleInfo moduleInfo) {
        ysn ysnVar = new ysn();
        if (moduleInfo == null) {
            ysnVar.g(20);
            ysnVar.h(20);
            ysnVar.f(10);
            return ysnVar;
        }
        r6p.a("TransferConfigManager", "getDefaultConfig: " + moduleInfo.getConnectionType());
        int connectionType = moduleInfo.getConnectionType();
        if (connectionType == 1) {
            ysnVar.g(5000);
            ysnVar.h(5000);
            ysnVar.f(0);
        } else if (connectionType == 2 || connectionType == 3) {
            ysnVar.g(20);
            ysnVar.h(20);
            ysnVar.f(10);
        } else if (connectionType != 4 && connectionType != 5) {
            ysnVar.g(20);
            ysnVar.h(20);
            ysnVar.f(10);
        }
        return ysnVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062 A[Catch: all -> 0x000a, TRY_LEAVE, TryCatch #0 {, blocks: (B:5:0x0004, B:10:0x000c, B:12:0x0017, B:15:0x0022, B:25:0x004e, B:26:0x0058, B:27:0x0062), top: B:32:0x0002 }] */
    @NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized ysn d(ModuleInfo moduleInfo, int i) {
        if (i == 1) {
            return c(moduleInfo);
        }
        ysn ysnVar = new ysn();
        if (moduleInfo == null) {
            ysnVar.g(20);
            ysnVar.h(20);
            ysnVar.f(10);
            return ysnVar;
        }
        r6p.a("TransferConfigManager", "getDefaultConfigCompact: " + moduleInfo.getConnectionType());
        int connectionType = moduleInfo.getConnectionType();
        if (connectionType == 1) {
            ysnVar.g(5940);
            ysnVar.h(990);
            ysnVar.f(0);
        } else if (connectionType == 2 || connectionType == 3) {
            ysnVar.g(20);
            ysnVar.h(20);
            ysnVar.f(10);
        } else if (connectionType != 4 && connectionType != 5) {
            ysnVar.g(20);
            ysnVar.h(20);
            ysnVar.f(10);
        }
        return ysnVar;
    }

    public synchronized ysn f(ModuleInfo moduleInfo, int i) {
        if (moduleInfo != null) {
            if (!TextUtils.isEmpty(moduleInfo.getMacAddress())) {
                ysn ysnVar = this.a.get(moduleInfo.getMacAddress());
                if (ysnVar != null) {
                    return ysnVar;
                }
                return d(moduleInfo, i);
            }
        }
        return d(moduleInfo, i);
    }

    public void g(ModuleInfo moduleInfo, a aVar) {
        if (moduleInfo == null) {
            r6p.k("TransferConfigManager", "registerOnTransferConfigChangeListener: moduleInfo == null");
        } else {
            this.b.put(moduleInfo.getMacAddress(), aVar);
        }
    }

    public void h(DeviceInfo deviceInfo) {
        if (deviceInfo == null) {
            return;
        }
        i(deviceInfo.getMainModuleInfo());
        i(deviceInfo.getStubModuleInfo());
    }

    public synchronized void i(ModuleInfo moduleInfo) {
        if (moduleInfo == null) {
            return;
        }
        this.a.remove(moduleInfo.getMacAddress());
    }

    public void j(ModuleInfo moduleInfo) {
        if (moduleInfo == null) {
            r6p.k("TransferConfigManager", "unregisterOnTransferConfigChangeListener: moduleInfo == null");
        } else {
            this.b.remove(moduleInfo.getMacAddress());
        }
    }

    public synchronized void k(ModuleInfo moduleInfo, ysn ysnVar) {
        if (moduleInfo == null) {
            r6p.k("TransferConfigManager", "updateConfig: moduleInfo == null");
            return;
        }
        r6p.a("TransferConfigManager", "updateConfig: " + d7b.a(moduleInfo.getMacAddress()) + ",config = " + ysnVar.toString());
        this.a.put(moduleInfo.getMacAddress(), ysnVar);
        a aVar = this.b.get(moduleInfo.getMacAddress());
        if (aVar != null) {
            aVar.a(moduleInfo, ysnVar);
        }
    }
}
