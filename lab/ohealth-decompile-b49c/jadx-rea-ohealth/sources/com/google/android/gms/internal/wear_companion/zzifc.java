package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzifc {
    private final int zza;
    private final boolean zzb;

    public zzifc(int i, boolean z) {
        this.zza = i;
        this.zzb = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzifc)) {
            return false;
        }
        zzifc zzifcVar = (zzifc) obj;
        return this.zza == zzifcVar.zza && this.zzb == zzifcVar.zzb;
    }

    public final int hashCode() {
        return (Integer.hashCode(this.zza) * 31) + Boolean.hashCode(this.zzb);
    }

    public final String toString() {
        int i = this.zza;
        int length = String.valueOf(i).length();
        boolean z = this.zzb;
        StringBuilder sb = new StringBuilder(length + 39 + String.valueOf(z).length() + 1);
        sb.append("ComplicationOverlay(slotId=");
        sb.append(i);
        sb.append(", isEnabled=");
        sb.append(z);
        sb.append(")");
        return sb.toString();
    }

    public final int zza() {
        return this.zza;
    }

    public final boolean zzb() {
        return this.zzb;
    }
}
