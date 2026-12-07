package com.google.android.gms.internal.wear_companion;

import android.media.Rating;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdxd implements zzeaf {
    private final String zza;
    private final String zzb;
    private final Rating zzc;
    private final String zzd;
    private final long zze;
    private final int zzf;
    private final String zzg;

    public zzdxd(String str, String str2, Rating rating, String str3, long j, int i, String str4) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = rating;
        this.zzd = str3;
        this.zze = j;
        this.zzf = i;
        this.zzg = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzdxd)) {
            return false;
        }
        zzdxd zzdxdVar = (zzdxd) obj;
        return Intrinsics.areEqual(this.zza, zzdxdVar.zza) && Intrinsics.areEqual(this.zzb, zzdxdVar.zzb) && Intrinsics.areEqual(this.zzc, zzdxdVar.zzc) && Intrinsics.areEqual(this.zzd, zzdxdVar.zzd) && this.zze == zzdxdVar.zze && this.zzf == zzdxdVar.zzf && Intrinsics.areEqual(this.zzg, zzdxdVar.zzg);
    }

    public final int hashCode() {
        String str = this.zza;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.zzb;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        int i = iHashCode * 31;
        Rating rating = this.zzc;
        int iHashCode3 = (((i + iHashCode2) * 31) + (rating == null ? 0 : rating.hashCode())) * 31;
        String str3 = this.zzd;
        int iHashCode4 = (((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + Long.hashCode(this.zze)) * 31) + Integer.hashCode(this.zzf)) * 31;
        String str4 = this.zzg;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        String str2 = this.zzb;
        int length2 = String.valueOf(str2).length();
        Rating rating = this.zzc;
        int length3 = String.valueOf(rating).length();
        String str3 = this.zzd;
        int length4 = String.valueOf(str3).length();
        long j = this.zze;
        int length5 = String.valueOf(j).length();
        int i = this.zzf;
        int length6 = String.valueOf(i).length();
        String str4 = this.zzg;
        StringBuilder sb = new StringBuilder(length + 29 + length2 + 9 + length3 + 15 + length4 + 11 + length5 + 18 + length6 + 11 + String.valueOf(str4).length() + 1);
        sb.append("MediaMetadata(artist=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", rating=");
        sb.append(rating);
        sb.append(", queueMediaId=");
        sb.append(str3);
        sb.append(", duration=");
        sb.append(j);
        sb.append(", durationChanges=");
        sb.append(i);
        sb.append(", mediaUri=");
        sb.append(str4);
        sb.append(")");
        return sb.toString();
    }

    public final String zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }

    public final Rating zzc() {
        return this.zzc;
    }

    public final String zzd() {
        return this.zzd;
    }

    public final long zze() {
        return this.zze;
    }

    public final int zzf() {
        return this.zzf;
    }

    public final String zzg() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeaf
    public final String zzh() {
        String str = this.zza;
        String strZza = str != null ? zzbna.zza(str) : null;
        String str2 = this.zzb;
        String strZza2 = str2 != null ? zzbna.zza(str2) : null;
        Rating rating = this.zzc;
        String str3 = this.zzd;
        long j = this.zze;
        int i = this.zzf;
        String str4 = this.zzg;
        StringBuilder sb = new StringBuilder(String.valueOf(strZza).length() + 40 + String.valueOf(strZza2).length() + 10 + String.valueOf(rating).length() + 15 + String.valueOf(str3).length() + 11 + String.valueOf(j).length() + 18 + String.valueOf(i).length() + 11 + String.valueOf(str4).length() + 1);
        sb.append("MediaMetadata(artist=hash[");
        sb.append(strZza);
        sb.append("], title=hash[");
        sb.append(strZza2);
        sb.append("], rating=");
        sb.append(rating);
        sb.append(", queueMediaId=");
        sb.append(str3);
        sb.append(", duration=");
        sb.append(j);
        sb.append(", durationChanges=");
        sb.append(i);
        sb.append(", mediaUri=");
        sb.append(str4);
        sb.append(")");
        return sb.toString();
    }
}
