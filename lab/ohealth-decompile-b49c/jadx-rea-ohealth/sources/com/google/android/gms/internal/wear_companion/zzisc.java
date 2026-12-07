package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzisc {
    private final zzitm zza;
    private final String zzb;

    public zzisc(zzitm zzitmVar, String str) {
        zzitq.zza(zzitmVar, "parser");
        this.zza = zzitmVar;
        this.zzb = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzisc) {
            zzisc zziscVar = (zzisc) obj;
            if (this.zza.equals(zziscVar.zza) && this.zzb.equals(zziscVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode() ^ this.zzb.hashCode();
    }

    public final zzitm zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }
}
