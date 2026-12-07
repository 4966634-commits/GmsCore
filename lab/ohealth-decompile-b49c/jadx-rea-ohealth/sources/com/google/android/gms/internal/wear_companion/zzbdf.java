package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzbdf extends zzbek {
    private final String zzf;
    private final int zzg;
    private final String zzh;
    private final String zzi;
    private final String zzj;
    private final String zzk;

    public /* synthetic */ zzbdf(String str, int i, String str2, String str3, String str4, String str5, byte[] bArr) {
        this.zzf = str;
        this.zzg = i;
        this.zzh = str2;
        this.zzi = str3;
        this.zzj = str4;
        this.zzk = str5;
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzbek) {
            zzbek zzbekVar = (zzbek) obj;
            String str5 = this.zzf;
            if (str5 != null ? str5.equals(zzbekVar.zza()) : zzbekVar.zza() == null) {
                if (this.zzg == zzbekVar.zzb() && ((str = this.zzh) != null ? str.equals(zzbekVar.zzc()) : zzbekVar.zzc() == null) && ((str2 = this.zzi) != null ? str2.equals(zzbekVar.zzd()) : zzbekVar.zzd() == null) && ((str3 = this.zzj) != null ? str3.equals(zzbekVar.zze()) : zzbekVar.zze() == null) && ((str4 = this.zzk) != null ? str4.equals(zzbekVar.zzf()) : zzbekVar.zzf() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.zzf;
        int iHashCode = str == null ? 0 : str.hashCode();
        int i = this.zzg;
        String str2 = this.zzh;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        int i2 = ((iHashCode ^ 1000003) * 1000003) ^ i;
        String str3 = this.zzi;
        int iHashCode3 = ((((i2 * 1000003) ^ iHashCode2) * 1000003) ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.zzj;
        int iHashCode4 = (iHashCode3 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        String str5 = this.zzk;
        return iHashCode4 ^ (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        String str = this.zzf;
        int length = String.valueOf(str).length();
        int i = this.zzg;
        int length2 = String.valueOf(i).length();
        String str2 = this.zzh;
        int length3 = String.valueOf(str2).length();
        String str3 = this.zzi;
        int length4 = String.valueOf(str3).length();
        String str4 = this.zzj;
        int length5 = String.valueOf(str4).length();
        String str5 = this.zzk;
        StringBuilder sb = new StringBuilder(length + 35 + length2 + 14 + length3 + 8 + length4 + 15 + length5 + 13 + String.valueOf(str5).length() + 1);
        sb.append("OrganizationDataRow{company=");
        sb.append(str);
        sb.append(", type=");
        sb.append(i);
        sb.append(", customLabel=");
        sb.append(str2);
        sb.append(", title=");
        sb.append(str3);
        sb.append(", phoneticName=");
        sb.append(str4);
        sb.append(", department=");
        sb.append(str5);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbek
    public final String zza() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbek
    public final int zzb() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbek
    public final String zzc() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbek
    public final String zzd() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbek
    public final String zze() {
        return this.zzj;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbek
    public final String zzf() {
        return this.zzk;
    }
}
