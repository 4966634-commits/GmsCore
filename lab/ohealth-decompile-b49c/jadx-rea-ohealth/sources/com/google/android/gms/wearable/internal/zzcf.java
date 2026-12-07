package com.google.android.gms.wearable.internal;

import android.net.Uri;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import com.oplus.aiunit.vision.p2h;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzcf extends zzag {
    final /* synthetic */ Uri zza;
    final /* synthetic */ boolean zzb;
    final /* synthetic */ zzck zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcf(zzck zzckVar, c cVar, Uri uri, boolean z) {
        super(cVar);
        this.zza = uri;
        this.zzb = z;
        Objects.requireNonNull(zzckVar);
        this.zzc = zzckVar;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ p2h createFailedResult(Status status) {
        return status;
    }

    @Override // com.google.android.gms.common.api.internal.a
    public final /* bridge */ /* synthetic */ void doExecute(a.b bVar) throws RemoteException {
        ((zzpx) bVar).zzr(this, this.zzc.zzb(), this.zza, this.zzb);
    }
}
