package com.google.android.gms.wearable.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.wearable.MessageApi;

/* loaded from: classes3.dex */
public final class zzkw implements MessageApi.SendMessageResult {
    private final Status zza;
    private final int zzb;

    public zzkw(Status status, int i) {
        this.zza = status;
        this.zzb = i;
    }

    @Override // com.google.android.gms.wearable.MessageApi.SendMessageResult
    public final int getRequestId() {
        return this.zzb;
    }

    @Override // com.google.android.gms.wearable.MessageApi.SendMessageResult, com.oplus.aiunit.vision.p2h
    public final Status getStatus() {
        return this.zza;
    }
}
