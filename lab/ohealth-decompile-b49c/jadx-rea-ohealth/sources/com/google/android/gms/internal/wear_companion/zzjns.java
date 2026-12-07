package com.google.android.gms.internal.wear_companion;

import androidx.media3.common.C;
import org.threeten.bp.Year;

/* loaded from: classes3.dex */
public final class zzjns {
    public static final zzjiq zza;
    public static final zzjiq zzb;
    public static final zzjiq zzc;

    static {
        zzjip zzjipVarZze = zzjiq.zze();
        zzjipVarZze.zza(-315576000000L);
        zzjipVarZze.zzb(Year.MIN_VALUE);
        zza = (zzjiq) zzjipVarZze.zzR();
        zzjip zzjipVarZze2 = zzjiq.zze();
        zzjipVarZze2.zza(315576000000L);
        zzjipVarZze2.zzb(Year.MAX_VALUE);
        zzb = (zzjiq) zzjipVarZze2.zzR();
        zzjip zzjipVarZze3 = zzjiq.zze();
        zzjipVarZze3.zza(0L);
        zzjipVarZze3.zzb(0);
        zzc = (zzjiq) zzjipVarZze3.zzR();
    }

    public static boolean zza(long j, int i) {
        if (j >= -315576000000L && j <= 315576000000L && i >= -999999999 && i < 1000000000) {
            if (j >= 0 && i >= 0) {
                return true;
            }
            if (j <= 0 && i <= 0) {
                return true;
            }
        }
        return false;
    }

    public static zzjiq zzb(zzjiq zzjiqVar) {
        long jZzc = zzjiqVar.zzc();
        int iZzd = zzjiqVar.zzd();
        if (zza(jZzc, iZzd)) {
            return zzjiqVar;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(jZzc).length() + 135 + String.valueOf(iZzd).length() + 89);
        sb.append("Duration is not valid. See proto definition for valid values. Seconds (");
        sb.append(jZzc);
        sb.append(") must be in range [-315,576,000,000, +315,576,000,000]. Nanos (");
        sb.append(iZzd);
        sb.append(") must be in range [-999,999,999, +999,999,999]. Nanos must have the same sign as seconds");
        throw new IllegalArgumentException(sb.toString());
    }

    public static zzjiq zzc(long j) {
        int i = (int) ((j % 1000) * 1000000);
        long jAddExact = j / 1000;
        if (i <= -1000000000 || i >= 1000000000) {
            jAddExact = Math.addExact(jAddExact, i / 1000000000);
            i %= 1000000000;
        }
        if (jAddExact > 0 && i < 0) {
            i += 1000000000;
            jAddExact--;
        }
        if (jAddExact < 0 && i > 0) {
            i -= 1000000000;
            jAddExact++;
        }
        zzjip zzjipVarZze = zzjiq.zze();
        zzjipVarZze.zza(jAddExact);
        zzjipVarZze.zzb(i);
        zzjiq zzjiqVar = (zzjiq) zzjipVarZze.zzR();
        zzb(zzjiqVar);
        return zzjiqVar;
    }

    public static long zzd(zzjiq zzjiqVar) {
        zzb(zzjiqVar);
        return Math.addExact(Math.multiplyExact(zzjiqVar.zzc(), C.NANOS_PER_SECOND), zzjiqVar.zzd());
    }
}
