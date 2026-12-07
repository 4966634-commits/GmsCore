package com.google.android.gms.wearable.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import com.google.android.gms.wearable.Asset;
import com.oplus.aiunit.vision.p2h;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzgl extends zzag {
    final /* synthetic */ Asset zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgl(zzgs zzgsVar, c cVar, Asset asset) {
        super(cVar);
        this.zza = asset;
        Objects.requireNonNull(zzgsVar);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ p2h createFailedResult(Status status) {
        return new zzgr(status, null);
    }

    @Override // com.google.android.gms.common.api.internal.a
    public final /* synthetic */ void doExecute(a.b bVar) throws RemoteException {
        ((zzpx) bVar).zzq(this, this.zza);
    }
}
