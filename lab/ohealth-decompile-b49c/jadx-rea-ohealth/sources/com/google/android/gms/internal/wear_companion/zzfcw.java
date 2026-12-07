package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfcw implements zzjsm {
    private final zzjss zza;

    private zzfcw(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzfcw zza(zzjss zzjssVar) {
        return new zzfcw(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        com.google.android.libraries.wear.companion.oauth.zza builder = (com.google.android.libraries.wear.companion.oauth.zza) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
