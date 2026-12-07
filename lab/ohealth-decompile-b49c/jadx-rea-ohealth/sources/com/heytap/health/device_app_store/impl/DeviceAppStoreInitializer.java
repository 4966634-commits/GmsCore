package com.heytap.health.device_app_store.impl;

import android.annotation.SuppressLint;
import androidx.annotation.Keep;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$ServiceId;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.y6a;

@Keep
/* loaded from: classes10.dex */
public class DeviceAppStoreInitializer extends y6a {
    private static final String TAG = "DeviceAppStoreInitializer";

    @Override // com.oplus.aiunit.vision.y6a
    public int configPriority() {
        return 30;
    }

    @Override // com.oplus.aiunit.vision.y6a
    public int configProcess() {
        return 1;
    }

    @Override // com.oplus.aiunit.vision.y6a
    @SuppressLint({"CheckResult"})
    public void init() {
        lo4.devicePrimary.messageApi.c(WatchAppProto$ServiceId.SID_APP_STORE_VALUE, "/device_app_store/WatchAppMessageReceiveClient");
        f2b.o(TAG, "[init] -->  finish");
    }
}
