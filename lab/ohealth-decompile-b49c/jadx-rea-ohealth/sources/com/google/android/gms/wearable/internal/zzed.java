package com.google.android.gms.wearable.internal;

import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.ea1;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.tf0;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzed implements ea1 {
    final /* synthetic */ nlm zza;

    public zzed(zzex zzexVar, nlm nlmVar) {
        this.zza = nlmVar;
        Objects.requireNonNull(zzexVar);
    }

    @Override // com.oplus.aiunit.vision.ea1
    public final void setFailedResult(Status status) {
    }

    @Override // com.oplus.aiunit.vision.ea1
    public final /* bridge */ /* synthetic */ void setResult(Object obj) {
        zzdu zzduVar = (zzdu) obj;
        if (zzduVar.getStatus().isSuccess()) {
            this.zza.c(zzduVar.zza());
        } else {
            this.zza.b(tf0.a(zzduVar.getStatus()));
        }
    }
}
