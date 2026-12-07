package com.google.android.gms.wearable.internal;

import com.oplus.aiunit.vision.kmm;
import com.oplus.aiunit.vision.nlm;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzny extends zza {
    final /* synthetic */ nlm zza;

    public zzny(zzop zzopVar, nlm nlmVar) {
        this.zza = nlmVar;
        Objects.requireNonNull(zzopVar);
    }

    @Override // com.google.android.gms.wearable.internal.zza, com.google.android.gms.wearable.internal.zzkd
    public final void zzK(zzif zzifVar) {
        kmm.b(zznn.zza(zzifVar.zza), Boolean.valueOf(zzifVar.zzb), this.zza);
    }
}
