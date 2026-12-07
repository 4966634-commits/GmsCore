package com.google.android.gms.wearable.internal;

import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.kmm;
import com.oplus.aiunit.vision.nlm;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzfk extends zza {
    final /* synthetic */ nlm zza;

    public zzfk(zzgb zzgbVar, nlm nlmVar) {
        this.zza = nlmVar;
        Objects.requireNonNull(zzgbVar);
    }

    @Override // com.google.android.gms.wearable.internal.zza, com.google.android.gms.wearable.internal.zzkd
    public final void zzy(Status status) {
        kmm.b(status, null, this.zza);
    }
}
