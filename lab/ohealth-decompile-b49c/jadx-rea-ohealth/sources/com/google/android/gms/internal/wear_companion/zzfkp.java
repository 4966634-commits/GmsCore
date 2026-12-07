package com.google.android.gms.internal.wear_companion;

import android.content.Context;

/* loaded from: classes3.dex */
public final class zzfkp implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;

    private zzfkp(zzjss zzjssVar, zzjss zzjssVar2) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
    }

    public static zzfkp zzc(zzjss zzjssVar, zzjss zzjssVar2) {
        return new zzfkp(zzjssVar, zzjssVar2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzfko zzb() {
        return new zzfko((Context) this.zza.zzb(), (zzdsw) this.zzb.zzb());
    }
}
