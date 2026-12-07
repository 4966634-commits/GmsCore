package com.google.android.gms.internal.fitness;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.fitness.service.FitnessSensorServiceRequest;
import com.oplus.aiunit.vision.j4r;

/* loaded from: classes3.dex */
public abstract class zzeu extends zza implements zzev {
    public zzeu() {
        super("com.google.android.gms.fitness.internal.service.IFitnessSensorService");
    }

    @Override // com.google.android.gms.internal.fitness.zza
    public final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            zza((zzer) j4r.a(parcel, zzer.CREATOR), zzbg.zzd(parcel.readStrongBinder()));
        } else if (i == 2) {
            zza((FitnessSensorServiceRequest) j4r.a(parcel, FitnessSensorServiceRequest.CREATOR), zzcm.zzj(parcel.readStrongBinder()));
        } else {
            if (i != 3) {
                return false;
            }
            zza((zzet) j4r.a(parcel, zzet.CREATOR), zzcm.zzj(parcel.readStrongBinder()));
        }
        return true;
    }
}
