package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zzdud {
    public static final zzdud zza = new zzdud();

    private zzdud() {
    }

    public static /* synthetic */ String zzb(zzduf zzdufVar, String str, byte b) {
        StringBuilder sb = new StringBuilder(zzdufVar.toString().length() + b);
        sb.append(str);
        sb.append(zzdufVar);
        sb.append(")");
        return sb.toString();
    }

    public final Flow zza(zzbib zzbibVar, zzbcj capabilitySpec) {
        Intrinsics.checkNotNullParameter(zzbibVar, "<this>");
        Intrinsics.checkNotNullParameter(capabilitySpec, "capabilitySpec");
        String capability = capabilitySpec.zza();
        Intrinsics.checkNotNullExpressionValue(capability, "getCapability(...)");
        Intrinsics.checkNotNullParameter(zzbibVar, "<this>");
        Intrinsics.checkNotNullParameter(capability, "capability");
        return FlowKt.distinctUntilChanged(FlowKt.conflate(FlowKt.callbackFlow(new zzduc(zzbibVar, capability, null))));
    }
}
