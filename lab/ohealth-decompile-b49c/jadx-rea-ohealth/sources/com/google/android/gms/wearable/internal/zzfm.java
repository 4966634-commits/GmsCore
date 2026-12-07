package com.google.android.gms.wearable.internal;

import com.oplus.aiunit.vision.kmm;
import com.oplus.aiunit.vision.nlm;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzfm extends zza {
    final /* synthetic */ nlm zza;

    public zzfm(zzgb zzgbVar, nlm nlmVar) {
        this.zza = nlmVar;
        Objects.requireNonNull(zzgbVar);
    }

    @Override // com.google.android.gms.wearable.internal.zza, com.google.android.gms.wearable.internal.zzkd
    public final void zzG(zzgc zzgcVar) {
        kmm.b(zznn.zza(zzgcVar.zza), new zzga(zzgcVar), this.zza);
    }
}
