package com.google.android.gms.wearable.internal;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.ea1;
import com.oplus.aiunit.vision.nlm;

/* loaded from: classes3.dex */
final class zznq implements ea1 {
    final nlm zza;

    public zznq(nlm nlmVar) {
        this.zza = nlmVar;
    }

    @Override // com.oplus.aiunit.vision.ea1
    public final void setFailedResult(Status status) {
        this.zza.b(new ApiException(status));
    }

    @Override // com.oplus.aiunit.vision.ea1
    public final /* bridge */ /* synthetic */ void setResult(Object obj) {
        Status status = (Status) obj;
        int statusCode = status.getStatusCode();
        if (statusCode == 0) {
            this.zza.c(Boolean.TRUE);
        } else if (statusCode == 4002) {
            this.zza.c(Boolean.FALSE);
        } else {
            setFailedResult(status);
        }
    }
}
