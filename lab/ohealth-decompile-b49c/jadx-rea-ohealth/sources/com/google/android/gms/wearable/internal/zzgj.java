package com.google.android.gms.wearable.internal;

import android.net.Uri;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.wearable.DataItemBuffer;
import com.oplus.aiunit.vision.p2h;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzgj extends zzag {
    final /* synthetic */ Uri zza;
    final /* synthetic */ int zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgj(zzgs zzgsVar, c cVar, Uri uri, int i) {
        super(cVar);
        this.zza = uri;
        this.zzb = i;
        Objects.requireNonNull(zzgsVar);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ p2h createFailedResult(Status status) {
        return new DataItemBuffer(DataHolder.empty(status.getStatusCode()));
    }

    @Override // com.google.android.gms.common.api.internal.a
    public final /* bridge */ /* synthetic */ void doExecute(a.b bVar) throws RemoteException {
        ((zzki) ((zzpx) bVar).getService()).zzr(new zzpf(this), this.zza, this.zzb);
    }
}
