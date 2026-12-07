package com.google.android.gms.wearable.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.wearable.Channel;
import com.oplus.aiunit.vision.ise;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes3.dex */
final class zzci implements Channel.GetInputStreamResult {
    private final Status zza;
    private final InputStream zzb;

    public zzci(Status status, InputStream inputStream) {
        this.zza = (Status) ise.l(status);
        this.zzb = inputStream;
    }

    @Override // com.google.android.gms.wearable.Channel.GetInputStreamResult
    public final InputStream getInputStream() {
        return this.zzb;
    }

    @Override // com.google.android.gms.wearable.Channel.GetInputStreamResult, com.oplus.aiunit.vision.p2h
    public final Status getStatus() {
        return this.zza;
    }

    @Override // com.google.android.gms.wearable.Channel.GetInputStreamResult, com.oplus.aiunit.vision.sug
    public final void release() throws IOException {
        InputStream inputStream = this.zzb;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }
}
