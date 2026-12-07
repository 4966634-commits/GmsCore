package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes3.dex */
public abstract class zzjz extends com.google.android.gms.internal.wearable_oem.zzb implements zzka {
    public zzjz() {
        super("com.google.android.gms.wearable.internal.IConnectionCallback");
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzb
    public final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 2) {
            return false;
        }
        zzey zzeyVar = (zzey) com.google.android.gms.internal.wearable_oem.zzc.zza(parcel, zzey.CREATOR);
        com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
        zzb(zzeyVar);
        parcel2.writeNoException();
        return true;
    }
}
