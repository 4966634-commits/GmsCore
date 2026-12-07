package com.google.android.gms.wearable.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import com.google.android.gms.wearable.CloudSyncOptInStatus;
import com.oplus.aiunit.vision.p2h;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzdn extends zzag {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdn(zzdv zzdvVar, c cVar) {
        super(cVar);
        Objects.requireNonNull(zzdvVar);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ p2h createFailedResult(Status status) {
        return new zzds(status, new CloudSyncOptInStatus(false, false));
    }

    @Override // com.google.android.gms.common.api.internal.a
    public final /* synthetic */ void doExecute(a.b bVar) throws RemoteException {
        ((zzki) ((zzpx) bVar).getService()).zzaa(new zzoz(this));
    }
}
