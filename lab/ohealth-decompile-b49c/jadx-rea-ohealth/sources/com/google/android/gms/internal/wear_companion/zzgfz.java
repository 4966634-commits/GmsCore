package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes3.dex */
public final class zzgfz {
    private final boolean zza;
    private final boolean zzb;
    private final boolean zzc;
    private final boolean zzd;

    public zzgfz() {
        this(false, false, false, false, 15, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzgfz)) {
            return false;
        }
        zzgfz zzgfzVar = (zzgfz) obj;
        return this.zza == zzgfzVar.zza && this.zzb == zzgfzVar.zzb && this.zzc == zzgfzVar.zzc && this.zzd == zzgfzVar.zzd;
    }

    public final int hashCode() {
        return (((((Boolean.hashCode(this.zza) * 31) + Boolean.hashCode(this.zzb)) * 31) + Boolean.hashCode(this.zzc)) * 31) + Boolean.hashCode(this.zzd);
    }

    public final String toString() {
        boolean z = this.zza;
        int length = String.valueOf(z).length();
        boolean z2 = this.zzb;
        int length2 = String.valueOf(z2).length();
        boolean z3 = this.zzc;
        int length3 = String.valueOf(z3).length();
        boolean z4 = this.zzd;
        StringBuilder sb = new StringBuilder(length + 44 + length2 + 26 + length3 + 29 + String.valueOf(z4).length() + 1);
        sb.append("StartParams(sendCurrentTime=");
        sb.append(z);
        sb.append(", getSystemInfo=");
        sb.append(z2);
        sb.append(", sendResumableOobeStatus=");
        sb.append(z3);
        sb.append(", watchSupportsResumableOobe=");
        sb.append(z4);
        sb.append(")");
        return sb.toString();
    }

    public final boolean zza() {
        return this.zza;
    }

    public final boolean zzb() {
        return this.zzb;
    }

    public final boolean zzc() {
        return this.zzc;
    }

    public final boolean zzd() {
        return this.zzd;
    }

    public zzgfz(boolean z, boolean z2, boolean z3, boolean z4) {
        this.zza = z;
        this.zzb = z2;
        this.zzc = z3;
        this.zzd = z4;
    }

    public /* synthetic */ zzgfz(boolean z, boolean z2, boolean z3, boolean z4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(true, true, true, false);
    }
}
