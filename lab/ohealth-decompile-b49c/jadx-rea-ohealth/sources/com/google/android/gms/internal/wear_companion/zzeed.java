package com.google.android.gms.internal.wear_companion;

import android.content.Context;

/* loaded from: classes3.dex */
public final class zzeed implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;

    private zzeed(zzjss zzjssVar, zzjss zzjssVar2) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
    }

    public static zzeed zzc(zzjss zzjssVar, zzjss zzjssVar2) {
        return new zzeed(zzjssVar, zzjssVar2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzeec zzb() {
        return new zzeec(zzbmq.zzc(), (Context) this.zzb.zzb());
    }
}
