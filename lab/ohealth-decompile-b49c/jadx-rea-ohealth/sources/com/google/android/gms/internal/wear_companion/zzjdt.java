package com.google.android.gms.internal.wear_companion;

import java.lang.reflect.Type;
import java.util.Collection;

/* loaded from: classes3.dex */
public final class zzjdt implements zzjbn {
    private final zzjck zza;

    public zzjdt(zzjck zzjckVar) {
        this.zza = zzjckVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbn
    public final zzjbm zza(zzjal zzjalVar, zzjgu zzjguVar) {
        Type typeZzb = zzjguVar.zzb();
        Class clsZza = zzjguVar.zza();
        if (!Collection.class.isAssignableFrom(clsZza)) {
            return null;
        }
        Type typeZze = zzjcq.zze(typeZzb, clsZza);
        return new zzjds(new zzjex(zzjalVar, zzjalVar.zzb(zzjgu.zzc(typeZze)), typeZze), this.zza.zzb(zzjguVar, false));
    }
}
