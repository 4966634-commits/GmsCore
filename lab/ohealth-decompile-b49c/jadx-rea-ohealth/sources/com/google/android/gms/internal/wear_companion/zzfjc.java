package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.al8;
import com.oplus.aiunit.vision.x22;
import com.oplus.aiunit.vision.xed;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* loaded from: classes3.dex */
final class zzfjc extends RequestBody {
    final /* synthetic */ RequestBody zza;
    final /* synthetic */ zzfjd zzb;

    public zzfjc(zzfjd zzfjdVar, RequestBody requestBody) {
        this.zzb = zzfjdVar;
        this.zza = requestBody;
    }

    @Override // okhttp3.RequestBody
    public final long contentLength() {
        return -1L;
    }

    @Override // okhttp3.RequestBody
    /* renamed from: contentType */
    public final MediaType getContentType() {
        return this.zza.getContentType();
    }

    @Override // okhttp3.RequestBody
    public final void writeTo(x22 x22Var) throws IOException {
        x22 x22VarC = xed.c(new al8(x22Var));
        this.zza.writeTo(x22VarC);
        x22VarC.close();
    }
}
