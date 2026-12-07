package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdiv {
    private String zza;
    private boolean zzb;
    private String zzc;

    public zzdiv() {
        this(null, false, null, 7, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzdiv)) {
            return false;
        }
        zzdiv zzdivVar = (zzdiv) obj;
        return Intrinsics.areEqual(this.zza, zzdivVar.zza) && this.zzb == zzdivVar.zzb && Intrinsics.areEqual(this.zzc, zzdivVar.zzc);
    }

    public final int hashCode() {
        int iHashCode = (this.zza.hashCode() * 31) + Boolean.hashCode(this.zzb);
        String str = this.zzc;
        return (iHashCode * 31) + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        String str = this.zza;
        boolean z = this.zzb;
        String str2 = this.zzc;
        int length = String.valueOf(str).length();
        StringBuilder sb = new StringBuilder(length + 56 + String.valueOf(z).length() + 14 + String.valueOf(str2).length() + 1);
        sb.append("DownloadState(confirmationCode=");
        sb.append(str);
        sb.append(", confirmationCodeNeeded=");
        sb.append(z);
        sb.append(", carrierName=");
        sb.append(str2);
        sb.append(")");
        return sb.toString();
    }

    public final String zza() {
        return this.zza;
    }

    public final void zzb(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.zza = str;
    }

    public final boolean zzc() {
        return this.zzb;
    }

    public final void zzd(boolean z) {
        this.zzb = z;
    }

    public final String zze() {
        return this.zzc;
    }

    public final void zzf(String str) {
        this.zzc = str;
    }

    public /* synthetic */ zzdiv(String str, boolean z, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Intrinsics.checkNotNullParameter("", "confirmationCode");
        this.zza = "";
        this.zzb = false;
        this.zzc = null;
    }
}
