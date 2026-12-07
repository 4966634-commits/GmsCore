package com.google.android.gms.wearable.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.wearable.Channel;
import com.oplus.aiunit.vision.ise;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes3.dex */
final class zzcj implements Channel.GetOutputStreamResult {
    private final Status zza;
    private final OutputStream zzb;

    public zzcj(Status status, OutputStream outputStream) {
        this.zza = (Status) ise.l(status);
        this.zzb = outputStream;
    }

    @Override // com.google.android.gms.wearable.Channel.GetOutputStreamResult
    public final OutputStream getOutputStream() {
        return this.zzb;
    }

    @Override // com.google.android.gms.wearable.Channel.GetOutputStreamResult, com.oplus.aiunit.vision.p2h
    public final Status getStatus() {
        return this.zza;
    }

    @Override // com.google.android.gms.wearable.Channel.GetOutputStreamResult, com.oplus.aiunit.vision.sug
    public final void release() throws IOException {
        OutputStream outputStream = this.zzb;
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException unused) {
            }
        }
    }
}
