package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.oplus.wearable.linkservice.common.parcel.DeviceInfo;
import com.oplus.wearable.linkservice.sdk.common.ModuleInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes12.dex */
public class yuh {
    public static volatile yuh d;
    public Map<String, byte[]> a = new ConcurrentHashMap();
    public final Object b = new Object();
    public final Object c = new Object();

    public static yuh g() {
        if (d == null) {
            synchronized (yuh.class) {
                try {
                    if (d == null) {
                        d = new yuh();
                    }
                } finally {
                }
            }
        }
        return d;
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            r6p.d("SecurityManager", "mac address empty");
        } else {
            this.a.remove(str);
            xua.c().b(str);
        }
    }

    public byte[] b(byte[] bArr, byte[] bArr2, String str) {
        return c(bArr, bArr2, null, str);
    }

    public byte[] c(byte[] bArr, byte[] bArr2, byte[] bArr3, String str) {
        if (bArr2 == null) {
            r6p.b("SecurityManager", "decrypt: key == null can not decrypt");
            return null;
        }
        if (bArr == null || bArr.length == 0) {
            r6p.b("SecurityManager", "decrypt: data == null");
            return null;
        }
        synchronized (this.c) {
            xp9 xp9VarA = v63.a(str);
            if (xp9VarA == null) {
                r6p.b("SecurityManager", "decrypt: Cipher is null");
                return null;
            }
            try {
                return xp9VarA.b(bArr, bArr2, bArr3);
            } catch (IllegalArgumentException e) {
                r6p.b("SecurityManager", "encrypt: error " + e.getMessage());
                return null;
            }
        }
    }

    public byte[] d(byte[] bArr, byte[] bArr2, String str) {
        return e(bArr, bArr2, null, str);
    }

    public byte[] e(byte[] bArr, byte[] bArr2, byte[] bArr3, String str) {
        if (bArr2 == null) {
            r6p.b("SecurityManager", "encrypt: key == null can not encrypt");
            return null;
        }
        if (bArr == null || bArr.length == 0) {
            r6p.b("SecurityManager", "encrypt: data == null");
            return null;
        }
        synchronized (this.b) {
            xp9 xp9VarA = v63.a(str);
            if (xp9VarA == null) {
                r6p.b("SecurityManager", "encrypt: Cipher is null");
                return null;
            }
            try {
                return xp9VarA.a(bArr, bArr2, bArr3);
            } catch (IllegalArgumentException e) {
                r6p.b("SecurityManager", "encrypt: error " + e.getMessage());
                return null;
            }
        }
    }

    public byte[] f(long j, long j2, String str) {
        r6p.a("SecurityManager", "time1:" + j + " time2:" + j2);
        xp9 xp9VarA = v63.a(str);
        if (xp9VarA == null) {
            return null;
        }
        return xp9VarA.c(j, j2);
    }

    public List<DeviceInfo> h() {
        List<sx5> listF = xua.c().f();
        ArrayList arrayList = new ArrayList();
        for (sx5 sx5Var : listF) {
            DeviceInfo deviceInfo = new DeviceInfo();
            deviceInfo.setNodeId(sx5Var.e());
            ModuleInfo moduleInfo = new ModuleInfo();
            moduleInfo.setNodeId(sx5Var.e());
            moduleInfo.setConnectionType(sx5Var.d());
            moduleInfo.setMacAddress(sx5Var.c());
            deviceInfo.setMainModuleInfo(moduleInfo);
            moduleInfo.setMainModule(true);
            if (!TextUtils.isEmpty(sx5Var.g())) {
                ModuleInfo moduleInfo2 = new ModuleInfo();
                moduleInfo2.setNodeId(sx5Var.e());
                moduleInfo2.setConnectionType(sx5Var.h());
                moduleInfo2.setMacAddress(sx5Var.g());
                deviceInfo.setStubModuleInfo(moduleInfo2);
                moduleInfo2.setMainModule(false);
            }
            arrayList.add(deviceInfo);
        }
        return arrayList;
    }

    public byte[] i(String str) {
        byte[] bArr = !TextUtils.isEmpty(str) ? this.a.get(str) : null;
        if (bArr != null) {
            return bArr;
        }
        sx5 sx5VarG = xua.c().g(str);
        r6p.a("SecurityManager", "queryKey: nodeId " + d7b.a(str));
        if (sx5VarG == null || TextUtils.isEmpty(sx5VarG.a())) {
            return bArr;
        }
        byte[] bArrB = im8.b(sx5VarG.a());
        this.a.put(str, bArrB);
        return bArrB;
    }

    public void j(String str, byte[] bArr) {
        if (TextUtils.isEmpty(str)) {
            r6p.d("SecurityManager", "mac address empty");
            return;
        }
        if (bArr == null) {
            r6p.d("SecurityManager", "key is empty");
            bArr = new byte[0];
        }
        r6p.a("SecurityManager", "saveKey: nodeId " + d7b.a(str));
        DeviceInfo deviceInfoByNodeId = zr5.k().getDeviceInfoByNodeId(str);
        if (deviceInfoByNodeId == null) {
            r6p.b("SecurityManager", "saveKey: deviceInfo == null");
            return;
        }
        this.a.put(str, bArr);
        sx5 sx5Var = new sx5();
        sx5Var.m(deviceInfoByNodeId.getNodeId());
        ModuleInfo mainModuleInfo = deviceInfoByNodeId.getMainModuleInfo();
        if (mainModuleInfo != null) {
            sx5Var.k(mainModuleInfo.getMacAddress());
            sx5Var.l(mainModuleInfo.getConnectionType());
        }
        ModuleInfo stubModuleInfo = deviceInfoByNodeId.getStubModuleInfo();
        if (stubModuleInfo != null) {
            sx5Var.o(stubModuleInfo.getMacAddress());
            sx5Var.p(stubModuleInfo.getConnectionType());
        }
        sx5Var.i(im8.a(bArr));
        xua.c().e(sx5Var);
    }
}
