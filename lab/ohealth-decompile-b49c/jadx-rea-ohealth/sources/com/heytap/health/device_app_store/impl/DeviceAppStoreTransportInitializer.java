package com.heytap.health.device_app_store.impl;

import androidx.annotation.Keep;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$ServiceId;
import com.oplus.aiunit.vision.hi0;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.y6a;

@Keep
/* loaded from: classes10.dex */
public class DeviceAppStoreTransportInitializer extends y6a {
    @Override // com.oplus.aiunit.vision.y6a
    public int configPriority() {
        return 100;
    }

    @Override // com.oplus.aiunit.vision.y6a
    public int configProcess() {
        return 2;
    }

    @Override // com.oplus.aiunit.vision.y6a
    public void init() {
        lo4.devicePrimary.messageApi.c(WatchAppProto$ServiceId.SID_APP_STORE_VALUE, "/device_app_store/WatchAppMessageReceiveClient");
        hi0.f().g();
    }
}
