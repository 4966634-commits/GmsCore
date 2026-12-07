package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.CapabilityClient;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zzebb {
    public static final zzeat zza = new zzeat(null);
    private static final String zzc;
    private final Flow zzb;

    static {
        String strZzb = zzbne.zzb("WatchConnectionMonitor");
        zzbni.zzb(strZzb);
        zzc = strZzb;
    }

    public zzebb(CapabilityClient capabilityClient) {
        Intrinsics.checkNotNullParameter(capabilityClient, "capabilityClient");
        String strZza = zzafy.zza.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getCapability(...)");
        Flow flowZzc = zzc(capabilityClient, strZza);
        String strZza2 = zzsi.zzc.zza();
        Intrinsics.checkNotNullExpressionValue(strZza2, "getCapability(...)");
        this.zzb = FlowKt.conflate(FlowKt.flowCombine(flowZzc, zzc(capabilityClient, strZza2), new zzeba(null)));
    }

    private final Flow zzc(CapabilityClient capabilityClient, String str) {
        return FlowKt.conflate(FlowKt.callbackFlow(new zzeax(capabilityClient, str, null)));
    }

    public final Flow zza() {
        return this.zzb;
    }
}
