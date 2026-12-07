package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.l22;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* loaded from: classes3.dex */
final class zzkao implements zzjyc {
    private static final MediaType zza = MediaType.get("application/json; charset=UTF-8");
    private static final Charset zzb = Charset.forName("UTF-8");
    private final zzjal zzc;
    private final zzjbm zzd;

    public zzkao(zzjal zzjalVar, zzjbm zzjbmVar) {
        this.zzc = zzjalVar;
        this.zzd = zzjbmVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjyc
    public final /* synthetic */ Object zza(Object obj) throws IOException {
        l22 l22Var = new l22();
        zzjgy zzjgyVarZzg = this.zzc.zzg(new OutputStreamWriter(l22Var.i0(), zzb));
        this.zzd.zzb(zzjgyVarZzg, obj);
        zzjgyVarZzg.close();
        return RequestBody.create(zza, l22Var.A());
    }
}
