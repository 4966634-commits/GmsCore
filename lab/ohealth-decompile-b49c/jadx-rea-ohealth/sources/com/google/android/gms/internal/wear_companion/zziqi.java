package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zziqi implements zzipr {
    private final zzipr zza;
    private final Object zzb;

    private zziqi(zzipr zziprVar, Object obj) {
        zzitq.zza(zziprVar, "log site key");
        this.zza = zziprVar;
        zzitq.zza(obj, "log site qualifier");
        this.zzb = obj;
    }

    public static zzipr zza(zzipr zziprVar, Object obj) {
        return new zziqi(zziprVar, obj);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zziqi)) {
            return false;
        }
        zziqi zziqiVar = (zziqi) obj;
        return this.zza.equals(zziqiVar.zza) && this.zzb.equals(zziqiVar.zzb);
    }

    public final int hashCode() {
        return this.zza.hashCode() ^ this.zzb.hashCode();
    }

    public final String toString() {
        String string = this.zza.toString();
        int length = string.length();
        String string2 = this.zzb.toString();
        StringBuilder sb = new StringBuilder(length + 47 + string2.length() + 3);
        sb.append("SpecializedLogSiteKey{ delegate='");
        sb.append(string);
        sb.append("', qualifier='");
        sb.append(string2);
        sb.append("' }");
        return sb.toString();
    }
}
