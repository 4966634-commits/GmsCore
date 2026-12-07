package com.google.android.gms.internal.wear_companion;

import kotlinx.coroutines.channels.Channel;

/* loaded from: classes3.dex */
public final class zzftn implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;

    private zzftn(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
    }

    public static zzftn zza(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        return new zzftn(zzjssVar, zzjssVar2, zzjssVar3);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzftm((Channel) this.zza.zzb(), (zzenu) this.zzb.zzb(), (zzfsf) this.zzc.zzb());
    }
}
