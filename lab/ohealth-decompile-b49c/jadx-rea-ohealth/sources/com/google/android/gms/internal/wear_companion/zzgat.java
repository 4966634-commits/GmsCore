package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzgat {
    private final String zza;
    private final boolean zzb;

    public zzgat(String packageName, boolean z) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.zza = packageName;
        this.zzb = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzgat)) {
            return false;
        }
        zzgat zzgatVar = (zzgat) obj;
        return Intrinsics.areEqual(this.zza, zzgatVar.zza) && this.zzb == zzgatVar.zzb;
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + Boolean.hashCode(this.zzb);
    }

    public final String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        boolean z = this.zzb;
        StringBuilder sb = new StringBuilder(length + 25 + String.valueOf(z).length() + 1);
        sb.append("Key(packageName=");
        sb.append(str);
        sb.append(", isWork=");
        sb.append(z);
        sb.append(")");
        return sb.toString();
    }

    public final String zza() {
        return this.zza;
    }
}
