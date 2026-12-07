package com.google.android.gms.wearable.internal;

import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.ea1;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.tf0;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzls implements ea1 {
    final /* synthetic */ nlm zza;

    public zzls(zzmf zzmfVar, nlm nlmVar) {
        this.zza = nlmVar;
        Objects.requireNonNull(zzmfVar);
    }

    @Override // com.oplus.aiunit.vision.ea1
    public final void setFailedResult(Status status) {
        this.zza.b(tf0.a(status));
    }

    @Override // com.oplus.aiunit.vision.ea1
    public final /* bridge */ /* synthetic */ void setResult(Object obj) {
        zzlv zzlvVar = (zzlv) obj;
        if (zzlvVar.getStatus().isSuccess()) {
            this.zza.c(zzlvVar.zza());
        } else {
            this.zza.b(tf0.a(zzlvVar.getStatus()));
        }
    }
}
