package com.google.android.gms.internal.wear_companion;

import androidx.tracing.Trace;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbnj {
    private static final AtomicInteger zza = new AtomicInteger((int) System.currentTimeMillis());

    public static final zzbnk zza(String sectionName) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        return Trace.isEnabled() ? new zzbmv(sectionName, zza.getAndIncrement()) : zzbnb.zza;
    }
}
