package com.google.android.gms.internal.location;

import com.oplus.aiunit.vision.kmm;
import com.oplus.aiunit.vision.nlm;

/* loaded from: classes3.dex */
final class zzcn extends zzj {
    final /* synthetic */ Object zza;
    final /* synthetic */ nlm zzb;

    public zzcn(Object obj, nlm nlmVar) {
        this.zza = obj;
        this.zzb = nlmVar;
    }

    @Override // com.google.android.gms.internal.location.zzk
    public final void zzd(zzg zzgVar) {
        kmm.b(zzgVar.getStatus(), this.zza, this.zzb);
    }

    @Override // com.google.android.gms.internal.location.zzk
    public final void zze() {
    }
}
