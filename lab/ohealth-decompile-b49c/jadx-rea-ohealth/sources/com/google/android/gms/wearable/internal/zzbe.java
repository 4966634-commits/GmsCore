package com.google.android.gms.wearable.internal;

import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.ea1;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.tf0;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzbe implements ea1 {
    final /* synthetic */ nlm zza;

    public zzbe(zzbj zzbjVar, nlm nlmVar) {
        this.zza = nlmVar;
        Objects.requireNonNull(zzbjVar);
    }

    @Override // com.oplus.aiunit.vision.ea1
    public final void setFailedResult(Status status) {
        this.zza.b(tf0.a(status));
    }

    @Override // com.oplus.aiunit.vision.ea1
    public final /* bridge */ /* synthetic */ void setResult(Object obj) {
        zzbi zzbiVar = (zzbi) obj;
        if (zzbiVar.getStatus().isSuccess()) {
            this.zza.c(zzbiVar.zza());
        } else {
            this.zza.b(tf0.a(zzbiVar.getStatus()));
        }
    }
}
