package com.google.android.gms.internal.p000authapi;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.identity.SavePasswordRequest;
import com.oplus.aiunit.vision.sgr;

/* loaded from: classes3.dex */
public final class zzaf extends zzd implements zzac {
    public zzaf(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.api.identity.internal.ICredentialSavingService");
    }

    @Override // com.google.android.gms.internal.p000authapi.zzac
    public final void zzc(zzag zzagVar, SavePasswordRequest savePasswordRequest) throws RemoteException {
        Parcel parcelZzc = zzc();
        sgr.b(parcelZzc, zzagVar);
        sgr.c(parcelZzc, savePasswordRequest);
        zzc(2, parcelZzc);
    }
}
