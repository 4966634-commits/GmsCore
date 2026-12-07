package com.google.android.libraries.wear.companion.init.boot;

import com.google.android.gms.internal.wear_companion.zzjsm;
import com.google.android.gms.internal.wear_companion.zzjss;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zze implements zzjsm {
    private final zzjss zza;

    private zze(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zze zza(zzjss zzjssVar) {
        return new zze(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        zzb builder = (zzb) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
