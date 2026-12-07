package com.google.android.gms.internal.p000authapi;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.oplus.aiunit.vision.kmm;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.unq;

/* loaded from: classes3.dex */
final class zzau extends IStatusCallback.Stub {
    private final /* synthetic */ nlm zzbq;

    public zzau(unq unqVar, nlm nlmVar) {
        this.zzbq = nlmVar;
    }

    @Override // com.google.android.gms.common.api.internal.IStatusCallback
    public final void onResult(Status status) throws RemoteException {
        kmm.a(status, this.zzbq);
    }
}
