package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcxe {
    private final long zza;
    private final boolean zzb;
    private final int zzc;
    private final int zzd;
    private final String zze;
    private final String zzf;
    private final String zzg;
    private final long zzh;

    public zzcxe(long j, boolean z, int i, int i2, String str, String str2, String str3, long j2) {
        this.zza = j;
        this.zzb = z;
        this.zzc = i;
        this.zzd = i2;
        this.zze = str;
        this.zzf = str2;
        this.zzg = str3;
        this.zzh = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzcxe)) {
            return false;
        }
        zzcxe zzcxeVar = (zzcxe) obj;
        return this.zza == zzcxeVar.zza && this.zzb == zzcxeVar.zzb && this.zzc == zzcxeVar.zzc && this.zzd == zzcxeVar.zzd && Intrinsics.areEqual(this.zze, zzcxeVar.zze) && Intrinsics.areEqual(this.zzf, zzcxeVar.zzf) && Intrinsics.areEqual(this.zzg, zzcxeVar.zzg) && this.zzh == zzcxeVar.zzh;
    }

    public final int hashCode() {
        int iHashCode = (((((Long.hashCode(this.zza) * 31) + Boolean.hashCode(this.zzb)) * 31) + Integer.hashCode(this.zzc)) * 31) + Integer.hashCode(this.zzd);
        String str = this.zze;
        int iHashCode2 = ((iHashCode * 31) + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.zzf;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.zzg;
        return ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + Long.hashCode(this.zzh);
    }

    public final String toString() {
        long j = this.zza;
        int length = String.valueOf(j).length();
        boolean z = this.zzb;
        int length2 = String.valueOf(z).length();
        int i = this.zzc;
        int length3 = String.valueOf(i).length();
        int i2 = this.zzd;
        int length4 = String.valueOf(i2).length();
        String str = this.zze;
        int length5 = String.valueOf(str).length();
        String str2 = this.zzf;
        int length6 = String.valueOf(str2).length();
        String str3 = this.zzg;
        int length7 = String.valueOf(str3).length();
        long j2 = this.zzh;
        StringBuilder sb = new StringBuilder(length + 40 + length2 + 9 + length3 + 10 + length4 + 14 + length5 + 14 + length6 + 16 + length7 + 12 + String.valueOf(j2).length() + 1);
        sb.append("RawContactRecord(rawContactId=");
        sb.append(j);
        sb.append(", starred=");
        sb.append(z);
        sb.append(", pinned=");
        sb.append(i);
        sb.append(", version=");
        sb.append(i2);
        sb.append(", accountName=");
        sb.append(str);
        sb.append(", accountType=");
        sb.append(str2);
        sb.append(", focusSourceId=");
        sb.append(str3);
        sb.append(", contactId=");
        sb.append(j2);
        sb.append(")");
        return sb.toString();
    }

    public final long zza() {
        return this.zza;
    }

    public final boolean zzb() {
        return this.zzb;
    }

    public final int zzc() {
        return this.zzc;
    }

    public final int zzd() {
        return this.zzd;
    }

    public final String zze() {
        return this.zze;
    }

    public final String zzf() {
        return this.zzf;
    }

    public final String zzg() {
        return this.zzg;
    }

    public final long zzh() {
        return this.zzh;
    }

    public zzcxe() {
        this(0L, false, 0, 0, null, null, null, 0L);
    }
}
