package com.google.android.gms.internal.wear_companion;

import android.content.Context;

/* loaded from: classes3.dex */
public final class zzctb implements zzjsm {
    private final zzjss zza;

    private zzctb(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzctb zzc(zzjss zzjssVar) {
        return new zzctb(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzcta zzb() {
        return new zzcta((Context) this.zza.zzb());
    }
}
