package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.watch.WatchApi;

/* loaded from: classes3.dex */
public final class zzczb implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;

    private zzczb(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
    }

    public static zzczb zza(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        return new zzczb(zzjssVar, zzjssVar2, zzjssVar3);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzcza(((zzctb) this.zza).zzb(), (zzbla) this.zzb.zzb(), (WatchApi) this.zzc.zzb());
    }
}
