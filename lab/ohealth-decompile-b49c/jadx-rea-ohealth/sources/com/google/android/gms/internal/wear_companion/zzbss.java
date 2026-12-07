package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbss implements zzjsm {
    private final zzjss zza;

    private zzbss(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzbss zza(zzjss zzjssVar) {
        return new zzbss(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        zzbrj builder = (zzbrj) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
