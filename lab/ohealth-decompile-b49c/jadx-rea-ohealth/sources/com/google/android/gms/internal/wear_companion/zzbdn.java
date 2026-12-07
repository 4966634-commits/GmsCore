package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzbdn extends zzbes {
    private final String zzf;
    private final int zzg;
    private final String zzh;
    private final String zzi;
    private final String zzj;
    private final String zzk;
    private final String zzl;
    private final String zzm;
    private final String zzn;
    private final String zzo;

    public /* synthetic */ zzbdn(String str, int i, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, byte[] bArr) {
        this.zzf = str;
        this.zzg = i;
        this.zzh = str2;
        this.zzi = str3;
        this.zzj = str4;
        this.zzk = str5;
        this.zzl = str6;
        this.zzm = str7;
        this.zzn = str8;
        this.zzo = str9;
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzbes) {
            zzbes zzbesVar = (zzbes) obj;
            String str9 = this.zzf;
            if (str9 != null ? str9.equals(zzbesVar.zza()) : zzbesVar.zza() == null) {
                if (this.zzg == zzbesVar.zzb() && ((str = this.zzh) != null ? str.equals(zzbesVar.zzc()) : zzbesVar.zzc() == null) && ((str2 = this.zzi) != null ? str2.equals(zzbesVar.zzd()) : zzbesVar.zzd() == null) && ((str3 = this.zzj) != null ? str3.equals(zzbesVar.zze()) : zzbesVar.zze() == null) && ((str4 = this.zzk) != null ? str4.equals(zzbesVar.zzf()) : zzbesVar.zzf() == null) && ((str5 = this.zzl) != null ? str5.equals(zzbesVar.zzg()) : zzbesVar.zzg() == null) && ((str6 = this.zzm) != null ? str6.equals(zzbesVar.zzh()) : zzbesVar.zzh() == null) && ((str7 = this.zzn) != null ? str7.equals(zzbesVar.zzi()) : zzbesVar.zzi() == null) && ((str8 = this.zzo) != null ? str8.equals(zzbesVar.zzj()) : zzbesVar.zzj() == null)) {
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
        int iHashCode5 = (iHashCode4 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
        String str6 = this.zzl;
        int iHashCode6 = (iHashCode5 ^ (str6 == null ? 0 : str6.hashCode())) * 1000003;
        String str7 = this.zzm;
        int iHashCode7 = (iHashCode6 ^ (str7 == null ? 0 : str7.hashCode())) * 1000003;
        String str8 = this.zzn;
        int iHashCode8 = (iHashCode7 ^ (str8 == null ? 0 : str8.hashCode())) * 1000003;
        String str9 = this.zzo;
        return iHashCode8 ^ (str9 != null ? str9.hashCode() : 0);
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
        int length6 = String.valueOf(str5).length();
        String str6 = this.zzl;
        int length7 = String.valueOf(str6).length();
        String str7 = this.zzm;
        int length8 = String.valueOf(str7).length();
        String str8 = this.zzn;
        int length9 = String.valueOf(str8).length();
        String str9 = this.zzo;
        StringBuilder sb = new StringBuilder(length + 58 + length2 + 14 + length3 + 9 + length4 + 8 + length5 + 15 + length6 + 7 + length7 + 9 + length8 + 11 + length9 + 10 + String.valueOf(str9).length() + 1);
        sb.append("PostalAddressDataRow{formattedAddress=");
        sb.append(str);
        sb.append(", postalAddressType=");
        sb.append(i);
        sb.append(", customLabel=");
        sb.append(str2);
        sb.append(", street=");
        sb.append(str3);
        sb.append(", poBox=");
        sb.append(str4);
        sb.append(", neighborhood=");
        sb.append(str5);
        sb.append(", city=");
        sb.append(str6);
        sb.append(", region=");
        sb.append(str7);
        sb.append(", postCode=");
        sb.append(str8);
        sb.append(", country=");
        sb.append(str9);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbes
    public final String zza() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbes
    public final int zzb() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbes
    public final String zzc() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbes
    public final String zzd() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbes
    public final String zze() {
        return this.zzj;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbes
    public final String zzf() {
        return this.zzk;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbes
    public final String zzg() {
        return this.zzl;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbes
    public final String zzh() {
        return this.zzm;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbes
    public final String zzi() {
        return this.zzn;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbes
    public final String zzj() {
        return this.zzo;
    }
}
