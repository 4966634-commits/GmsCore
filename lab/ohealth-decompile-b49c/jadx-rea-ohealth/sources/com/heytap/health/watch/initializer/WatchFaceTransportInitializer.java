package com.heytap.health.watch.initializer;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.y6a;

@Keep
/* loaded from: classes2.dex */
public class WatchFaceTransportInitializer extends y6a {
    private static final String TAG = "WatchFaceTransportInitializer";

    @Override // com.oplus.aiunit.vision.y6a
    public int configPriority() {
        return 200;
    }

    @Override // com.oplus.aiunit.vision.y6a
    public int configProcess() {
        return 2;
    }

    @Override // com.oplus.aiunit.vision.y6a
    public void init() {
        hnp.d(TAG, "init");
        lo4.devicePrimary.messageApi.o(13, 29, "/watch_face/TransportReceiveClient");
    }
}
