package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdse implements zzjsm {
    private final zzjss zza;

    private zzdse(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzdse zza(zzjss zzjssVar) {
        return new zzdse(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        com.google.android.libraries.wear.companion.incomingcall.listener.zzs builder = (com.google.android.libraries.wear.companion.incomingcall.listener.zzs) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
