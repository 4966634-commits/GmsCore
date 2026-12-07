package com.google.android.gms.common.moduleinstall.internal;

import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.oplus.aiunit.vision.kmm;
import com.oplus.aiunit.vision.nlm;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zaj extends zaa {
    final /* synthetic */ nlm zaa;

    public zaj(f fVar, nlm nlmVar) {
        this.zaa = nlmVar;
        Objects.requireNonNull(fVar);
    }

    @Override // com.google.android.gms.common.moduleinstall.internal.zaa, com.google.android.gms.common.moduleinstall.internal.zae
    public final void zab(Status status, @Nullable ModuleAvailabilityResponse moduleAvailabilityResponse) {
        kmm.c(status, moduleAvailabilityResponse, this.zaa);
    }
}
