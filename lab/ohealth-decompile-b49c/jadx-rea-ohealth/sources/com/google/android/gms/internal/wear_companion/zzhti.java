package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.ClearcutLoggingClient;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzhti implements zzjsm {
    private final zzjss zza;
    private final zzjss zzb;
    private final zzjss zzc;

    private zzhti(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        this.zza = zzjssVar;
        this.zzb = zzjssVar2;
        this.zzc = zzjssVar3;
    }

    public static zzhti zza(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        return new zzhti(zzjssVar, zzjssVar2, zzjssVar3);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    public final /* synthetic */ Object zzb() {
        ClearcutLoggingClient clearcutLoggingClient = (ClearcutLoggingClient) this.zza.zzb();
        zzbhg clock = (zzbhg) this.zzb.zzb();
        zzbpr dimensionsHelper = (zzbpr) this.zzc.zzb();
        zzhtg zzhtgVar = zzhtg.zza;
        Intrinsics.checkNotNullParameter(clearcutLoggingClient, "clearcutLoggingClient");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(dimensionsHelper, "dimensionsHelper");
        return new zzhtb(false, clearcutLoggingClient, clock, dimensionsHelper);
    }
}
