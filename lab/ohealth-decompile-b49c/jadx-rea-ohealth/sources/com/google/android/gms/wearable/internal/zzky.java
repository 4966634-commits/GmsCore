package com.google.android.gms.wearable.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.wearable.MessageApi;
import com.oplus.aiunit.vision.ea1;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.tf0;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzky implements ea1 {
    final /* synthetic */ nlm zza;

    public zzky(zzlk zzlkVar, nlm nlmVar) {
        this.zza = nlmVar;
        Objects.requireNonNull(zzlkVar);
    }

    @Override // com.oplus.aiunit.vision.ea1
    public final void setFailedResult(Status status) {
        this.zza.b(tf0.a(status));
    }

    @Override // com.oplus.aiunit.vision.ea1
    public final /* bridge */ /* synthetic */ void setResult(Object obj) {
        MessageApi.SendMessageResult sendMessageResult = (MessageApi.SendMessageResult) obj;
        if (sendMessageResult.getStatus().isSuccess()) {
            this.zza.c(Integer.valueOf(sendMessageResult.getRequestId()));
        } else {
            this.zza.b(tf0.a(sendMessageResult.getStatus()));
        }
    }
}
