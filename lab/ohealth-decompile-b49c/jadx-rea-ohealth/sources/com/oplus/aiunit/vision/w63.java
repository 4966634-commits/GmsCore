package com.oplus.aiunit.vision;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* loaded from: classes3.dex */
public final class w63 {
    public final com.google.android.gms.internal.maps.zzl a;

    public w63(com.google.android.gms.internal.maps.zzl zzlVar) {
        this.a = (com.google.android.gms.internal.maps.zzl) ise.l(zzlVar);
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof w63)) {
            return false;
        }
        try {
            return this.a.zzy(((w63) obj).a);
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public final int hashCode() {
        try {
            return this.a.zzi();
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }
}
