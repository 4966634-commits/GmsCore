package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzgdi implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;
    private final zzjss zzd;
    private final zzjss zze;
    private final zzjss zzf;

    private zzgdi(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4, zzjss zzjssVar5, zzjss zzjssVar6) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
        this.zzd = zzjssVar4;
        this.zze = zzjssVar5;
        this.zzf = zzjssVar6;
    }

    public static zzgdi zzc(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4, zzjss zzjssVar5, zzjss zzjssVar6) {
        return new zzgdi(zzjssVar, zzjssVar2, zzjssVar3, zzjssVar4, zzjssVar5, zzjssVar6);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzgdg zzb() {
        return new zzgdg(((com.google.android.libraries.wear.companion.init.internal.zzc) this.zza).zza(), ((zzgeo) this.zzb).zzb(), ((zzgej) this.zzc).zzb(), ((zzgfn) this.zzd).zzb(), zzbmt.zzc(), ((com.google.android.libraries.wear.companion.init.internal.zzjd) this.zzf).zza());
    }
}
