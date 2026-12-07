package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzdzw {
    public static final zzdzv zza = new zzdzv(null);
    private static final zzdzw zzg = new zzdzw(-1, -1, 1);
    private final int zzb;
    private final int zzc;
    private final int zzd;
    private final boolean zze;
    private final float zzf;

    public zzdzw(int i, int i2, int i3) {
        this.zzb = i;
        this.zzc = i2;
        this.zzd = i3;
        this.zze = i3 == 2;
        float f = -1.0f;
        if (i != -1 && i2 > 0 && i >= 0 && i <= i2) {
            f = i / i2;
        }
        this.zzf = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzdzw)) {
            return false;
        }
        zzdzw zzdzwVar = (zzdzw) obj;
        return this.zzb == zzdzwVar.zzb && this.zzc == zzdzwVar.zzc && this.zzd == zzdzwVar.zzd;
    }

    public final int hashCode() {
        return (((Integer.hashCode(this.zzb) * 31) + Integer.hashCode(this.zzc)) * 31) + Integer.hashCode(this.zzd);
    }

    public final String toString() {
        int i = this.zzb;
        int length = String.valueOf(i).length();
        int i2 = this.zzc;
        int length2 = String.valueOf(i2).length();
        int i3 = this.zzd;
        StringBuilder sb = new StringBuilder(length + 38 + length2 + 16 + String.valueOf(i3).length() + 1);
        sb.append("MediaVolume(currentVolume=");
        sb.append(i);
        sb.append(", maxVolume=");
        sb.append(i2);
        sb.append(", volumeControl=");
        sb.append(i3);
        sb.append(")");
        return sb.toString();
    }

    public final int zza() {
        return this.zzc;
    }

    public final boolean zzb() {
        return this.zze;
    }

    public final float zzc() {
        return this.zzf;
    }
}
