package com.google.android.gms.internal.wear_companion;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzgep implements zzges {
    private final List zza;

    public zzgep(List recentlyNotifiedApps) {
        Intrinsics.checkNotNullParameter(recentlyNotifiedApps, "recentlyNotifiedApps");
        this.zza = recentlyNotifiedApps;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzgep) && Intrinsics.areEqual(this.zza, ((zzgep) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        List list = this.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(list).length() + 30);
        sb.append("Initial(recentlyNotifiedApps=");
        sb.append(list);
        sb.append(")");
        return sb.toString();
    }

    public final List zza() {
        return this.zza;
    }
}
