package com.google.android.gms.internal.wear_companion;

import android.content.Context;

/* loaded from: classes3.dex */
public final class zzfxq implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;

    private zzfxq(zzjss zzjssVar, zzjss zzjssVar2) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
    }

    public static zzfxq zzc(zzjss zzjssVar, zzjss zzjssVar2) {
        return new zzfxq(zzjssVar, zzjssVar2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzfxo zzb() {
        return new zzfxo((Context) this.zza.zzb(), zzdsg.zzc());
    }
}
