package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzdyh {
    private final int zza;
    private final int zzb;

    public zzdyh(int i, int i2) {
        this.zza = i;
        this.zzb = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzdyh)) {
            return false;
        }
        zzdyh zzdyhVar = (zzdyh) obj;
        return this.zza == zzdyhVar.zza && this.zzb == zzdyhVar.zzb;
    }

    public final int hashCode() {
        return (Integer.hashCode(this.zza) * 31) + Integer.hashCode(this.zzb);
    }

    public final String toString() {
        int i = this.zza;
        int length = String.valueOf(i).length();
        int i2 = this.zzb;
        StringBuilder sb = new StringBuilder(length + 43 + String.valueOf(i2).length() + 1);
        sb.append("MediaTheme(colorPrimaryDark=");
        sb.append(i);
        sb.append(", colorPrimary=");
        sb.append(i2);
        sb.append(")");
        return sb.toString();
    }

    public final int zza() {
        return this.zza;
    }

    public final int zzb() {
        return this.zzb;
    }
}
