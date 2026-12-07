package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.oplus.aiunit.vision.ywq;

/* loaded from: classes3.dex */
public final class zzdf extends zzbu implements zzdd {
    public zzdf(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }

    @Override // com.google.android.gms.internal.measurement.zzdd
    public final void zza(Bundle bundle) throws RemoteException {
        Parcel parcelA_ = a_();
        ywq.d(parcelA_, bundle);
        zzb(1, parcelA_);
    }
}
