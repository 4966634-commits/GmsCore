package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;
import okhttp3.Headers;
import okhttp3.RequestBody;

/* loaded from: classes3.dex */
final class zzjzm extends zzjzu {
    private final Method zza;
    private final int zzb;
    private final zzjyc zzc;
    private final String zzd;

    public zzjzm(Method method, int i, zzjyc zzjycVar, String str) {
        this.zza = method;
        this.zzb = i;
        this.zzc = zzjycVar;
        this.zzd = str;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjzu
    public final /* synthetic */ void zza(zzjzz zzjzzVar, Object obj) throws IOException {
        Map map = (Map) obj;
        if (map == null) {
            throw zzkam.zzc(this.zza, this.zzb, "Part map was null.", new Object[0]);
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str == null) {
                throw zzkam.zzc(this.zza, this.zzb, "Part map contained null key.", new Object[0]);
            }
            Object value = entry.getValue();
            if (value == null) {
                Method method = this.zza;
                int i = this.zzb;
                StringBuilder sb = new StringBuilder(str.length() + 41);
                sb.append("Part map contained null value for key '");
                sb.append(str);
                sb.append("'.");
                throw zzkam.zzc(method, i, sb.toString(), new Object[0]);
            }
            StringBuilder sb2 = new StringBuilder(str.length() + 18);
            sb2.append("form-data; name=\"");
            sb2.append(str);
            sb2.append("\"");
            zzjzzVar.zzg(Headers.of("Content-Disposition", sb2.toString(), "Content-Transfer-Encoding", this.zzd), (RequestBody) this.zzc.zza(value));
        }
    }
}
