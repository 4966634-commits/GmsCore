package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzbdr extends zzbew {
    private final String zzf;
    private final int zzg;
    private final String zzh;

    public /* synthetic */ zzbdr(String str, int i, String str2, byte[] bArr) {
        this.zzf = str;
        this.zzg = i;
        this.zzh = str2;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzbew) {
            zzbew zzbewVar = (zzbew) obj;
            String str2 = this.zzf;
            if (str2 != null ? str2.equals(zzbewVar.zza()) : zzbewVar.zza() == null) {
                if (this.zzg == zzbewVar.zzb() && ((str = this.zzh) != null ? str.equals(zzbewVar.zzc()) : zzbewVar.zzc() == null)) {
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
        StringBuilder sb = new StringBuilder(length + 46 + length2 + 14 + String.valueOf(str2).length() + 1);
        sb.append("SipAddressDataRow{sipAddress=");
        sb.append(str);
        sb.append(", sipAddressType=");
        sb.append(i);
        sb.append(", customLabel=");
        sb.append(str2);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbew
    public final String zza() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbew
    public final int zzb() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbew
    public final String zzc() {
        return this.zzh;
    }
}
