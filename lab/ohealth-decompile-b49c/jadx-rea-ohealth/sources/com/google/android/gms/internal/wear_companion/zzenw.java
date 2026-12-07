package com.google.android.gms.internal.wear_companion;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final class zzenw {
    private final zzenr zza;
    private final List zzb;

    public zzenw(zzenr networkStatus, List dnsServers) {
        Intrinsics.checkNotNullParameter(networkStatus, "networkStatus");
        Intrinsics.checkNotNullParameter(dnsServers, "dnsServers");
        this.zza = networkStatus;
        this.zzb = dnsServers;
    }

    public final zzenr zza() {
        return this.zza;
    }

    public final List zzb() {
        return this.zzb;
    }
}
