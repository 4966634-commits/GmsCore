package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;

/* loaded from: classes7.dex */
public class xh5 implements ewg {
    public final hl1 a = hl1.c();

    @Override // com.oplus.aiunit.vision.ewg
    public IBinder a(String str) throws RemoteException {
        IBinder iBinderB = this.a.b(str);
        if (iBinderB == null) {
            Context contextG = az6.g();
            if ("com.oplus.appplatform".equals(contextG.getPackageName())) {
                iBinderB = eb6.d().c(str);
            } else {
                Bundle bundleA = p3f.a(contextG, str);
                if (bundleA != null) {
                    iBinderB = bundleA.getBinder("com.oplus.epona.Dispatcher.TRANSFER_VALUE");
                }
            }
            if (iBinderB != null) {
                this.a.d(str, iBinderB);
                return iBinderB;
            }
            s2b.d("Epona->DefaultTransferController", "Get remote binder null. ComponentName : %s", str);
        }
        return iBinderB;
    }
}
