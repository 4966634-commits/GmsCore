package com.google.android.gms.internal.wear_companion;

import androidx.annotation.VisibleForTesting;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/* loaded from: classes3.dex */
public final class zzbgs {
    private final String zza;
    private final zzbgt zzb;
    private final String zzc;
    private final long zzd;

    public zzbgs(String str, zzbgt zzbgtVar, String str2, long j) {
        this.zza = str;
        this.zzb = zzbgtVar;
        this.zzc = str2;
        this.zzd = j;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.time.LocalDateTime] */
    @VisibleForTesting
    public static String zzb(long j) {
        return Instant.ofEpochMilli(j).atZone(ZoneId.systemDefault()).toLocalDateTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS"));
    }

    public final String zza() {
        String str = this.zzc;
        if (str == null || str.isEmpty()) {
            return String.format(Locale.US, "%-40s, %s, %s", this.zza, zzb(this.zzd), this.zzb.zza());
        }
        return String.format(Locale.US, "%-40s, %s, %-40s, %s", this.zza, zzb(this.zzd), this.zzb.zza(), str);
    }
}
