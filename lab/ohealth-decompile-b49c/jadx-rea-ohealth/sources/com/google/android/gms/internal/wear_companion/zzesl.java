package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzesl {
    private final CharSequence zza;
    private final String zzb;
    private final String zzc;
    private final CharSequence zzd;
    private final long zze;
    private final String zzf;

    public zzesl(CharSequence charSequence, String str, String str2, CharSequence charSequence2, long j, String str3) {
        this.zza = charSequence;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = charSequence2;
        this.zze = j;
        this.zzf = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzesl)) {
            return false;
        }
        zzesl zzeslVar = (zzesl) obj;
        return Intrinsics.areEqual(this.zza, zzeslVar.zza) && Intrinsics.areEqual(this.zzb, zzeslVar.zzb) && Intrinsics.areEqual(this.zzc, zzeslVar.zzc) && Intrinsics.areEqual(this.zzd, zzeslVar.zzd) && this.zze == zzeslVar.zze && Intrinsics.areEqual(this.zzf, zzeslVar.zzf);
    }

    public final int hashCode() {
        CharSequence charSequence = this.zza;
        int iHashCode = charSequence == null ? 0 : charSequence.hashCode();
        String str = this.zzb;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        int i = iHashCode * 31;
        String str2 = this.zzc;
        int iHashCode3 = (((i + iHashCode2) * 31) + (str2 == null ? 0 : str2.hashCode())) * 31;
        CharSequence charSequence2 = this.zzd;
        int iHashCode4 = (((iHashCode3 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31) + Long.hashCode(this.zze)) * 31;
        String str3 = this.zzf;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        CharSequence charSequence = this.zza;
        int length = String.valueOf(charSequence).length();
        String str = this.zzb;
        int length2 = String.valueOf(str).length();
        String str2 = this.zzc;
        int length3 = String.valueOf(str2).length();
        CharSequence charSequence2 = this.zzd;
        int length4 = String.valueOf(charSequence2).length();
        long j = this.zze;
        int length5 = String.valueOf(j).length();
        String str3 = this.zzf;
        StringBuilder sb = new StringBuilder(length + 37 + length2 + 19 + length3 + 7 + length4 + 18 + length5 + 12 + String.valueOf(str3).length() + 1);
        sb.append("CachedMessage(senderName=");
        sb.append((Object) charSequence);
        sb.append(", senderKey=");
        sb.append(str);
        sb.append(", senderAvatarHash=");
        sb.append(str2);
        sb.append(", text=");
        sb.append((Object) charSequence2);
        sb.append(", timestampMillis=");
        sb.append(j);
        sb.append(", imageHash=");
        sb.append(str3);
        sb.append(")");
        return sb.toString();
    }
}
