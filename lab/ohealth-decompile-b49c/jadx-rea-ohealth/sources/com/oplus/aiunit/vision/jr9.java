package com.oplus.aiunit.vision;

import com.oplus.wearable.linkservice.common.parcel.DeviceInfo;
import com.oplus.wearable.linkservice.sdk.common.ModuleInfo;

/* loaded from: classes12.dex */
public interface jr9 {
    int a(ModuleInfo moduleInfo, byte[] bArr, wo2<Void> wo2Var);

    int b(ModuleInfo moduleInfo, byte[] bArr, wo2<Void> wo2Var);

    void c(DeviceInfo deviceInfo, boolean z);

    void d(sy3 sy3Var);

    void disconnectDevice(DeviceInfo deviceInfo);

    DeviceInfo getDeviceInfoByNodeId(String str);

    void release();
}
