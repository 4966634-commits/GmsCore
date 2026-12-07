package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdep extends zzdex {
    private final String zza;
    private final String zzc;
    private final boolean zzd;
    private final String zze;
    private final int zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdep(String iccid, String carrierName, boolean z, String mccMnc, int i) {
        super(null);
        Intrinsics.checkNotNullParameter(iccid, "iccid");
        Intrinsics.checkNotNullParameter(carrierName, "carrierName");
        Intrinsics.checkNotNullParameter(mccMnc, "mccMnc");
        this.zza = iccid;
        this.zzc = carrierName;
        this.zzd = z;
        this.zze = mccMnc;
        this.zzf = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzdep)) {
            return false;
        }
        zzdep zzdepVar = (zzdep) obj;
        return Intrinsics.areEqual(this.zza, zzdepVar.zza) && Intrinsics.areEqual(this.zzc, zzdepVar.zzc) && this.zzd == zzdepVar.zzd && Intrinsics.areEqual(this.zze, zzdepVar.zze) && this.zzf == zzdepVar.zzf;
    }

    public final int hashCode() {
        return (((((((this.zza.hashCode() * 31) + this.zzc.hashCode()) * 31) + Boolean.hashCode(this.zzd)) * 31) + this.zze.hashCode()) * 31) + Integer.hashCode(this.zzf);
    }

    public final String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        String str2 = this.zzc;
        int length2 = String.valueOf(str2).length();
        boolean z = this.zzd;
        int length3 = String.valueOf(z).length();
        String str3 = this.zze;
        int length4 = String.valueOf(str3).length();
        int i = this.zzf;
        StringBuilder sb = new StringBuilder(length + 38 + length2 + 10 + length3 + 9 + length4 + 12 + String.valueOf(i).length() + 1);
        sb.append("DownloadedProfile(iccid=");
        sb.append(str);
        sb.append(", carrierName=");
        sb.append(str2);
        sb.append(", enabled=");
        sb.append(z);
        sb.append(", mccMnc=");
        sb.append(str3);
        sb.append(", carrierId=");
        sb.append(i);
        sb.append(")");
        return sb.toString();
    }

    public final String zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzc;
    }

    public final boolean zzc() {
        return this.zzd;
    }

    public final String zzd() {
        return this.zze;
    }

    public final int zze() {
        return this.zzf;
    }
}
