package com.google.android.gms.internal.wear_companion;

import android.content.Context;

/* loaded from: classes3.dex */
public final class zzbzm implements zzjsm {
    private final zzjss zza;

    private zzbzm(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzbzm zza(zzjss zzjssVar) {
        return new zzbzm(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzbzl((Context) this.zza.zzb());
    }
}
