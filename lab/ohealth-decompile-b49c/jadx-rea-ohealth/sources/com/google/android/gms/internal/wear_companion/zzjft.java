package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzjft implements zzjbn {
    final /* synthetic */ Class zza;
    final /* synthetic */ Class zzb;
    final /* synthetic */ zzjbm zzc;

    public zzjft(Class cls, Class cls2, zzjbm zzjbmVar) {
        this.zza = cls;
        this.zzb = cls2;
        this.zzc = zzjbmVar;
    }

    public final String toString() {
        zzjbm zzjbmVar = this.zzc;
        Class cls = this.zza;
        String name = this.zzb.getName();
        String name2 = cls.getName();
        String strValueOf = String.valueOf(zzjbmVar);
        int length = name.length();
        StringBuilder sb = new StringBuilder(length + 14 + name2.length() + 9 + strValueOf.length() + 1);
        sb.append("Factory[type=");
        sb.append(name);
        sb.append("+");
        sb.append(name2);
        sb.append(",adapter=");
        sb.append(strValueOf);
        sb.append("]");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjbn
    public final zzjbm zza(zzjal zzjalVar, zzjgu zzjguVar) {
        Class clsZza = zzjguVar.zza();
        if (clsZza == this.zza || clsZza == this.zzb) {
            return this.zzc;
        }
        return null;
    }
}
