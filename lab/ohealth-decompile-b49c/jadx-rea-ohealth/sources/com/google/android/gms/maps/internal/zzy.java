package com.google.android.gms.maps.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.oplus.aiunit.vision.cyq;

/* loaded from: classes3.dex */
public abstract class zzy extends com.google.android.gms.internal.maps.zzb implements zzz {
    public zzy() {
        super("com.google.android.gms.maps.internal.IOnGroundOverlayClickListener");
    }

    @Override // com.google.android.gms.internal.maps.zzb
    public final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            return false;
        }
        com.google.android.gms.internal.maps.zzr zzrVarZzb = com.google.android.gms.internal.maps.zzq.zzb(parcel.readStrongBinder());
        cyq.c(parcel);
        zzb(zzrVarZzb);
        parcel2.writeNoException();
        return true;
    }
}
