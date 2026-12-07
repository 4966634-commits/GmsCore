package com.heytap.log.kit;

import android.os.IBinder;
import android.os.RemoteException;
import com.heytap.msp.IMspCallback;
import com.heytap.msp.MspResponse;
import com.heytap.mspsdk.log.MspLog;
import com.oplus.aiunit.vision.cs9;
import com.oplus.aiunit.vision.ula;

/* loaded from: classes2.dex */
class KitProxy$4$1 extends IMspCallback.Stub {
    final /* synthetic */ ula this$1;
    final /* synthetic */ cs9 val$finalProxy;

    public KitProxy$4$1(ula ulaVar, cs9 cs9Var) {
        this.val$finalProxy = cs9Var;
    }

    @Override // com.heytap.msp.IMspCallback.Stub, android.os.IInterface
    public IBinder asBinder() {
        return null;
    }

    @Override // com.heytap.msp.IMspCallback
    public void callback(MspResponse mspResponse) throws RemoteException {
        MspLog.d("HLog_KitProxy", "activeSalvageTask callback: " + mspResponse.toString());
        throw null;
    }
}
