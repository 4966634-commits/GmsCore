package com.google.android.gms.internal.wear_companion;

import com.google.common.annotations.GoogleInternal;

/* loaded from: classes3.dex */
public abstract class zzipq implements zzipr {
    public static final zzipq zza = new zzipo();

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("LogSite{ class=");
        sb.append(zza());
        sb.append(", method=");
        sb.append(zzb());
        sb.append(", line=");
        sb.append(zzc());
        if (zzd() != null) {
            sb.append(", file=");
            sb.append(zzd());
        }
        if (zze() != null) {
            sb.append(", filePath=");
            sb.append(zze());
        }
        sb.append(" }");
        return sb.toString();
    }

    public abstract String zza();

    public abstract String zzb();

    public abstract int zzc();

    public abstract String zzd();

    @GoogleInternal
    public String zze() {
        return null;
    }
}
