package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzbcx extends zzbec {
    private final String zzf;
    private final int zzg;
    private final String zzh;

    public /* synthetic */ zzbcx(String str, int i, String str2, byte[] bArr) {
        this.zzf = str;
        this.zzg = i;
        this.zzh = str2;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzbec) {
            zzbec zzbecVar = (zzbec) obj;
            String str2 = this.zzf;
            if (str2 != null ? str2.equals(zzbecVar.zza()) : zzbecVar.zza() == null) {
                if (this.zzg == zzbecVar.zzb() && ((str = this.zzh) != null ? str.equals(zzbecVar.zzc()) : zzbecVar.zzc() == null)) {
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
        return ((((iHashCode ^ 1000003) * 1000003) ^ i) * 1000003) ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.zzf;
        int length = String.valueOf(str).length();
        int i = this.zzg;
        int length2 = String.valueOf(i).length();
        String str2 = this.zzh;
        StringBuilder sb = new StringBuilder(length + 30 + length2 + 14 + String.valueOf(str2).length() + 1);
        sb.append("EventDataRow{startDate=");
        sb.append(str);
        sb.append(", type=");
        sb.append(i);
        sb.append(", customLabel=");
        sb.append(str2);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbec
    public final String zza() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbec
    public final int zzb() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbec
    public final String zzc() {
        return this.zzh;
    }
}
