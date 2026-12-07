package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzgar {
    public static final zzgaq zza = new zzgaq(null);
    private final String zzb;
    private final zzgcr zzc;

    public zzgar(String packageName, zzgcr type) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(type, "type");
        this.zzb = packageName;
        this.zzc = type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzgar)) {
            return false;
        }
        zzgar zzgarVar = (zzgar) obj;
        return Intrinsics.areEqual(this.zzb, zzgarVar.zzb) && this.zzc == zzgarVar.zzc;
    }

    public final int hashCode() {
        return (this.zzb.hashCode() * 31) + this.zzc.hashCode();
    }

    public final String toString() {
        zzgcr zzgcrVar = this.zzc;
        int length = String.valueOf(zzgcrVar).length();
        String str = this.zzb;
        StringBuilder sb = new StringBuilder(str.length() + 35 + length + 1);
        sb.append("AppUpdateCompat(packageName=");
        sb.append(str);
        sb.append(", type=");
        sb.append(zzgcrVar);
        sb.append(")");
        return sb.toString();
    }

    public final String zza() {
        return this.zzb;
    }

    public final zzgcr zzb() {
        return this.zzc;
    }
}
