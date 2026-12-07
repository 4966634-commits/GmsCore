package com.google.android.gms.common.moduleinstall.internal;

import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.kmm;
import com.oplus.aiunit.vision.nlm;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zak extends zaa {
    final /* synthetic */ nlm zaa;

    public zak(f fVar, nlm nlmVar) {
        this.zaa = nlmVar;
        Objects.requireNonNull(fVar);
    }

    @Override // com.google.android.gms.common.moduleinstall.internal.zaa, com.google.android.gms.common.moduleinstall.internal.zae
    public final void zae(Status status) {
        kmm.c(status, null, this.zaa);
    }
}
