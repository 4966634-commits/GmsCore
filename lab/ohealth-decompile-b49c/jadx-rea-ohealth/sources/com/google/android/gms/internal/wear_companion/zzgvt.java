package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.WatchDiscoverySetupStep;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzgvt extends zzgvv {
    private final WatchDiscoverySetupStep.Error zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgvt(WatchDiscoverySetupStep.Error error) {
        super(null);
        Intrinsics.checkNotNullParameter(error, "error");
        this.zza = error;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzgvt) && this.zza == ((zzgvt) obj).zza;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        WatchDiscoverySetupStep.Error error = this.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(error).length() + 15);
        sb.append("Failure(error=");
        sb.append(error);
        sb.append(")");
        return sb.toString();
    }

    public final WatchDiscoverySetupStep.Error zza() {
        return this.zza;
    }
}
