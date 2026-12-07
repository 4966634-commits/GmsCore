package com.google.android.gms.wearable.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import com.oplus.aiunit.vision.p2h;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzcc extends zzag {
    final /* synthetic */ int zza;
    final /* synthetic */ zzck zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcc(zzck zzckVar, c cVar, int i) {
        super(cVar);
        this.zza = i;
        Objects.requireNonNull(zzckVar);
        this.zzb = zzckVar;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ p2h createFailedResult(Status status) {
        return status;
    }

    @Override // com.google.android.gms.common.api.internal.a
    public final /* bridge */ /* synthetic */ void doExecute(a.b bVar) throws RemoteException {
        ((zzki) ((zzpx) bVar).getService()).zzO(new zzot(this), this.zzb.zzb(), this.zza);
    }
}
