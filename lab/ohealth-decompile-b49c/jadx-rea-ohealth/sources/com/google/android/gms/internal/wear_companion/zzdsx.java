package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdsx implements zzjsm {
    private final zzjss zza;

    private zzdsx(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzdsx zza(zzjss zzjssVar) {
        return new zzdsx(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        com.google.android.libraries.wear.companion.invisibleactivity.impl.zza builder = (com.google.android.libraries.wear.companion.invisibleactivity.impl.zza) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
