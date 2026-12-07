package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzekf {
    private final String zza;
    private final int zzb;
    private final String zzc;

    public zzekf(String appPackageName, int i, String str) {
        Intrinsics.checkNotNullParameter(appPackageName, "appPackageName");
        this.zza = appPackageName;
        this.zzb = i;
        this.zzc = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzekf)) {
            return false;
        }
        zzekf zzekfVar = (zzekf) obj;
        return Intrinsics.areEqual(this.zza, zzekfVar.zza) && this.zzb == zzekfVar.zzb && Intrinsics.areEqual(this.zzc, zzekfVar.zzc);
    }

    public final int hashCode() {
        int iHashCode = (this.zza.hashCode() * 31) + Integer.hashCode(this.zzb);
        String str = this.zzc;
        return (iHashCode * 31) + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        int i = this.zzb;
        int length2 = String.valueOf(i).length();
        String str2 = this.zzc;
        StringBuilder sb = new StringBuilder(length + 53 + length2 + 18 + String.valueOf(str2).length() + 1);
        sb.append("MediaNotificationKey(appPackageName=");
        sb.append(str);
        sb.append(", notificationId=");
        sb.append(i);
        sb.append(", notificationTag=");
        sb.append(str2);
        sb.append(")");
        return sb.toString();
    }

    public final String zza() {
        return this.zza;
    }
}
