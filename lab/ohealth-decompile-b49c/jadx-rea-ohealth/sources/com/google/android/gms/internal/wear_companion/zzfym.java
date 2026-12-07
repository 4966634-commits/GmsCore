package com.google.android.gms.internal.wear_companion;

import android.content.Context;

/* loaded from: classes3.dex */
public final class zzfym implements zzjsm {
    private final zzjss zza;

    private zzfym(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzfym zzc(zzjss zzjssVar) {
        return new zzfym(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzfyl zzb() {
        return new zzfyl((Context) this.zza.zzb());
    }
}
