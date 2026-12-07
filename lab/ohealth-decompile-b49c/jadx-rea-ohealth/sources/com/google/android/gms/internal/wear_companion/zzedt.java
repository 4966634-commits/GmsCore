package com.google.android.gms.internal.wear_companion;

import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public abstract class zzedt {
    private final zzzm zza;
    private final zzbhg zzb;

    public zzedt(zzzm subscription, zzbhg clock) {
        Intrinsics.checkNotNullParameter(subscription, "subscription");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.zza = subscription;
        this.zzb = clock;
    }

    public abstract Object zza(List list, boolean z, Continuation continuation);

    public final boolean zzb(zzegc controller, int i) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        zzzm zzzmVar = this.zza;
        zzejs zzejsVar = zzejs.zza;
        zzyi zzyiVarZzb = zzzmVar.zzb();
        Intrinsics.checkNotNullExpressionValue(zzyiVarZzb, "getSessionCriteria(...)");
        return zzejsVar.zza(zzyiVarZzb, controller, i, this.zzb);
    }
}
