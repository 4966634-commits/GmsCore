package com.google.android.gms.internal.wear_companion;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Entity(primaryKeys = {"iccid"})
/* loaded from: classes3.dex */
public final class zzdcn {
    public static final zzdcm zza = new zzdcm(null);

    @JvmField
    @ColumnInfo(name = "iccid")
    public final String zzb;

    @JvmField
    @ColumnInfo(name = "carrier_id")
    public final int zzc;

    @JvmField
    @ColumnInfo(name = "carrier_name")
    public final String zzd;

    @JvmField
    @ColumnInfo(name = "mcc_mnc")
    public final String zze;

    @JvmField
    @ColumnInfo(name = "enabled")
    public final boolean zzf;

    @JvmField
    @ColumnInfo(name = "downloadStatus")
    public final int zzg;

    @JvmField
    @ColumnInfo(name = "peer_id")
    public final String zzh;

    public zzdcn(String iccid, int i, String carrierName, String mccMnc, boolean z, int i2, String peerId) {
        Intrinsics.checkNotNullParameter(iccid, "iccid");
        Intrinsics.checkNotNullParameter(carrierName, "carrierName");
        Intrinsics.checkNotNullParameter(mccMnc, "mccMnc");
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        this.zzb = iccid;
        this.zzc = i;
        this.zzd = carrierName;
        this.zze = mccMnc;
        this.zzf = z;
        this.zzg = i2;
        this.zzh = peerId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzdcn)) {
            return false;
        }
        zzdcn zzdcnVar = (zzdcn) obj;
        return Intrinsics.areEqual(this.zzb, zzdcnVar.zzb) && this.zzc == zzdcnVar.zzc && Intrinsics.areEqual(this.zzd, zzdcnVar.zzd) && Intrinsics.areEqual(this.zze, zzdcnVar.zze) && this.zzf == zzdcnVar.zzf && this.zzg == zzdcnVar.zzg && Intrinsics.areEqual(this.zzh, zzdcnVar.zzh);
    }

    public final int hashCode() {
        return (((((((((((this.zzb.hashCode() * 31) + Integer.hashCode(this.zzc)) * 31) + this.zzd.hashCode()) * 31) + this.zze.hashCode()) * 31) + Boolean.hashCode(this.zzf)) * 31) + Integer.hashCode(this.zzg)) * 31) + this.zzh.hashCode();
    }

    public final String toString() {
        String str = this.zzb;
        int length = String.valueOf(str).length();
        int i = this.zzc;
        int length2 = String.valueOf(i).length();
        String str2 = this.zzd;
        int length3 = String.valueOf(str2).length();
        String str3 = this.zze;
        int length4 = String.valueOf(str3).length();
        boolean z = this.zzf;
        int length5 = String.valueOf(z).length();
        int i2 = this.zzg;
        int length6 = String.valueOf(i2).length();
        String str4 = this.zzh;
        StringBuilder sb = new StringBuilder(length + 35 + length2 + 14 + length3 + 9 + length4 + 10 + length5 + 17 + length6 + 9 + String.valueOf(str4).length() + 1);
        sb.append("EsimProfileCache(iccid=");
        sb.append(str);
        sb.append(", carrierId=");
        sb.append(i);
        sb.append(", carrierName=");
        sb.append(str2);
        sb.append(", mccMnc=");
        sb.append(str3);
        sb.append(", enabled=");
        sb.append(z);
        sb.append(", downloadStatus=");
        sb.append(i2);
        sb.append(", peerId=");
        sb.append(str4);
        sb.append(")");
        return sb.toString();
    }
}
