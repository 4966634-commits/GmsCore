package com.google.android.gms.internal.wear_companion;

import android.content.ContentResolver;

/* loaded from: classes3.dex */
public final class zzcbp implements zzjsm {
    private final zzjss zza;

    private zzcbp(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzcbp zza(zzjss zzjssVar) {
        return new zzcbp(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        return new zzcbn((ContentResolver) this.zza.zzb());
    }
}
