package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzjdy implements zzjbn {
    @Override // com.google.android.gms.internal.wear_companion.zzjbn
    public final zzjbm zza(zzjal zzjalVar, zzjgu zzjguVar) {
        Class clsZza = zzjguVar.zza();
        if (!Enum.class.isAssignableFrom(clsZza) || clsZza == Enum.class) {
            return null;
        }
        if (!clsZza.isEnum()) {
            clsZza = clsZza.getSuperclass();
        }
        return new zzjdz(clsZza, null);
    }
}
