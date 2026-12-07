package com.google.android.gms.common.moduleinstall.internal;

import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.moduleinstall.ModuleInstallResponse;
import com.oplus.aiunit.vision.kmm;
import com.oplus.aiunit.vision.nca;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.uwa;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
final class zam extends zaa {
    final /* synthetic */ AtomicReference zaa;
    final /* synthetic */ nlm zab;
    final /* synthetic */ nca zac;
    final /* synthetic */ f zad;

    public zam(f fVar, AtomicReference atomicReference, nlm nlmVar, nca ncaVar) {
        this.zaa = atomicReference;
        this.zab = nlmVar;
        this.zac = ncaVar;
        Objects.requireNonNull(fVar);
        this.zad = fVar;
    }

    @Override // com.google.android.gms.common.moduleinstall.internal.zaa, com.google.android.gms.common.moduleinstall.internal.zae
    public final void zac(Status status, @Nullable ModuleInstallResponse moduleInstallResponse) {
        if (moduleInstallResponse != null) {
            this.zaa.set(moduleInstallResponse);
        }
        kmm.c(status, null, this.zab);
        if (!status.isSuccess() || (moduleInstallResponse != null && moduleInstallResponse.zaa())) {
            this.zad.doUnregisterEventListener(uwa.c(this.zac, nca.class.getSimpleName()), 27306);
        }
    }
}
