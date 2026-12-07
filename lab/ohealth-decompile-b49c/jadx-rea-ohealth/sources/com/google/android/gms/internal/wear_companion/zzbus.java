package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final class zzbus extends zzbur {
    private final zzco zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbus(zzco eventType) {
        super(null);
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.zza = eventType;
    }

    public final zzco zza() {
        return this.zza;
    }
}
