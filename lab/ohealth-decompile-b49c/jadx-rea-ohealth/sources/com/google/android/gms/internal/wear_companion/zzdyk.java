package com.google.android.gms.internal.wear_companion;

import android.content.Context;

/* loaded from: classes3.dex */
public final class zzdyk implements zzjsm {
    private final zzjss zza;

    private zzdyk(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzdyk zzc(zzjss zzjssVar) {
        return new zzdyk(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzdyj zzb() {
        return new zzdyj((Context) this.zza.zzb());
    }
}
