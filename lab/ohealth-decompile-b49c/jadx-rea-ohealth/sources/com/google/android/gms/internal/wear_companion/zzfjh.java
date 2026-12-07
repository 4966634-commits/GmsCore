package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public abstract class zzfjh {
    protected zzfjf zza;
    protected zzfgz zzb;
    protected zzfjj zzc;

    public zzfjh(zzfgz zzfgzVar) {
        this.zzb = zzfgzVar;
    }

    public void zza(zzjxr<?> zzjxrVar) {
        this.zzb.setRetrofitCall(zzjxrVar);
    }

    public abstract void zzb(String str);

    public void zzc(String str, zzjxr zzjxrVar, zzjxu zzjxuVar, zzkac zzkacVar) {
        this.zzc.zza(str, zzjxrVar, zzjxuVar, zzkacVar);
    }

    public void zzd(zzjxr zzjxrVar, zzjxu zzjxuVar, zzkac zzkacVar) {
        this.zzc.zza(zzfjj.zza, zzjxrVar, zzjxuVar, zzkacVar);
    }
}
