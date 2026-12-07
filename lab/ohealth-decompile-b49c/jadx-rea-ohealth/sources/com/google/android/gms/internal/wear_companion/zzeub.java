package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzeub {
    private final String zza;
    private final boolean zzb;
    private final boolean zzc;

    public zzeub(String nodeId, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        this.zza = nodeId;
        this.zzb = z;
        this.zzc = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzeub)) {
            return false;
        }
        zzeub zzeubVar = (zzeub) obj;
        return Intrinsics.areEqual(this.zza, zzeubVar.zza) && this.zzb == zzeubVar.zzb && this.zzc == zzeubVar.zzc;
    }

    public final int hashCode() {
        return (((this.zza.hashCode() * 31) + Boolean.hashCode(this.zzb)) * 31) + Boolean.hashCode(this.zzc);
    }

    public final String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        boolean z = this.zzb;
        int length2 = String.valueOf(z).length();
        boolean z2 = this.zzc;
        StringBuilder sb = new StringBuilder(length + 25 + length2 + 13 + String.valueOf(z2).length() + 1);
        sb.append("Ringer(nodeId=");
        sb.append(str);
        sb.append(", isNearby=");
        sb.append(z);
        sb.append(", shouldRing=");
        sb.append(z2);
        sb.append(")");
        return sb.toString();
    }

    public final boolean zza() {
        return this.zzb;
    }

    public final boolean zzb() {
        return this.zzc;
    }
}
