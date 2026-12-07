package com.google.android.gms.internal.fitness;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.fitness.result.DataSourcesResult;
import com.oplus.aiunit.vision.j4r;

/* loaded from: classes3.dex */
public final class zzbj extends zzb implements zzbh {
    public zzbj(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.fitness.internal.IDataSourcesCallback");
    }

    @Override // com.google.android.gms.internal.fitness.zzbh
    public final void zza(DataSourcesResult dataSourcesResult) throws RemoteException {
        Parcel parcelZza = zza();
        j4r.b(parcelZza, dataSourcesResult);
        zzb(1, parcelZza);
    }
}
