package com.google.android.gms.internal.wear_companion;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Entity(primaryKeys = {DBTableConstants.DisturbSleep.PACKAGE_NAME, "is_work_profile"})
/* loaded from: classes3.dex */
public final class zzfcm {

    @JvmField
    @ColumnInfo(name = DBTableConstants.DisturbSleep.PACKAGE_NAME)
    public final String zza;

    @JvmField
    @ColumnInfo(name = "is_work_profile")
    public final boolean zzb;

    @JvmField
    @ColumnInfo(name = "last_notified_time")
    public final long zzc;

    @JvmField
    @ColumnInfo(name = "t_count")
    public final int zzd;

    @JvmField
    @ColumnInfo(name = "t_minus_1_count")
    public final int zze;

    @JvmField
    @ColumnInfo(name = "t_minus_2_count")
    public final int zzf;

    @JvmField
    @ColumnInfo(name = "t_minus_3_count")
    public final int zzg;

    @JvmField
    @ColumnInfo(name = "t_minus_4_count")
    public final int zzh;

    @JvmField
    @ColumnInfo(name = "t_minus_5_count")
    public final int zzi;

    @JvmField
    @ColumnInfo(name = "t_minus_6_count")
    public final int zzj;

    public zzfcm(String packageName, boolean z, long j, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.zza = packageName;
        this.zzb = z;
        this.zzc = j;
        this.zzd = i;
        this.zze = i2;
        this.zzf = i3;
        this.zzg = i4;
        this.zzh = i5;
        this.zzi = i6;
        this.zzj = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzfcm)) {
            return false;
        }
        zzfcm zzfcmVar = (zzfcm) obj;
        return Intrinsics.areEqual(this.zza, zzfcmVar.zza) && this.zzb == zzfcmVar.zzb && this.zzc == zzfcmVar.zzc && this.zzd == zzfcmVar.zzd && this.zze == zzfcmVar.zze && this.zzf == zzfcmVar.zzf && this.zzg == zzfcmVar.zzg && this.zzh == zzfcmVar.zzh && this.zzi == zzfcmVar.zzi && this.zzj == zzfcmVar.zzj;
    }

    public final int hashCode() {
        return (((((((((((((((((this.zza.hashCode() * 31) + Boolean.hashCode(this.zzb)) * 31) + Long.hashCode(this.zzc)) * 31) + Integer.hashCode(this.zzd)) * 31) + Integer.hashCode(this.zze)) * 31) + Integer.hashCode(this.zzf)) * 31) + Integer.hashCode(this.zzg)) * 31) + Integer.hashCode(this.zzh)) * 31) + Integer.hashCode(this.zzi)) * 31) + Integer.hashCode(this.zzj);
    }

    public final String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        boolean z = this.zzb;
        int length2 = String.valueOf(z).length();
        long j = this.zzc;
        int length3 = String.valueOf(j).length();
        int i = this.zzd;
        int length4 = String.valueOf(i).length();
        int i2 = this.zze;
        int length5 = String.valueOf(i2).length();
        int i3 = this.zzf;
        int length6 = String.valueOf(i3).length();
        int i4 = this.zzg;
        int length7 = String.valueOf(i4).length();
        int i5 = this.zzh;
        int length8 = String.valueOf(i5).length();
        int i6 = this.zzi;
        int length9 = String.valueOf(i6).length();
        int i7 = this.zzj;
        StringBuilder sb = new StringBuilder(length + 37 + length2 + 30 + length3 + 13 + length4 + 19 + length5 + 19 + length6 + 19 + length7 + 19 + length8 + 19 + length9 + 19 + String.valueOf(i7).length() + 1);
        sb.append("AppEntry(packageName=");
        sb.append(str);
        sb.append(", isWorkProfile=");
        sb.append(z);
        sb.append(", lastNotifiedTimestampMillis=");
        sb.append(j);
        sb.append(", todayCount=");
        sb.append(i);
        sb.append(", todayMinus1Count=");
        sb.append(i2);
        sb.append(", todayMinus2Count=");
        sb.append(i3);
        sb.append(", todayMinus3Count=");
        sb.append(i4);
        sb.append(", todayMinus4Count=");
        sb.append(i5);
        sb.append(", todayMinus5Count=");
        sb.append(i6);
        sb.append(", todayMinus6Count=");
        sb.append(i7);
        sb.append(")");
        return sb.toString();
    }
}
