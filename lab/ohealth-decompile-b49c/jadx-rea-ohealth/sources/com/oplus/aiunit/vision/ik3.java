package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;

/* loaded from: classes7.dex */
public class ik3 implements ewg {
    public final ewg a = az6.k;
    public final hl1 b = hl1.c();

    public ik3(Context context) {
        if (wbo.a()) {
            return;
        }
        bz6.i(context);
    }

    @Override // com.oplus.aiunit.vision.ewg
    public IBinder a(String str) throws RemoteException {
        if (wbo.a()) {
            return this.a.a(str);
        }
        IBinder iBinderB = this.b.b(str);
        if (iBinderB == null) {
            Bundle bundleA = q3f.a(bz6.f(), str);
            if (bundleA != null) {
                iBinderB = bundleA.getBinder("com.heytap.epona.Dispatcher.TRANSFER_VALUE");
            }
            if (iBinderB != null) {
                this.b.d(str, iBinderB);
                return iBinderB;
            }
            s2b.d("Epona->CompatRegister", "Get remote binder null. ComponentName : %s", str);
        }
        return iBinderB;
    }
}
