package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes3.dex */
public final class zzekc {
    public static final zzekc zza = new zzekc();

    private zzekc() {
    }

    public final Flow zza(Flow flow, Function2 releaser, Function2 transform) {
        Intrinsics.checkNotNullParameter(flow, "<this>");
        Intrinsics.checkNotNullParameter(releaser, "releaser");
        Intrinsics.checkNotNullParameter(transform, "transform");
        return FlowKt.flow(new zzekb(flow, releaser, transform, null));
    }
}
