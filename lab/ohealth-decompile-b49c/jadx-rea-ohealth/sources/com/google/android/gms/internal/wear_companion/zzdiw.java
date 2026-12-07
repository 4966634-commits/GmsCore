package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.SetupEngine;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdiw {
    private final SetupEngine zza;
    private final zzdjc zzb;

    public zzdiw(SetupEngine setupEngine, zzdjc provisioningState) {
        Intrinsics.checkNotNullParameter(setupEngine, "setupEngine");
        Intrinsics.checkNotNullParameter(provisioningState, "provisioningState");
        this.zza = setupEngine;
        this.zzb = provisioningState;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzdiw)) {
            return false;
        }
        zzdiw zzdiwVar = (zzdiw) obj;
        return Intrinsics.areEqual(this.zza, zzdiwVar.zza) && Intrinsics.areEqual(this.zzb, zzdiwVar.zzb);
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        SetupEngine setupEngine = this.zza;
        int length = setupEngine.toString().length();
        zzdjc zzdjcVar = this.zzb;
        StringBuilder sb = new StringBuilder(length + 49 + zzdjcVar.toString().length() + 1);
        sb.append("ProvisioningFlow(setupEngine=");
        sb.append(setupEngine);
        sb.append(", provisioningState=");
        sb.append(zzdjcVar);
        sb.append(")");
        return sb.toString();
    }

    public final SetupEngine zza() {
        return this.zza;
    }
}
