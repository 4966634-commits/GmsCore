package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* loaded from: classes3.dex */
public final class zzdoy extends zzdoz {
    private final Flow zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdoy(Flow qrCodes) {
        super(null);
        Intrinsics.checkNotNullParameter(qrCodes, "qrCodes");
        this.zza = qrCodes;
    }

    public final Flow zza() {
        return this.zza;
    }
}
