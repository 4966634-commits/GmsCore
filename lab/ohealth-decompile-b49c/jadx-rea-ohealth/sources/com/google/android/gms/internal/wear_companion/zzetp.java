package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzetp {
    private final boolean zza;
    private final boolean zzb;

    public zzetp(boolean z, boolean z2) {
        this.zza = z;
        this.zzb = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzetp)) {
            return false;
        }
        zzetp zzetpVar = (zzetp) obj;
        return this.zza == zzetpVar.zza && this.zzb == zzetpVar.zzb;
    }

    public final int hashCode() {
        return (Boolean.hashCode(this.zza) * 31) + Boolean.hashCode(this.zzb);
    }

    public final String toString() {
        boolean z = this.zza;
        int length = String.valueOf(z).length();
        boolean z2 = this.zzb;
        StringBuilder sb = new StringBuilder(length + 57 + String.valueOf(z2).length() + 1);
        sb.append("Settings(shouldSilenceNotifications=");
        sb.append(z);
        sb.append(", shouldSilenceCalls=");
        sb.append(z2);
        sb.append(")");
        return sb.toString();
    }

    public final boolean zza() {
        return this.zza;
    }

    public final boolean zzb() {
        return this.zzb;
    }

    public final boolean zzc() {
        return this.zza || this.zzb;
    }
}
