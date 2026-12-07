package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzbdd extends zzbei {
    private final String zzf;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzbei)) {
            return false;
        }
        zzbei zzbeiVar = (zzbei) obj;
        String str = this.zzf;
        return str == null ? zzbeiVar.zza() == null : str.equals(zzbeiVar.zza());
    }

    public final int hashCode() {
        String str = this.zzf;
        return (str == null ? 0 : str.hashCode()) ^ 1000003;
    }

    public final String toString() {
        String str = this.zzf;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 18);
        sb.append("NoteDataRow{note=");
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbei
    public final String zza() {
        return this.zzf;
    }
}
