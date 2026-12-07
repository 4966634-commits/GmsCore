package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzceg extends zzceh {
    private final String zza;
    private final String zzb;
    private final int zzc;

    public zzceg(String str, String str2, int i) {
        super(null);
        this.zza = str;
        this.zzb = str2;
        this.zzc = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzceg)) {
            return false;
        }
        zzceg zzcegVar = (zzceg) obj;
        return Intrinsics.areEqual(this.zza, zzcegVar.zza) && Intrinsics.areEqual(this.zzb, zzcegVar.zzb) && this.zzc == zzcegVar.zzc;
    }

    public final int hashCode() {
        String str = this.zza;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.zzb;
        return (((iHashCode * 31) + (str2 != null ? str2.hashCode() : 0)) * 31) + Integer.hashCode(this.zzc);
    }

    public final String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        String str2 = this.zzb;
        int length2 = String.valueOf(str2).length();
        int i = this.zzc;
        StringBuilder sb = new StringBuilder(length + 39 + length2 + 14 + String.valueOf(i).length() + 1);
        sb.append("ValidResult(contactName=");
        sb.append(str);
        sb.append(", contactLabel=");
        sb.append(str2);
        sb.append(", contactType=");
        sb.append(i);
        sb.append(")");
        return sb.toString();
    }

    public final String zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }

    public final int zzc() {
        return this.zzc;
    }
}
