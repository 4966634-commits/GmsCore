package com.google.android.gms.internal.wear_companion;

import android.content.Context;

/* loaded from: classes3.dex */
public final class zzfpt implements zzjsm {
    private final zzjss zza;

    private zzfpt(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzfpt zzc(zzjss zzjssVar) {
        return new zzfpt(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzfpr zzb() {
        return new zzfpr((Context) this.zza.zzb());
    }
}
