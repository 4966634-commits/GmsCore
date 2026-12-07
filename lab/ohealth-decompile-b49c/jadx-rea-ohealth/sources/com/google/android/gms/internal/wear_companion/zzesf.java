package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final class zzesf {
    private final String zza;
    private final String zzb;

    public zzesf(String dismissalId, String notifKey) {
        Intrinsics.checkNotNullParameter(dismissalId, "dismissalId");
        Intrinsics.checkNotNullParameter(notifKey, "notifKey");
        this.zza = dismissalId;
        this.zzb = notifKey;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzesf)) {
            return false;
        }
        zzesf zzesfVar = (zzesf) obj;
        return Intrinsics.areEqual(this.zza, zzesfVar.zza) && Intrinsics.areEqual(this.zzb, zzesfVar.zzb);
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        String str = this.zzb;
        int length = String.valueOf(str).length();
        String str2 = this.zza;
        StringBuilder sb = new StringBuilder(str2.length() + 51 + length + 1);
        sb.append("NotificationWithDismissalId(dismissalId=");
        sb.append(str2);
        sb.append(", notifKey=");
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }

    public final String zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }
}
