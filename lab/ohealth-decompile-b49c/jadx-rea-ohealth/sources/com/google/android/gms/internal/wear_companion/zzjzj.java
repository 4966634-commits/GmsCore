package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;

/* loaded from: classes3.dex */
final class zzjzj extends zzjzu {
    private final Method zza;
    private final int zzb;
    private final zzjyc zzc;

    public zzjzj(Method method, int i, zzjyc zzjycVar) {
        this.zza = method;
        this.zzb = i;
        this.zzc = zzjycVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjzu
    public final /* synthetic */ void zza(zzjzz zzjzzVar, Object obj) throws IOException {
        Map map = (Map) obj;
        if (map == null) {
            throw zzkam.zzc(this.zza, this.zzb, "Header map was null.", new Object[0]);
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str == null) {
                throw zzkam.zzc(this.zza, this.zzb, "Header map contained null key.", new Object[0]);
            }
            Object value = entry.getValue();
            if (value == null) {
                Method method = this.zza;
                int i = this.zzb;
                StringBuilder sb = new StringBuilder(str.length() + 43);
                sb.append("Header map contained null value for key '");
                sb.append(str);
                sb.append("'.");
                throw zzkam.zzc(method, i, sb.toString(), new Object[0]);
            }
            zzjzzVar.zzb(str, value.toString());
        }
    }
}
