package com.google.android.gms.internal.p000authapi;

import android.os.RemoteException;
import com.google.android.gms.auth.api.identity.SavePasswordResult;
import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.kmm;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.vmq;

/* loaded from: classes3.dex */
final class zzap extends zzaj {
    private final /* synthetic */ nlm zzbq;

    public zzap(vmq vmqVar, nlm nlmVar) {
        this.zzbq = nlmVar;
    }

    @Override // com.google.android.gms.internal.p000authapi.zzag
    public final void zzc(Status status, SavePasswordResult savePasswordResult) throws RemoteException {
        kmm.b(status, savePasswordResult, this.zzbq);
    }
}
