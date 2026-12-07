package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.watch.WatchApi;

/* loaded from: classes3.dex */
public final class zzhtm implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;
    private final zzjss zzd;

    private zzhtm(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
        this.zzd = zzjssVar4;
    }

    public static zzhtm zza(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3, zzjss zzjssVar4) {
        return new zzhtm(zzjssVar, zzjssVar2, zzjssVar3, zzjssVar4);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzhtl(((zzcqz) this.zza).zzb(), ((com.google.android.libraries.wear.companion.init.internal.zzc) this.zzb).zza(), ((zzdrm) this.zzc).zzb(), (WatchApi) this.zzd.zzb());
    }
}
