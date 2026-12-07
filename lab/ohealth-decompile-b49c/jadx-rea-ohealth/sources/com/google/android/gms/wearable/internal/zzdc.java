package com.google.android.gms.wearable.internal;

import android.os.RemoteException;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.yug;

/* loaded from: classes3.dex */
final /* synthetic */ class zzdc implements yug {
    private final /* synthetic */ zzdg zza;
    private final /* synthetic */ zzkn zzb;

    public /* synthetic */ zzdc(zzdg zzdgVar, zzkn zzknVar) {
        this.zza = zzdgVar;
        this.zzb = zzknVar;
    }

    @Override // com.oplus.aiunit.vision.yug
    public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
        ((zzki) ((zzpx) obj).getService()).zzay(new zzcy(this.zza, (nlm) obj2), this.zzb);
    }
}
