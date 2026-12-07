package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.Locale;

/* loaded from: classes7.dex */
public final class xyk {
    public static String a(double d) {
        return d >= 999.9d ? d3d.a(0, 999.9000244140625d) : d >= 100.0d ? d3d.a(1, d) : d3d.a(2, d);
    }

    public static String b(double d) {
        return d3d.a(1, d);
    }

    public static double c(double d) {
        if (d < AudioStats.AUDIO_AMPLITUDE_NONE) {
            return AudioStats.AUDIO_AMPLITUDE_NONE;
        }
        if (fwk.L()) {
            if (d > 160.0d) {
                return 160.0d;
            }
        } else if (d > 255.0d) {
            return 255.0d;
        }
        return d;
    }

    public static double d(double d) {
        if (d < AudioStats.AUDIO_AMPLITUDE_NONE) {
            return AudioStats.AUDIO_AMPLITUDE_NONE;
        }
        if (fwk.L()) {
            if (d > 62.5d) {
                return 62.5d;
            }
        } else if (d > 99.9d) {
            return 99.9d;
        }
        return d;
    }

    public static String e(double d) {
        NumberFormat numberFormat = NumberFormat.getInstance();
        numberFormat.setRoundingMode(RoundingMode.DOWN);
        numberFormat.setMaximumFractionDigits(1);
        numberFormat.setMinimumFractionDigits(1);
        return numberFormat.format(d);
    }

    public static String f(long j) {
        if (j <= 0) {
            return jf8.a().getString(com.heytap.sports.R$string.sports_pace_none);
        }
        long jA = nv8.a(j);
        return String.format(Locale.getDefault(), "%1$d'%2$02d\"", Long.valueOf(jA / 60), Long.valueOf(jA % 60));
    }
}
