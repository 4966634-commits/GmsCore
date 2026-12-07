package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdsi {
    private final zzdrl zza;

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public zzdsi() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzdsi) && Intrinsics.areEqual(this.zza, ((zzdsi) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        zzdrl zzdrlVar = this.zza;
        StringBuilder sb = new StringBuilder(zzdrlVar.toString().length() + 39);
        sb.append("FeatureFlagConfiguration(featureFlags=");
        sb.append(zzdrlVar);
        sb.append(")");
        return sb.toString();
    }

    public final zzdrl zza() {
        return this.zza;
    }

    public /* synthetic */ zzdsi(zzdrl zzdrlVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        zzdrl featureFlags = new zzdrl();
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        this.zza = featureFlags;
    }
}
