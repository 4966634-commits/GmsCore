package com.google.android.gms.wearable.internal;

import android.os.RemoteException;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.yug;

/* loaded from: classes3.dex */
final /* synthetic */ class zzdd implements yug {
    private final /* synthetic */ zzdg zza;
    private final /* synthetic */ zzkr zzb;

    public /* synthetic */ zzdd(zzdg zzdgVar, zzkr zzkrVar) {
        this.zza = zzdgVar;
        this.zzb = zzkrVar;
    }

    @Override // com.oplus.aiunit.vision.yug
    public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
        ((zzki) ((zzpx) obj).getService()).zzaA(new zzcz(this.zza, (nlm) obj2), this.zzb);
    }
}
