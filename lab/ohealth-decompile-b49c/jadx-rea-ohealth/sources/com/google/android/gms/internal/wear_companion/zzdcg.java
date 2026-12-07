package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzdcg implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;

    private zzdcg(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
    }

    public static zzdcg zza(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        return new zzdcg(zzjssVar, zzjssVar2, zzjssVar3);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzdcf(((com.google.android.libraries.wear.companion.init.internal.zzc) this.zza).zza(), ((zzcrv) this.zzb).zzb(), ((zzfmz) this.zzc).zzb());
    }
}
