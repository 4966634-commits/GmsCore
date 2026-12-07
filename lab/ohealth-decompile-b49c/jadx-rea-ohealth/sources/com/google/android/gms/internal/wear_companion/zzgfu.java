package com.google.android.gms.internal.wear_companion;

import android.content.Context;

/* loaded from: classes3.dex */
public final class zzgfu implements zzjsm {
    private final zzjss zza;

    private zzgfu(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzgfu zzc(zzjss zzjssVar) {
        return new zzgfu(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzgfs zzb() {
        return new zzgfs((Context) this.zza.zzb());
    }
}
