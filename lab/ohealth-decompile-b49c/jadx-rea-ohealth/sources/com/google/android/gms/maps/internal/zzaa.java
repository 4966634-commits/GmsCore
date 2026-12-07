package com.google.android.gms.maps.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.oplus.aiunit.vision.cyq;

/* loaded from: classes3.dex */
public abstract class zzaa extends com.google.android.gms.internal.maps.zzb implements zzab {
    public zzaa() {
        super("com.google.android.gms.maps.internal.IOnIndoorStateChangeListener");
    }

    @Override // com.google.android.gms.internal.maps.zzb
    public final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            zzb();
        } else {
            if (i != 2) {
                return false;
            }
            com.google.android.gms.internal.maps.zzu zzuVarZzb = com.google.android.gms.internal.maps.zzt.zzb(parcel.readStrongBinder());
            cyq.c(parcel);
            zzc(zzuVarZzb);
        }
        parcel2.writeNoException();
        return true;
    }
}
