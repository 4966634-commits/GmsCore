package com.google.android.gms.internal.p000authapi;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.sgr;

/* loaded from: classes3.dex */
public abstract class zzah extends zzc implements zzae {
    public zzah() {
        super("com.google.android.gms.auth.api.identity.internal.IGetSignInIntentCallback");
    }

    @Override // com.google.android.gms.internal.p000authapi.zzc
    public final boolean zzc(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            return false;
        }
        zzc((Status) sgr.a(parcel, Status.CREATOR), (PendingIntent) sgr.a(parcel, PendingIntent.CREATOR));
        return true;
    }
}
