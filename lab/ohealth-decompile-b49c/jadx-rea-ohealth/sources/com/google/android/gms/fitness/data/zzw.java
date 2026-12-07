package com.google.android.gms.fitness.data;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.fitness.zzb;
import com.oplus.aiunit.vision.j4r;

/* loaded from: classes3.dex */
public final class zzw extends zzb implements zzv {
    public zzw(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.fitness.data.IDataSourceListener");
    }

    @Override // com.google.android.gms.fitness.data.zzv
    public final void zzc(DataPoint dataPoint) throws RemoteException {
        Parcel parcelZza = zza();
        j4r.b(parcelZza, dataPoint);
        zzb(1, parcelZza);
    }
}
