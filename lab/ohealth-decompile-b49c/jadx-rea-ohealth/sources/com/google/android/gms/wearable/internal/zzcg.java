package com.google.android.gms.wearable.internal;

import android.net.Uri;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import com.oplus.aiunit.vision.p2h;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzcg extends zzag {
    final /* synthetic */ Uri zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ zzck zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcg(zzck zzckVar, c cVar, Uri uri, long j, long j2) {
        super(cVar);
        this.zza = uri;
        this.zzb = j;
        this.zzc = j2;
        Objects.requireNonNull(zzckVar);
        this.zzd = zzckVar;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ p2h createFailedResult(Status status) {
        return status;
    }

    @Override // com.google.android.gms.common.api.internal.a
    public final /* bridge */ /* synthetic */ void doExecute(a.b bVar) throws RemoteException {
        ((zzpx) bVar).zzs(this, this.zzd.zzb(), this.zza, this.zzb, this.zzc);
    }
}
