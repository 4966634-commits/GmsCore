package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.x22;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* loaded from: classes3.dex */
final class zzjzy extends RequestBody {
    private final RequestBody zza;
    private final MediaType zzb;

    public zzjzy(RequestBody requestBody, MediaType mediaType) {
        this.zza = requestBody;
        this.zzb = mediaType;
    }

    @Override // okhttp3.RequestBody
    public final long contentLength() throws IOException {
        return this.zza.contentLength();
    }

    @Override // okhttp3.RequestBody
    /* renamed from: contentType */
    public final MediaType getContentType() {
        return this.zzb;
    }

    @Override // okhttp3.RequestBody
    public final void writeTo(x22 x22Var) throws IOException {
        this.zza.writeTo(x22Var);
    }
}
