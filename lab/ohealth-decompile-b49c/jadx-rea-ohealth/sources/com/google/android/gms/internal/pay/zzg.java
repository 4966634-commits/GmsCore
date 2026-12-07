package com.google.android.gms.internal.pay;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.pay.zzbj;
import com.google.android.gms.pay.zzz;
import com.oplus.aiunit.vision.gyq;

/* loaded from: classes3.dex */
public final class zzg extends zza implements IInterface {
    public zzg(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.pay.internal.IThirdPartyPayService");
    }

    public final void zzc(com.google.android.gms.pay.zzr zzrVar, zzf zzfVar) throws RemoteException {
        Parcel parcelZza = zza();
        gyq.c(parcelZza, zzrVar);
        gyq.d(parcelZza, zzfVar);
        zzb(2, parcelZza);
    }

    public final void zzd(zzz zzzVar, zzf zzfVar) throws RemoteException {
        Parcel parcelZza = zza();
        gyq.c(parcelZza, zzzVar);
        gyq.d(parcelZza, zzfVar);
        zzb(5, parcelZza);
    }

    public final void zze(zzbj zzbjVar, zzf zzfVar) throws RemoteException {
        Parcel parcelZza = zza();
        gyq.c(parcelZza, zzbjVar);
        gyq.d(parcelZza, zzfVar);
        zzb(3, parcelZza);
    }
}
