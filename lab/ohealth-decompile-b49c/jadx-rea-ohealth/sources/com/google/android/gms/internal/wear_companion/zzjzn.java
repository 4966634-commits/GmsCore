package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Objects;

/* loaded from: classes3.dex */
final class zzjzn extends zzjzu {
    private final Method zza;
    private final int zzb;
    private final String zzc;
    private final zzjyc zzd;
    private final boolean zze;

    public zzjzn(Method method, int i, String str, zzjyc zzjycVar, boolean z) {
        this.zza = method;
        this.zzb = i;
        Objects.requireNonNull(str, "name == null");
        this.zzc = str;
        this.zzd = zzjycVar;
        this.zze = z;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjzu
    public final void zza(zzjzz zzjzzVar, Object obj) throws IOException {
        if (obj != null) {
            zzjzzVar.zzd(this.zzc, obj.toString(), this.zze);
            return;
        }
        Method method = this.zza;
        int i = this.zzb;
        String str = this.zzc;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 41);
        sb.append("Path parameter \"");
        sb.append(str);
        sb.append("\" value must not be null.");
        throw zzkam.zzc(method, i, sb.toString(), new Object[0]);
    }
}
