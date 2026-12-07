package com.google.android.gms.internal.wear_companion;

import com.google.common.annotations.GoogleInternal;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* loaded from: classes3.dex */
public abstract class zzirz {

    @GoogleInternal
    private static String zza = "com.google.android.gms.internal.wear_companion.zzisg";

    @GoogleInternal
    private static String zzb = "com.google.common.flogger.backend.google.GooglePlatform";
    private static String zzc = "com.google.common.flogger.backend.system.DefaultPlatform";
    private static final String[] zzd = {"com.google.android.gms.internal.wear_companion.zzisg", "com.google.common.flogger.backend.google.GooglePlatform", "com.google.common.flogger.backend.system.DefaultPlatform"};

    public static int zza() {
        return zzits.zza();
    }

    public static zziry zzb() {
        return zzirx.zza.zzc();
    }

    public static zzirb zzd(String str) {
        return zzirx.zza.zze(str);
    }

    public static zzisr zzf() {
        return zzirx.zza.zzg();
    }

    public static boolean zzh(String str, Level level, boolean z) {
        zzf().zzb(str, level, z);
        return false;
    }

    public static zzitd zzi() {
        return zzf().zzc();
    }

    public static zzirf zzj() {
        return zzf().zzd();
    }

    public static long zzk() {
        return zzirx.zza.zzl();
    }

    public static String zzm() {
        return zzirx.zza.zzn();
    }

    public abstract zziry zzc();

    public abstract zzirb zze(String str);

    public zzisr zzg() {
        return zzisr.zze();
    }

    public long zzl() {
        return TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
    }

    public abstract String zzn();
}
