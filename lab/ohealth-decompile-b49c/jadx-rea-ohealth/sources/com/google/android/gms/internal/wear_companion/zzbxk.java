package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzbxk {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;
    private final zzjss zzd;
    private final zzjss zze;
    private final zzjss zzf;
    private final zzjss zzg;

    private zzbxk(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4, zzjss zzjssVar5, zzjss zzjssVar6, zzjss zzjssVar7) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
        this.zzd = zzjssVar4;
        this.zze = zzjssVar5;
        this.zzf = zzjssVar6;
        this.zzg = zzjssVar7;
    }

    public static zzbxk zzb(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4, zzjss zzjssVar5, zzjss zzjssVar6, zzjss zzjssVar7) {
        return new zzbxk(zzjssVar, zzjssVar2, zzjssVar3, zzjssVar4, zzjssVar5, zzjssVar6, zzjssVar7);
    }

    public final zzbxj zza(String str) {
        return new zzbxj(zzbmt.zzc(), (zzbhg) this.zzb.zzb(), ((zzbij) this.zzc).zzb(), (zzbjd) this.zzd.zzb(), (zzbjj) this.zze.zzb(), (zzbxx) this.zzf.zzb(), (zzbxt) this.zzg.zzb(), str);
    }
}
