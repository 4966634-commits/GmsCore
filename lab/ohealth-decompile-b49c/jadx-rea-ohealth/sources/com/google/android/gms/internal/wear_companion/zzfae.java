package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import com.oplus.aiunit.vision.axa;

/* loaded from: classes3.dex */
public final class zzfae implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;

    private zzfae(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
    }

    public static zzfae zza(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        return new zzfae(zzjssVar, zzjssVar2, zzjssVar3);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return zzfac.zza.zza((Context) this.zza.zzb(), zzdtx.zzc(), (axa) this.zzc.zzb());
    }
}
