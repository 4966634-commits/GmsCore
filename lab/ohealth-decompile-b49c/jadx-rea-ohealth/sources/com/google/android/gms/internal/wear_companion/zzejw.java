package com.google.android.gms.internal.wear_companion;

import android.content.Context;

/* loaded from: classes3.dex */
public final class zzejw implements zzjsm {
    private final zzjss zza;

    private zzejw(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzejw zzc(zzjss zzjssVar) {
        return new zzejw(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzejv zzb() {
        return new zzejv((Context) this.zza.zzb());
    }
}
