package com.google.android.gms.internal.wear_companion;

import androidx.datastore.core.DataStore;

/* loaded from: classes3.dex */
public final class zzikg implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;
    private final zzjss zzd;
    private final zzjss zze;
    private final zzjss zzf;
    private final zzjss zzg;

    private zzikg(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4, zzjss zzjssVar5, zzjss zzjssVar6, zzjss zzjssVar7) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
        this.zzd = zzjssVar4;
        this.zze = zzjssVar5;
        this.zzf = zzjssVar6;
        this.zzg = zzjssVar7;
    }

    public static zzikg zza(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4, zzjss zzjssVar5, zzjss zzjssVar6, zzjss zzjssVar7) {
        return new zzikg(zzjssVar, zzjssVar2, zzjssVar3, zzjssVar4, zzjssVar5, zzjssVar6, zzjssVar7);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzikf(((zzdrm) this.zza).zzb(), (DataStore) this.zzb.zzb(), ((zzikm) this.zzc).zzb(), (zzbla) this.zzd.zzb(), zzbmt.zzc(), ((zzijb) this.zzf).zzb(), ((zzbij) this.zzg).zzb());
    }
}
