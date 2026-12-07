package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdxe {
    private final String zza;
    private final String zzb;

    public zzdxe(String str, String str2) {
        this.zza = str;
        this.zzb = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzdxe)) {
            return false;
        }
        zzdxe zzdxeVar = (zzdxe) obj;
        return Intrinsics.areEqual(this.zza, zzdxeVar.zza) && Intrinsics.areEqual(this.zzb, zzdxeVar.zzb);
    }

    public final int hashCode() {
        String str = this.zza;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.zzb;
        return (iHashCode * 31) + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        String str2 = this.zzb;
        StringBuilder sb = new StringBuilder(length + 28 + String.valueOf(str2).length() + 1);
        sb.append("MediaTitle(title=");
        sb.append(str);
        sb.append(", subtitle=");
        sb.append(str2);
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
