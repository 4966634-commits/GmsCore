package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.l22;
import com.oplus.aiunit.vision.x22;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* loaded from: classes3.dex */
final class zzfjb extends RequestBody {
    final /* synthetic */ RequestBody zza;
    final /* synthetic */ l22 zzb;
    final /* synthetic */ zzfjd zzc;

    public zzfjb(zzfjd zzfjdVar, RequestBody requestBody, l22 l22Var) {
        this.zzc = zzfjdVar;
        this.zza = requestBody;
        this.zzb = l22Var;
    }

    @Override // okhttp3.RequestBody
    public final long contentLength() {
        return this.zzb.getSize();
    }

    @Override // okhttp3.RequestBody
    /* renamed from: contentType */
    public final MediaType getContentType() {
        return ((zzfjc) this.zza).zza.getContentType();
    }

    @Override // okhttp3.RequestBody
    public final void writeTo(x22 x22Var) throws IOException {
        x22Var.E(this.zzb.y0());
    }
}
