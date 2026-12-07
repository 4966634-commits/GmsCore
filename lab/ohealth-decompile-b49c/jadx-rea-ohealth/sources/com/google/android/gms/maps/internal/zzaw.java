package com.google.android.gms.maps.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.oplus.aiunit.vision.cyq;

/* loaded from: classes3.dex */
public abstract class zzaw extends com.google.android.gms.internal.maps.zzb implements zzax {
    public zzaw() {
        super("com.google.android.gms.maps.internal.IOnMarkerDragListener");
    }

    @Override // com.google.android.gms.internal.maps.zzb
    public final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            com.google.android.gms.internal.maps.zzad zzadVarZzb = com.google.android.gms.internal.maps.zzac.zzb(parcel.readStrongBinder());
            cyq.c(parcel);
            zzd(zzadVarZzb);
        } else if (i == 2) {
            com.google.android.gms.internal.maps.zzad zzadVarZzb2 = com.google.android.gms.internal.maps.zzac.zzb(parcel.readStrongBinder());
            cyq.c(parcel);
            zzb(zzadVarZzb2);
        } else {
            if (i != 3) {
                return false;
            }
            com.google.android.gms.internal.maps.zzad zzadVarZzb3 = com.google.android.gms.internal.maps.zzac.zzb(parcel.readStrongBinder());
            cyq.c(parcel);
            zzc(zzadVarZzb3);
        }
        parcel2.writeNoException();
        return true;
    }
}
