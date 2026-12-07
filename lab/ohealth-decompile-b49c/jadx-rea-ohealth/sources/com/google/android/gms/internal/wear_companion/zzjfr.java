package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzjfr implements zzjbn {
    final /* synthetic */ Class zza;
    final /* synthetic */ zzjbm zzb;

    public zzjfr(Class cls, zzjbm zzjbmVar) {
        this.zza = cls;
        this.zzb = zzjbmVar;
    }

    public final String toString() {
        zzjbm zzjbmVar = this.zzb;
        String name = this.zza.getName();
        String strValueOf = String.valueOf(zzjbmVar);
        StringBuilder sb = new StringBuilder(name.length() + 22 + strValueOf.length() + 1);
        sb.append("Factory[type=");
        sb.append(name);
        sb.append(",adapter=");
        sb.append(strValueOf);
        sb.append("]");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbn
    public final zzjbm zza(zzjal zzjalVar, zzjgu zzjguVar) {
        if (zzjguVar.zza() == this.zza) {
            return this.zzb;
        }
        return null;
    }
}
