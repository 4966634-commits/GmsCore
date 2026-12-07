package com.google.android.gms.internal.wear_companion;

import androidx.camera.video.AudioStats;

/* loaded from: classes3.dex */
public final class zzjot {
    public static double zza(double d, double d2) {
        double dMax = Math.max(d, d2);
        double d3 = dMax + 5.0d;
        if (dMax != d2) {
            d = d2;
        }
        return d3 / (d + 5.0d);
    }

    public static double zzb(double d, double d2) {
        return zza(zzjrz.zzh(d), zzjrz.zzh(d2));
    }

    public static double zzc(double d, double d2) {
        if (d >= AudioStats.AUDIO_AMPLITUDE_NONE && d <= 100.0d) {
            double dZzh = zzjrz.zzh(d);
            double d3 = ((5.0d + dZzh) * d2) - 5.0d;
            if (d3 >= AudioStats.AUDIO_AMPLITUDE_NONE && d3 <= 100.0d) {
                double dZza = zza(d3, dZzh);
                double dAbs = Math.abs(dZza - d2);
                if (dZza < d2 && dAbs > 0.04d) {
                    return -1.0d;
                }
                double dZzi = zzjrz.zzi(d3) + 0.4d;
                if (dZzi >= AudioStats.AUDIO_AMPLITUDE_NONE && dZzi <= 100.0d) {
                    return dZzi;
                }
            }
        }
        return -1.0d;
    }

    public static double zzd(double d, double d2) {
        if (d >= AudioStats.AUDIO_AMPLITUDE_NONE && d <= 100.0d) {
            double dZzh = zzjrz.zzh(d);
            double d3 = ((5.0d + dZzh) / d2) - 5.0d;
            if (d3 >= AudioStats.AUDIO_AMPLITUDE_NONE && d3 <= 100.0d) {
                double dZza = zza(dZzh, d3);
                double dAbs = Math.abs(dZza - d2);
                if (dZza < d2 && dAbs > 0.04d) {
                    return -1.0d;
                }
                double dZzi = zzjrz.zzi(d3) - 0.4d;
                if (dZzi >= AudioStats.AUDIO_AMPLITUDE_NONE && dZzi <= 100.0d) {
                    return dZzi;
                }
            }
        }
        return -1.0d;
    }
}
