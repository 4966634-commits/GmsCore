package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration;

/* loaded from: classes3.dex */
public final class zzfxh implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;
    private final zzjss zzd;
    private final zzjss zze;
    private final zzjss zzf;

    private zzfxh(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4, zzjss zzjssVar5, zzjss zzjssVar6) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
        this.zzd = zzjssVar4;
        this.zze = zzjssVar5;
        this.zzf = zzjssVar6;
    }

    public static zzfxh zza(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4, zzjss zzjssVar5, zzjss zzjssVar6) {
        return new zzfxh(zzjssVar, zzjssVar2, zzjssVar3, zzjssVar4, zzjssVar5, zzjssVar6);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzfxg((Context) this.zza.zzb(), (zzbkz) this.zzb.zzb(), ((zzfxd) this.zzc).zzb(), ((zzfxq) this.zzd).zzb(), zzbmt.zzc(), (ISdkConfiguration) this.zzf.zzb());
    }
}
