package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.xed;
import com.oplus.aiunit.vision.y22;
import okhttp3.MediaType;
import okhttp3.ResponseBody;

/* loaded from: classes3.dex */
final class zzjyy extends ResponseBody {
    private final ResponseBody zza;
    private final y22 zzb;

    public zzjyy(ResponseBody responseBody) {
        this.zza = responseBody;
        this.zzb = xed.d(new zzjyx(this, responseBody.get$this_asResponseBody()));
    }

    @Override // okhttp3.ResponseBody, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.zza.close();
    }

    @Override // okhttp3.ResponseBody
    /* renamed from: contentLength */
    public final long get$contentLength() {
        return this.zza.get$contentLength();
    }

    @Override // okhttp3.ResponseBody
    /* renamed from: contentType */
    public final MediaType get$contentType() {
        return this.zza.get$contentType();
    }

    @Override // okhttp3.ResponseBody
    /* renamed from: source */
    public final y22 get$this_asResponseBody() {
        return this.zzb;
    }
}
