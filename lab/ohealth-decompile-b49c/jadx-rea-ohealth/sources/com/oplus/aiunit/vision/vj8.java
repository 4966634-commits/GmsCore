package com.oplus.aiunit.vision;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* loaded from: classes3.dex */
public final class vj8 {
    public final com.google.android.gms.internal.maps.zzr a;

    public vj8(com.google.android.gms.internal.maps.zzr zzrVar) {
        this.a = (com.google.android.gms.internal.maps.zzr) ise.l(zzrVar);
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof vj8)) {
            return false;
        }
        try {
            return this.a.zzz(((vj8) obj).a);
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public int hashCode() {
        try {
            return this.a.zzi();
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }
}
