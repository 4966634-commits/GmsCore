package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zzgfa implements zzget {
    private final zzfcn zza;
    private final Flow zzb;
    private final zzbhg zzc;

    public zzgfa(zzfcn notificationTimeTrackerDao, zzbhg clock) {
        Intrinsics.checkNotNullParameter(notificationTimeTrackerDao, "notificationTimeTrackerDao");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.zza = notificationTimeTrackerDao;
        this.zzc = clock;
        this.zzb = FlowKt.flow(new zzgez(this, null));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzget
    public final Flow zza() {
        return this.zzb;
    }

    public final Flow zzb() {
        return new zzgew(this.zza.zzb(), this);
    }
}
