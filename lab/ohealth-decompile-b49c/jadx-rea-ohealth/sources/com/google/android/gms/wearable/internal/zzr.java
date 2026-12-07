package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.wearable.AncsNotification;
import com.oplus.aiunit.vision.xoh;

/* loaded from: classes3.dex */
public final class zzr extends AbstractSafeParcelable implements AncsNotification {
    public static final Parcelable.Creator<zzr> CREATOR = new zzs();
    private final int zza;
    private final String zzb;

    @Nullable
    private final String zzc;
    private final String zzd;
    private final String zze;
    private final String zzf;

    @Nullable
    private final String zzg;
    private final byte zzh;
    private final byte zzi;
    private final byte zzj;
    private final byte zzk;

    @Nullable
    private final String zzl;

    public zzr(int i, String str, @Nullable String str2, String str3, String str4, String str5, @Nullable String str6, byte b, byte b2, byte b3, byte b4, @Nullable String str7) {
        this.zza = i;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = str3;
        this.zze = str4;
        this.zzf = str5;
        this.zzg = str6;
        this.zzh = b;
        this.zzi = b2;
        this.zzj = b3;
        this.zzk = b4;
        this.zzl = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zzr.class != obj.getClass()) {
            return false;
        }
        zzr zzrVar = (zzr) obj;
        if (this.zza != zzrVar.zza || this.zzh != zzrVar.zzh || this.zzi != zzrVar.zzi || this.zzj != zzrVar.zzj || this.zzk != zzrVar.zzk || !this.zzb.equals(zzrVar.zzb)) {
            return false;
        }
        String str = this.zzc;
        if (str == null ? zzrVar.zzc != null : !str.equals(zzrVar.zzc)) {
            return false;
        }
        if (!this.zzd.equals(zzrVar.zzd) || !this.zze.equals(zzrVar.zze) || !this.zzf.equals(zzrVar.zzf)) {
            return false;
        }
        String str2 = this.zzg;
        if (str2 == null ? zzrVar.zzg != null : !str2.equals(zzrVar.zzg)) {
            return false;
        }
        String str3 = this.zzl;
        return str3 != null ? str3.equals(zzrVar.zzl) : zzrVar.zzl == null;
    }

    public final int hashCode() {
        int iHashCode = ((this.zza + 31) * 31) + this.zzb.hashCode();
        String str = this.zzc;
        int iHashCode2 = ((((((((iHashCode * 31) + (str != null ? str.hashCode() : 0)) * 31) + this.zzd.hashCode()) * 31) + this.zze.hashCode()) * 31) + this.zzf.hashCode()) * 31;
        String str2 = this.zzg;
        int iHashCode3 = (((((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.zzh) * 31) + this.zzi) * 31) + this.zzj) * 31) + this.zzk) * 31;
        String str3 = this.zzl;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        int i = this.zza;
        int length = String.valueOf(i).length();
        String str = this.zzb;
        int length2 = String.valueOf(str).length();
        String str2 = this.zzc;
        int length3 = String.valueOf(str2).length();
        byte b = this.zzh;
        int length4 = String.valueOf((int) b).length();
        byte b2 = this.zzi;
        int length5 = String.valueOf((int) b2).length();
        byte b3 = this.zzj;
        int length6 = String.valueOf((int) b3).length();
        byte b4 = this.zzk;
        int length7 = String.valueOf((int) b4).length();
        String str3 = this.zzl;
        StringBuilder sb = new StringBuilder(length + 41 + length2 + 13 + length3 + 11 + length4 + 13 + length5 + 13 + length6 + 16 + length7 + 15 + String.valueOf(str3).length() + 2);
        sb.append("AncsNotificationParcelable{, id=");
        sb.append(i);
        sb.append(", appId='");
        sb.append(str);
        sb.append("', dateTime='");
        sb.append(str2);
        sb.append("', eventId=");
        sb.append((int) b);
        sb.append(", eventFlags=");
        sb.append((int) b2);
        sb.append(", categoryId=");
        sb.append((int) b3);
        sb.append(", categoryCount=");
        sb.append((int) b4);
        sb.append(", packageName='");
        sb.append(str3);
        sb.append("'}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = xoh.a(parcel);
        xoh.u(parcel, 2, this.zza);
        String str = this.zzb;
        xoh.H(parcel, 3, str, false);
        xoh.H(parcel, 4, this.zzc, false);
        xoh.H(parcel, 5, this.zzd, false);
        xoh.H(parcel, 6, this.zze, false);
        xoh.H(parcel, 7, this.zzf, false);
        String str2 = this.zzg;
        if (str2 != null) {
            str = str2;
        }
        xoh.H(parcel, 8, str, false);
        xoh.k(parcel, 9, this.zzh);
        xoh.k(parcel, 10, this.zzi);
        xoh.k(parcel, 11, this.zzj);
        xoh.k(parcel, 12, this.zzk);
        xoh.H(parcel, 13, this.zzl, false);
        xoh.b(parcel, iA);
    }
}
