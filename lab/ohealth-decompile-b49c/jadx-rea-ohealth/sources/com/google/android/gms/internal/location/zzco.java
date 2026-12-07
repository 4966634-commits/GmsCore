package com.google.android.gms.internal.location;

import android.os.RemoteException;
import com.google.android.gms.location.zzu;
import com.oplus.aiunit.vision.kmm;
import com.oplus.aiunit.vision.nlm;

/* loaded from: classes3.dex */
final class zzco extends zzj {
    final /* synthetic */ nlm zza;
    final /* synthetic */ zzu zzb;

    public zzco(nlm nlmVar, zzu zzuVar) {
        this.zza = nlmVar;
        this.zzb = zzuVar;
    }

    @Override // com.google.android.gms.internal.location.zzk
    public final void zzd(zzg zzgVar) {
        kmm.a(zzgVar.getStatus(), this.zza);
    }

    @Override // com.google.android.gms.internal.location.zzk
    public final void zze() throws RemoteException {
        this.zzb.zze();
    }
}
