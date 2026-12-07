package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.oplus.aiunit.vision.ywq;

/* loaded from: classes3.dex */
public final class zzdk extends zzbu implements zzdi {
    public zzdk(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.internal.measurement.zzdi
    public final int zza() throws RemoteException {
        Parcel parcelZza = zza(2, a_());
        int i = parcelZza.readInt();
        parcelZza.recycle();
        return i;
    }

    @Override // com.google.android.gms.internal.measurement.zzdi
    public final void zza(String str, String str2, Bundle bundle, long j) throws RemoteException {
        Parcel parcelA_ = a_();
        parcelA_.writeString(str);
        parcelA_.writeString(str2);
        ywq.d(parcelA_, bundle);
        parcelA_.writeLong(j);
        zzb(1, parcelA_);
    }
}
