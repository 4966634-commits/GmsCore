package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes3.dex */
public abstract class zzjx extends com.google.android.gms.internal.wearable_oem.zzb implements zzjy {
    public zzjx() {
        super("com.google.android.gms.wearable.internal.IChannelStreamCallbacks");
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzb
    public final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 2) {
            return false;
        }
        int i3 = parcel.readInt();
        int i4 = parcel.readInt();
        com.google.android.gms.internal.wearable_oem.zzc.zzd(parcel);
        zzc(i3, i4);
        parcel2.writeNoException();
        return true;
    }
}
