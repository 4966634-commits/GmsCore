package com.google.android.gms.internal.smartdevice;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.smartdevice.postsetup.HandshakeData;

/* loaded from: classes3.dex */
public final class zzk extends zza implements IInterface {
    public zzk(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.smartdevice.d2d.internal.ITargetDeviceService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzd(zzax zzaxVar, HandshakeData handshakeData) throws RemoteException {
        Parcel parcelZza = zza();
        int i = zzc.zza;
        parcelZza.writeStrongBinder(zzaxVar);
        zzc.zzc(parcelZza, handshakeData);
        zzc(17, parcelZza);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zze(zzax zzaxVar) throws RemoteException {
        Parcel parcelZza = zza();
        int i = zzc.zza;
        parcelZza.writeStrongBinder(zzaxVar);
        zzc(23, parcelZza);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzf(zzax zzaxVar) throws RemoteException {
        Parcel parcelZza = zza();
        int i = zzc.zza;
        parcelZza.writeStrongBinder(zzaxVar);
        zzc(13, parcelZza);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzg(zzax zzaxVar) throws RemoteException {
        Parcel parcelZza = zza();
        int i = zzc.zza;
        parcelZza.writeStrongBinder(zzaxVar);
        zzc(21, parcelZza);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzh(zzax zzaxVar, HandshakeData handshakeData) throws RemoteException {
        Parcel parcelZza = zza();
        int i = zzc.zza;
        parcelZza.writeStrongBinder(zzaxVar);
        zzc.zzc(parcelZza, handshakeData);
        zzc(15, parcelZza);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzi(zzax zzaxVar) throws RemoteException {
        Parcel parcelZza = zza();
        int i = zzc.zza;
        parcelZza.writeStrongBinder(zzaxVar);
        zzc(14, parcelZza);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzj(zzax zzaxVar) throws RemoteException {
        Parcel parcelZza = zza();
        int i = zzc.zza;
        parcelZza.writeStrongBinder(zzaxVar);
        zzc(22, parcelZza);
    }
}
