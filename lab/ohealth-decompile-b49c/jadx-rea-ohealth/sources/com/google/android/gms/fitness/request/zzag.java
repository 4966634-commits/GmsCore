package com.google.android.gms.fitness.request;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.fitness.data.BleDevice;
import com.oplus.aiunit.vision.j4r;

/* loaded from: classes3.dex */
public abstract class zzag extends com.google.android.gms.internal.fitness.zza implements zzad {
    public zzag() {
        super("com.google.android.gms.fitness.request.IBleScanCallback");
    }

    @Override // com.google.android.gms.internal.fitness.zza
    public final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            onDeviceFound((BleDevice) j4r.a(parcel, BleDevice.CREATOR));
        } else {
            if (i != 2) {
                return false;
            }
            onScanStopped();
        }
        return true;
    }
}
