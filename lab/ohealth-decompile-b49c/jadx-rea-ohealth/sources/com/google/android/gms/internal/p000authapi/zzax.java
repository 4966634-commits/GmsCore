package com.google.android.gms.internal.p000authapi;

import android.app.PendingIntent;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.kmm;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.unq;

/* loaded from: classes3.dex */
final class zzax extends zzah {
    private final /* synthetic */ nlm zzbq;

    public zzax(unq unqVar, nlm nlmVar) {
        this.zzbq = nlmVar;
    }

    @Override // com.google.android.gms.internal.p000authapi.zzae
    public final void zzc(Status status, PendingIntent pendingIntent) throws RemoteException {
        kmm.b(status, pendingIntent, this.zzbq);
    }
}
