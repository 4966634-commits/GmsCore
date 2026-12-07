package com.google.android.gms.internal.wear_companion;

import android.content.Context;

/* loaded from: classes3.dex */
public final class zzcjd implements zzjsm {
    private final zzjss zza;

    private zzcjd(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzcjd zza(zzjss zzjssVar) {
        return new zzcjd(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzcjc((Context) this.zza.zzb());
    }
}
