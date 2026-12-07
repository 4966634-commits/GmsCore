package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzgpn implements zzjsm {
    private final zzjss zza;

    private zzgpn(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzgpn zza(zzjss zzjssVar) {
        return new zzgpn(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        com.google.android.libraries.wear.companion.setup.appupdate.zzb builder = (com.google.android.libraries.wear.companion.setup.appupdate.zzb) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
