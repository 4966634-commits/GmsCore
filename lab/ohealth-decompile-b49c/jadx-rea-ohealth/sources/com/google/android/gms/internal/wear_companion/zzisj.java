package com.google.android.gms.internal.wear_companion;

import java.util.logging.Level;

/* loaded from: classes3.dex */
public final class zzisj {
    public static String zza(String str, String str2, boolean z) {
        if (str2.length() > 23) {
            int i = -1;
            for (int length = str2.length() - 1; length >= 0; length--) {
                char cCharAt = str2.charAt(length);
                if (cCharAt == '.' || cCharAt == '$') {
                    i = length;
                    break;
                }
            }
            str2 = str2.substring(i + 1);
        }
        String strConcat = "".concat(String.valueOf(str2));
        return strConcat.substring(0, Math.min(strConcat.length(), 23));
    }

    public static int zzb(Level level) {
        int iIntValue = level.intValue();
        return iIntValue >= Level.SEVERE.intValue() ? zzisi.zzb : iIntValue >= Level.WARNING.intValue() ? zzisi.zzc : iIntValue >= Level.INFO.intValue() ? zzisi.zzd : iIntValue >= Level.FINE.intValue() ? zzisi.zze : zzisi.zzf;
    }
}
