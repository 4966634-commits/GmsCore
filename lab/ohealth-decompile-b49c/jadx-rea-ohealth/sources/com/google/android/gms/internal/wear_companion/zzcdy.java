package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcdy implements zzjsm {
    private final zzjss zza;

    private zzcdy(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzcdy zza(zzjss zzjssVar) {
        return new zzcdy(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        com.google.android.libraries.wear.companion.calendar.receiver.zza builder = (com.google.android.libraries.wear.companion.calendar.receiver.zza) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
