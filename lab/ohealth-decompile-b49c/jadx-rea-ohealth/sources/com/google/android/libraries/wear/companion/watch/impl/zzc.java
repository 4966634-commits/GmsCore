package com.google.android.libraries.wear.companion.watch.impl;

import com.google.android.gms.internal.wear_companion.zzcqy;
import com.google.android.gms.internal.wear_companion.zzjsm;
import com.google.android.gms.internal.wear_companion.zzjss;

/* loaded from: classes4.dex */
public final class zzc implements zzjsm {
    private final zzjss zza;

    private zzc(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzc zza(zzjss zzjssVar) {
        return new zzc(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzb(((zzcqy) this.zza).zzb());
    }
}
