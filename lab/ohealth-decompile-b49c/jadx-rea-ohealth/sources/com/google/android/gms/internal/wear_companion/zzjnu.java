package com.google.android.gms.internal.wear_companion;

import androidx.media3.common.C;
import java.lang.reflect.Method;
import org.threeten.bp.Year;

/* loaded from: classes3.dex */
public final class zzjnu {
    public static final zzjmq zza;
    public static final zzjmq zzb;
    public static final zzjmq zzc;
    private static final ThreadLocal zzd;
    private static final Method zze;
    private static final Method zzf;
    private static final Method zzg;

    static {
        zzjmp zzjmpVarZze = zzjmq.zze();
        zzjmpVarZze.zza(-62135596800L);
        zzjmpVarZze.zzb(0);
        zza = (zzjmq) zzjmpVarZze.zzR();
        zzjmp zzjmpVarZze2 = zzjmq.zze();
        zzjmpVarZze2.zza(253402300799L);
        zzjmpVarZze2.zzb(Year.MAX_VALUE);
        zzb = (zzjmq) zzjmpVarZze2.zzR();
        zzjmp zzjmpVarZze3 = zzjmq.zze();
        zzjmpVarZze3.zza(0L);
        zzjmpVarZze3.zzb(0);
        zzc = (zzjmq) zzjmpVarZze3.zzR();
        zzd = new zzjnt();
        zze = zze("now");
        zzf = zze("getEpochSecond");
        zzg = zze("getNano");
    }

    public static zzjmq zza(zzjmq zzjmqVar) {
        long jZzc = zzjmqVar.zzc();
        boolean zZzd = zzd(jZzc);
        int iZzd = zzjmqVar.zzd();
        if (zZzd && iZzd >= 0 && iZzd < 1000000000) {
            return zzjmqVar;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(jZzc).length() + 135 + String.valueOf(iZzd).length() + 37);
        sb.append("Timestamp is not valid. See proto definition for valid values. Seconds (");
        sb.append(jZzc);
        sb.append(") must be in range [-62,135,596,800, +253,402,300,799]. Nanos (");
        sb.append(iZzd);
        sb.append(") must be in range [0, +999,999,999].");
        throw new IllegalArgumentException(sb.toString());
    }

    public static zzjmq zzb(long j) {
        long jAddExact = j / 1000;
        if (!zzd(jAddExact)) {
            StringBuilder sb = new StringBuilder(String.valueOf(jAddExact).length() + 117);
            sb.append("Timestamp is not valid. Input seconds is too large. Seconds (");
            sb.append(jAddExact);
            sb.append(") must be in range [-62,135,596,800, +253,402,300,799]. ");
            throw new IllegalArgumentException(sb.toString());
        }
        int i = (int) ((j % 1000) * 1000000);
        if (i <= -1000000000 || i >= 1000000000) {
            jAddExact = Math.addExact(jAddExact, i / 1000000000);
            i %= 1000000000;
        }
        if (i < 0) {
            i += 1000000000;
            jAddExact = Math.subtractExact(jAddExact, 1L);
        }
        zzjmp zzjmpVarZze = zzjmq.zze();
        zzjmpVarZze.zza(jAddExact);
        zzjmpVarZze.zzb(i);
        zzjmq zzjmqVar = (zzjmq) zzjmpVarZze.zzR();
        zza(zzjmqVar);
        return zzjmqVar;
    }

    public static long zzc(zzjmq zzjmqVar) {
        zza(zzjmqVar);
        return Math.addExact(Math.multiplyExact(zzjmqVar.zzc(), C.NANOS_PER_SECOND), zzjmqVar.zzd());
    }

    private static boolean zzd(long j) {
        return j >= -62135596800L && j <= 253402300799L;
    }

    private static Method zze(String str) {
        try {
            return Class.forName("java.time.Instant").getMethod(str, null);
        } catch (Exception unused) {
            return null;
        }
    }
}
