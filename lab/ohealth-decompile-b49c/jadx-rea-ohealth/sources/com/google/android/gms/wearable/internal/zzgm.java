package com.google.android.gms.wearable.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import com.google.android.gms.wearable.Asset;
import com.google.android.gms.wearable.DataItemAsset;
import com.oplus.aiunit.vision.p2h;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzgm extends zzag {
    final /* synthetic */ DataItemAsset zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgm(zzgs zzgsVar, c cVar, DataItemAsset dataItemAsset) {
        super(cVar);
        this.zza = dataItemAsset;
        Objects.requireNonNull(zzgsVar);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ p2h createFailedResult(Status status) {
        return new zzgr(status, null);
    }

    @Override // com.google.android.gms.common.api.internal.a
    public final /* synthetic */ void doExecute(a.b bVar) throws RemoteException {
        ((zzpx) bVar).zzq(this, Asset.createFromRef(this.zza.getId()));
    }
}
