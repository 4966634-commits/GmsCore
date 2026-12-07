package com.google.android.gms.internal.p000authapi;

import android.os.RemoteException;
import com.google.android.gms.auth.api.identity.BeginSignInResult;
import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.kmm;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.unq;

/* loaded from: classes3.dex */
final class zzav extends zzad {
    private final /* synthetic */ nlm zzbq;

    public zzav(unq unqVar, nlm nlmVar) {
        this.zzbq = nlmVar;
    }

    @Override // com.google.android.gms.internal.p000authapi.zzaa
    public final void zzc(Status status, BeginSignInResult beginSignInResult) throws RemoteException {
        kmm.b(status, beginSignInResult, this.zzbq);
    }
}
