package com.google.android.gms.common.moduleinstall.internal;

import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.moduleinstall.ModuleInstallIntentResponse;
import com.oplus.aiunit.vision.kmm;
import com.oplus.aiunit.vision.nlm;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zao extends zaa {
    final /* synthetic */ nlm zaa;

    public zao(f fVar, nlm nlmVar) {
        this.zaa = nlmVar;
        Objects.requireNonNull(fVar);
    }

    @Override // com.google.android.gms.common.moduleinstall.internal.zaa, com.google.android.gms.common.moduleinstall.internal.zae
    public final void zad(Status status, @Nullable ModuleInstallIntentResponse moduleInstallIntentResponse) {
        kmm.c(status, moduleInstallIntentResponse, this.zaa);
    }
}
