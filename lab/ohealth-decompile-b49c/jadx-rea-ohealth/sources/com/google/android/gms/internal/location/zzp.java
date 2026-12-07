package com.google.android.gms.internal.location;

import android.location.Location;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.byq;

/* loaded from: classes3.dex */
public abstract class zzp extends zzb implements zzq {
    public zzp() {
        super("com.google.android.gms.location.internal.ILocationStatusCallback");
    }

    @Override // com.google.android.gms.internal.location.zzb
    public final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            return false;
        }
        Status status = (Status) byq.a(parcel, Status.CREATOR);
        Location location = (Location) byq.a(parcel, Location.CREATOR);
        byq.b(parcel);
        zzb(status, location);
        return true;
    }
}
