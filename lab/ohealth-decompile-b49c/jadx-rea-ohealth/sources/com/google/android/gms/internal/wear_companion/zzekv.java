package com.google.android.gms.internal.wear_companion;

import android.content.Context;

/* loaded from: classes3.dex */
public final class zzekv implements zzjsm {
    private final zzjss zza;

    private zzekv(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzekv zza(zzjss zzjssVar) {
        return new zzekv(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzeku((Context) this.zza.zzb());
    }
}
