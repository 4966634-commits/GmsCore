package com.google.android.gms.internal.wear_companion;

import android.content.Context;

/* loaded from: classes3.dex */
public final class zzfma implements zzjsm {
    private final zzjss zza;

    private zzfma(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzfma zza(zzjss zzjssVar) {
        return new zzfma(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzflz((Context) this.zza.zzb());
    }
}
