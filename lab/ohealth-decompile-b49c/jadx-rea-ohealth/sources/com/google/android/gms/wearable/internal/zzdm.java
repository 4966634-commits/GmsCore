package com.google.android.gms.wearable.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import com.oplus.aiunit.vision.p2h;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzdm extends zzag {
    final /* synthetic */ boolean zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdm(zzdv zzdvVar, c cVar, boolean z) {
        super(cVar);
        this.zza = z;
        Objects.requireNonNull(zzdvVar);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ p2h createFailedResult(Status status) {
        return status;
    }

    @Override // com.google.android.gms.common.api.internal.a
    public final /* synthetic */ void doExecute(a.b bVar) throws RemoteException {
        ((zzki) ((zzpx) bVar).getService()).zzW(new zzpr(this), this.zza);
    }
}
