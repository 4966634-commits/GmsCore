package com.google.android.gms.internal.wear_companion;

import android.content.Context;

/* loaded from: classes3.dex */
public final class zzgwh implements zzjsm {
    private final zzjss zza;

    private zzgwh(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzgwh zzc(zzjss zzjssVar) {
        return new zzgwh(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzgwf zzb() {
        return new zzgwf((Context) this.zza.zzb());
    }
}
