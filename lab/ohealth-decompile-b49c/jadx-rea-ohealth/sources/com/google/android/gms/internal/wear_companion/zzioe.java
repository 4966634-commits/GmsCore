package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzioe implements zzjsm {
    private final zzjss zza;

    private zzioe(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzioe zza(zzjss zzjssVar) {
        return new zzioe(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        zziob handler = ((zziod) this.zza).zzb();
        Intrinsics.checkNotNullParameter(handler, "handler");
        return handler;
    }
}
