package com.google.android.gms.internal.smartdevice;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.ea1;
import com.oplus.aiunit.vision.nlm;

/* loaded from: classes3.dex */
public final class zzp implements ea1 {
    private final nlm zza;

    public zzp(nlm nlmVar) {
        this.zza = nlmVar;
    }

    @Override // com.oplus.aiunit.vision.ea1
    public final void setFailedResult(Status status) {
        this.zza.b(new ApiException(status));
    }

    @Override // com.oplus.aiunit.vision.ea1
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final void setResult(Status status) {
        if (status.isSuccess()) {
            this.zza.c(null);
        } else {
            this.zza.b(new ApiException(status));
        }
    }
}
