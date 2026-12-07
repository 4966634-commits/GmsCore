package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration;
import kotlinx.coroutines.channels.Channel;

/* loaded from: classes3.dex */
public final class zzfte implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;
    private final zzjss zzd;
    private final zzjss zze;
    private final zzjss zzf;
    private final zzjss zzg;
    private final zzjss zzh;
    private final zzjss zzi;

    private zzfte(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4, zzjss zzjssVar5, zzjss zzjssVar6, zzjss zzjssVar7, zzjss zzjssVar8, zzjss zzjssVar9) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
        this.zzd = zzjssVar4;
        this.zze = zzjssVar5;
        this.zzf = zzjssVar6;
        this.zzg = zzjssVar7;
        this.zzh = zzjssVar8;
        this.zzi = zzjssVar9;
    }

    public static zzfte zza(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4, zzjss zzjssVar5, zzjss zzjssVar6, zzjss zzjssVar7, zzjss zzjssVar8, zzjss zzjssVar9) {
        return new zzfte(zzjssVar, zzjssVar2, zzjssVar3, zzjssVar4, zzjssVar5, zzjssVar6, zzjssVar7, zzjssVar8, zzjssVar9);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzftd(((zzbzn) this.zza).zzb(), ((zzbmr) this.zzb).zzb(), (Channel) this.zzc.zzb(), (Channel) this.zzd.zzb(), (zzfsd) this.zze.zzb(), (zzfsg) this.zzf.zzb(), ((zzbij) this.zzg).zzb(), (zzbhg) this.zzh.zzb(), (ISdkConfiguration) this.zzi.zzb());
    }
}
