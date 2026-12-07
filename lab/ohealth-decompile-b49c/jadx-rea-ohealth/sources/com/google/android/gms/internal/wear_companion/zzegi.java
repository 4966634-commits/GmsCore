package com.google.android.gms.internal.wear_companion;

import android.content.Context;

/* loaded from: classes3.dex */
public final class zzegi implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;

    private zzegi(zzjss zzjssVar, zzjss zzjssVar2) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
    }

    public static zzegi zzc(zzjss zzjssVar, zzjss zzjssVar2) {
        return new zzegi(zzjssVar, zzjssVar2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzegh zzb() {
        return new zzegh((Context) this.zza.zzb(), zzbmt.zzc());
    }
}
