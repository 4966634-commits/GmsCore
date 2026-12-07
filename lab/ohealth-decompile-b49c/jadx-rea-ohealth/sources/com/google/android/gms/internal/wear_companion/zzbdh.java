package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzbdh extends zzbem {
    private final int zzf;
    private final String zzg;
    private final String zzh;
    private final String zzi;

    public /* synthetic */ zzbdh(int i, String str, String str2, String str3, byte[] bArr) {
        this.zzf = i;
        this.zzg = str;
        this.zzh = str2;
        this.zzi = str3;
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzbem) {
            zzbem zzbemVar = (zzbem) obj;
            if (this.zzf == zzbemVar.zza() && ((str = this.zzg) != null ? str.equals(zzbemVar.zzb()) : zzbemVar.zzb() == null) && ((str2 = this.zzh) != null ? str2.equals(zzbemVar.zzc()) : zzbemVar.zzc() == null) && ((str3 = this.zzi) != null ? str3.equals(zzbemVar.zzd()) : zzbemVar.zzd() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.zzg;
        int iHashCode = str == null ? 0 : str.hashCode();
        int i = this.zzf;
        String str2 = this.zzh;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        int i2 = iHashCode ^ ((i ^ 1000003) * 1000003);
        String str3 = this.zzi;
        return (((i2 * 1000003) ^ iHashCode2) * 1000003) ^ (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        int i = this.zzf;
        int length = String.valueOf(i).length();
        String str = this.zzg;
        int length2 = String.valueOf(str).length();
        String str2 = this.zzh;
        int length3 = String.valueOf(str2).length();
        String str3 = this.zzi;
        StringBuilder sb = new StringBuilder(length + 37 + length2 + 9 + length3 + 19 + String.valueOf(str3).length() + 1);
        sb.append("PhoneDataRow{phoneType=");
        sb.append(i);
        sb.append(", customLabel=");
        sb.append(str);
        sb.append(", number=");
        sb.append(str2);
        sb.append(", normalizedNumber=");
        sb.append(str3);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbem
    public final int zza() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbem
    public final String zzb() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbem
    public final String zzc() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbem
    public final String zzd() {
        return this.zzi;
    }
}
