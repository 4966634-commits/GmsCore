package com.oplus.aiunit.vision;

import android.os.RemoteException;
import com.google.android.gms.internal.maps.zzu;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* loaded from: classes3.dex */
public final class i6a {
    public final zzu a;
    public final qrr b;

    public i6a(zzu zzuVar) {
        qrr qrrVar = qrr.a;
        this.a = (zzu) ise.m(zzuVar, "delegate");
        this.b = (qrr) ise.m(qrrVar, "shim");
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof i6a)) {
            return false;
        }
        try {
            return this.a.zzh(((i6a) obj).a);
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public int hashCode() {
        try {
            return this.a.zzf();
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }
}
