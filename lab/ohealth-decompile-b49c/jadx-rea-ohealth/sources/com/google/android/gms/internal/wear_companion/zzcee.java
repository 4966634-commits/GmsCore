package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcee {
    private final boolean zza;
    private final zzcei zzb;

    public zzcee(boolean z, zzcei queryStatus) {
        Intrinsics.checkNotNullParameter(queryStatus, "queryStatus");
        this.zza = z;
        this.zzb = queryStatus;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzcee)) {
            return false;
        }
        zzcee zzceeVar = (zzcee) obj;
        return this.zza == zzceeVar.zza && this.zzb == zzceeVar.zzb;
    }

    public final int hashCode() {
        return (Boolean.hashCode(this.zza) * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        boolean z = this.zza;
        int length = String.valueOf(z).length();
        zzcei zzceiVar = this.zzb;
        StringBuilder sb = new StringBuilder(length + 42 + String.valueOf(zzceiVar).length() + 1);
        sb.append("PreQueryResult(queryEnabled=");
        sb.append(z);
        sb.append(", queryStatus=");
        sb.append(zzceiVar);
        sb.append(")");
        return sb.toString();
    }

    public final boolean zza() {
        return this.zza;
    }
}
