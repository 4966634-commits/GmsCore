package com.google.android.gms.maps.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.oplus.aiunit.vision.cyq;

/* loaded from: classes3.dex */
public abstract class zzu extends com.google.android.gms.internal.maps.zzb implements zzv {
    public zzu() {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener");
    }

    @Override // com.google.android.gms.internal.maps.zzb
    public final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            return false;
        }
        int i3 = parcel.readInt();
        cyq.c(parcel);
        zzb(i3);
        parcel2.writeNoException();
        return true;
    }
}
