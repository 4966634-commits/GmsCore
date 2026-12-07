package com.google.android.gms.auth.api.signin.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* loaded from: classes3.dex */
final class zzo extends zzc {
    private final /* synthetic */ b zzcp;

    public zzo(b bVar) {
        this.zzcp = bVar;
    }

    @Override // com.google.android.gms.auth.api.signin.internal.zzc, com.google.android.gms.auth.api.signin.internal.zzr
    public final void zzf(Status status) throws RemoteException {
        this.zzcp.setResult((b) status);
    }
}
