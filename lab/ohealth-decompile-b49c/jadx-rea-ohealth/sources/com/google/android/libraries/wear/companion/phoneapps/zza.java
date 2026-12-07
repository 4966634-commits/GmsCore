package com.google.android.libraries.wear.companion.phoneapps;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zza {
    private final String zza;
    private final zzb zzb;

    public zza(String packageName, zzb type) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(type, "type");
        this.zza = packageName;
        this.zzb = type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zza)) {
            return false;
        }
        zza zzaVar = (zza) obj;
        return Intrinsics.areEqual(this.zza, zzaVar.zza) && this.zzb == zzaVar.zzb;
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        zzb zzbVar = this.zzb;
        int length = String.valueOf(zzbVar).length();
        String str = this.zza;
        StringBuilder sb = new StringBuilder(str.length() + 29 + length + 1);
        sb.append("AppUpdate(packageName=");
        sb.append(str);
        sb.append(", type=");
        sb.append(zzbVar);
        sb.append(")");
        return sb.toString();
    }

    public final String zza() {
        return this.zza;
    }

    public final zzb zzb() {
        return this.zzb;
    }
}
