package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdsu {
    public static final zzdsu zza = new zzdsu();
    public static zzdst zzb;

    private zzdsu() {
    }

    public final zzdst zza() {
        zzdst zzdstVar = zzb;
        if (zzdstVar != null) {
            return zzdstVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("injectorHolder");
        return null;
    }

    public final void zzb(zzdst zzdstVar) {
        Intrinsics.checkNotNullParameter(zzdstVar, "<set-?>");
        zzb = zzdstVar;
    }

    public final void zzc() {
        if (zzb == null) {
            throw new IllegalStateException("Companion SDK must be initialized");
        }
    }
}
