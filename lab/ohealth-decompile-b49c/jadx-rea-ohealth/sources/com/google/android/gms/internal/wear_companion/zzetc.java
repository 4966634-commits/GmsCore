package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzetc {
    private final String zza;
    private final String zzb;

    public zzetc(String htmlFormatString, String str) {
        Intrinsics.checkNotNullParameter(htmlFormatString, "htmlFormatString");
        this.zza = htmlFormatString;
        this.zzb = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzetc)) {
            return false;
        }
        zzetc zzetcVar = (zzetc) obj;
        return Intrinsics.areEqual(this.zza, zzetcVar.zza) && Intrinsics.areEqual(this.zzb, zzetcVar.zzb);
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() * 31;
        String str = this.zzb;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        String str2 = this.zzb;
        StringBuilder sb = new StringBuilder(length + 52 + String.valueOf(str2).length() + 1);
        sb.append("HtmlAndRawString(htmlFormatString=");
        sb.append(str);
        sb.append(", rawFormatString=");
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
