package com.google.android.gms.internal.wear_companion;

import java.lang.reflect.Type;
import java.util.Map;

/* loaded from: classes3.dex */
public final class zzjef implements zzjbn {
    private final zzjck zza;

    public zzjef(zzjck zzjckVar, boolean z) {
        this.zza = zzjckVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbn
    public final zzjbm zza(zzjal zzjalVar, zzjgu zzjguVar) {
        Type typeZzb = zzjguVar.zzb();
        Class clsZza = zzjguVar.zza();
        if (!Map.class.isAssignableFrom(clsZza)) {
            return null;
        }
        Type[] typeArrZzf = zzjcq.zzf(typeZzb, clsZza);
        Type type = typeArrZzf[0];
        Type type2 = typeArrZzf[1];
        return new zzjee(this, new zzjex(zzjalVar, (type == Boolean.TYPE || type == Boolean.class) ? zzjgf.zzf : zzjalVar.zzb(zzjgu.zzc(type)), type), new zzjex(zzjalVar, zzjalVar.zzb(zzjgu.zzc(type2)), type2), this.zza.zzb(zzjguVar, false));
    }
}
