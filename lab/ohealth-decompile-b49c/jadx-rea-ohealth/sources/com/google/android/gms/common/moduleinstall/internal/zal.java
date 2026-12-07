package com.google.android.gms.common.moduleinstall.internal;

import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.moduleinstall.ModuleInstallResponse;
import com.oplus.aiunit.vision.kmm;
import com.oplus.aiunit.vision.nlm;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zal extends zaa {
    final /* synthetic */ nlm zaa;

    public zal(f fVar, nlm nlmVar) {
        this.zaa = nlmVar;
        Objects.requireNonNull(fVar);
    }

    @Override // com.google.android.gms.common.moduleinstall.internal.zaa, com.google.android.gms.common.moduleinstall.internal.zae
    public final void zac(Status status, @Nullable ModuleInstallResponse moduleInstallResponse) {
        kmm.c(status, moduleInstallResponse, this.zaa);
    }
}
