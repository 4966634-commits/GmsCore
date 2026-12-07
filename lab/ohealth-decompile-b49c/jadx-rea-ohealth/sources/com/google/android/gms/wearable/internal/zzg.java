package com.google.android.gms.wearable.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import com.oplus.aiunit.vision.hbe;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.p2h;
import com.oplus.aiunit.vision.twa;

/* loaded from: classes3.dex */
final class zzg extends zzag {
    private Object zza;
    private twa zzb;
    private final zzf zzc;

    private zzg(c cVar, Object obj, twa twaVar, zzf zzfVar) {
        super(cVar);
        this.zza = ise.l(obj);
        this.zzb = (twa) ise.l(twaVar);
        this.zzc = (zzf) ise.l(zzfVar);
    }

    public static hbe zza(c cVar, zzf zzfVar, Object obj) {
        return cVar.a(new zzg(cVar, obj, cVar.g(obj), zzfVar));
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ p2h createFailedResult(Status status) {
        this.zza = null;
        this.zzb = null;
        return status;
    }

    @Override // com.google.android.gms.common.api.internal.a
    public final /* bridge */ /* synthetic */ void doExecute(a.b bVar) throws RemoteException {
        this.zzc.zza((zzpx) bVar, this, this.zza, this.zzb);
        this.zza = null;
        this.zzb = null;
    }
}
