package com.oppo.bluetooth.btnet.bluetoothproxyserver;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.y6a;

@Keep
/* loaded from: classes12.dex */
public class DeviceBtNetInitializer extends y6a {
    private static final String TAG = "DeviceBtNetInitializer";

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
        f2b.c(TAG, "init() called");
        McuHttpProxy.INSTANCE.initSelf();
    }
}
