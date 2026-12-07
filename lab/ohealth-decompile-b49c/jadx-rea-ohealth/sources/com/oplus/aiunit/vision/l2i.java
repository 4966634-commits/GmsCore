package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.oplus.wearable.linkservice.common.parcel.DeviceInfo;
import com.oplus.wearable.linkservice.sdk.common.ModuleInfo;

/* loaded from: classes12.dex */
public class l2i {
    public rp5 a;
    public DeviceInfo b;

    public boolean a(ModuleInfo moduleInfo) {
        DeviceInfo deviceInfo = this.b;
        if (deviceInfo == null) {
            return false;
        }
        return b(deviceInfo.getMainModuleInfo(), moduleInfo) || b(this.b.getStubModuleInfo(), moduleInfo);
    }

    public final boolean b(ModuleInfo moduleInfo, ModuleInfo moduleInfo2) {
        if (moduleInfo == null || moduleInfo2 == null) {
            return false;
        }
        return moduleInfo.equals(moduleInfo2);
    }

    public DeviceInfo c() {
        return this.b;
    }

    public void d() {
        rp5 rp5Var = this.a;
        if (rp5Var != null) {
            rp5Var.w();
        }
    }

    public void e(@NonNull ModuleInfo moduleInfo, byte[] bArr, wo2<Void> wo2Var) {
        int connectionType = moduleInfo.getConnectionType();
        if (xs3.c(connectionType)) {
            this.a.y(bArr, wo2Var);
            return;
        }
        r6p.b("ServerConnectionModule", "sendData: error type=" + connectionType);
    }

    public void f(@NonNull ModuleInfo moduleInfo, byte[] bArr, wo2<Void> wo2Var) {
        int connectionType = moduleInfo.getConnectionType();
        if (xs3.c(connectionType)) {
            this.a.z(bArr, wo2Var);
            return;
        }
        r6p.b("ServerConnectionModule", "sendMessage: error type=" + connectionType);
    }
}
