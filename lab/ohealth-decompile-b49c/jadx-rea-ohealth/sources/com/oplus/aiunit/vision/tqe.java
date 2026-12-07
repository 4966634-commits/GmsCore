package com.oplus.aiunit.vision;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.maps.zzag;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* loaded from: classes3.dex */
public final class tqe {
    public final zzag a;

    public tqe(zzag zzagVar) {
        this.a = (zzag) ise.l(zzagVar);
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof tqe)) {
            return false;
        }
        try {
            return this.a.zzB(((tqe) obj).a);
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
