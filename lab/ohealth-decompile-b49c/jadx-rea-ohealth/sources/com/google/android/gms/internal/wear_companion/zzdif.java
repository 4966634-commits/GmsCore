package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdif implements zzjsm {
    private final zzjss zza;

    private zzdif(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzdif zza(zzjss zzjssVar) {
        return new zzdif(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        com.google.android.libraries.wear.companion.esim.provisioning.odsa.fcm.zza builder = (com.google.android.libraries.wear.companion.esim.provisioning.odsa.fcm.zza) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
