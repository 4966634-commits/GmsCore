package com.oplus.aiunit.vision;

import com.google.android.gms.common.api.Status;

/* loaded from: classes3.dex */
public final class kcr implements ea1<Status> {
    public final /* synthetic */ nlm a;

    public kcr(nlm nlmVar) {
        this.a = nlmVar;
    }

    @Override // com.oplus.aiunit.vision.ea1
    public final void setFailedResult(Status status) {
        throw new UnsupportedOperationException("This method should never get invoked");
    }

    @Override // com.oplus.aiunit.vision.ea1
    public final /* synthetic */ void setResult(Status status) {
        kmm.a(status, this.a);
    }
}
