package com.google.android.gms.internal.smartdevice;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.smartdevice.postsetup.HandshakeData;

/* loaded from: classes3.dex */
public final class zzj extends zza implements IInterface {
    public zzj(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.smartdevice.d2d.internal.ISourceDeviceService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzd(zzax zzaxVar, HandshakeData handshakeData) throws RemoteException {
        Parcel parcelZza = zza();
        int i = zzc.zza;
        parcelZza.writeStrongBinder(zzaxVar);
        zzc.zzc(parcelZza, handshakeData);
        zzc(21, parcelZza);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zze(zzax zzaxVar) throws RemoteException {
        Parcel parcelZza = zza();
        int i = zzc.zza;
        parcelZza.writeStrongBinder(zzaxVar);
        zzc(19, parcelZza);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzf(zzax zzaxVar, HandshakeData handshakeData) throws RemoteException {
        Parcel parcelZza = zza();
        int i = zzc.zza;
        parcelZza.writeStrongBinder(zzaxVar);
        zzc.zzc(parcelZza, handshakeData);
        zzc(20, parcelZza);
    }
}
