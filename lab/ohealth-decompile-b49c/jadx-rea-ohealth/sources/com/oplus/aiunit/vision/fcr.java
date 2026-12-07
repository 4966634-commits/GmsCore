package com.oplus.aiunit.vision;

import com.google.android.gms.common.api.Status;

/* loaded from: classes3.dex */
public final class fcr implements ea1<Status> {
    public final /* synthetic */ nlm a;

    public fcr(nlm nlmVar) {
        this.a = nlmVar;
    }

    @Override // com.oplus.aiunit.vision.ea1
    public final void setFailedResult(Status status) {
        throw new UnsupportedOperationException("This method should never get invoked");
    }

    @Override // com.oplus.aiunit.vision.ea1
    public final /* synthetic */ void setResult(Status status) {
        Status status2 = status;
        kmm.b(status2, Boolean.valueOf(status2.isSuccess()), this.a);
    }
}
