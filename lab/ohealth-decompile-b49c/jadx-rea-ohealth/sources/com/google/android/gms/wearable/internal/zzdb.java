package com.google.android.gms.wearable.internal;

import android.os.RemoteException;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.yug;

/* loaded from: classes3.dex */
final /* synthetic */ class zzdb implements yug {
    private final /* synthetic */ zzdg zza;
    private final /* synthetic */ zzkn zzb;

    public /* synthetic */ zzdb(zzdg zzdgVar, zzkn zzknVar) {
        this.zza = zzdgVar;
        this.zzb = zzknVar;
    }

    @Override // com.oplus.aiunit.vision.yug
    public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
        ((zzki) ((zzpx) obj).getService()).zzay(new zzcx(this.zza, (nlm) obj2), this.zzb);
    }
}
