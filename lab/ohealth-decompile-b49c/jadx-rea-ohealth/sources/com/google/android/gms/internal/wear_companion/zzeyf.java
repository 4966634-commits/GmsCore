package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import com.google.android.libraries.wear.companion.watch.WatchApi;

/* loaded from: classes3.dex */
public final class zzeyf implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;
    private final zzjss zzd;
    private final zzjss zze;
    private final zzjss zzf;

    private zzeyf(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4, zzjss zzjssVar5, zzjss zzjssVar6) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
        this.zzd = zzjssVar4;
        this.zze = zzjssVar5;
        this.zzf = zzjssVar6;
    }

    public static zzeyf zza(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4, zzjss zzjssVar5, zzjss zzjssVar6) {
        return new zzeyf(zzjssVar, zzjssVar2, zzjssVar3, zzjssVar4, zzjssVar5, zzjssVar6);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzeye((Context) this.zza.zzb(), ((zzdrm) this.zzb).zzb(), (WatchApi) this.zzc.zzb(), zzbmt.zzc(), (zzbgf) this.zze.zzb(), this.zzf);
    }
}
