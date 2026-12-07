package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcyg implements zzjsm {
    private final zzjss zza;

    private zzcyg(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzcyg zza(zzjss zzjssVar) {
        return new zzcyg(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        com.google.android.libraries.wear.companion.contacts.impl.zzam builder = (com.google.android.libraries.wear.companion.contacts.impl.zzam) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
