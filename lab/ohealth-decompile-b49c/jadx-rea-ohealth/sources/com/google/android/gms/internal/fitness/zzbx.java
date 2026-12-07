package com.google.android.gms.internal.fitness;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.fitness.request.DataDeleteRequest;
import com.google.android.gms.fitness.request.DataReadRequest;
import com.google.android.gms.fitness.request.DataUpdateListenerRegistrationRequest;
import com.google.android.gms.fitness.request.DataUpdateRequest;
import com.google.android.gms.fitness.request.zzf;
import com.google.android.gms.fitness.request.zzj;
import com.google.android.gms.fitness.request.zzv;
import com.oplus.aiunit.vision.j4r;

/* loaded from: classes3.dex */
public final class zzbx extends zzb implements zzbu {
    public zzbx(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.fitness.internal.IGoogleFitHistoryApi");
    }

    @Override // com.google.android.gms.internal.fitness.zzbu
    public final void zza(DataReadRequest dataReadRequest) throws RemoteException {
        Parcel parcelZza = zza();
        j4r.b(parcelZza, dataReadRequest);
        zza(1, parcelZza);
    }

    @Override // com.google.android.gms.internal.fitness.zzbu
    public final void zza(zzj zzjVar) throws RemoteException {
        Parcel parcelZza = zza();
        j4r.b(parcelZza, zzjVar);
        zza(2, parcelZza);
    }

    @Override // com.google.android.gms.internal.fitness.zzbu
    public final void zza(DataDeleteRequest dataDeleteRequest) throws RemoteException {
        Parcel parcelZza = zza();
        j4r.b(parcelZza, dataDeleteRequest);
        zza(3, parcelZza);
    }

    @Override // com.google.android.gms.internal.fitness.zzbu
    public final void zza(zzf zzfVar) throws RemoteException {
        Parcel parcelZza = zza();
        j4r.b(parcelZza, zzfVar);
        zza(7, parcelZza);
    }

    @Override // com.google.android.gms.internal.fitness.zzbu
    public final void zza(DataUpdateRequest dataUpdateRequest) throws RemoteException {
        Parcel parcelZza = zza();
        j4r.b(parcelZza, dataUpdateRequest);
        zza(9, parcelZza);
    }

    @Override // com.google.android.gms.internal.fitness.zzbu
    public final void zza(DataUpdateListenerRegistrationRequest dataUpdateListenerRegistrationRequest) throws RemoteException {
        Parcel parcelZza = zza();
        j4r.b(parcelZza, dataUpdateListenerRegistrationRequest);
        zza(10, parcelZza);
    }

    @Override // com.google.android.gms.internal.fitness.zzbu
    public final void zza(zzv zzvVar) throws RemoteException {
        Parcel parcelZza = zza();
        j4r.b(parcelZza, zzvVar);
        zza(11, parcelZza);
    }
}
