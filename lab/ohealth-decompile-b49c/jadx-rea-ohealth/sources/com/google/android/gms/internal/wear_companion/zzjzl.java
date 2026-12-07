package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.lang.reflect.Method;
import okhttp3.Headers;
import okhttp3.RequestBody;

/* loaded from: classes3.dex */
final class zzjzl extends zzjzu {
    private final Method zza;
    private final int zzb;
    private final Headers zzc;
    private final zzjyc zzd;

    public zzjzl(Method method, int i, Headers headers, zzjyc zzjycVar) {
        this.zza = method;
        this.zzb = i;
        this.zzc = headers;
        this.zzd = zzjycVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjzu
    public final void zza(zzjzz zzjzzVar, Object obj) {
        if (obj == null) {
            return;
        }
        try {
            zzjzzVar.zzg(this.zzc, (RequestBody) this.zzd.zza(obj));
        } catch (IOException e) {
            Method method = this.zza;
            int i = this.zzb;
            String string = obj.toString();
            StringBuilder sb = new StringBuilder(string.length() + 33);
            sb.append("Unable to convert ");
            sb.append(string);
            sb.append(" to RequestBody");
            throw zzkam.zzc(method, i, sb.toString(), e);
        }
    }
}
