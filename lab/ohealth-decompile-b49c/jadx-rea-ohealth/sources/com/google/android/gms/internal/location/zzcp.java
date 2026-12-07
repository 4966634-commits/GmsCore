package com.google.android.gms.internal.location;

import android.os.RemoteException;
import com.oplus.aiunit.vision.kmm;
import com.oplus.aiunit.vision.nlm;

/* loaded from: classes3.dex */
final class zzcp extends zzj {
    final /* synthetic */ nlm zza;
    final /* synthetic */ com.google.android.gms.location.zzr zzb;

    public zzcp(nlm nlmVar, com.google.android.gms.location.zzr zzrVar) {
        this.zza = nlmVar;
        this.zzb = zzrVar;
    }

    @Override // com.google.android.gms.internal.location.zzk
    public final void zzd(zzg zzgVar) {
        kmm.a(zzgVar.getStatus(), this.zza);
    }

    @Override // com.google.android.gms.internal.location.zzk
    public final void zze() throws RemoteException {
        this.zzb.zzf();
    }
}
