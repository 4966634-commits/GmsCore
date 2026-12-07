package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzbdb extends zzbeg {
    private final String zzf;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzbeg)) {
            return false;
        }
        zzbeg zzbegVar = (zzbeg) obj;
        String str = this.zzf;
        return str == null ? zzbegVar.zza() == null : str.equals(zzbegVar.zza());
    }

    public final int hashCode() {
        String str = this.zzf;
        return (str == null ? 0 : str.hashCode()) ^ 1000003;
    }

    public final String toString() {
        String str = this.zzf;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 26);
        sb.append("NickNameDataRow{nickName=");
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbeg
    public final String zza() {
        return this.zzf;
    }
}
