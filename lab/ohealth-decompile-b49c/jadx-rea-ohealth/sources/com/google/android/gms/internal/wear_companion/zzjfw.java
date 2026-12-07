package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzjfw implements zzjbn {
    final /* synthetic */ Class zza;
    final /* synthetic */ zzjbm zzb;

    public zzjfw(Class cls, zzjbm zzjbmVar) {
        this.zza = cls;
        this.zzb = zzjbmVar;
    }

    public final String toString() {
        zzjbm zzjbmVar = this.zzb;
        String name = this.zza.getName();
        String strValueOf = String.valueOf(zzjbmVar);
        StringBuilder sb = new StringBuilder(name.length() + 31 + strValueOf.length() + 1);
        sb.append("Factory[typeHierarchy=");
        sb.append(name);
        sb.append(",adapter=");
        sb.append(strValueOf);
        sb.append("]");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbn
    public final zzjbm zza(zzjal zzjalVar, zzjgu zzjguVar) {
        Class cls = this.zza;
        Class<?> clsZza = zzjguVar.zza();
        if (cls.isAssignableFrom(clsZza)) {
            return new zzjfv(this, this.zzb, clsZza);
        }
        return null;
    }
}
