package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzgcs {
    private final String zza;
    private final zzgcy zzb;

    public zzgcs(String packageName, zzgcy type) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(type, "type");
        this.zza = packageName;
        this.zzb = type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzgcs)) {
            return false;
        }
        zzgcs zzgcsVar = (zzgcs) obj;
        return Intrinsics.areEqual(this.zza, zzgcsVar.zza) && this.zzb == zzgcsVar.zzb;
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        zzgcy zzgcyVar = this.zzb;
        int length = String.valueOf(zzgcyVar).length();
        String str = this.zza;
        StringBuilder sb = new StringBuilder(str.length() + 29 + length + 1);
        sb.append("AppUpdate(packageName=");
        sb.append(str);
        sb.append(", type=");
        sb.append(zzgcyVar);
        sb.append(")");
        return sb.toString();
    }

    public final String zza() {
        return this.zza;
    }

    public final zzgcy zzb() {
        return this.zzb;
    }
}
