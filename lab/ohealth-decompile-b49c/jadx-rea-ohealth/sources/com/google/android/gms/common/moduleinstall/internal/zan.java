package com.google.android.gms.common.moduleinstall.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.oplus.aiunit.vision.kmm;
import com.oplus.aiunit.vision.nlm;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zan extends IStatusCallback.Stub {
    final /* synthetic */ nlm zaa;

    public zan(f fVar, nlm nlmVar) {
        this.zaa = nlmVar;
        Objects.requireNonNull(fVar);
    }

    @Override // com.google.android.gms.common.api.internal.IStatusCallback
    public final void onResult(Status status) {
        kmm.c(status, Boolean.TRUE, this.zaa);
    }
}
