package com.google.android.gms.maps.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.oplus.aiunit.vision.cyq;

/* loaded from: classes3.dex */
public abstract class zzak extends com.google.android.gms.internal.maps.zzb implements zzal {
    public zzak() {
        super("com.google.android.gms.maps.internal.IOnMapCapabilitiesChangedListener");
    }

    @Override // com.google.android.gms.internal.maps.zzb
    public final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            return false;
        }
        com.google.android.gms.internal.maps.zzaa zzaaVarZzb = com.google.android.gms.internal.maps.zzz.zzb(parcel.readStrongBinder());
        cyq.c(parcel);
        zzb(zzaaVarZzb);
        parcel2.writeNoException();
        return true;
    }
}
