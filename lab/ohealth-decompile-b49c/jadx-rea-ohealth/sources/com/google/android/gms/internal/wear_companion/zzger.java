package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzger implements zzges {
    private final zzgag zza;

    public zzger(zzgag recentlyNotifiedApp) {
        Intrinsics.checkNotNullParameter(recentlyNotifiedApp, "recentlyNotifiedApp");
        this.zza = recentlyNotifiedApp;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzger) && Intrinsics.areEqual(this.zza, ((zzger) obj).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        zzgag zzgagVar = this.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(zzgagVar).length() + 29);
        sb.append("Updated(recentlyNotifiedApp=");
        sb.append(zzgagVar);
        sb.append(")");
        return sb.toString();
    }

    public final zzgag zza() {
        return this.zza;
    }
}
