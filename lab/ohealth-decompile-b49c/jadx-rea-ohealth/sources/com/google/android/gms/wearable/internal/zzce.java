package com.google.android.gms.wearable.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import com.oplus.aiunit.vision.p2h;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzce extends zzag {
    final /* synthetic */ zzck zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzce(zzck zzckVar, c cVar) {
        super(cVar);
        Objects.requireNonNull(zzckVar);
        this.zza = zzckVar;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ p2h createFailedResult(Status status) {
        return new zzcj(status, null);
    }

    @Override // com.google.android.gms.common.api.internal.a
    public final /* bridge */ /* synthetic */ void doExecute(a.b bVar) throws RemoteException {
        zzcu zzcuVar = new zzcu();
        ((zzki) ((zzpx) bVar).getService()).zzQ(new zzoy(this, zzcuVar), zzcuVar, this.zza.zzb());
    }
}
