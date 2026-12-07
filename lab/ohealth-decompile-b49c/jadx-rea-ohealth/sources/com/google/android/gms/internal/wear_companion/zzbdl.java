package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzbdl extends zzbeq {
    private final String zzf;
    private final String zzg;
    private final String zzh;
    private final String zzi;
    private final String zzj;
    private final String zzk;

    public /* synthetic */ zzbdl(String str, String str2, String str3, String str4, String str5, String str6, byte[] bArr) {
        this.zzf = str;
        this.zzg = str2;
        this.zzh = str3;
        this.zzi = str4;
        this.zzj = str5;
        this.zzk = str6;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzbeq) {
            zzbeq zzbeqVar = (zzbeq) obj;
            String str = this.zzf;
            if (str != null ? str.equals(zzbeqVar.zza()) : zzbeqVar.zza() == null) {
                String str2 = this.zzg;
                if (str2 != null ? str2.equals(zzbeqVar.zzb()) : zzbeqVar.zzb() == null) {
                    String str3 = this.zzh;
                    if (str3 != null ? str3.equals(zzbeqVar.zzc()) : zzbeqVar.zzc() == null) {
                        String str4 = this.zzi;
                        if (str4 != null ? str4.equals(zzbeqVar.zzd()) : zzbeqVar.zzd() == null) {
                            String str5 = this.zzj;
                            if (str5 != null ? str5.equals(zzbeqVar.zze()) : zzbeqVar.zze() == null) {
                                String str6 = this.zzk;
                                if (str6 != null ? str6.equals(zzbeqVar.zzf()) : zzbeqVar.zzf() == null) {
                                    return true;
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
        return iHashCode5 ^ (str6 != null ? str6.hashCode() : 0);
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
        StringBuilder sb = new StringBuilder(length + 38 + length2 + 8 + length3 + 8 + length4 + 8 + length5 + 8 + String.valueOf(str6).length() + 1);
        sb.append("PossibleChatDataRow{mimeType=");
        sb.append(str);
        sb.append(", userId=");
        sb.append(str2);
        sb.append(", label=");
        sb.append(str3);
        sb.append(", data2=");
        sb.append(str4);
        sb.append(", data4=");
        sb.append(str5);
        sb.append(", data5=");
        sb.append(str6);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbeq
    public final String zza() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbeq
    public final String zzb() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbeq
    public final String zzc() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbeq
    public final String zzd() {
        return this.zzi;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbeq
    public final String zze() {
        return this.zzj;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbeq
    public final String zzf() {
        return this.zzk;
    }
}
