package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Deferred;

/* loaded from: classes3.dex */
public final class zzduh {
    private final String zza;
    private final String zzb;
    private final Deferred zzc;

    public zzduh(String action, String name, Deferred deferred) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(name, "name");
        this.zza = action;
        this.zzb = name;
        this.zzc = deferred;
    }

    public final String zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }

    public final Deferred zzc() {
        return this.zzc;
    }
}
