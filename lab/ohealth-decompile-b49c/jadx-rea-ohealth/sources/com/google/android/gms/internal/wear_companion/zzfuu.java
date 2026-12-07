package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import com.google.android.libraries.wear.companion.watch.WatchApi;

/* loaded from: classes3.dex */
public final class zzfuu implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;
    private final zzjss zzd;
    private final zzjss zze;

    private zzfuu(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4, zzjss zzjssVar5) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
        this.zzd = zzjssVar4;
        this.zze = zzjssVar5;
    }

    public static zzfuu zza(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4, zzjss zzjssVar5) {
        return new zzfuu(zzjssVar, zzjssVar2, zzjssVar3, zzjssVar4, zzjssVar5);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzfut(zzbmq.zzc(), (WatchApi) this.zzb.zzb(), ((zzbzn) this.zzc).zzb(), ((zzcql) this.zzd).zzb(), (Context) this.zze.zzb());
    }
}
