package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final class zzdvb {
    private final zzrz zza;
    private final boolean zzb;

    public zzdvb(zzrz rating, boolean z) {
        Intrinsics.checkNotNullParameter(rating, "rating");
        this.zza = rating;
        this.zzb = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzdvb)) {
            return false;
        }
        zzdvb zzdvbVar = (zzdvb) obj;
        return this.zza == zzdvbVar.zza && this.zzb == zzdvbVar.zzb;
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + Boolean.hashCode(this.zzb);
    }

    public final String toString() {
        zzrz zzrzVar = this.zza;
        int length = String.valueOf(zzrzVar).length();
        boolean z = this.zzb;
        StringBuilder sb = new StringBuilder(length + 35 + String.valueOf(z).length() + 1);
        sb.append("UserRating(rating=");
        sb.append(zzrzVar);
        sb.append(", supportsThumbs=");
        sb.append(z);
        sb.append(")");
        return sb.toString();
    }

    public final zzrz zza() {
        return this.zza;
    }

    public final boolean zzb() {
        return this.zzb;
    }
}
