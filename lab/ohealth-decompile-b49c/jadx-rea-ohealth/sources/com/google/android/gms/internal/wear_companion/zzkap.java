package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import okhttp3.ResponseBody;

/* loaded from: classes3.dex */
final class zzkap implements zzjyc {
    private final zzjal zza;
    private final zzjbm zzb;

    public zzkap(zzjal zzjalVar, zzjbm zzjbmVar) {
        this.zza = zzjalVar;
        this.zzb = zzjbmVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjyc
    public final /* synthetic */ Object zza(Object obj) throws IOException {
        ResponseBody responseBody = (ResponseBody) obj;
        zzjgw zzjgwVarZzh = this.zza.zzh(responseBody.charStream());
        try {
            Object objZza = this.zzb.zza(zzjgwVarZzh);
            if (zzjgwVarZzh.zzu() == zzjgx.zzj) {
                return objZza;
            }
            throw new zzjas("JSON document was not fully consumed.");
        } finally {
            responseBody.close();
        }
    }
}
