package com.google.android.gms.internal.smartdevice;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.smartdevice.postsetup.HandshakeData;

/* loaded from: classes3.dex */
public final class zzay extends zza implements IInterface {
    public zzay(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.smartdevice.postsetup.internal.IPostSetupService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzd(zzax zzaxVar) throws RemoteException {
        Parcel parcelZza = zza();
        int i = zzc.zza;
        parcelZza.writeStrongBinder(zzaxVar);
        zzc(1, parcelZza);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zze(zzax zzaxVar) throws RemoteException {
        Parcel parcelZza = zza();
        int i = zzc.zza;
        parcelZza.writeStrongBinder(zzaxVar);
        zzc(7, parcelZza);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzf(zzax zzaxVar, HandshakeData handshakeData) throws RemoteException {
        Parcel parcelZza = zza();
        int i = zzc.zza;
        parcelZza.writeStrongBinder(zzaxVar);
        zzc.zzc(parcelZza, handshakeData);
        zzc(6, parcelZza);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzg(zzax zzaxVar, HandshakeData handshakeData) throws RemoteException {
        Parcel parcelZza = zza();
        int i = zzc.zza;
        parcelZza.writeStrongBinder(zzaxVar);
        zzc.zzc(parcelZza, handshakeData);
        zzc(5, parcelZza);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzh(zzax zzaxVar) throws RemoteException {
        Parcel parcelZza = zza();
        int i = zzc.zza;
        parcelZza.writeStrongBinder(zzaxVar);
        zzc(8, parcelZza);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzi(zzax zzaxVar, String str, String str2, Bundle bundle) throws RemoteException {
        Parcel parcelZza = zza();
        int i = zzc.zza;
        parcelZza.writeStrongBinder(zzaxVar);
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzc.zzc(parcelZza, bundle);
        zzc(9, parcelZza);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzj(zzax zzaxVar, HandshakeData handshakeData) throws RemoteException {
        Parcel parcelZza = zza();
        int i = zzc.zza;
        parcelZza.writeStrongBinder(zzaxVar);
        zzc.zzc(parcelZza, handshakeData);
        zzc(4, parcelZza);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzk(zzax zzaxVar, HandshakeData handshakeData) throws RemoteException {
        Parcel parcelZza = zza();
        int i = zzc.zza;
        parcelZza.writeStrongBinder(zzaxVar);
        zzc.zzc(parcelZza, handshakeData);
        zzc(3, parcelZza);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzl(zzax zzaxVar) throws RemoteException {
        Parcel parcelZza = zza();
        int i = zzc.zza;
        parcelZza.writeStrongBinder(zzaxVar);
        zzc(2, parcelZza);
    }
}
