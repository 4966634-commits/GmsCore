package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzbcv extends zzbea {
    private final int zzf;
    private final String zzg;
    private final String zzh;

    public /* synthetic */ zzbcv(int i, String str, String str2, byte[] bArr) {
        this.zzf = i;
        this.zzg = str;
        this.zzh = str2;
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzbea) {
            zzbea zzbeaVar = (zzbea) obj;
            if (this.zzf == zzbeaVar.zza() && ((str = this.zzg) != null ? str.equals(zzbeaVar.zzb()) : zzbeaVar.zzb() == null) && ((str2 = this.zzh) != null ? str2.equals(zzbeaVar.zzc()) : zzbeaVar.zzc() == null)) {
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
        return ((iHashCode ^ ((i ^ 1000003) * 1000003)) * 1000003) ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        int i = this.zzf;
        int length = String.valueOf(i).length();
        String str = this.zzg;
        int length2 = String.valueOf(str).length();
        String str2 = this.zzh;
        StringBuilder sb = new StringBuilder(length + 37 + length2 + 15 + String.valueOf(str2).length() + 1);
        sb.append("EmailDataRow{emailType=");
        sb.append(i);
        sb.append(", customLabel=");
        sb.append(str);
        sb.append(", emailAddress=");
        sb.append(str2);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbea
    public final int zza() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbea
    public final String zzb() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbea
    public final String zzc() {
        return this.zzh;
    }
}
