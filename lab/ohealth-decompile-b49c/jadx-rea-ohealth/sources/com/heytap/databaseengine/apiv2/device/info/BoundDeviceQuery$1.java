package com.heytap.databaseengine.apiv2.device.info;

import com.heytap.databaseengine.callback.ICommonListener;
import com.oplus.aiunit.vision.hz1;
import com.oplus.aiunit.vision.km8;
import java.util.List;

/* loaded from: classes8.dex */
class BoundDeviceQuery$1 extends ICommonListener.Stub {
    final /* synthetic */ hz1 this$0;

    public BoundDeviceQuery$1(hz1 hz1Var) {
    }

    @Override // com.heytap.databaseengine.callback.ICommonListener
    public void onFailure(int i, List list) {
        km8.b("BoundDeviceQuery", "getUserBoundDevices onFailure: " + list);
        hz1.c(null);
        throw null;
    }

    @Override // com.heytap.databaseengine.callback.ICommonListener
    public void onSuccess(int i, List list) {
        km8.e("BoundDeviceQuery", "getUserBoundDevices onSuccess: endTime = " + System.currentTimeMillis());
        hz1.c(null);
        throw null;
    }
}
