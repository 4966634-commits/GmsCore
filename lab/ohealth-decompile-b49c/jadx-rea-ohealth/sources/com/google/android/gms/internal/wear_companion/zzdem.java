package com.google.android.gms.internal.wear_companion;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdem {
    private zzdem() {
        throw null;
    }

    public final zzdex zza(zzpe status, Integer num) {
        Intrinsics.checkNotNullParameter(status, "status");
        switch (zzdel.zza[status.ordinal()]) {
            case 1:
                return zzdew.zza;
            case 2:
                return new zzdeq(num != null ? num.intValue() : 0);
            case 3:
                return zzdev.zza;
            case 4:
                return zzdek.zza;
            case 5:
                return zzder.zza;
            case 6:
                return zzden.zza;
            case 7:
                return zzdes.zza;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public /* synthetic */ zzdem(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
