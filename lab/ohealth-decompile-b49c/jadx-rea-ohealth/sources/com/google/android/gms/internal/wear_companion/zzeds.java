package com.google.android.gms.internal.wear_companion;

import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzeds extends zzedt {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzeds(zzzm subscription, zzbhg clock) {
        super(subscription, clock);
        Intrinsics.checkNotNullParameter(subscription, "subscription");
        Intrinsics.checkNotNullParameter(clock, "clock");
    }

    @Override // com.google.android.gms.internal.wear_companion.zzedt
    public final Object zza(List list, boolean z, Continuation continuation) {
        return Boxing.boxBoolean(true);
    }
}
