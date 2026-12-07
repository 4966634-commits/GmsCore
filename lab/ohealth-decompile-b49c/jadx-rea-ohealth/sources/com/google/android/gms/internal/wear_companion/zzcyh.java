package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcyh implements zzjsm {
    private final zzjss zza;

    private zzcyh(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzcyh zza(zzjss zzjssVar) {
        return new zzcyh(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        com.google.android.libraries.wear.companion.contacts.impl.zzap builder = (com.google.android.libraries.wear.companion.contacts.impl.zzap) this.zza.zzb();
        Intrinsics.checkNotNullParameter(builder, "builder");
        return builder.zza();
    }
}
