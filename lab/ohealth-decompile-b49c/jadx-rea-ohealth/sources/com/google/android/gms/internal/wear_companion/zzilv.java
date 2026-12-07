package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final class zzilv {
    private final String zza;
    private final zzilz zzb;

    public zzilv(String fileName, zzilz systemLicense) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(systemLicense, "systemLicense");
        this.zza = fileName;
        this.zzb = systemLicense;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzilv)) {
            return false;
        }
        zzilv zzilvVar = (zzilv) obj;
        return Intrinsics.areEqual(this.zza, zzilvVar.zza) && Intrinsics.areEqual(this.zzb, zzilvVar.zzb);
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        zzilz zzilzVar = this.zzb;
        StringBuilder sb = new StringBuilder(length + 37 + String.valueOf(zzilzVar).length() + 1);
        sb.append("FileLicense(fileName=");
        sb.append(str);
        sb.append(", systemLicense=");
        sb.append(zzilzVar);
        sb.append(")");
        return sb.toString();
    }

    public final String zza() {
        return this.zza;
    }

    public final zzilz zzb() {
        return this.zzb;
    }
}
