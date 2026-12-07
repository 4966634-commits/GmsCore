package com.google.android.gms.wearable.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes3.dex */
public final class zzkb extends com.google.android.gms.internal.wearable_oem.zza implements IInterface {
    public zzkb(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.wearable.internal.IRpcResponseCallback");
    }

    public final void zzd(boolean z, byte[] bArr) throws RemoteException {
        Parcel parcelZza = zza();
        int i = com.google.android.gms.internal.wearable_oem.zzc.zza;
        parcelZza.writeInt(z ? 1 : 0);
        parcelZza.writeByteArray(bArr);
        zzaG(1, parcelZza);
    }
}
