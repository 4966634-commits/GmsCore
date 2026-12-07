package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzgeq implements zzges {
    private final zzgab zza;

    public zzgeq(zzgab appKey) {
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        this.zza = appKey;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzgeq) && Intrinsics.areEqual(this.zza, ((zzgeq) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        zzgab zzgabVar = this.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(zzgabVar).length() + 16);
        sb.append("Removed(appKey=");
        sb.append(zzgabVar);
        sb.append(")");
        return sb.toString();
    }

    public final zzgab zza() {
        return this.zza;
    }
}
