package com.google.android.gms.wearable.internal;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.ea1;
import com.oplus.aiunit.vision.nlm;

/* loaded from: classes3.dex */
final class zznr implements ea1 {
    final nlm zza;

    public zznr(nlm nlmVar) {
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
        if (statusCode == 0 || statusCode == 4001) {
            this.zza.c(null);
        } else {
            setFailedResult(status);
        }
    }
}
