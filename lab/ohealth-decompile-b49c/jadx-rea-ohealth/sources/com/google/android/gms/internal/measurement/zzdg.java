package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.oplus.aiunit.vision.ywq;

/* loaded from: classes3.dex */
public abstract class zzdg extends zzbx implements zzdd {
    public zzdg() {
        super("com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }

    @Override // com.google.android.gms.internal.measurement.zzbx
    public final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            return false;
        }
        Bundle bundle = (Bundle) ywq.a(parcel, Bundle.CREATOR);
        ywq.f(parcel);
        zza(bundle);
        parcel2.writeNoException();
        return true;
    }
}
