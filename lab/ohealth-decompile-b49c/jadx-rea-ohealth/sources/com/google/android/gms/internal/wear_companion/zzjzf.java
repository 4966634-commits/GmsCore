package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.lang.reflect.Method;
import okhttp3.RequestBody;

/* loaded from: classes3.dex */
final class zzjzf extends zzjzu {
    private final Method zza;
    private final int zzb;
    private final zzjyc zzc;

    public zzjzf(Method method, int i, zzjyc zzjycVar) {
        this.zza = method;
        this.zzb = i;
        this.zzc = zzjycVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjzu
    public final void zza(zzjzz zzjzzVar, Object obj) {
        if (obj == null) {
            throw zzkam.zzc(this.zza, this.zzb, "Body parameter value must not be null.", new Object[0]);
        }
        try {
            zzjzzVar.zzi((RequestBody) this.zzc.zza(obj));
        } catch (IOException e) {
            Method method = this.zza;
            int i = this.zzb;
            String string = obj.toString();
            StringBuilder sb = new StringBuilder(string.length() + 33);
            sb.append("Unable to convert ");
            sb.append(string);
            sb.append(" to RequestBody");
            throw zzkam.zzb(method, e, i, sb.toString(), new Object[0]);
        }
    }
}
