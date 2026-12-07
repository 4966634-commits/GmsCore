package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzbdt extends zzbey {
    private final String zzf;
    private final String zzg;
    private final String zzh;
    private final String zzi;
    private final String zzj;
    private final String zzk;
    private final String zzl;
    private final String zzm;
    private final String zzn;

    public /* synthetic */ zzbdt(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, byte[] bArr) {
        this.zzf = str;
        this.zzg = str2;
        this.zzh = str3;
        this.zzi = str4;
        this.zzj = str5;
        this.zzk = str6;
        this.zzl = str7;
        this.zzm = str8;
        this.zzn = str9;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzbey) {
            zzbey zzbeyVar = (zzbey) obj;
            String str = this.zzf;
            if (str != null ? str.equals(zzbeyVar.zza()) : zzbeyVar.zza() == null) {
                String str2 = this.zzg;
                if (str2 != null ? str2.equals(zzbeyVar.zzb()) : zzbeyVar.zzb() == null) {
                    String str3 = this.zzh;
                    if (str3 != null ? str3.equals(zzbeyVar.zzc()) : zzbeyVar.zzc() == null) {
                        String str4 = this.zzi;
                        if (str4 != null ? str4.equals(zzbeyVar.zzd()) : zzbeyVar.zzd() == null) {
                            String str5 = this.zzj;
                            if (str5 != null ? str5.equals(zzbeyVar.zze()) : zzbeyVar.zze() == null) {
                                String str6 = this.zzk;
                                if (str6 != null ? str6.equals(zzbeyVar.zzf()) : zzbeyVar.zzf() == null) {
                                    String str7 = this.zzl;
                                    if (str7 != null ? str7.equals(zzbeyVar.zzg()) : zzbeyVar.zzg() == null) {
                                        String str8 = this.zzm;
                                        if (str8 != null ? str8.equals(zzbeyVar.zzh()) : zzbeyVar.zzh() == null) {
                                            String str9 = this.zzn;
                                            if (str9 != null ? str9.equals(zzbeyVar.zzi()) : zzbeyVar.zzi() == null) {
                                                return true;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.zzf;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.zzg;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        int i = iHashCode ^ 1000003;
        String str3 = this.zzh;
        int iHashCode3 = ((((i * 1000003) ^ iHashCode2) * 1000003) ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.zzi;
        int iHashCode4 = (iHashCode3 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        String str5 = this.zzj;
        int iHashCode5 = (iHashCode4 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
        String str6 = this.zzk;
        int iHashCode6 = (iHashCode5 ^ (str6 == null ? 0 : str6.hashCode())) * 1000003;
        String str7 = this.zzl;
        int iHashCode7 = (iHashCode6 ^ (str7 == null ? 0 : str7.hashCode())) * 1000003;
        String str8 = this.zzm;
        int iHashCode8 = (iHashCode7 ^ (str8 == null ? 0 : str8.hashCode())) * 1000003;
        String str9 = this.zzn;
        return iHashCode8 ^ (str9 != null ? str9.hashCode() : 0);
    }

    public final String toString() {
        String str = this.zzf;
        int length = String.valueOf(str).length();
        String str2 = this.zzg;
        int length2 = String.valueOf(str2).length();
        String str3 = this.zzh;
        int length3 = String.valueOf(str3).length();
        String str4 = this.zzi;
        int length4 = String.valueOf(str4).length();
        String str5 = this.zzj;
        int length5 = String.valueOf(str5).length();
        String str6 = this.zzk;
        int length6 = String.valueOf(str6).length();
        String str7 = this.zzl;
        int length7 = String.valueOf(str7).length();
        String str8 = this.zzm;
        int length8 = String.valueOf(str8).length();
        String str9 = this.zzn;
        StringBuilder sb = new StringBuilder(length + 46 + length2 + 13 + length3 + 11 + length4 + 9 + length5 + 9 + length6 + 16 + length7 + 17 + length8 + 17 + String.valueOf(str9).length() + 1);
        sb.append("StructuredNameDataRow{displayName=");
        sb.append(str);
        sb.append(", firstName=");
        sb.append(str2);
        sb.append(", middleName=");
        sb.append(str3);
        sb.append(", lastName=");
        sb.append(str4);
        sb.append(", prefix=");
        sb.append(str5);
        sb.append(", suffix=");
        sb.append(str6);
        sb.append(", phoneticGiven=");
        sb.append(str7);
        sb.append(", phoneticMiddle=");
        sb.append(str8);
        sb.append(", phoneticFamily=");
        sb.append(str9);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbey
    public final String zza() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbey
    public final String zzb() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbey
    public final String zzc() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbey
    public final String zzd() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbey
    public final String zze() {
        return this.zzj;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbey
    public final String zzf() {
        return this.zzk;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbey
    public final String zzg() {
        return this.zzl;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbey
    public final String zzh() {
        return this.zzm;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbey
    public final String zzi() {
        return this.zzn;
    }
}
