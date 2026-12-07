package com.google.android.gms.internal.wear_companion;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzepv {
    private final List zza;
    private final List zzb;

    public zzepv(List newlySuspendedNotifications, List newlyUnsuspendedNotifications) {
        Intrinsics.checkNotNullParameter(newlySuspendedNotifications, "newlySuspendedNotifications");
        Intrinsics.checkNotNullParameter(newlyUnsuspendedNotifications, "newlyUnsuspendedNotifications");
        this.zza = newlySuspendedNotifications;
        this.zzb = newlyUnsuspendedNotifications;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzepv)) {
            return false;
        }
        zzepv zzepvVar = (zzepv) obj;
        return Intrinsics.areEqual(this.zza, zzepvVar.zza) && Intrinsics.areEqual(this.zzb, zzepvVar.zzb);
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        List list = this.zza;
        int length = String.valueOf(list).length();
        List list2 = this.zzb;
        StringBuilder sb = new StringBuilder(length + 80 + String.valueOf(list2).length() + 1);
        sb.append("SuspendedAppsUpdate(newlySuspendedNotifications=");
        sb.append(list);
        sb.append(", newlyUnsuspendedNotifications=");
        sb.append(list2);
        sb.append(")");
        return sb.toString();
    }

    public final List zza() {
        return this.zza;
    }

    public final List zzb() {
        return this.zzb;
    }
}
