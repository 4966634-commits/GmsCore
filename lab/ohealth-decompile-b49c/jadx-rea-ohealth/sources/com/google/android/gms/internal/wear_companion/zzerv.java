package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final class zzerv {
    private final String zza;
    private final String zzb;

    public zzerv(String dismissalId, String packageName) {
        Intrinsics.checkNotNullParameter(dismissalId, "dismissalId");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.zza = dismissalId;
        this.zzb = packageName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzerv)) {
            return false;
        }
        zzerv zzervVar = (zzerv) obj;
        return Intrinsics.areEqual(this.zza, zzervVar.zza) && Intrinsics.areEqual(this.zzb, zzervVar.zzb);
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        String str = this.zzb;
        int length = String.valueOf(str).length();
        String str2 = this.zza;
        StringBuilder sb = new StringBuilder(str2.length() + 54 + length + 1);
        sb.append("NotificationWithDismissalId(dismissalId=");
        sb.append(str2);
        sb.append(", packageName=");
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
