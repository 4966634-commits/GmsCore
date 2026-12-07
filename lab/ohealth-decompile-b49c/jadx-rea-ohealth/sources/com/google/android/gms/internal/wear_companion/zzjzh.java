package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;

/* loaded from: classes3.dex */
final class zzjzh extends zzjzu {
    private final Method zza;
    private final int zzb;
    private final zzjyc zzc;
    private final boolean zzd;

    public zzjzh(Method method, int i, zzjyc zzjycVar, boolean z) {
        this.zza = method;
        this.zzb = i;
        this.zzc = zzjycVar;
        this.zzd = z;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjzu
    public final /* synthetic */ void zza(zzjzz zzjzzVar, Object obj) throws IOException {
        Map map = (Map) obj;
        if (map == null) {
            throw zzkam.zzc(this.zza, this.zzb, "Field map was null.", new Object[0]);
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str == null) {
                throw zzkam.zzc(this.zza, this.zzb, "Field map contained null key.", new Object[0]);
            }
            Object value = entry.getValue();
            if (value == null) {
                Method method = this.zza;
                int i = this.zzb;
                StringBuilder sb = new StringBuilder(str.length() + 42);
                sb.append("Field map contained null value for key '");
                sb.append(str);
                sb.append("'.");
                throw zzkam.zzc(method, i, sb.toString(), new Object[0]);
            }
            String string = value.toString();
            if (string == null) {
                Method method2 = this.zza;
                int i2 = this.zzb;
                String string2 = value.toString();
                String name = this.zzc.getClass().getName();
                StringBuilder sb2 = new StringBuilder(string2.length() + 40 + name.length() + 10 + str.length() + 2);
                sb2.append("Field map value '");
                sb2.append(string2);
                sb2.append("' converted to null by ");
                sb2.append(name);
                sb2.append(" for key '");
                sb2.append(str);
                sb2.append("'.");
                throw zzkam.zzc(method2, i2, sb2.toString(), new Object[0]);
            }
            zzjzzVar.zzf(str, string, this.zzd);
        }
    }
}
