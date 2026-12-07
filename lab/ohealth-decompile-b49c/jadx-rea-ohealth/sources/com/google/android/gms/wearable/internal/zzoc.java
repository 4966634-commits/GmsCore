package com.google.android.gms.wearable.internal;

import com.oplus.aiunit.vision.kmm;
import com.oplus.aiunit.vision.nlm;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzoc extends zza {
    final /* synthetic */ nlm zza;

    public zzoc(zzop zzopVar, nlm nlmVar) {
        this.zza = nlmVar;
        Objects.requireNonNull(zzopVar);
    }

    @Override // com.google.android.gms.wearable.internal.zza, com.google.android.gms.wearable.internal.zzkd
    public final void zzN(zzah zzahVar) {
        kmm.b(zznn.zza(zzahVar.zza), Boolean.valueOf(zzahVar.zzb), this.zza);
    }
}
