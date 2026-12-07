package com.google.android.gms.wearable.internal;

import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.kmm;
import com.oplus.aiunit.vision.nlm;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzfa extends zza {
    final /* synthetic */ nlm zza;

    public zzfa(zzff zzffVar, nlm nlmVar) {
        this.zza = nlmVar;
        Objects.requireNonNull(zzffVar);
    }

    @Override // com.google.android.gms.wearable.internal.zza, com.google.android.gms.wearable.internal.zzkd
    public final void zzy(Status status) {
        kmm.b(status, null, this.zza);
    }
}
