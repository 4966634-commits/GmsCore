package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.y22;
import okhttp3.MediaType;
import okhttp3.ResponseBody;

/* loaded from: classes3.dex */
final class zzjyz extends ResponseBody {
    private final MediaType zza;
    private final long zzb;

    public zzjyz(MediaType mediaType, long j) {
        this.zza = mediaType;
        this.zzb = j;
    }

    @Override // okhttp3.ResponseBody
    /* renamed from: contentLength */
    public final long get$contentLength() {
        return this.zzb;
    }

    @Override // okhttp3.ResponseBody
    /* renamed from: contentType */
    public final MediaType get$contentType() {
        return this.zza;
    }

    @Override // okhttp3.ResponseBody
    /* renamed from: source */
    public final y22 get$this_asResponseBody() {
        throw new IllegalStateException("Cannot read raw response body of a converted body.");
    }
}
