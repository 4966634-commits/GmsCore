package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final class zzenf {
    private final zzjss zza;
    private final zzjss zzb;

    private zzenf(zzjss zzjssVar, zzjss zzjssVar2) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
    }

    public static zzenf zzb(zzjss zzjssVar, zzjss zzjssVar2) {
        return new zzenf(zzjssVar, zzjssVar2);
    }

    public final zzene zza(String str, Function0 function0) {
        return new zzene(str, function0, (Context) this.zza.zzb(), zzbmt.zzc());
    }
}
